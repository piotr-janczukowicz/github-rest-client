package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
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
class GitHubActionsSelfHostedRunnerGroupsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsSelfHostedRunnerGroupsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsSelfHostedRunnerGroupsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsSelfHostedRunnerGroupsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listSelfHostedRunnerGroupsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/runner-groups",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerGroups.class, "runner-groups.json"))
                        .header("Link", "<" + base + "/orgs/org/actions/runner-groups?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerGroups.class, "runner-groups.json")));

        final List<GitHubRunnerGroupsOrg> items =
                call(api -> api.listSelfHostedRunnerGroupsForOrg("org").all());

        final List<GitHubRunnerGroupsOrg> once =
                ActionsCatalogFixtures.runnerGroups().runnerGroups();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runner-groups", 2);
    }

    @Test
    void createSelfHostedRunnerGroupForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/actions/runner-groups",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerGroupsOrg.class, "runner-groups-org.json")));

        final GitHubRunnerGroupsOrg result = call(api -> api.createSelfHostedRunnerGroupForOrg(
                "org", ActionsCatalogFixtures.createSelfHostedRunnerGroupForOrgPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsOrg());
        HTTP.verifyRequested(POST, "/orgs/org/actions/runner-groups");
        HTTP.verifyBody(
                POST,
                "/orgs/org/actions/runner-groups",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createSelfHostedRunnerGroupForOrgPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/actions/runner-groups", "Content-Type", "application/json");
    }

    @Test
    void createSelfHostedRunnerGroupForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/actions/runner-groups", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnerGroupsApi, Object> request =
                api -> api.createSelfHostedRunnerGroupForOrg(
                        "org", ActionsCatalogFixtures.createSelfHostedRunnerGroupForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/actions/runner-groups");
    }

    @Test
    void getSelfHostedRunnerGroupForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/runner-groups/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerGroupsOrg.class, "runner-groups-org.json")));

        final Optional<GitHubRunnerGroupsOrg> result =
                call(api -> api.getSelfHostedRunnerGroupForOrg("org", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.runnerGroupsOrg());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runner-groups/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/runner-groups/3000000000");
    }

    @Test
    void getSelfHostedRunnerGroupForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/actions/runner-groups/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunnerGroupsOrg> result =
                call(api -> api.getSelfHostedRunnerGroupForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/runner-groups/3000000000");
    }

    @Test
    void updateSelfHostedRunnerGroupForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/actions/runner-groups/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerGroupsOrg.class, "runner-groups-org.json")));

        final GitHubRunnerGroupsOrg result = call(api -> api.updateSelfHostedRunnerGroupForOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsOrg());
        HTTP.verifyRequested(PATCH, "/orgs/org/actions/runner-groups/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/actions/runner-groups/3000000000",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/actions/runner-groups/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateSelfHostedRunnerGroupForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/actions/runner-groups/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnerGroupsApi, Object> request =
                api -> api.updateSelfHostedRunnerGroupForOrg(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.updateSelfHostedRunnerGroupForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/actions/runner-groups/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerGroupFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/actions/runner-groups/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteSelfHostedRunnerGroupFromOrg("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runner-groups/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/runner-groups/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerGroupFromOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/runner-groups/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.deleteSelfHostedRunnerGroupFromOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runner-groups/3000000000");
    }

    @Test
    void listGithubHostedRunnersInGroupForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/runner-groups/3000000000/hosted-runners",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubRunnerGroupHostedRunners.class, "runner-group-hosted-runners.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/actions/runner-groups/3000000000/hosted-runners?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerGroupHostedRunners.class, "runner-group-hosted-runners.json")));

        final List<GitHubActionsHostedRunner> items = call(api ->
                api.listGithubHostedRunnersInGroupForOrg("org", 3_000_000_000L).all());

        final List<GitHubActionsHostedRunner> once =
                ActionsCatalogFixtures.runnerGroupHostedRunners().runners();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runner-groups/3000000000/hosted-runners", 2);
    }

    @Test
    void listRepoAccessToSelfHostedRunnerGroupInOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/runner-groups/3000000000/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubRunnerGroupRepositories.class, "runner-group-repositories.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/actions/runner-groups/3000000000/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerGroupRepositories.class, "runner-group-repositories.json")));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L)
                        .all());

        final List<GitHubMinimalRepository> once =
                ActionsCatalogFixtures.runnerGroupRepositories().repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runner-groups/3000000000/repositories", 2);
    }

    @Test
    void setRepoAccessToSelfHostedRunnerGroupInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/runner-groups/3000000000/repositories", GitHubApiStubSupport.noContent());

        run(api -> api.setRepoAccessToSelfHostedRunnerGroupInOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/runner-groups/3000000000/repositories");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/runner-groups/3000000000/repositories",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/actions/runner-groups/3000000000/repositories", "Content-Type", "application/json");
    }

    @Test
    void setRepoAccessToSelfHostedRunnerGroupInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/runner-groups/3000000000/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.setRepoAccessToSelfHostedRunnerGroupInOrg(
                        "org",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setRepoAccessToSelfHostedRunnerGroupInOrgPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/runner-groups/3000000000/repositories");
    }

    @Test
    void addRepoAccessToSelfHostedRunnerGroupInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.addRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000");
    }

    @Test
    void addRepoAccessToSelfHostedRunnerGroupInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.addRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000");
    }

    @Test
    void removeRepoAccessToSelfHostedRunnerGroupInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000");
    }

    @Test
    void removeRepoAccessToSelfHostedRunnerGroupInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.removeRepoAccessToSelfHostedRunnerGroupInOrg("org", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runner-groups/3000000000/repositories/3000000000");
    }

    @Test
    void listSelfHostedRunnersInGroupForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/runner-groups/3000000000/runners",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubRunnerGroupRunners.class, "runner-group-runners.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/actions/runner-groups/3000000000/runners?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerGroupRunners.class, "runner-group-runners.json")));

        final List<GitHubRunner> items = call(api ->
                api.listSelfHostedRunnersInGroupForOrg("org", 3_000_000_000L).all());

        final List<GitHubRunner> once =
                ActionsCatalogFixtures.runnerGroupRunners().runners();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runner-groups/3000000000/runners", 2);
    }

    @Test
    void setSelfHostedRunnersInGroupForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/actions/runner-groups/3000000000/runners", GitHubApiStubSupport.noContent());

        run(api -> api.setSelfHostedRunnersInGroupForOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/runner-groups/3000000000/runners");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/runner-groups/3000000000/runners",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/actions/runner-groups/3000000000/runners", "Content-Type", "application/json");
    }

    @Test
    void setSelfHostedRunnersInGroupForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/runner-groups/3000000000/runners", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request = api -> api.setSelfHostedRunnersInGroupForOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.setSelfHostedRunnersInGroupForOrgPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/runner-groups/3000000000/runners");
    }

    @Test
    void addSelfHostedRunnerToGroupForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT, "/orgs/org/actions/runner-groups/3000000000/runners/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.addSelfHostedRunnerToGroupForOrg("org", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/actions/runner-groups/3000000000/runners/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/actions/runner-groups/3000000000/runners/3000000000");
    }

    @Test
    void addSelfHostedRunnerToGroupForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/orgs/org/actions/runner-groups/3000000000/runners/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.addSelfHostedRunnerToGroupForOrg("org", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/runner-groups/3000000000/runners/3000000000");
    }

    @Test
    void removeSelfHostedRunnerFromGroupForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/runner-groups/3000000000/runners/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeSelfHostedRunnerFromGroupForOrg("org", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runner-groups/3000000000/runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/runner-groups/3000000000/runners/3000000000");
    }

    @Test
    void removeSelfHostedRunnerFromGroupForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/runner-groups/3000000000/runners/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.removeSelfHostedRunnerFromGroupForOrg("org", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runner-groups/3000000000/runners/3000000000");
    }

    @Test
    void listSelfHostedRunnerGroupsForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/runner-groups",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubRunnerGroupsForEnterprise.class, "runner-groups-for-enterprise.json"))
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/actions/runner-groups?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerGroupsForEnterprise.class, "runner-groups-for-enterprise.json")));

        final List<GitHubRunnerGroupsEnterprise> items = call(
                api -> api.listSelfHostedRunnerGroupsForEnterprise("enterprise").all());

        final List<GitHubRunnerGroupsEnterprise> once =
                ActionsCatalogFixtures.runnerGroupsForEnterprise().runnerGroups();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runner-groups", 2);
    }

    @Test
    void createSelfHostedRunnerGroupForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/actions/runner-groups",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerGroupsEnterprise.class, "runner-groups-enterprise.json")));

        final GitHubRunnerGroupsEnterprise result = call(api -> api.createSelfHostedRunnerGroupForEnterprise(
                "enterprise", ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsEnterprise());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runner-groups");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/actions/runner-groups",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/actions/runner-groups", "Content-Type", "application/json");
    }

    @Test
    void createSelfHostedRunnerGroupForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/actions/runner-groups", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnerGroupsApi, Object> request =
                api -> api.createSelfHostedRunnerGroupForEnterprise(
                        "enterprise", ActionsCatalogFixtures.createSelfHostedRunnerGroupForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runner-groups");
    }

    @Test
    void getSelfHostedRunnerGroupForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/runner-groups/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerGroupsEnterprise.class, "runner-groups-enterprise.json")));

        final Optional<GitHubRunnerGroupsEnterprise> result =
                call(api -> api.getSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.runnerGroupsEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runner-groups/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/runner-groups/3000000000");
    }

    @Test
    void getSelfHostedRunnerGroupForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/actions/runner-groups/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunnerGroupsEnterprise> result =
                call(api -> api.getSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runner-groups/3000000000");
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/actions/runner-groups/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerGroupsEnterprise.class, "runner-groups-enterprise.json")));

        final GitHubRunnerGroupsEnterprise result = call(api -> api.updateSelfHostedRunnerGroupForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsEnterprise());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/actions/runner-groups/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/actions/runner-groups/3000000000",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload()));
        HTTP.verifyHeader(
                PATCH, "/enterprises/enterprise/actions/runner-groups/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/actions/runner-groups/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnerGroupsApi, Object> request =
                api -> api.updateSelfHostedRunnerGroupForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.updateSelfHostedRunnerGroupForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/actions/runner-groups/3000000000");
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterpriseWithoutBody_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/actions/runner-groups/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerGroupsEnterprise.class, "runner-groups-enterprise.json")));

        final GitHubRunnerGroupsEnterprise result =
                call(api -> api.updateSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerGroupsEnterprise());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/actions/runner-groups/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/enterprises/enterprise/actions/runner-groups/3000000000");
    }

    @Test
    void updateSelfHostedRunnerGroupForEnterpriseWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/actions/runner-groups/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnerGroupsApi, Object> request =
                api -> api.updateSelfHostedRunnerGroupForEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/actions/runner-groups/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerGroupFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteSelfHostedRunnerGroupFromEnterprise("enterprise", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerGroupFromEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.deleteSelfHostedRunnerGroupFromEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000");
    }

    @Test
    void listOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt()
            throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/runner-groups/3000000000/organizations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubRunnerGroupOrganizationsForEnterprise.class,
                                "runner-group-organizations-for-enterprise.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/actions/runner-groups/3000000000/organizations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerGroupOrganizationsForEnterprise.class,
                        "runner-group-organizations-for-enterprise.json")));

        final List<GitHubOrganizationSimple> items =
                call(api -> api.listOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L)
                        .all());

        final List<GitHubOrganizationSimple> once =
                ActionsCatalogFixtures.runnerGroupOrganizationsForEnterprise().organizations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runner-groups/3000000000/organizations", 2);
    }

    @Test
    void setOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/organizations",
                GitHubApiStubSupport.noContent());

        run(api -> api.setOrgAccessToSelfHostedRunnerGroupInEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/organizations");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/organizations",
                GitHubApiStubSupport.json(
                        ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/organizations",
                "Content-Type",
                "application/json");
    }

    @Test
    void setOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/organizations",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.setOrgAccessToSelfHostedRunnerGroupInEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/organizations");
    }

    @Test
    void addOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.addOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000");
        HTTP.verifyAbsentBody(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000");
    }

    @Test
    void addOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request = api ->
                api.addOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000");
    }

    @Test
    void removeOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000",
                GitHubApiStubSupport.noContent());

        run(api ->
                api.removeOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000");
    }

    @Test
    void removeOrgAccessToSelfHostedRunnerGroupInEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request = api ->
                api.removeOrgAccessToSelfHostedRunnerGroupInEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000/organizations/3000000000");
    }

    @Test
    void listSelfHostedRunnersInGroupForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/runner-groups/3000000000/runners",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubRunnerGroupRunnersForEnterprise.class,
                                "runner-group-runners-for-enterprise.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/actions/runner-groups/3000000000/runners?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerGroupRunnersForEnterprise.class, "runner-group-runners-for-enterprise.json")));

        final List<GitHubRunner> items =
                call(api -> api.listSelfHostedRunnersInGroupForEnterprise("enterprise", 3_000_000_000L)
                        .all());

        final List<GitHubRunner> once =
                ActionsCatalogFixtures.runnerGroupRunnersForEnterprise().runners();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runner-groups/3000000000/runners", 2);
    }

    @Test
    void setSelfHostedRunnersInGroupForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/runners",
                GitHubApiStubSupport.noContent());

        run(api -> api.setSelfHostedRunnersInGroupForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/runners");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/runners",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/runners",
                "Content-Type",
                "application/json");
    }

    @Test
    void setSelfHostedRunnersInGroupForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/runners",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.setSelfHostedRunnersInGroupForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setSelfHostedRunnersInGroupForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/runners");
    }

    @Test
    void addSelfHostedRunnerToGroupForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.addSelfHostedRunnerToGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000");
        HTTP.verifyAbsentBody(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000");
    }

    @Test
    void addSelfHostedRunnerToGroupForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.addSelfHostedRunnerToGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000");
    }

    @Test
    void removeSelfHostedRunnerFromGroupForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeSelfHostedRunnerFromGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000");
    }

    @Test
    void removeSelfHostedRunnerFromGroupForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnerGroupsApi> request =
                api -> api.removeSelfHostedRunnerFromGroupForEnterprise("enterprise", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runner-groups/3000000000/runners/3000000000");
    }
}
