package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubActionsPermissionsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsPermissionsApi api() {
        return new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsPermissionsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getGithubActionsPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsOrganizationPermissions.class, "actions-organization-permissions.json")));

        final GitHubActionsOrganizationPermissions result = api().getGithubActionsPermissionsOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsOrganizationPermissions());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/permissions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubActionsPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubActionsPermissionsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubActionsPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubActionsPermissionsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setGithubActionsPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setGithubActionsPermissionsOrganization(
                        "org", ActionsCatalogFixtures.setGithubActionsPermissionsOrganizationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /orgs/org/actions/permissions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enabled_repositories\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setGithubActionsPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setGithubActionsPermissionsOrganization(
                        "org", ActionsCatalogFixtures.setGithubActionsPermissionsOrganizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setGithubActionsPermissionsOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setGithubActionsPermissionsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setGithubActionsPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSetGithubActionsPermissionsOrganizationPayload payload =
                ActionsCatalogFixtures.setGithubActionsPermissionsOrganizationPayload();

        final Throwable thrown = catchThrowable(() -> api.setGithubActionsPermissionsOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getArtifactAndLogRetentionSettingsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsArtifactAndLogRetentionResponse.class,
                                "actions-artifact-and-log-retention-response.json")));

        final GitHubActionsArtifactAndLogRetentionResponse result =
                api().getArtifactAndLogRetentionSettingsOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsArtifactAndLogRetentionResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/artifact-and-log-retention");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getArtifactAndLogRetentionSettingsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getArtifactAndLogRetentionSettingsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getArtifactAndLogRetentionSettingsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getArtifactAndLogRetentionSettingsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setArtifactAndLogRetentionSettingsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setArtifactAndLogRetentionSettingsOrganization(
                        "org", ActionsCatalogFixtures.actionsArtifactAndLogRetention());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/artifact-and-log-retention");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"days\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setArtifactAndLogRetentionSettingsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setArtifactAndLogRetentionSettingsOrganization(
                        "org", ActionsCatalogFixtures.actionsArtifactAndLogRetention()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setArtifactAndLogRetentionSettingsOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setArtifactAndLogRetentionSettingsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setArtifactAndLogRetentionSettingsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsArtifactAndLogRetention payload = ActionsCatalogFixtures.actionsArtifactAndLogRetention();

        final Throwable thrown =
                catchThrowable(() -> api.setArtifactAndLogRetentionSettingsOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getForkPrContributorApprovalPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsForkPrContributorApproval.class,
                                "actions-fork-pr-contributor-approval.json")));

        final GitHubActionsForkPrContributorApproval result =
                api().getForkPrContributorApprovalPermissionsOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrContributorApproval());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/fork-pr-contributor-approval");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getForkPrContributorApprovalPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getForkPrContributorApprovalPermissionsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getForkPrContributorApprovalPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getForkPrContributorApprovalPermissionsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setForkPrContributorApprovalPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setForkPrContributorApprovalPermissionsOrganization(
                        "org", ActionsCatalogFixtures.actionsForkPrContributorApproval());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/fork-pr-contributor-approval");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"approval_policy\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setForkPrContributorApprovalPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setForkPrContributorApprovalPermissionsOrganization(
                        "org", ActionsCatalogFixtures.actionsForkPrContributorApproval()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setForkPrContributorApprovalPermissionsOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setForkPrContributorApprovalPermissionsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setForkPrContributorApprovalPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsForkPrContributorApproval payload =
                ActionsCatalogFixtures.actionsForkPrContributorApproval();

        final Throwable thrown =
                catchThrowable(() -> api.setForkPrContributorApprovalPermissionsOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettingsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsForkPrWorkflowsPrivateRepos.class,
                                "actions-fork-pr-workflows-private-repos.json")));

        final GitHubActionsForkPrWorkflowsPrivateRepos result =
                api().getPrivateRepoForkPrWorkflowsSettingsOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateRepos());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/fork-pr-workflows-private-repos");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettingsOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getPrivateRepoForkPrWorkflowsSettingsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPrivateRepoForkPrWorkflowsSettingsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPrivateRepoForkPrWorkflowsSettingsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setPrivateRepoForkPrWorkflowsSettingsOrganization(
                        "org", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/fork-pr-workflows-private-repos");
            softly.assertThat(GitHubApiTestClients.bodyText(request))
                    .contains("\"run_workflows_from_fork_pull_requests\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setPrivateRepoForkPrWorkflowsSettingsOrganization(
                        "org", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setPrivateRepoForkPrWorkflowsSettingsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setPrivateRepoForkPrWorkflowsSettingsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsForkPrWorkflowsPrivateReposRequest payload =
                ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest();

        final Throwable thrown =
                catchThrowable(() -> api.setPrivateRepoForkPrWorkflowsSettingsOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedRepositoriesEnabledGithubActionsOrganization_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSelectedRepositoriesEnabledActions.class,
                                "selected-repositories-enabled-actions.json")));

        final GitHubPage<GitHubRepository> page = api().listSelectedRepositoriesEnabledGithubActionsOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.selectedRepositoriesEnabledActions()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelectedRepositoriesEnabledGithubActionsOrganization_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSelectedRepositoriesEnabledActions.class,
                                "selected-repositories-enabled-actions.json")));

        final GitHubPage<GitHubRepository> page =
                api().listSelectedRepositoriesEnabledGithubActionsOrganization("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.selectedRepositoriesEnabledActions()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelectedRepositoriesEnabledGithubActionsOrganization_shouldRefuseNull_whenRequestIsNull()
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelectedRepositoriesEnabledGithubActionsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedRepositoriesEnabledGithubActionsOrganization_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listSelectedRepositoriesEnabledGithubActionsOrganization("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelectedRepositoriesEnabledGithubActionsOrganization_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelectedRepositoriesEnabledGithubActionsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelectedRepositoriesEnabledGithubActionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelectedRepositoriesEnabledGithubActionsOrganization(
                        "org", ActionsCatalogFixtures.setSelectedRepositoriesEnabledGithubActionsOrganizationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelectedRepositoriesEnabledGithubActionsOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelectedRepositoriesEnabledGithubActionsOrganization(
                        "org",
                        ActionsCatalogFixtures.setSelectedRepositoriesEnabledGithubActionsOrganizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelectedRepositoriesEnabledGithubActionsOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setSelectedRepositoriesEnabledGithubActionsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelectedRepositoriesEnabledGithubActionsOrganization_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload payload =
                ActionsCatalogFixtures.setSelectedRepositoriesEnabledGithubActionsOrganizationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.setSelectedRepositoriesEnabledGithubActionsOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableSelectedRepositoryGithubActionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableSelectedRepositoryGithubActionsOrganization("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableSelectedRepositoryGithubActionsOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().enableSelectedRepositoryGithubActionsOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableSelectedRepositoryGithubActionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.enableSelectedRepositoryGithubActionsOrganization(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableSelectedRepositoryGithubActionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableSelectedRepositoryGithubActionsOrganization("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/permissions/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableSelectedRepositoryGithubActionsOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().disableSelectedRepositoryGithubActionsOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableSelectedRepositoryGithubActionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.disableSelectedRepositoryGithubActionsOrganization(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllowedActionsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubSelectedActions.class, "selected-actions.json")));

        final GitHubSelectedActions result = api().getAllowedActionsOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.selectedActions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/selected-actions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAllowedActionsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAllowedActionsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllowedActionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllowedActionsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setAllowedActionsOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setAllowedActionsOrganization("org", ActionsCatalogFixtures.selectedActions());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/selected-actions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"github_owned_allowed\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setAllowedActionsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setAllowedActionsOrganization("org", ActionsCatalogFixtures.selectedActions()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setAllowedActionsOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setAllowedActionsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setAllowedActionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSelectedActions payload = ActionsCatalogFixtures.selectedActions();

        final Throwable thrown = catchThrowable(() -> api.setAllowedActionsOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setAllowedActionsOrganizationWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setAllowedActionsOrganization("org");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/selected-actions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void setAllowedActionsOrganizationWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setAllowedActionsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setAllowedActionsOrganizationWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setAllowedActionsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSelfHostedRunnersPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSelfHostedRunnersSettings.class, "self-hosted-runners-settings.json")));

        final GitHubSelfHostedRunnersSettings result = api().getSelfHostedRunnersPermissionsOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.selfHostedRunnersSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/self-hosted-runners");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSelfHostedRunnersPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getSelfHostedRunnersPermissionsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSelfHostedRunnersPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSelfHostedRunnersPermissionsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelfHostedRunnersPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelfHostedRunnersPermissionsOrganization(
                        "org", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsOrganizationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/self-hosted-runners");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enabled_repositories\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelfHostedRunnersPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelfHostedRunnersPermissionsOrganization(
                        "org", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsOrganizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelfHostedRunnersPermissionsOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setSelfHostedRunnersPermissionsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelfHostedRunnersPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSetSelfHostedRunnersPermissionsOrganizationPayload payload =
                ActionsCatalogFixtures.setSelfHostedRunnersPermissionsOrganizationPayload();

        final Throwable thrown = catchThrowable(() -> api.setSelfHostedRunnersPermissionsOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedRepositoriesSelfHostedRunnersOrganization_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSelectedRepositoriesSelfHostedRunners.class,
                                "selected-repositories-self-hosted-runners.json")));

        final GitHubPage<GitHubRepository> page = api().listSelectedRepositoriesSelfHostedRunnersOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.selectedRepositoriesSelfHostedRunners()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/self-hosted-runners/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelectedRepositoriesSelfHostedRunnersOrganization_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSelectedRepositoriesSelfHostedRunners.class,
                                "selected-repositories-self-hosted-runners.json")));

        final GitHubPage<GitHubRepository> page =
                api().listSelectedRepositoriesSelfHostedRunnersOrganization("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.selectedRepositoriesSelfHostedRunners()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/self-hosted-runners/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelectedRepositoriesSelfHostedRunnersOrganization_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelectedRepositoriesSelfHostedRunnersOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedRepositoriesSelfHostedRunnersOrganization_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listSelectedRepositoriesSelfHostedRunnersOrganization("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelectedRepositoriesSelfHostedRunnersOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelectedRepositoriesSelfHostedRunnersOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelectedRepositoriesSelfHostedRunnersOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelectedRepositoriesSelfHostedRunnersOrganization(
                        "org", ActionsCatalogFixtures.setSelectedRepositoriesSelfHostedRunnersOrganizationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/self-hosted-runners/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelectedRepositoriesSelfHostedRunnersOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelectedRepositoriesSelfHostedRunnersOrganization(
                        "org", ActionsCatalogFixtures.setSelectedRepositoriesSelfHostedRunnersOrganizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelectedRepositoriesSelfHostedRunnersOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setSelectedRepositoriesSelfHostedRunnersOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelectedRepositoriesSelfHostedRunnersOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload payload =
                ActionsCatalogFixtures.setSelectedRepositoriesSelfHostedRunnersOrganizationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.setSelectedRepositoriesSelfHostedRunnersOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableSelectedRepositorySelfHostedRunnersOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableSelectedRepositorySelfHostedRunnersOrganization("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableSelectedRepositorySelfHostedRunnersOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().enableSelectedRepositorySelfHostedRunnersOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableSelectedRepositorySelfHostedRunnersOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.enableSelectedRepositorySelfHostedRunnersOrganization(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableSelectedRepositorySelfHostedRunnersOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableSelectedRepositorySelfHostedRunnersOrganization("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableSelectedRepositorySelfHostedRunnersOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().disableSelectedRepositorySelfHostedRunnersOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableSelectedRepositorySelfHostedRunnersOrganization_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.disableSelectedRepositorySelfHostedRunnersOrganization(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsGetDefaultWorkflowPermissions.class,
                                "actions-get-default-workflow-permissions.json")));

        final GitHubActionsGetDefaultWorkflowPermissions result =
                api().getGithubActionsDefaultWorkflowPermissionsOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsGetDefaultWorkflowPermissions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/permissions/workflow");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getGithubActionsDefaultWorkflowPermissionsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubActionsDefaultWorkflowPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getGithubActionsDefaultWorkflowPermissionsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setGithubActionsDefaultWorkflowPermissionsOrganization(
                        "org", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/workflow");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_workflow_permissions\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setGithubActionsDefaultWorkflowPermissionsOrganization(
                        "org", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setGithubActionsDefaultWorkflowPermissionsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setGithubActionsDefaultWorkflowPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsSetDefaultWorkflowPermissions payload =
                ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions();

        final Throwable thrown =
                catchThrowable(() -> api.setGithubActionsDefaultWorkflowPermissionsOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void
            setGithubActionsDefaultWorkflowPermissionsOrganizationWithoutBody_shouldSendTheRequest_whenResponseIsNoContent()
                    throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setGithubActionsDefaultWorkflowPermissionsOrganization("org");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/permissions/workflow");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsOrganizationWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().setGithubActionsDefaultWorkflowPermissionsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setGithubActionsDefaultWorkflowPermissionsOrganizationWithoutBody_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setGithubActionsDefaultWorkflowPermissionsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubActionsPermissionsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsRepositoryPermissions.class, "actions-repository-permissions.json")));

        final GitHubActionsRepositoryPermissions result = api().getGithubActionsPermissionsRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsRepositoryPermissions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/permissions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubActionsPermissionsRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubActionsPermissionsRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubActionsPermissionsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubActionsPermissionsRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setGithubActionsPermissionsRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setGithubActionsPermissionsRepository(
                        "owner", "repo", ActionsCatalogFixtures.setGithubActionsPermissionsRepositoryPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/permissions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enabled\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setGithubActionsPermissionsRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setGithubActionsPermissionsRepository(
                        "owner", "repo", ActionsCatalogFixtures.setGithubActionsPermissionsRepositoryPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setGithubActionsPermissionsRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setGithubActionsPermissionsRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setGithubActionsPermissionsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSetGithubActionsPermissionsRepositoryPayload payload =
                ActionsCatalogFixtures.setGithubActionsPermissionsRepositoryPayload();

        final Throwable thrown =
                catchThrowable(() -> api.setGithubActionsPermissionsRepository(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflowAccessToRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsWorkflowAccessToRepository.class,
                                "actions-workflow-access-to-repository.json")));

        final GitHubActionsWorkflowAccessToRepository result = api().getWorkflowAccessToRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsWorkflowAccessToRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/permissions/access");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkflowAccessToRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getWorkflowAccessToRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkflowAccessToRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkflowAccessToRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setWorkflowAccessToRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setWorkflowAccessToRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsWorkflowAccessToRepository());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/permissions/access");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"access_level\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setWorkflowAccessToRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setWorkflowAccessToRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsWorkflowAccessToRepository()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setWorkflowAccessToRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setWorkflowAccessToRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setWorkflowAccessToRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsWorkflowAccessToRepository payload =
                ActionsCatalogFixtures.actionsWorkflowAccessToRepository();

        final Throwable thrown = catchThrowable(() -> api.setWorkflowAccessToRepository(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getArtifactAndLogRetentionSettingsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsArtifactAndLogRetentionResponse.class,
                                "actions-artifact-and-log-retention-response.json")));

        final GitHubActionsArtifactAndLogRetentionResponse result =
                api().getArtifactAndLogRetentionSettingsRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsArtifactAndLogRetentionResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/permissions/artifact-and-log-retention");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getArtifactAndLogRetentionSettingsRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getArtifactAndLogRetentionSettingsRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getArtifactAndLogRetentionSettingsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getArtifactAndLogRetentionSettingsRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setArtifactAndLogRetentionSettingsRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setArtifactAndLogRetentionSettingsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsArtifactAndLogRetention());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/permissions/artifact-and-log-retention");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"days\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setArtifactAndLogRetentionSettingsRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setArtifactAndLogRetentionSettingsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsArtifactAndLogRetention()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setArtifactAndLogRetentionSettingsRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setArtifactAndLogRetentionSettingsRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setArtifactAndLogRetentionSettingsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsArtifactAndLogRetention payload = ActionsCatalogFixtures.actionsArtifactAndLogRetention();

        final Throwable thrown =
                catchThrowable(() -> api.setArtifactAndLogRetentionSettingsRepository(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getForkPrContributorApprovalPermissionsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsForkPrContributorApproval.class,
                                "actions-fork-pr-contributor-approval.json")));

        final GitHubActionsForkPrContributorApproval result =
                api().getForkPrContributorApprovalPermissionsRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrContributorApproval());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/permissions/fork-pr-contributor-approval");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getForkPrContributorApprovalPermissionsRepository_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getForkPrContributorApprovalPermissionsRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getForkPrContributorApprovalPermissionsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getForkPrContributorApprovalPermissionsRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setForkPrContributorApprovalPermissionsRepository_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setForkPrContributorApprovalPermissionsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsForkPrContributorApproval());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/permissions/fork-pr-contributor-approval");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"approval_policy\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setForkPrContributorApprovalPermissionsRepository_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setForkPrContributorApprovalPermissionsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsForkPrContributorApproval()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setForkPrContributorApprovalPermissionsRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setForkPrContributorApprovalPermissionsRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setForkPrContributorApprovalPermissionsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsForkPrContributorApproval payload =
                ActionsCatalogFixtures.actionsForkPrContributorApproval();

        final Throwable thrown =
                catchThrowable(() -> api.setForkPrContributorApprovalPermissionsRepository(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettingsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsForkPrWorkflowsPrivateRepos.class,
                                "actions-fork-pr-workflows-private-repos.json")));

        final GitHubActionsForkPrWorkflowsPrivateRepos result =
                api().getPrivateRepoForkPrWorkflowsSettingsRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateRepos());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettingsRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getPrivateRepoForkPrWorkflowsSettingsRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPrivateRepoForkPrWorkflowsSettingsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPrivateRepoForkPrWorkflowsSettingsRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsRepository_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setPrivateRepoForkPrWorkflowsSettingsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos");
            softly.assertThat(GitHubApiTestClients.bodyText(request))
                    .contains("\"run_workflows_from_fork_pull_requests\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setPrivateRepoForkPrWorkflowsSettingsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setPrivateRepoForkPrWorkflowsSettingsRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setPrivateRepoForkPrWorkflowsSettingsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsForkPrWorkflowsPrivateReposRequest payload =
                ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest();

        final Throwable thrown =
                catchThrowable(() -> api.setPrivateRepoForkPrWorkflowsSettingsRepository(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllowedActionsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubSelectedActions.class, "selected-actions.json")));

        final GitHubSelectedActions result = api().getAllowedActionsRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.selectedActions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/permissions/selected-actions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAllowedActionsRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAllowedActionsRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllowedActionsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllowedActionsRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setAllowedActionsRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setAllowedActionsRepository("owner", "repo", ActionsCatalogFixtures.selectedActions());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/permissions/selected-actions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"github_owned_allowed\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setAllowedActionsRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setAllowedActionsRepository("owner", "repo", ActionsCatalogFixtures.selectedActions()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setAllowedActionsRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setAllowedActionsRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setAllowedActionsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSelectedActions payload = ActionsCatalogFixtures.selectedActions();

        final Throwable thrown = catchThrowable(() -> api.setAllowedActionsRepository(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setAllowedActionsRepositoryWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setAllowedActionsRepository("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/permissions/selected-actions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void setAllowedActionsRepositoryWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setAllowedActionsRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setAllowedActionsRepositoryWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setAllowedActionsRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsRepository_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsGetDefaultWorkflowPermissions.class,
                                "actions-get-default-workflow-permissions.json")));

        final GitHubActionsGetDefaultWorkflowPermissions result =
                api().getGithubActionsDefaultWorkflowPermissionsRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsGetDefaultWorkflowPermissions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/permissions/workflow");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsRepository_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getGithubActionsDefaultWorkflowPermissionsRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubActionsDefaultWorkflowPermissionsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getGithubActionsDefaultWorkflowPermissionsRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsRepository_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setGithubActionsDefaultWorkflowPermissionsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/permissions/workflow");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_workflow_permissions\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsRepository_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setGithubActionsDefaultWorkflowPermissionsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setGithubActionsDefaultWorkflowPermissionsRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setGithubActionsDefaultWorkflowPermissionsRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsSetDefaultWorkflowPermissions payload =
                ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions();

        final Throwable thrown =
                catchThrowable(() -> api.setGithubActionsDefaultWorkflowPermissionsRepository(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubActionsPermissionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubActionsPermissionsEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubActionsPermissionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGithubActionsPermissionsEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubActionsPermissionsEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsEnterprisePermissions.class, "actions-enterprise-permissions.json")));

        final GitHubActionsEnterprisePermissions result = api().getGithubActionsPermissionsEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsEnterprisePermissions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/permissions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubActionsPermissionsEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getGithubActionsPermissionsEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubActionsPermissionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubActionsPermissionsEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setGithubActionsPermissionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setGithubActionsPermissionsEnterprise(
                "enterprise", ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setGithubActionsPermissionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setGithubActionsPermissionsEnterprise(
                "enterprise", ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setGithubActionsPermissionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setGithubActionsPermissionsEnterprise(
                        "enterprise", ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/permissions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enabled_organizations\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setGithubActionsPermissionsEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setGithubActionsPermissionsEnterprise(
                        "enterprise", ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setGithubActionsPermissionsEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setGithubActionsPermissionsEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setGithubActionsPermissionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSetGithubActionsPermissionsEnterprisePayload payload =
                ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.setGithubActionsPermissionsEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getArtifactAndLogRetentionSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getArtifactAndLogRetentionSettings("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getArtifactAndLogRetentionSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getArtifactAndLogRetentionSettings("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getArtifactAndLogRetentionSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsArtifactAndLogRetentionResponse.class,
                                "actions-artifact-and-log-retention-response.json")));

        final GitHubActionsArtifactAndLogRetentionResponse result =
                api().getArtifactAndLogRetentionSettings("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsArtifactAndLogRetentionResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/permissions/artifact-and-log-retention");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getArtifactAndLogRetentionSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getArtifactAndLogRetentionSettings("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getArtifactAndLogRetentionSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getArtifactAndLogRetentionSettings(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setArtifactAndLogRetentionSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setArtifactAndLogRetentionSettings(
                "enterprise", ActionsCatalogFixtures.actionsArtifactAndLogRetention()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setArtifactAndLogRetentionSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setArtifactAndLogRetentionSettings(
                "enterprise", ActionsCatalogFixtures.actionsArtifactAndLogRetention()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setArtifactAndLogRetentionSettings_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setArtifactAndLogRetentionSettings("enterprise", ActionsCatalogFixtures.actionsArtifactAndLogRetention());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/permissions/artifact-and-log-retention");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"days\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setArtifactAndLogRetentionSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setArtifactAndLogRetentionSettings(
                        "enterprise", ActionsCatalogFixtures.actionsArtifactAndLogRetention()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setArtifactAndLogRetentionSettings_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setArtifactAndLogRetentionSettings("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setArtifactAndLogRetentionSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsArtifactAndLogRetention payload = ActionsCatalogFixtures.actionsArtifactAndLogRetention();

        final Throwable thrown = catchThrowable(() -> api.setArtifactAndLogRetentionSettings(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getForkPrContributorApprovalPermissions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getForkPrContributorApprovalPermissions("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getForkPrContributorApprovalPermissions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getForkPrContributorApprovalPermissions("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getForkPrContributorApprovalPermissions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsForkPrContributorApproval.class,
                                "actions-fork-pr-contributor-approval.json")));

        final GitHubActionsForkPrContributorApproval result =
                api().getForkPrContributorApprovalPermissions("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrContributorApproval());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/permissions/fork-pr-contributor-approval");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getForkPrContributorApprovalPermissions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getForkPrContributorApprovalPermissions("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getForkPrContributorApprovalPermissions_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getForkPrContributorApprovalPermissions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setForkPrContributorApprovalPermissions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setForkPrContributorApprovalPermissions(
                "enterprise", ActionsCatalogFixtures.actionsForkPrContributorApproval()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setForkPrContributorApprovalPermissions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setForkPrContributorApprovalPermissions(
                "enterprise", ActionsCatalogFixtures.actionsForkPrContributorApproval()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setForkPrContributorApprovalPermissions_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setForkPrContributorApprovalPermissions(
                        "enterprise", ActionsCatalogFixtures.actionsForkPrContributorApproval());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/permissions/fork-pr-contributor-approval");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"approval_policy\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setForkPrContributorApprovalPermissions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setForkPrContributorApprovalPermissions(
                        "enterprise", ActionsCatalogFixtures.actionsForkPrContributorApproval()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setForkPrContributorApprovalPermissions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setForkPrContributorApprovalPermissions("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setForkPrContributorApprovalPermissions_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsForkPrContributorApproval payload =
                ActionsCatalogFixtures.actionsForkPrContributorApproval();

        final Throwable thrown = catchThrowable(() -> api.setForkPrContributorApprovalPermissions(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPrivateRepoForkPrWorkflowsSettings("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPrivateRepoForkPrWorkflowsSettings("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsForkPrWorkflowsPrivateRepos.class,
                                "actions-fork-pr-workflows-private-repos.json")));

        final GitHubActionsForkPrWorkflowsPrivateRepos result =
                api().getPrivateRepoForkPrWorkflowsSettings("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateRepos());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getPrivateRepoForkPrWorkflowsSettings("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPrivateRepoForkPrWorkflowsSettings_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPrivateRepoForkPrWorkflowsSettings(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setPrivateRepoForkPrWorkflowsSettings(
                "enterprise", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setPrivateRepoForkPrWorkflowsSettings(
                "enterprise", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettings_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setPrivateRepoForkPrWorkflowsSettings(
                        "enterprise", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos");
            softly.assertThat(GitHubApiTestClients.bodyText(request))
                    .contains("\"run_workflows_from_fork_pull_requests\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setPrivateRepoForkPrWorkflowsSettings(
                        "enterprise", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettings_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setPrivateRepoForkPrWorkflowsSettings("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setPrivateRepoForkPrWorkflowsSettings_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsForkPrWorkflowsPrivateReposRequest payload =
                ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest();

        final Throwable thrown = catchThrowable(() -> api.setPrivateRepoForkPrWorkflowsSettings(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedOrganizationsEnabledGithubActionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listSelectedOrganizationsEnabledGithubActionsEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSelectedOrganizationsEnabledGithubActionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listSelectedOrganizationsEnabledGithubActionsEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSelectedOrganizationsEnabledGithubActionsEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSelectedOrganizationsEnabledActions.class,
                                "selected-organizations-enabled-actions.json")));

        final GitHubPage<GitHubOrganizationSimple> page =
                api().listSelectedOrganizationsEnabledGithubActionsEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.selectedOrganizationsEnabledActions()
                            .organizations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/permissions/organizations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelectedOrganizationsEnabledGithubActionsEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSelectedOrganizationsEnabledActions.class,
                                "selected-organizations-enabled-actions.json")));

        final GitHubPage<GitHubOrganizationSimple> page = api().listSelectedOrganizationsEnabledGithubActionsEnterprise(
                        "enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.selectedOrganizationsEnabledActions()
                            .organizations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/permissions/organizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelectedOrganizationsEnabledGithubActionsEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelectedOrganizationsEnabledGithubActionsEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedOrganizationsEnabledGithubActionsEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(
                () -> api.listSelectedOrganizationsEnabledGithubActionsEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelectedOrganizationsEnabledGithubActionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelectedOrganizationsEnabledGithubActionsEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelectedOrganizationsEnabledGithubActionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.setSelectedOrganizationsEnabledGithubActionsEnterprise(
                        "enterprise",
                        ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setSelectedOrganizationsEnabledGithubActionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.setSelectedOrganizationsEnabledGithubActionsEnterprise(
                        "enterprise",
                        ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setSelectedOrganizationsEnabledGithubActionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelectedOrganizationsEnabledGithubActionsEnterprise(
                        "enterprise",
                        ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/permissions/organizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_organization_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelectedOrganizationsEnabledGithubActionsEnterprise_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelectedOrganizationsEnabledGithubActionsEnterprise(
                        "enterprise",
                        ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelectedOrganizationsEnabledGithubActionsEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setSelectedOrganizationsEnabledGithubActionsEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelectedOrganizationsEnabledGithubActionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload payload =
                ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload();

        final Throwable thrown =
                catchThrowable(() -> api.setSelectedOrganizationsEnabledGithubActionsEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableSelectedOrganizationGithubActionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.enableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void enableSelectedOrganizationGithubActionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.enableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void enableSelectedOrganizationGithubActionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/permissions/organizations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableSelectedOrganizationGithubActionsEnterprise_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().enableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableSelectedOrganizationGithubActionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.enableSelectedOrganizationGithubActionsEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableSelectedOrganizationGithubActionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.disableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void disableSelectedOrganizationGithubActionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.disableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void disableSelectedOrganizationGithubActionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/actions/permissions/organizations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableSelectedOrganizationGithubActionsEnterprise_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().disableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableSelectedOrganizationGithubActionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.disableSelectedOrganizationGithubActionsEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllowedActionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAllowedActionsEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAllowedActionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAllowedActionsEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAllowedActionsEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubSelectedActions.class, "selected-actions.json")));

        final GitHubSelectedActions result = api().getAllowedActionsEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.selectedActions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/permissions/selected-actions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAllowedActionsEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAllowedActionsEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllowedActionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllowedActionsEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setAllowedActionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setAllowedActionsEnterprise("enterprise", ActionsCatalogFixtures.selectedActions()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setAllowedActionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setAllowedActionsEnterprise("enterprise", ActionsCatalogFixtures.selectedActions()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setAllowedActionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setAllowedActionsEnterprise("enterprise", ActionsCatalogFixtures.selectedActions());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/permissions/selected-actions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"github_owned_allowed\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setAllowedActionsEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setAllowedActionsEnterprise("enterprise", ActionsCatalogFixtures.selectedActions()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setAllowedActionsEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setAllowedActionsEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setAllowedActionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSelectedActions payload = ActionsCatalogFixtures.selectedActions();

        final Throwable thrown = catchThrowable(() -> api.setAllowedActionsEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSelfHostedRunnersPermissions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSelfHostedRunnersPermissions("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSelfHostedRunnersPermissions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSelfHostedRunnersPermissions("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSelfHostedRunnersPermissions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSelfHostedRunnersPermissionsForEnterprise.class,
                                "self-hosted-runners-permissions-for-enterprise.json")));

        final GitHubSelfHostedRunnersPermissionsForEnterprise result =
                api().getSelfHostedRunnersPermissions("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.selfHostedRunnersPermissionsForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/permissions/self-hosted-runners");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSelfHostedRunnersPermissions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getSelfHostedRunnersPermissions("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSelfHostedRunnersPermissions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSelfHostedRunnersPermissions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelfHostedRunnersPermissions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setSelfHostedRunnersPermissions(
                "enterprise", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setSelfHostedRunnersPermissions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setSelfHostedRunnersPermissions(
                "enterprise", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setSelfHostedRunnersPermissions_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelfHostedRunnersPermissions(
                        "enterprise", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/permissions/self-hosted-runners");
            softly.assertThat(GitHubApiTestClients.bodyText(request))
                    .contains("\"disable_self_hosted_runners_for_all_orgs\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelfHostedRunnersPermissions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelfHostedRunnersPermissions(
                        "enterprise", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelfHostedRunnersPermissions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setSelfHostedRunnersPermissions("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelfHostedRunnersPermissions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubSetSelfHostedRunnersPermissionsEnterprisePayload payload =
                ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.setSelfHostedRunnersPermissions(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getGithubActionsDefaultWorkflowPermissionsEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getGithubActionsDefaultWorkflowPermissionsEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsEnterprise_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsGetDefaultWorkflowPermissions.class,
                                "actions-get-default-workflow-permissions.json")));

        final GitHubActionsGetDefaultWorkflowPermissions result =
                api().getGithubActionsDefaultWorkflowPermissionsEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsGetDefaultWorkflowPermissions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/permissions/workflow");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsEnterprise_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getGithubActionsDefaultWorkflowPermissionsEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGithubActionsDefaultWorkflowPermissionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGithubActionsDefaultWorkflowPermissionsEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setGithubActionsDefaultWorkflowPermissionsEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsPermissionsApi otherFlavor =
                new GitHubActionsPermissionsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setGithubActionsDefaultWorkflowPermissionsEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setGithubActionsDefaultWorkflowPermissionsEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/permissions/workflow");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_workflow_permissions\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsEnterprise_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setGithubActionsDefaultWorkflowPermissionsEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPermissionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setGithubActionsDefaultWorkflowPermissionsEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setGithubActionsDefaultWorkflowPermissionsEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsPermissionsApi api = api();
        final GitHubActionsSetDefaultWorkflowPermissions payload =
                ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions();

        final Throwable thrown =
                catchThrowable(() -> api.setGithubActionsDefaultWorkflowPermissionsEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
