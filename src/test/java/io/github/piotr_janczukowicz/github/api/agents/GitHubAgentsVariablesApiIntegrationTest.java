package io.github.piotr_janczukowicz.github.api.agents;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsVariable;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsVariable;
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
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubAgentsVariablesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAgentsVariablesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAgentsVariablesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubAgentsVariablesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubAgentsVariablesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgVariables_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/agents/variables",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubOrgActionsVariablesPage.class, "org-actions-variables-page.json"))
                        .header("Link", "<" + base + "/orgs/org/agents/variables?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrgActionsVariablesPage.class, "org-actions-variables-page.json")));

        final List<GitHubOrganizationActionsVariable> items =
                call(api -> api.listOrgVariables("org").all());

        final List<GitHubOrganizationActionsVariable> once =
                AgentsCatalogFixtures.orgActionsVariablesPage().variables();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/agents/variables", 2);
    }

    @Test
    void createOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/agents/variables", GitHubApiStubSupport.noContent());

        run(api -> api.createOrgVariable("org", AgentsCatalogFixtures.createOrgVariablePayload()));

        HTTP.verifyRequested(POST, "/orgs/org/agents/variables");
        HTTP.verifyBody(
                POST,
                "/orgs/org/agents/variables",
                GitHubApiStubSupport.json(AgentsCatalogFixtures.createOrgVariablePayload()));
        HTTP.verifyHeader(POST, "/orgs/org/agents/variables", "Content-Type", "application/json");
    }

    @Test
    void createOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/agents/variables", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentsVariablesApi> request =
                api -> api.createOrgVariable("org", AgentsCatalogFixtures.createOrgVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/agents/variables");
    }

    @Test
    void getOrgVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/agents/variables/name",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationActionsVariable.class, "organization-actions-variable.json")));

        final Optional<GitHubOrganizationActionsVariable> result = call(api -> api.getOrgVariable("org", "name"));

        assertThat(result).contains(CommonCatalogFixtures.organizationActionsVariable());
        HTTP.verifyRequested(GET, "/orgs/org/agents/variables/name");
        HTTP.verifyAbsentBody(GET, "/orgs/org/agents/variables/name");
    }

    @Test
    void getOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/agents/variables/name", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrganizationActionsVariable> result = call(api -> api.getOrgVariable("org", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/agents/variables/name");
    }

    @Test
    void updateOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/orgs/org/agents/variables/name", GitHubApiStubSupport.noContent());

        run(api -> api.updateOrgVariable("org", "name", AgentsCatalogFixtures.updateOrgVariablePayload()));

        HTTP.verifyRequested(PATCH, "/orgs/org/agents/variables/name");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/agents/variables/name",
                GitHubApiStubSupport.json(AgentsCatalogFixtures.updateOrgVariablePayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/agents/variables/name", "Content-Type", "application/json");
    }

    @Test
    void updateOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/agents/variables/name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentsVariablesApi> request =
                api -> api.updateOrgVariable("org", "name", AgentsCatalogFixtures.updateOrgVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/agents/variables/name");
    }

    @Test
    void deleteOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/agents/variables/name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteOrgVariable("org", "name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/agents/variables/name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/agents/variables/name");
    }

    @Test
    void deleteOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/agents/variables/name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentsVariablesApi> request = api -> api.deleteOrgVariable("org", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/agents/variables/name");
    }

    @Test
    void listSelectedReposForOrgVariable_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/agents/variables/name/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubOrgVariableSelectedRepositoriesPage.class,
                                "org-variable-selected-repositories-page.json"))
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/agents/variables/name/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrgVariableSelectedRepositoriesPage.class,
                        "org-variable-selected-repositories-page.json")));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listSelectedReposForOrgVariable("org", "name").all());

        final List<GitHubMinimalRepository> once =
                AgentsCatalogFixtures.orgVariableSelectedRepositoriesPage().repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/agents/variables/name/repositories", 2);
    }

    @Test
    void setSelectedReposForOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/agents/variables/name/repositories", GitHubApiStubSupport.noContent());

        run(api -> api.setSelectedReposForOrgVariable(
                "org", "name", AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/agents/variables/name/repositories");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/agents/variables/name/repositories",
                GitHubApiStubSupport.json(AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/agents/variables/name/repositories", "Content-Type", "application/json");
    }

    @Test
    void setSelectedReposForOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/agents/variables/name/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentsVariablesApi> request = api -> api.setSelectedReposForOrgVariable(
                "org", "name", AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/agents/variables/name/repositories");
    }

    @Test
    void addSelectedRepoToOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/agents/variables/name/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.addSelectedRepoToOrgVariable("org", "name", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/agents/variables/name/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/agents/variables/name/repositories/3000000000");
    }

    @Test
    void addSelectedRepoToOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/agents/variables/name/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentsVariablesApi> request =
                api -> api.addSelectedRepoToOrgVariable("org", "name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/agents/variables/name/repositories/3000000000");
    }

    @Test
    void removeSelectedRepoFromOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/agents/variables/name/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.removeSelectedRepoFromOrgVariable("org", "name", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/agents/variables/name/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/agents/variables/name/repositories/3000000000");
    }

    @Test
    void removeSelectedRepoFromOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/agents/variables/name/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentsVariablesApi> request =
                api -> api.removeSelectedRepoFromOrgVariable("org", "name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/agents/variables/name/repositories/3000000000");
    }

    @Test
    void listRepoOrganizationVariables_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/agents/organization-variables",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubRepoOrganizationVariablesPage.class, "repo-organization-variables-page.json"))
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/agents/organization-variables?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepoOrganizationVariablesPage.class, "repo-organization-variables-page.json")));

        final List<GitHubActionsVariable> items =
                call(api -> api.listRepoOrganizationVariables("owner", "repo").all());

        final List<GitHubActionsVariable> once =
                AgentsCatalogFixtures.repoOrganizationVariablesPage().variables();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/agents/organization-variables", 2);
    }

    @Test
    void listRepoVariables_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/agents/variables",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubActionsVariablesPage.class, "actions-variables-page.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/agents/variables?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsVariablesPage.class, "actions-variables-page.json")));

        final List<GitHubActionsVariable> items =
                call(api -> api.listRepoVariables("owner", "repo").all());

        final List<GitHubActionsVariable> once =
                AgentsCatalogFixtures.actionsVariablesPage().variables();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/agents/variables", 2);
    }

    @Test
    void createRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/agents/variables", GitHubApiStubSupport.noContent());

        run(api -> api.createRepoVariable("owner", "repo", AgentsCatalogFixtures.createRepoVariablePayload()));

        HTTP.verifyRequested(POST, "/repos/owner/repo/agents/variables");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/agents/variables",
                GitHubApiStubSupport.json(AgentsCatalogFixtures.createRepoVariablePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/agents/variables", "Content-Type", "application/json");
    }

    @Test
    void createRepoVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/agents/variables", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentsVariablesApi> request =
                api -> api.createRepoVariable("owner", "repo", AgentsCatalogFixtures.createRepoVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/agents/variables");
    }

    @Test
    void getRepoVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/agents/variables/name",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsVariable.class, "actions-variable.json")));

        final Optional<GitHubActionsVariable> result = call(api -> api.getRepoVariable("owner", "repo", "name"));

        assertThat(result).contains(CommonCatalogFixtures.actionsVariable());
        HTTP.verifyRequested(GET, "/repos/owner/repo/agents/variables/name");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/agents/variables/name");
    }

    @Test
    void getRepoVariable_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/agents/variables/name", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsVariable> result = call(api -> api.getRepoVariable("owner", "repo", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/agents/variables/name");
    }

    @Test
    void updateRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/repos/owner/repo/agents/variables/name", GitHubApiStubSupport.noContent());

        run(api -> api.updateRepoVariable("owner", "repo", "name", AgentsCatalogFixtures.updateRepoVariablePayload()));

        HTTP.verifyRequested(PATCH, "/repos/owner/repo/agents/variables/name");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/agents/variables/name",
                GitHubApiStubSupport.json(AgentsCatalogFixtures.updateRepoVariablePayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/agents/variables/name", "Content-Type", "application/json");
    }

    @Test
    void updateRepoVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/agents/variables/name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentsVariablesApi> request = api ->
                api.updateRepoVariable("owner", "repo", "name", AgentsCatalogFixtures.updateRepoVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/agents/variables/name");
    }

    @Test
    void deleteRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/agents/variables/name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRepoVariable("owner", "repo", "name"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/agents/variables/name");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/agents/variables/name");
    }

    @Test
    void deleteRepoVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/agents/variables/name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAgentsVariablesApi> request = api -> api.deleteRepoVariable("owner", "repo", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/agents/variables/name");
    }
}
