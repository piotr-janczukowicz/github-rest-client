package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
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
class GitHubDependabotRepositoryAccessApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDependabotRepositoryAccessApi api() {
        return new GitHubDependabotRepositoryAccessApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDependabotRepositoryAccessApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void repositoryAccessForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotRepositoryAccessApi otherFlavor =
                new GitHubDependabotRepositoryAccessApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.repositoryAccessForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void repositoryAccessForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotRepositoryAccessApi otherFlavor =
                new GitHubDependabotRepositoryAccessApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.repositoryAccessForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void repositoryAccessForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDependabotRepositoryAccessDetails.class,
                                "dependabot-repository-access-details.json")));

        final GitHubDependabotRepositoryAccessDetails result = api().repositoryAccessForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotRepositoryAccessDetails());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/dependabot/repository-access");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void repositoryAccessForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().repositoryAccessForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void repositoryAccessForEnterprise_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDependabotRepositoryAccessDetails.class,
                                "dependabot-repository-access-details.json")));

        api().repositoryAccessForEnterprise("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void repositoryAccessForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();

        final Throwable thrown = catchThrowable(() -> api.repositoryAccessForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void repositoryAccessForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.repositoryAccessForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void repositoryAccessForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();

        final Throwable thrown = catchThrowable(() -> api.repositoryAccessForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryAccessForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotRepositoryAccessApi otherFlavor =
                new GitHubDependabotRepositoryAccessApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepositoryAccessForEnterprise(
                "enterprise", DependabotCatalogFixtures.updateRepositoryAccessPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateRepositoryAccessForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotRepositoryAccessApi otherFlavor =
                new GitHubDependabotRepositoryAccessApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepositoryAccessForEnterprise(
                "enterprise", DependabotCatalogFixtures.updateRepositoryAccessPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateRepositoryAccessForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateRepositoryAccessForEnterprise(
                        "enterprise", DependabotCatalogFixtures.updateRepositoryAccessPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/dependabot/repository-access");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repository_ids_to_add\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryAccessForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryAccessForEnterprise(
                        "enterprise", DependabotCatalogFixtures.updateRepositoryAccessPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRepositoryAccessForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryAccessForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryAccessForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();
        final GitHubUpdateRepositoryAccessPayload payload = DependabotCatalogFixtures.updateRepositoryAccessPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryAccessForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setRepositoryAccessDefaultLevelForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotRepositoryAccessApi otherFlavor =
                new GitHubDependabotRepositoryAccessApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setRepositoryAccessDefaultLevelForEnterprise(
                "enterprise", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setRepositoryAccessDefaultLevelForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubDependabotRepositoryAccessApi otherFlavor =
                new GitHubDependabotRepositoryAccessApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setRepositoryAccessDefaultLevelForEnterprise(
                "enterprise", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setRepositoryAccessDefaultLevelForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setRepositoryAccessDefaultLevelForEnterprise(
                        "enterprise", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/dependabot/repository-access/default-level");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_level\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setRepositoryAccessDefaultLevelForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setRepositoryAccessDefaultLevelForEnterprise(
                        "enterprise", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setRepositoryAccessDefaultLevelForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setRepositoryAccessDefaultLevelForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setRepositoryAccessDefaultLevelForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();
        final GitHubSetRepositoryAccessDefaultLevelPayload payload =
                DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload();

        final Throwable thrown = catchThrowable(() -> api.setRepositoryAccessDefaultLevelForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void repositoryAccessForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDependabotRepositoryAccessDetails.class,
                                "dependabot-repository-access-details.json")));

        final GitHubDependabotRepositoryAccessDetails result = api().repositoryAccessForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotRepositoryAccessDetails());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dependabot/repository-access");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void repositoryAccessForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().repositoryAccessForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void repositoryAccessForOrg_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDependabotRepositoryAccessDetails.class,
                                "dependabot-repository-access-details.json")));

        api().repositoryAccessForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void repositoryAccessForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();

        final Throwable thrown = catchThrowable(() -> api.repositoryAccessForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void repositoryAccessForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.repositoryAccessForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void repositoryAccessForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();

        final Throwable thrown = catchThrowable(() -> api.repositoryAccessForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryAccessForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateRepositoryAccessForOrg("org", DependabotCatalogFixtures.updateRepositoryAccessPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/dependabot/repository-access");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repository_ids_to_add\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryAccessForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateRepositoryAccessForOrg("org", DependabotCatalogFixtures.updateRepositoryAccessPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRepositoryAccessForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryAccessForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryAccessForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();
        final GitHubUpdateRepositoryAccessPayload payload = DependabotCatalogFixtures.updateRepositoryAccessPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryAccessForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setRepositoryAccessDefaultLevel_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setRepositoryAccessDefaultLevel(
                        "org", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/dependabot/repository-access/default-level");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_level\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setRepositoryAccessDefaultLevel_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setRepositoryAccessDefaultLevel(
                        "org", DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setRepositoryAccessDefaultLevel_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setRepositoryAccessDefaultLevel("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setRepositoryAccessDefaultLevel_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotRepositoryAccessApi api = api();
        final GitHubSetRepositoryAccessDefaultLevelPayload payload =
                DependabotCatalogFixtures.setRepositoryAccessDefaultLevelPayload();

        final Throwable thrown = catchThrowable(() -> api.setRepositoryAccessDefaultLevel(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
