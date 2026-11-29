package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActionsPermissionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsPermissionsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsPermissionsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsPermissionsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsPermissionsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getGithubActionsPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/permissions",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsOrganizationPermissions.class, "actions-organization-permissions.json")));

        final GitHubActionsOrganizationPermissions result =
                call(api -> api.getGithubActionsPermissionsOrganization("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsOrganizationPermissions());
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/permissions");
    }

    @Test
    void getGithubActionsPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/permissions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getGithubActionsPermissionsOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions");
    }

    @Test
    void setGithubActionsPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions", GitHubApiStubSupport.noContent());

        run(api -> api.setGithubActionsPermissionsOrganization(
                "org", ActionsCatalogFixtures.setGithubActionsPermissionsOrganizationPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/permissions",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setGithubActionsPermissionsOrganizationPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/permissions", "Content-Type", "application/json");
    }

    @Test
    void setGithubActionsPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setGithubActionsPermissionsOrganization(
                "org", ActionsCatalogFixtures.setGithubActionsPermissionsOrganizationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions");
    }

    @Test
    void getArtifactAndLogRetentionSettingsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsArtifactAndLogRetentionResponse.class,
                        "actions-artifact-and-log-retention-response.json")));

        final GitHubActionsArtifactAndLogRetentionResponse result =
                call(api -> api.getArtifactAndLogRetentionSettingsOrganization("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsArtifactAndLogRetentionResponse());
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/artifact-and-log-retention");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/permissions/artifact-and-log-retention");
    }

    @Test
    void getArtifactAndLogRetentionSettingsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/permissions/artifact-and-log-retention", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getArtifactAndLogRetentionSettingsOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/artifact-and-log-retention");
    }

    @Test
    void setArtifactAndLogRetentionSettingsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/artifact-and-log-retention", GitHubApiStubSupport.noContent());

        run(api -> api.setArtifactAndLogRetentionSettingsOrganization(
                "org", ActionsCatalogFixtures.actionsArtifactAndLogRetention()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/artifact-and-log-retention");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsArtifactAndLogRetention()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/actions/permissions/artifact-and-log-retention", "Content-Type", "application/json");
    }

    @Test
    void setArtifactAndLogRetentionSettingsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/artifact-and-log-retention", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setArtifactAndLogRetentionSettingsOrganization(
                        "org", ActionsCatalogFixtures.actionsArtifactAndLogRetention());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/artifact-and-log-retention");
    }

    @Test
    void getForkPrContributorApprovalPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsForkPrContributorApproval.class, "actions-fork-pr-contributor-approval.json")));

        final GitHubActionsForkPrContributorApproval result =
                call(api -> api.getForkPrContributorApprovalPermissionsOrganization("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrContributorApproval());
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/fork-pr-contributor-approval");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/permissions/fork-pr-contributor-approval");
    }

    @Test
    void getForkPrContributorApprovalPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/permissions/fork-pr-contributor-approval", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getForkPrContributorApprovalPermissionsOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/fork-pr-contributor-approval");
    }

    @Test
    void setForkPrContributorApprovalPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/fork-pr-contributor-approval", GitHubApiStubSupport.noContent());

        run(api -> api.setForkPrContributorApprovalPermissionsOrganization(
                "org", ActionsCatalogFixtures.actionsForkPrContributorApproval()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/fork-pr-contributor-approval");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsForkPrContributorApproval()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/actions/permissions/fork-pr-contributor-approval", "Content-Type", "application/json");
    }

    @Test
    void setForkPrContributorApprovalPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/fork-pr-contributor-approval", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setForkPrContributorApprovalPermissionsOrganization(
                        "org", ActionsCatalogFixtures.actionsForkPrContributorApproval());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/fork-pr-contributor-approval");
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettingsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsForkPrWorkflowsPrivateRepos.class,
                        "actions-fork-pr-workflows-private-repos.json")));

        final GitHubActionsForkPrWorkflowsPrivateRepos result =
                call(api -> api.getPrivateRepoForkPrWorkflowsSettingsOrganization("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateRepos());
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/fork-pr-workflows-private-repos");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/permissions/fork-pr-workflows-private-repos");
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettingsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/orgs/org/actions/permissions/fork-pr-workflows-private-repos", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getPrivateRepoForkPrWorkflowsSettingsOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/fork-pr-workflows-private-repos");
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT, "/orgs/org/actions/permissions/fork-pr-workflows-private-repos", GitHubApiStubSupport.noContent());

        run(api -> api.setPrivateRepoForkPrWorkflowsSettingsOrganization(
                "org", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/fork-pr-workflows-private-repos");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));
        HTTP.verifyHeader(
                PUT,
                "/orgs/org/actions/permissions/fork-pr-workflows-private-repos",
                "Content-Type",
                "application/json");
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/orgs/org/actions/permissions/fork-pr-workflows-private-repos", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setPrivateRepoForkPrWorkflowsSettingsOrganization(
                        "org", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/fork-pr-workflows-private-repos");
    }

    @Test
    void listSelectedRepositoriesEnabledGithubActionsOrganization_shouldReadTheNextPage_whenTheResponseNamesIt()
            throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/permissions/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubSelectedRepositoriesEnabledActions.class,
                                "selected-repositories-enabled-actions.json"))
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/actions/permissions/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSelectedRepositoriesEnabledActions.class, "selected-repositories-enabled-actions.json")));

        final List<GitHubRepository> items =
                call(api -> api.listSelectedRepositoriesEnabledGithubActionsOrganization("org")
                        .all());

        final List<GitHubRepository> once =
                ActionsCatalogFixtures.selectedRepositoriesEnabledActions().repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/repositories", 2);
    }

    @Test
    void setSelectedRepositoriesEnabledGithubActionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/repositories", GitHubApiStubSupport.noContent());

        run(api -> api.setSelectedRepositoriesEnabledGithubActionsOrganization(
                "org", ActionsCatalogFixtures.setSelectedRepositoriesEnabledGithubActionsOrganizationPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/repositories");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/permissions/repositories",
                GitHubApiStubSupport.json(
                        ActionsCatalogFixtures.setSelectedRepositoriesEnabledGithubActionsOrganizationPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/permissions/repositories", "Content-Type", "application/json");
    }

    @Test
    void setSelectedRepositoriesEnabledGithubActionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setSelectedRepositoriesEnabledGithubActionsOrganization(
                        "org", ActionsCatalogFixtures.setSelectedRepositoriesEnabledGithubActionsOrganizationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/repositories");
    }

    @Test
    void enableSelectedRepositoryGithubActionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.enableSelectedRepositoryGithubActionsOrganization("org", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/actions/permissions/repositories/3000000000");
    }

    @Test
    void enableSelectedRepositoryGithubActionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.enableSelectedRepositoryGithubActionsOrganization("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/repositories/3000000000");
    }

    @Test
    void disableSelectedRepositoryGithubActionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(DELETE, "/orgs/org/actions/permissions/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.disableSelectedRepositoryGithubActionsOrganization("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/permissions/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/permissions/repositories/3000000000");
    }

    @Test
    void disableSelectedRepositoryGithubActionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/permissions/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.disableSelectedRepositoryGithubActionsOrganization("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/permissions/repositories/3000000000");
    }

    @Test
    void getAllowedActionsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/permissions/selected-actions",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubSelectedActions.class, "selected-actions.json")));

        final GitHubSelectedActions result = call(api -> api.getAllowedActionsOrganization("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.selectedActions());
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/selected-actions");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/permissions/selected-actions");
    }

    @Test
    void getAllowedActionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/permissions/selected-actions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request = api -> api.getAllowedActionsOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/selected-actions");
    }

    @Test
    void setAllowedActionsOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/selected-actions", GitHubApiStubSupport.noContent());

        run(api -> api.setAllowedActionsOrganization("org", ActionsCatalogFixtures.selectedActions()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/selected-actions");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/permissions/selected-actions",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.selectedActions()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/permissions/selected-actions", "Content-Type", "application/json");
    }

    @Test
    void setAllowedActionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/selected-actions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setAllowedActionsOrganization("org", ActionsCatalogFixtures.selectedActions());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/selected-actions");
    }

    @Test
    void setAllowedActionsOrganizationWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/selected-actions", GitHubApiStubSupport.noContent());

        run(api -> api.setAllowedActionsOrganization("org"));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/selected-actions");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/actions/permissions/selected-actions");
    }

    @Test
    void setAllowedActionsOrganizationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/selected-actions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setAllowedActionsOrganization("org");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/selected-actions");
    }

    @Test
    void getSelfHostedRunnersPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/permissions/self-hosted-runners",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSelfHostedRunnersSettings.class, "self-hosted-runners-settings.json")));

        final GitHubSelfHostedRunnersSettings result =
                call(api -> api.getSelfHostedRunnersPermissionsOrganization("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.selfHostedRunnersSettings());
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/self-hosted-runners");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/permissions/self-hosted-runners");
    }

    @Test
    void getSelfHostedRunnersPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/permissions/self-hosted-runners", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getSelfHostedRunnersPermissionsOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/self-hosted-runners");
    }

    @Test
    void setSelfHostedRunnersPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/self-hosted-runners", GitHubApiStubSupport.noContent());

        run(api -> api.setSelfHostedRunnersPermissionsOrganization(
                "org", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsOrganizationPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/self-hosted-runners");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/permissions/self-hosted-runners",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setSelfHostedRunnersPermissionsOrganizationPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/permissions/self-hosted-runners", "Content-Type", "application/json");
    }

    @Test
    void setSelfHostedRunnersPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/self-hosted-runners", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setSelfHostedRunnersPermissionsOrganization(
                "org", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsOrganizationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/self-hosted-runners");
    }

    @Test
    void listSelectedRepositoriesSelfHostedRunnersOrganization_shouldReadTheNextPage_whenTheResponseNamesIt()
            throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/permissions/self-hosted-runners/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubSelectedRepositoriesSelfHostedRunners.class,
                                "selected-repositories-self-hosted-runners.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/actions/permissions/self-hosted-runners/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSelectedRepositoriesSelfHostedRunners.class,
                        "selected-repositories-self-hosted-runners.json")));

        final List<GitHubRepository> items = call(api ->
                api.listSelectedRepositoriesSelfHostedRunnersOrganization("org").all());

        final List<GitHubRepository> once =
                ActionsCatalogFixtures.selectedRepositoriesSelfHostedRunners().repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/self-hosted-runners/repositories", 2);
    }

    @Test
    void setSelectedRepositoriesSelfHostedRunnersOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/actions/permissions/self-hosted-runners/repositories",
                GitHubApiStubSupport.noContent());

        run(api -> api.setSelectedRepositoriesSelfHostedRunnersOrganization(
                "org", ActionsCatalogFixtures.setSelectedRepositoriesSelfHostedRunnersOrganizationPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/self-hosted-runners/repositories");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/permissions/self-hosted-runners/repositories",
                GitHubApiStubSupport.json(
                        ActionsCatalogFixtures.setSelectedRepositoriesSelfHostedRunnersOrganizationPayload()));
        HTTP.verifyHeader(
                PUT,
                "/orgs/org/actions/permissions/self-hosted-runners/repositories",
                "Content-Type",
                "application/json");
    }

    @Test
    void setSelectedRepositoriesSelfHostedRunnersOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/orgs/org/actions/permissions/self-hosted-runners/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setSelectedRepositoriesSelfHostedRunnersOrganization(
                        "org", ActionsCatalogFixtures.setSelectedRepositoriesSelfHostedRunnersOrganizationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/self-hosted-runners/repositories");
    }

    @Test
    void enableSelectedRepositorySelfHostedRunnersOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.enableSelectedRepositorySelfHostedRunnersOrganization("org", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000");
    }

    @Test
    void enableSelectedRepositorySelfHostedRunnersOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.enableSelectedRepositorySelfHostedRunnersOrganization("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000");
    }

    @Test
    void disableSelectedRepositorySelfHostedRunnersOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.disableSelectedRepositorySelfHostedRunnersOrganization("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000");
    }

    @Test
    void disableSelectedRepositorySelfHostedRunnersOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.disableSelectedRepositorySelfHostedRunnersOrganization("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/permissions/self-hosted-runners/repositories/3000000000");
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/permissions/workflow",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsGetDefaultWorkflowPermissions.class,
                        "actions-get-default-workflow-permissions.json")));

        final GitHubActionsGetDefaultWorkflowPermissions result =
                call(api -> api.getGithubActionsDefaultWorkflowPermissionsOrganization("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsGetDefaultWorkflowPermissions());
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/workflow");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/permissions/workflow");
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/permissions/workflow", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getGithubActionsDefaultWorkflowPermissionsOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/permissions/workflow");
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/workflow", GitHubApiStubSupport.noContent());

        run(api -> api.setGithubActionsDefaultWorkflowPermissionsOrganization(
                "org", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/workflow");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/permissions/workflow",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/permissions/workflow", "Content-Type", "application/json");
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/workflow", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setGithubActionsDefaultWorkflowPermissionsOrganization(
                        "org", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/workflow");
    }

    @Test
    void
            setGithubActionsDefaultWorkflowPermissionsOrganizationWithoutBody_shouldSendTheRequest_whenResponseIsNoContent()
                    throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/workflow", GitHubApiStubSupport.noContent());

        run(api -> api.setGithubActionsDefaultWorkflowPermissionsOrganization("org"));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/workflow");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/actions/permissions/workflow");
    }

    @Test
    void
            setGithubActionsDefaultWorkflowPermissionsOrganizationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/permissions/workflow", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setGithubActionsDefaultWorkflowPermissionsOrganization("org");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/permissions/workflow");
    }

    @Test
    void getGithubActionsPermissionsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsRepositoryPermissions.class, "actions-repository-permissions.json")));

        final GitHubActionsRepositoryPermissions result =
                call(api -> api.getGithubActionsPermissionsRepository("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsRepositoryPermissions());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/permissions");
    }

    @Test
    void getGithubActionsPermissionsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/permissions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getGithubActionsPermissionsRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions");
    }

    @Test
    void setGithubActionsPermissionsRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions", GitHubApiStubSupport.noContent());

        run(api -> api.setGithubActionsPermissionsRepository(
                "owner", "repo", ActionsCatalogFixtures.setGithubActionsPermissionsRepositoryPayload()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/permissions",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setGithubActionsPermissionsRepositoryPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/actions/permissions", "Content-Type", "application/json");
    }

    @Test
    void setGithubActionsPermissionsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setGithubActionsPermissionsRepository(
                "owner", "repo", ActionsCatalogFixtures.setGithubActionsPermissionsRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions");
    }

    @Test
    void getWorkflowAccessToRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions/access",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsWorkflowAccessToRepository.class, "actions-workflow-access-to-repository.json")));

        final GitHubActionsWorkflowAccessToRepository result =
                call(api -> api.getWorkflowAccessToRepository("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsWorkflowAccessToRepository());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/access");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/permissions/access");
    }

    @Test
    void getWorkflowAccessToRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/permissions/access", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getWorkflowAccessToRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/access");
    }

    @Test
    void setWorkflowAccessToRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions/access", GitHubApiStubSupport.noContent());

        run(api -> api.setWorkflowAccessToRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsWorkflowAccessToRepository()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/access");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/permissions/access",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsWorkflowAccessToRepository()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/actions/permissions/access", "Content-Type", "application/json");
    }

    @Test
    void setWorkflowAccessToRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions/access", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setWorkflowAccessToRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsWorkflowAccessToRepository());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/access");
    }

    @Test
    void getArtifactAndLogRetentionSettingsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsArtifactAndLogRetentionResponse.class,
                        "actions-artifact-and-log-retention-response.json")));

        final GitHubActionsArtifactAndLogRetentionResponse result =
                call(api -> api.getArtifactAndLogRetentionSettingsRepository("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsArtifactAndLogRetentionResponse());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/artifact-and-log-retention");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/permissions/artifact-and-log-retention");
    }

    @Test
    void getArtifactAndLogRetentionSettingsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getArtifactAndLogRetentionSettingsRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/artifact-and-log-retention");
    }

    @Test
    void setArtifactAndLogRetentionSettingsRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.noContent());

        run(api -> api.setArtifactAndLogRetentionSettingsRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsArtifactAndLogRetention()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/artifact-and-log-retention");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsArtifactAndLogRetention()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/actions/permissions/artifact-and-log-retention",
                "Content-Type",
                "application/json");
    }

    @Test
    void setArtifactAndLogRetentionSettingsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setArtifactAndLogRetentionSettingsRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsArtifactAndLogRetention());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/artifact-and-log-retention");
    }

    @Test
    void getForkPrContributorApprovalPermissionsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsForkPrContributorApproval.class, "actions-fork-pr-contributor-approval.json")));

        final GitHubActionsForkPrContributorApproval result =
                call(api -> api.getForkPrContributorApprovalPermissionsRepository("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrContributorApproval());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval");
    }

    @Test
    void getForkPrContributorApprovalPermissionsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getForkPrContributorApprovalPermissionsRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval");
    }

    @Test
    void setForkPrContributorApprovalPermissionsRepository_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.noContent());

        run(api -> api.setForkPrContributorApprovalPermissionsRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsForkPrContributorApproval()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsForkPrContributorApproval()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval",
                "Content-Type",
                "application/json");
    }

    @Test
    void setForkPrContributorApprovalPermissionsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setForkPrContributorApprovalPermissionsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsForkPrContributorApproval());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/fork-pr-contributor-approval");
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettingsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsForkPrWorkflowsPrivateRepos.class,
                        "actions-fork-pr-workflows-private-repos.json")));

        final GitHubActionsForkPrWorkflowsPrivateRepos result =
                call(api -> api.getPrivateRepoForkPrWorkflowsSettingsRepository("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateRepos());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos");
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettingsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getPrivateRepoForkPrWorkflowsSettingsRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos");
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsRepository_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.noContent());

        run(api -> api.setPrivateRepoForkPrWorkflowsSettingsRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos",
                "Content-Type",
                "application/json");
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettingsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setPrivateRepoForkPrWorkflowsSettingsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/fork-pr-workflows-private-repos");
    }

    @Test
    void getAllowedActionsRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions/selected-actions",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubSelectedActions.class, "selected-actions.json")));

        final GitHubSelectedActions result = call(api -> api.getAllowedActionsRepository("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.selectedActions());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/selected-actions");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/permissions/selected-actions");
    }

    @Test
    void getAllowedActionsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/permissions/selected-actions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getAllowedActionsRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/selected-actions");
    }

    @Test
    void setAllowedActionsRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions/selected-actions", GitHubApiStubSupport.noContent());

        run(api -> api.setAllowedActionsRepository("owner", "repo", ActionsCatalogFixtures.selectedActions()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/selected-actions");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/permissions/selected-actions",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.selectedActions()));
        HTTP.verifyHeader(
                PUT, "/repos/owner/repo/actions/permissions/selected-actions", "Content-Type", "application/json");
    }

    @Test
    void setAllowedActionsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions/selected-actions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setAllowedActionsRepository("owner", "repo", ActionsCatalogFixtures.selectedActions());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/selected-actions");
    }

    @Test
    void setAllowedActionsRepositoryWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions/selected-actions", GitHubApiStubSupport.noContent());

        run(api -> api.setAllowedActionsRepository("owner", "repo"));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/selected-actions");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/actions/permissions/selected-actions");
    }

    @Test
    void setAllowedActionsRepositoryWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions/selected-actions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setAllowedActionsRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/selected-actions");
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsRepository_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/permissions/workflow",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsGetDefaultWorkflowPermissions.class,
                        "actions-get-default-workflow-permissions.json")));

        final GitHubActionsGetDefaultWorkflowPermissions result =
                call(api -> api.getGithubActionsDefaultWorkflowPermissionsRepository("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsGetDefaultWorkflowPermissions());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/workflow");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/permissions/workflow");
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/actions/permissions/workflow", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getGithubActionsDefaultWorkflowPermissionsRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/permissions/workflow");
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsRepository_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions/workflow", GitHubApiStubSupport.noContent());

        run(api -> api.setGithubActionsDefaultWorkflowPermissionsRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/workflow");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/permissions/workflow",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/actions/permissions/workflow", "Content-Type", "application/json");
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/permissions/workflow", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setGithubActionsDefaultWorkflowPermissionsRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/permissions/workflow");
    }

    @Test
    void getGithubActionsPermissionsEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsEnterprisePermissions.class, "actions-enterprise-permissions.json")));

        final GitHubActionsEnterprisePermissions result =
                call(api -> api.getGithubActionsPermissionsEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsEnterprisePermissions());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/permissions");
    }

    @Test
    void getGithubActionsPermissionsEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/permissions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getGithubActionsPermissionsEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions");
    }

    @Test
    void setGithubActionsPermissionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/permissions", GitHubApiStubSupport.noContent());

        run(api -> api.setGithubActionsPermissionsEnterprise(
                "enterprise", ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/permissions",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload()));
        HTTP.verifyHeader(PUT, "/enterprises/enterprise/actions/permissions", "Content-Type", "application/json");
    }

    @Test
    void setGithubActionsPermissionsEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/permissions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setGithubActionsPermissionsEnterprise(
                "enterprise", ActionsCatalogFixtures.setGithubActionsPermissionsEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions");
    }

    @Test
    void getArtifactAndLogRetentionSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsArtifactAndLogRetentionResponse.class,
                        "actions-artifact-and-log-retention-response.json")));

        final GitHubActionsArtifactAndLogRetentionResponse result =
                call(api -> api.getArtifactAndLogRetentionSettings("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsArtifactAndLogRetentionResponse());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/artifact-and-log-retention");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/permissions/artifact-and-log-retention");
    }

    @Test
    void getArtifactAndLogRetentionSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getArtifactAndLogRetentionSettings("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/artifact-and-log-retention");
    }

    @Test
    void setArtifactAndLogRetentionSettings_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.noContent());

        run(api -> api.setArtifactAndLogRetentionSettings(
                "enterprise", ActionsCatalogFixtures.actionsArtifactAndLogRetention()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/artifact-and-log-retention");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsArtifactAndLogRetention()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/actions/permissions/artifact-and-log-retention",
                "Content-Type",
                "application/json");
    }

    @Test
    void setArtifactAndLogRetentionSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/artifact-and-log-retention",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setArtifactAndLogRetentionSettings(
                "enterprise", ActionsCatalogFixtures.actionsArtifactAndLogRetention());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/artifact-and-log-retention");
    }

    @Test
    void getForkPrContributorApprovalPermissions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsForkPrContributorApproval.class, "actions-fork-pr-contributor-approval.json")));

        final GitHubActionsForkPrContributorApproval result =
                call(api -> api.getForkPrContributorApprovalPermissions("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrContributorApproval());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval");
    }

    @Test
    void getForkPrContributorApprovalPermissions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getForkPrContributorApprovalPermissions("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval");
    }

    @Test
    void setForkPrContributorApprovalPermissions_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.noContent());

        run(api -> api.setForkPrContributorApprovalPermissions(
                "enterprise", ActionsCatalogFixtures.actionsForkPrContributorApproval()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsForkPrContributorApproval()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval",
                "Content-Type",
                "application/json");
    }

    @Test
    void setForkPrContributorApprovalPermissions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setForkPrContributorApprovalPermissions(
                "enterprise", ActionsCatalogFixtures.actionsForkPrContributorApproval());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/fork-pr-contributor-approval");
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsForkPrWorkflowsPrivateRepos.class,
                        "actions-fork-pr-workflows-private-repos.json")));

        final GitHubActionsForkPrWorkflowsPrivateRepos result =
                call(api -> api.getPrivateRepoForkPrWorkflowsSettings("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateRepos());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos");
    }

    @Test
    void getPrivateRepoForkPrWorkflowsSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getPrivateRepoForkPrWorkflowsSettings("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos");
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettings_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.noContent());

        run(api -> api.setPrivateRepoForkPrWorkflowsSettings(
                "enterprise", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos",
                "Content-Type",
                "application/json");
    }

    @Test
    void setPrivateRepoForkPrWorkflowsSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setPrivateRepoForkPrWorkflowsSettings(
                "enterprise", ActionsCatalogFixtures.actionsForkPrWorkflowsPrivateReposRequest());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/fork-pr-workflows-private-repos");
    }

    @Test
    void listSelectedOrganizationsEnabledGithubActionsEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt()
            throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/organizations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubSelectedOrganizationsEnabledActions.class,
                                "selected-organizations-enabled-actions.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/actions/permissions/organizations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSelectedOrganizationsEnabledActions.class,
                        "selected-organizations-enabled-actions.json")));

        final List<GitHubOrganizationSimple> items =
                call(api -> api.listSelectedOrganizationsEnabledGithubActionsEnterprise("enterprise")
                        .all());

        final List<GitHubOrganizationSimple> once =
                ActionsCatalogFixtures.selectedOrganizationsEnabledActions().organizations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/organizations", 2);
    }

    @Test
    void setSelectedOrganizationsEnabledGithubActionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/permissions/organizations", GitHubApiStubSupport.noContent());

        run(api -> api.setSelectedOrganizationsEnabledGithubActionsEnterprise(
                "enterprise", ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/organizations");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/permissions/organizations",
                GitHubApiStubSupport.json(
                        ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/actions/permissions/organizations", "Content-Type", "application/json");
    }

    @Test
    void setSelectedOrganizationsEnabledGithubActionsEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/permissions/organizations", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setSelectedOrganizationsEnabledGithubActionsEnterprise(
                        "enterprise",
                        ActionsCatalogFixtures.setSelectedOrganizationsEnabledGithubActionsEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/organizations");
    }

    @Test
    void enableSelectedOrganizationGithubActionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/organizations/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.enableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/organizations/3000000000");
        HTTP.verifyAbsentBody(PUT, "/enterprises/enterprise/actions/permissions/organizations/3000000000");
    }

    @Test
    void enableSelectedOrganizationGithubActionsEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/organizations/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.enableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/organizations/3000000000");
    }

    @Test
    void disableSelectedOrganizationGithubActionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/permissions/organizations/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.disableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/permissions/organizations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/actions/permissions/organizations/3000000000");
    }

    @Test
    void disableSelectedOrganizationGithubActionsEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/permissions/organizations/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.disableSelectedOrganizationGithubActionsEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/permissions/organizations/3000000000");
    }

    @Test
    void getAllowedActionsEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/selected-actions",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubSelectedActions.class, "selected-actions.json")));

        final GitHubSelectedActions result = call(api -> api.getAllowedActionsEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.selectedActions());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/selected-actions");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/permissions/selected-actions");
    }

    @Test
    void getAllowedActionsEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/permissions/selected-actions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getAllowedActionsEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/selected-actions");
    }

    @Test
    void setAllowedActionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT, "/enterprises/enterprise/actions/permissions/selected-actions", GitHubApiStubSupport.noContent());

        run(api -> api.setAllowedActionsEnterprise("enterprise", ActionsCatalogFixtures.selectedActions()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/selected-actions");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/permissions/selected-actions",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.selectedActions()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/actions/permissions/selected-actions",
                "Content-Type",
                "application/json");
    }

    @Test
    void setAllowedActionsEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/permissions/selected-actions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setAllowedActionsEnterprise("enterprise", ActionsCatalogFixtures.selectedActions());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/selected-actions");
    }

    @Test
    void getSelfHostedRunnersPermissions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/self-hosted-runners",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSelfHostedRunnersPermissionsForEnterprise.class,
                        "self-hosted-runners-permissions-for-enterprise.json")));

        final GitHubSelfHostedRunnersPermissionsForEnterprise result =
                call(api -> api.getSelfHostedRunnersPermissions("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.selfHostedRunnersPermissionsForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/self-hosted-runners");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/permissions/self-hosted-runners");
    }

    @Test
    void getSelfHostedRunnersPermissions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/self-hosted-runners",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getSelfHostedRunnersPermissions("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/self-hosted-runners");
    }

    @Test
    void setSelfHostedRunnersPermissions_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/self-hosted-runners",
                GitHubApiStubSupport.noContent());

        run(api -> api.setSelfHostedRunnersPermissions(
                "enterprise", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/self-hosted-runners");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/permissions/self-hosted-runners",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/actions/permissions/self-hosted-runners",
                "Content-Type",
                "application/json");
    }

    @Test
    void setSelfHostedRunnersPermissions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/permissions/self-hosted-runners",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request = api -> api.setSelfHostedRunnersPermissions(
                "enterprise", ActionsCatalogFixtures.setSelfHostedRunnersPermissionsEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/self-hosted-runners");
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsEnterprise_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/permissions/workflow",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsGetDefaultWorkflowPermissions.class,
                        "actions-get-default-workflow-permissions.json")));

        final GitHubActionsGetDefaultWorkflowPermissions result =
                call(api -> api.getGithubActionsDefaultWorkflowPermissionsEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsGetDefaultWorkflowPermissions());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/workflow");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/permissions/workflow");
    }

    @Test
    void getGithubActionsDefaultWorkflowPermissionsEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/permissions/workflow", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsPermissionsApi, Object> request =
                api -> api.getGithubActionsDefaultWorkflowPermissionsEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/permissions/workflow");
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/permissions/workflow", GitHubApiStubSupport.noContent());

        run(api -> api.setGithubActionsDefaultWorkflowPermissionsEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/workflow");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/permissions/workflow",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/actions/permissions/workflow", "Content-Type", "application/json");
    }

    @Test
    void setGithubActionsDefaultWorkflowPermissionsEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/permissions/workflow", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsPermissionsApi> request =
                api -> api.setGithubActionsDefaultWorkflowPermissionsEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsSetDefaultWorkflowPermissions());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/permissions/workflow");
    }
}
