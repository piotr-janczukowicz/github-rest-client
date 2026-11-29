package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubProjectsDraftsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubProjectsDraftsApi api() {
        return new GitHubProjectsDraftsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubProjectsDraftsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createDraftItemForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubProjectItemSimple.class, "project-item-simple.json")));

        final GitHubProjectItemSimple result =
                api().createDraftItemForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.createDraftItemPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItemSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/projectsV2/3000000000/drafts");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDraftItemForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createDraftItemForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.createDraftItemPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createDraftItemForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsDraftsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createDraftItemForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDraftItemForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubProjectsDraftsApi api = api();
        final GitHubCreateDraftItemPayload payload = ProjectsCatalogFixtures.createDraftItemPayload();

        final Throwable thrown = catchThrowable(() -> api.createDraftItemForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDraftItemForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubProjectItemSimple.class, "project-item-simple.json")));

        final GitHubProjectItemSimple result = api().createDraftItemForAuthenticatedUser(
                        "user_id", 3_000_000_000L, ProjectsCatalogFixtures.createDraftItemPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItemSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /user/user_id/projectsV2/3000000000/drafts");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDraftItemForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createDraftItemForAuthenticatedUser(
                        "user_id", 3_000_000_000L, ProjectsCatalogFixtures.createDraftItemPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createDraftItemForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubProjectsDraftsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createDraftItemForAuthenticatedUser("user_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDraftItemForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubProjectsDraftsApi api = api();
        final GitHubCreateDraftItemPayload payload = ProjectsCatalogFixtures.createDraftItemPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createDraftItemForAuthenticatedUser(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("userId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
