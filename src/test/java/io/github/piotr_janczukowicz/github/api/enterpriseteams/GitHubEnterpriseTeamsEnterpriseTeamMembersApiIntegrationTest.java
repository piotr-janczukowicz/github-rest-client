package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseTeam;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseTeamsEnterpriseTeamMembersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseTeamsEnterpriseTeamMembersApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseTeamsEnterpriseTeamMembersApi> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listTeamsForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/members/username/teams",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/members/username/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json") + "]"));

        final List<GitHubEnterpriseTeam> items =
                call(api -> api.listTeamsForUser("enterprise", "username").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.enterpriseTeam(), CommonCatalogFixtures.enterpriseTeam());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/members/username/teams", 2);
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams/enterprise-team/memberships",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/teams/enterprise-team/memberships?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.list("enterprise", "enterprise-team").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/enterprise-team/memberships", 2);
    }

    @Test
    void bulkAdd_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/memberships/add",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = call(api -> api.bulkAdd(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamMembershipsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/teams/enterprise-team/memberships/add");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/memberships/add",
                GitHubApiStubSupport.json(EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamMembershipsPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/memberships/add",
                "Content-Type",
                "application/json");
    }

    @Test
    void bulkRemove_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/memberships/remove",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = call(api -> api.bulkRemove(
                "enterprise",
                "enterprise-team",
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/teams/enterprise-team/memberships/remove");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/memberships/remove",
                GitHubApiStubSupport.json(EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/teams/enterprise-team/memberships/remove",
                "Content-Type",
                "application/json");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams/enterprise-team/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubSimpleUser.class, "simple-user.json")));

        final Optional<GitHubSimpleUser> result = call(api -> api.get("enterprise", "enterprise-team", "username"));

        assertThat(result).contains(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/enterprise-team/memberships/username");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/teams/enterprise-team/memberships/username");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams/enterprise-team/memberships/username",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubSimpleUser> result = call(api -> api.get("enterprise", "enterprise-team", "username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/enterprise-team/memberships/username");
    }

    @Test
    void add_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/teams/enterprise-team/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubSimpleUser.class, "simple-user.json")));

        final GitHubSimpleUser result = call(api -> api.add("enterprise", "enterprise-team", "username"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/teams/enterprise-team/memberships/username");
        HTTP.verifyAbsentBody(PUT, "/enterprises/enterprise/teams/enterprise-team/memberships/username");
    }

    @Test
    void add_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/teams/enterprise-team/memberships/username",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseTeamsEnterpriseTeamMembersApi, Object> request =
                api -> api.add("enterprise", "enterprise-team", "username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/teams/enterprise-team/memberships/username");
    }

    @Test
    void remove_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/teams/enterprise-team/memberships/username",
                GitHubApiStubSupport.noContent());

        run(api -> api.remove("enterprise", "enterprise-team", "username"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/teams/enterprise-team/memberships/username");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/teams/enterprise-team/memberships/username");
    }

    @Test
    void remove_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/teams/enterprise-team/memberships/username",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseTeamsEnterpriseTeamMembersApi> request =
                api -> api.remove("enterprise", "enterprise-team", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/teams/enterprise-team/memberships/username");
    }
}
