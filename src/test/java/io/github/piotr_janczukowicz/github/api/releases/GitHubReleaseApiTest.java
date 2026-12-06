package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRelease;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubReleaseApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubReleaseApi api() {
        return new GitHubReleaseApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubReleaseApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listReleases_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRelease.class, "release.json") + "]"));

        final GitHubPage<GitHubRelease> page = api().listReleases("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.release());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/releases");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReleases_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubRelease.class, "release.json") + "]"));

        final GitHubPage<GitHubRelease> page = api().listReleases("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.release());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/releases");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReleases_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReleases("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReleases_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubReleaseApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReleases("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReleases_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReleases(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRelease.class, "release.json")));

        final GitHubRelease result =
                api().createRelease("owner", "repo", ReleasesCatalogFixtures.createReleasePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.release());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/releases");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"tag_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRelease_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createRelease("owner", "repo", ReleasesCatalogFixtures.createReleasePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRelease_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRelease("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleaseApi api = api();
        final GitHubCreateReleasePayload payload = ReleasesCatalogFixtures.createReleasePayload();

        final Throwable thrown = catchThrowable(() -> api.createRelease(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void generateReleaseNotes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubReleaseNotesContent.class, "release-notes-content.json")));

        final GitHubReleaseNotesContent result =
                api().generateReleaseNotes("owner", "repo", ReleasesCatalogFixtures.generateReleaseNotesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ReleasesCatalogFixtures.releaseNotesContent());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/releases/generate-notes");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"tag_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void generateReleaseNotes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().generateReleaseNotes("owner", "repo", ReleasesCatalogFixtures.generateReleaseNotesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void generateReleaseNotes_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.generateReleaseNotes("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void generateReleaseNotes_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleaseApi api = api();
        final GitHubGenerateReleaseNotesPayload payload = ReleasesCatalogFixtures.generateReleaseNotesPayload();

        final Throwable thrown = catchThrowable(() -> api.generateReleaseNotes(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getLatestRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRelease.class, "release.json")));

        final Optional<GitHubRelease> result = api().getLatestRelease("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.release());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/releases/latest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getLatestRelease_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRelease> result = api().getLatestRelease("owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getLatestRelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getLatestRelease(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getReleaseByTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRelease.class, "release.json")));

        final Optional<GitHubRelease> result = api().getReleaseByTag("owner", "repo", "tag");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.release());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/releases/tags/tag");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getReleaseByTag_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRelease> result = api().getReleaseByTag("owner", "repo", "tag");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getReleaseByTag_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getReleaseByTag(value, "repo", "tag"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRelease.class, "release.json")));

        final Optional<GitHubRelease> result = api().getRelease("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.release());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/releases/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRelease_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRelease> result = api().getRelease("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRelease(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRelease.class, "release.json")));

        final GitHubRelease result =
                api().updateRelease("owner", "repo", 3_000_000_000L, ReleasesCatalogFixtures.updateReleasePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.release());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/releases/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"tag_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRelease_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateRelease("owner", "repo", 3_000_000_000L, ReleasesCatalogFixtures.updateReleasePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRelease_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRelease("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleaseApi api = api();
        final GitHubUpdateReleasePayload payload = ReleasesCatalogFixtures.updateReleasePayload();

        final Throwable thrown = catchThrowable(() -> api.updateRelease(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateReleaseWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRelease.class, "release.json")));

        final GitHubRelease result = api().updateRelease("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.release());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/releases/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateReleaseWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRelease("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateReleaseWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRelease(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRelease("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/releases/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRelease_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRelease("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReleaseApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRelease(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
