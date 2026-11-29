package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseTeam;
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
class GitHubEnterpriseTeamApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseTeamApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseTeamApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseTeamApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseTeamApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json") + "]")
                        .header("Link", "<" + base + "/enterprises/enterprise/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json") + "]"));

        final List<GitHubEnterpriseTeam> items =
                call(api -> api.list("enterprise").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.enterpriseTeam(), CommonCatalogFixtures.enterpriseTeam());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/teams",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json")));

        final GitHubEnterpriseTeam result =
                call(api -> api.create("enterprise", EnterpriseTeamsCatalogFixtures.createEnterpriseTeamPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.enterpriseTeam());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/teams");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/teams",
                GitHubApiStubSupport.json(EnterpriseTeamsCatalogFixtures.createEnterpriseTeamPayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/teams", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/teams", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseTeamApi, Object> request =
                api -> api.create("enterprise", EnterpriseTeamsCatalogFixtures.createEnterpriseTeamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/teams");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams/team_slug",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseTeamWithMemberCount.class, "enterprise-team-with-member-count.json")));

        final Optional<GitHubEnterpriseTeamWithMemberCount> result = call(api -> api.get("enterprise", "team_slug"));

        assertThat(result).contains(EnterpriseTeamsCatalogFixtures.enterpriseTeamWithMemberCount());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/team_slug");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/teams/team_slug");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/teams/team_slug", GitHubApiStubSupport.notFound());

        final Optional<GitHubEnterpriseTeamWithMemberCount> result = call(api -> api.get("enterprise", "team_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/team_slug");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/teams/team_slug",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json")));

        final GitHubEnterpriseTeam result = call(api ->
                api.update("enterprise", "team_slug", EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.enterpriseTeam());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/teams/team_slug");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/teams/team_slug",
                GitHubApiStubSupport.json(EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload()));
        HTTP.verifyHeader(PATCH, "/enterprises/enterprise/teams/team_slug", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/teams/team_slug", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseTeamApi, Object> request = api ->
                api.update("enterprise", "team_slug", EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/teams/team_slug");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/teams/team_slug", GitHubApiStubSupport.noContent());

        run(api -> api.delete("enterprise", "team_slug"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/teams/team_slug");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/teams/team_slug");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/teams/team_slug", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseTeamApi> request = api -> api.delete("enterprise", "team_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/teams/team_slug");
    }
}
