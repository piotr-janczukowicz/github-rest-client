package io.github.piotr_janczukowicz.github.api.actions;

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
class GitHubActionsVariablesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsVariablesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsVariablesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsVariablesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsVariablesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgVariables_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/variables",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubOrganizationActionsVariables.class, "organization-actions-variables.json"))
                        .header("Link", "<" + base + "/orgs/org/actions/variables?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationActionsVariables.class, "organization-actions-variables.json")));

        final List<GitHubOrganizationActionsVariable> items =
                call(api -> api.listOrgVariables("org").all());

        final List<GitHubOrganizationActionsVariable> once =
                ActionsCatalogFixtures.organizationActionsVariables().variables();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/variables", 2);
    }

    @Test
    void createOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/actions/variables", GitHubApiStubSupport.noContent());

        run(api -> api.createOrgVariable("org", ActionsCatalogFixtures.createOrgVariablePayload()));

        HTTP.verifyRequested(POST, "/orgs/org/actions/variables");
        HTTP.verifyBody(
                POST,
                "/orgs/org/actions/variables",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createOrgVariablePayload()));
        HTTP.verifyHeader(POST, "/orgs/org/actions/variables", "Content-Type", "application/json");
    }

    @Test
    void createOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/actions/variables", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request =
                api -> api.createOrgVariable("org", ActionsCatalogFixtures.createOrgVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/actions/variables");
    }

    @Test
    void getOrgVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/variables/name",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationActionsVariable.class, "organization-actions-variable.json")));

        final Optional<GitHubOrganizationActionsVariable> result = call(api -> api.getOrgVariable("org", "name"));

        assertThat(result).contains(CommonCatalogFixtures.organizationActionsVariable());
        HTTP.verifyRequested(GET, "/orgs/org/actions/variables/name");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/variables/name");
    }

    @Test
    void getOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/actions/variables/name", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrganizationActionsVariable> result = call(api -> api.getOrgVariable("org", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/variables/name");
    }

    @Test
    void updateOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/orgs/org/actions/variables/name", GitHubApiStubSupport.noContent());

        run(api -> api.updateOrgVariable("org", "name", ActionsCatalogFixtures.updateOrgVariablePayload()));

        HTTP.verifyRequested(PATCH, "/orgs/org/actions/variables/name");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/actions/variables/name",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateOrgVariablePayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/actions/variables/name", "Content-Type", "application/json");
    }

    @Test
    void updateOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/actions/variables/name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request =
                api -> api.updateOrgVariable("org", "name", ActionsCatalogFixtures.updateOrgVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/actions/variables/name");
    }

    @Test
    void deleteOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/actions/variables/name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteOrgVariable("org", "name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/variables/name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/variables/name");
    }

    @Test
    void deleteOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/variables/name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request = api -> api.deleteOrgVariable("org", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/variables/name");
    }

    @Test
    void listSelectedReposForOrgVariable_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/variables/name/repositories",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubSelectedRepositories.class, "selected-repositories.json"))
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/actions/variables/name/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubSelectedRepositories.class, "selected-repositories.json")));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listSelectedReposForOrgVariable("org", "name").all());

        final List<GitHubMinimalRepository> once =
                ActionsCatalogFixtures.selectedRepositories().repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/variables/name/repositories", 2);
    }

    @Test
    void setSelectedReposForOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/variables/name/repositories", GitHubApiStubSupport.noContent());

        run(api -> api.setSelectedReposForOrgVariable(
                "org", "name", ActionsCatalogFixtures.setSelectedReposForOrgVariablePayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/variables/name/repositories");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/variables/name/repositories",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setSelectedReposForOrgVariablePayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/variables/name/repositories", "Content-Type", "application/json");
    }

    @Test
    void setSelectedReposForOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/variables/name/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request = api -> api.setSelectedReposForOrgVariable(
                "org", "name", ActionsCatalogFixtures.setSelectedReposForOrgVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/variables/name/repositories");
    }

    @Test
    void addSelectedRepoToOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/variables/name/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.addSelectedRepoToOrgVariable("org", "name", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/variables/name/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/actions/variables/name/repositories/3000000000");
    }

    @Test
    void addSelectedRepoToOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/variables/name/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request =
                api -> api.addSelectedRepoToOrgVariable("org", "name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/variables/name/repositories/3000000000");
    }

    @Test
    void removeSelectedRepoFromOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/actions/variables/name/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.removeSelectedRepoFromOrgVariable("org", "name", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/variables/name/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/variables/name/repositories/3000000000");
    }

    @Test
    void removeSelectedRepoFromOrgVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/variables/name/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request =
                api -> api.removeSelectedRepoFromOrgVariable("org", "name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/variables/name/repositories/3000000000");
    }

    @Test
    void listRepoOrganizationVariables_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/organization-variables",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json"))
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/actions/organization-variables?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json")));

        final List<GitHubActionsVariable> items =
                call(api -> api.listRepoOrganizationVariables("owner", "repo").all());

        final List<GitHubActionsVariable> once =
                ActionsCatalogFixtures.actionsVariables().variables();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/organization-variables", 2);
    }

    @Test
    void listRepoVariables_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/variables",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/actions/variables?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json")));

        final List<GitHubActionsVariable> items =
                call(api -> api.listRepoVariables("owner", "repo").all());

        final List<GitHubActionsVariable> once =
                ActionsCatalogFixtures.actionsVariables().variables();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/variables", 2);
    }

    @Test
    void createRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/actions/variables", GitHubApiStubSupport.noContent());

        run(api -> api.createRepoVariable("owner", "repo", ActionsCatalogFixtures.createRepoVariablePayload()));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/variables");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/variables",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createRepoVariablePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/actions/variables", "Content-Type", "application/json");
    }

    @Test
    void createRepoVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/variables", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request =
                api -> api.createRepoVariable("owner", "repo", ActionsCatalogFixtures.createRepoVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/variables");
    }

    @Test
    void getRepoVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/variables/name",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsVariable.class, "actions-variable.json")));

        final Optional<GitHubActionsVariable> result = call(api -> api.getRepoVariable("owner", "repo", "name"));

        assertThat(result).contains(CommonCatalogFixtures.actionsVariable());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/variables/name");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/variables/name");
    }

    @Test
    void getRepoVariable_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/variables/name", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsVariable> result = call(api -> api.getRepoVariable("owner", "repo", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/variables/name");
    }

    @Test
    void updateRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/repos/owner/repo/actions/variables/name", GitHubApiStubSupport.noContent());

        run(api -> api.updateRepoVariable("owner", "repo", "name", ActionsCatalogFixtures.updateRepoVariablePayload()));

        HTTP.verifyRequested(PATCH, "/repos/owner/repo/actions/variables/name");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/actions/variables/name",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateRepoVariablePayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/actions/variables/name", "Content-Type", "application/json");
    }

    @Test
    void updateRepoVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/actions/variables/name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request = api ->
                api.updateRepoVariable("owner", "repo", "name", ActionsCatalogFixtures.updateRepoVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/actions/variables/name");
    }

    @Test
    void deleteRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/variables/name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRepoVariable("owner", "repo", "name"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/variables/name");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/variables/name");
    }

    @Test
    void deleteRepoVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/variables/name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request = api -> api.deleteRepoVariable("owner", "repo", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/variables/name");
    }

    @Test
    void listEnvironmentVariables_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/variables",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/environments/environment_name/variables?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json")));

        final List<GitHubActionsVariable> items =
                call(api -> api.listEnvironmentVariables("owner", "repo", "environment_name")
                        .all());

        final List<GitHubActionsVariable> once =
                ActionsCatalogFixtures.actionsVariables().variables();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/variables", 2);
    }

    @Test
    void createEnvironmentVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/environments/environment_name/variables", GitHubApiStubSupport.noContent());

        run(api -> api.createEnvironmentVariable(
                "owner", "repo", "environment_name", ActionsCatalogFixtures.createEnvironmentVariablePayload()));

        HTTP.verifyRequested(POST, "/repos/owner/repo/environments/environment_name/variables");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/environments/environment_name/variables",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createEnvironmentVariablePayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/environments/environment_name/variables", "Content-Type", "application/json");
    }

    @Test
    void createEnvironmentVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/environments/environment_name/variables", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request = api -> api.createEnvironmentVariable(
                "owner", "repo", "environment_name", ActionsCatalogFixtures.createEnvironmentVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/environments/environment_name/variables");
    }

    @Test
    void getEnvironmentVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/variables/name",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsVariable.class, "actions-variable.json")));

        final Optional<GitHubActionsVariable> result =
                call(api -> api.getEnvironmentVariable("owner", "repo", "environment_name", "name"));

        assertThat(result).contains(CommonCatalogFixtures.actionsVariable());
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/variables/name");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/environments/environment_name/variables/name");
    }

    @Test
    void getEnvironmentVariable_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/repos/owner/repo/environments/environment_name/variables/name", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsVariable> result =
                call(api -> api.getEnvironmentVariable("owner", "repo", "environment_name", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/variables/name");
    }

    @Test
    void updateEnvironmentVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/environments/environment_name/variables/name",
                GitHubApiStubSupport.noContent());

        run(api -> api.updateEnvironmentVariable(
                "owner",
                "repo",
                "environment_name",
                "name",
                ActionsCatalogFixtures.updateEnvironmentVariablePayload()));

        HTTP.verifyRequested(PATCH, "/repos/owner/repo/environments/environment_name/variables/name");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/environments/environment_name/variables/name",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateEnvironmentVariablePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/repos/owner/repo/environments/environment_name/variables/name",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateEnvironmentVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/environments/environment_name/variables/name",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request = api -> api.updateEnvironmentVariable(
                "owner", "repo", "environment_name", "name", ActionsCatalogFixtures.updateEnvironmentVariablePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/environments/environment_name/variables/name");
    }

    @Test
    void deleteEnvironmentVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/environments/environment_name/variables/name",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteEnvironmentVariable("owner", "repo", "environment_name", "name"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/environments/environment_name/variables/name");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/environments/environment_name/variables/name");
    }

    @Test
    void deleteEnvironmentVariable_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/environments/environment_name/variables/name",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsVariablesApi> request =
                api -> api.deleteEnvironmentVariable("owner", "repo", "environment_name", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/environments/environment_name/variables/name");
    }
}
