package io.github.piotr_janczukowicz.github.api.codequality;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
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
class GitHubCodeQualityApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodeQualityApi api() {
        return new GitHubCodeQualityApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodeQualityApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listFindingsForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeQualityApi otherFlavor =
                new GitHubCodeQualityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listFindingsForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listFindingsForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeQualityApi otherFlavor =
                new GitHubCodeQualityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listFindingsForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listFindingsForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeQualityFinding.class, "code-quality-finding.json") + "]"));

        final GitHubPage<GitHubCodeQualityFinding> page = api().listFindingsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeQualityCatalogFixtures.codeQualityFinding());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-quality/findings");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listFindingsForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeQualityFinding.class, "code-quality-finding.json") + "]"));

        final GitHubPage<GitHubCodeQualityFinding> page =
                api().listFindingsForRepo("owner", "repo", CodeQualityCatalogFixtures.listFindingsForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeQualityCatalogFixtures.codeQualityFinding());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-quality/findings");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listFindingsForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeQualityFinding.class, "code-quality-finding.json") + "]"));

        final GitHubPage<GitHubCodeQualityFinding> page =
                api().listFindingsForRepo("owner", "repo", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeQualityCatalogFixtures.codeQualityFinding());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-quality/findings");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listFindingsForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeQualityFinding.class, "code-quality-finding.json") + "]"));

        final GitHubPage<GitHubCodeQualityFinding> page = api().listFindingsForRepo(
                        "owner",
                        "repo",
                        CodeQualityCatalogFixtures.listFindingsForRepoFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeQualityCatalogFixtures.codeQualityFinding());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-quality/findings");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listFindingsForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeQualityApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listFindingsForRepo("owner", "repo", (GitHubListFindingsForRepoFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFindingsForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeQualityApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listFindingsForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFindingsForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeQualityApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listFindingsForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listFindingsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeQualityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFindingsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getFinding_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeQualityApi otherFlavor =
                new GitHubCodeQualityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getFinding("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getFinding_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeQualityApi otherFlavor =
                new GitHubCodeQualityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getFinding("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getFinding_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodeQualityFinding.class, "code-quality-finding.json")));

        final Optional<GitHubCodeQualityFinding> result = api().getFinding("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeQualityCatalogFixtures.codeQualityFinding());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-quality/findings/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getFinding_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeQualityFinding> result = api().getFinding("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getFinding_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeQualityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getFinding(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSetup_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeQualityApi otherFlavor =
                new GitHubCodeQualityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSetup("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSetup_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeQualityApi otherFlavor =
                new GitHubCodeQualityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSetup("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSetup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeQualitySetup.class, "code-quality-setup.json")));

        final GitHubCodeQualitySetup result = api().getSetup("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeQualityCatalogFixtures.codeQualitySetup());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/code-quality/setup");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSetup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getSetup("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSetup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeQualityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSetup(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSetup_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeQualityApi otherFlavor =
                new GitHubCodeQualityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateSetup("owner", "repo", CodeQualityCatalogFixtures.codeQualitySetupUpdate()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateSetup_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeQualityApi otherFlavor =
                new GitHubCodeQualityApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateSetup("owner", "repo", CodeQualityCatalogFixtures.codeQualitySetupUpdate()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateSetup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeQualitySetupUpdateResponse.class,
                                "code-quality-setup-update-response.json")));

        final Optional<GitHubCodeQualitySetupUpdateResponse> result =
                api().updateSetup("owner", "repo", CodeQualityCatalogFixtures.codeQualitySetupUpdate());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeQualityCatalogFixtures.codeQualitySetupUpdateResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/code-quality/setup");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateSetup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateSetup("owner", "repo", CodeQualityCatalogFixtures.codeQualitySetupUpdate()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateSetup_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCodeQualitySetupUpdateResponse> result =
                api().updateSetup("owner", "repo", CodeQualityCatalogFixtures.codeQualitySetupUpdate());

        assertThat(result).isEmpty();
    }

    @Test
    void updateSetup_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeQualityApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateSetup("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSetup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeQualityApi api = api();
        final GitHubCodeQualitySetupUpdate payload = CodeQualityCatalogFixtures.codeQualitySetupUpdate();

        final Throwable thrown = catchThrowable(() -> api.updateSetup(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
