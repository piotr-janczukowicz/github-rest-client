package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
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
class GitHubTeamApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubTeamApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubTeamApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubTeamApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubTeamApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> items = call(api -> api.list("org").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.team(), CommonCatalogFixtures.team());
        HTTP.verifyRequested(GET, "/orgs/org/teams", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/teams",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final GitHubTeamFull result = call(api -> api.create("org", TeamsCatalogFixtures.createTeamPayload()));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.teamFull());
        HTTP.verifyRequested(POST, "/orgs/org/teams");
        HTTP.verifyBody(POST, "/orgs/org/teams", GitHubApiStubSupport.json(TeamsCatalogFixtures.createTeamPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/teams", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/teams", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamApi, Object> request =
                api -> api.create("org", TeamsCatalogFixtures.createTeamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/teams");
    }

    @Test
    void getByName_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final Optional<GitHubTeamFull> result = call(api -> api.getByName("org", "team_slug"));

        assertThat(result).contains(TeamsCatalogFixtures.teamFull());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug");
        HTTP.verifyAbsentBody(GET, "/orgs/org/teams/team_slug");
    }

    @Test
    void getByName_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/teams/team_slug", GitHubApiStubSupport.notFound());

        final Optional<GitHubTeamFull> result = call(api -> api.getByName("org", "team_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug");
    }

    @Test
    void updateInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/teams/team_slug",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final GitHubTeamFull result =
                call(api -> api.updateInOrg("org", "team_slug", TeamsCatalogFixtures.updateTeamPayload()));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.teamFull());
        HTTP.verifyRequested(PATCH, "/orgs/org/teams/team_slug");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/teams/team_slug",
                GitHubApiStubSupport.json(TeamsCatalogFixtures.updateTeamPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/teams/team_slug", "Content-Type", "application/json");
    }

    @Test
    void updateInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/teams/team_slug", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamApi, Object> request =
                api -> api.updateInOrg("org", "team_slug", TeamsCatalogFixtures.updateTeamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/teams/team_slug");
    }

    @Test
    void updateInOrgWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/teams/team_slug",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final GitHubTeamFull result = call(api -> api.updateInOrg("org", "team_slug"));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.teamFull());
        HTTP.verifyRequested(PATCH, "/orgs/org/teams/team_slug");
        HTTP.verifyAbsentBody(PATCH, "/orgs/org/teams/team_slug");
    }

    @Test
    void updateInOrgWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/teams/team_slug", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamApi, Object> request = api -> api.updateInOrg("org", "team_slug");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/teams/team_slug");
    }

    @Test
    void deleteInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug", GitHubApiStubSupport.noContent());

        run(api -> api.deleteInOrg("org", "team_slug"));

        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/teams/team_slug");
    }

    @Test
    void deleteInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamApi> request = api -> api.deleteInOrg("org", "team_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug");
    }

    @Test
    void listReposInOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug/repos",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/teams/team_slug/repos?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listReposInOrg("org", "team_slug").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/repos", 2);
    }

    @Test
    void checkPermissionsForRepoInOrg_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/orgs/org/teams/team_slug/repos/owner/repo", 200);

        final boolean exists = call(api -> api.checkPermissionsForRepoInOrg("org", "team_slug", "owner", "repo"));

        assertThat(exists).isTrue();
    }

    @Test
    void checkPermissionsForRepoInOrgRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug/repos/owner/repo",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamRepository.class, "team-repository.json")));

        final Optional<GitHubTeamRepository> result =
                call(api -> api.checkPermissionsForRepoInOrgRepository("org", "team_slug", "owner", "repo"));

        assertThat(result).contains(TeamsCatalogFixtures.teamRepository());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/repos/owner/repo");
        HTTP.verifyAbsentBody(GET, "/orgs/org/teams/team_slug/repos/owner/repo");
        HTTP.verifyHeader(
                GET,
                "/orgs/org/teams/team_slug/repos/owner/repo",
                "Accept",
                "application/vnd.github.v3.repository+json");
    }

    @Test
    void checkPermissionsForRepoInOrgRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/teams/team_slug/repos/owner/repo", GitHubApiStubSupport.notFound());

        final Optional<GitHubTeamRepository> result =
                call(api -> api.checkPermissionsForRepoInOrgRepository("org", "team_slug", "owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/repos/owner/repo");
    }

    @Test
    void checkPermissionsForRepoInOrgRepository_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/orgs/org/teams/team_slug/repos/owner/repo", GitHubApiStubSupport.noContent());

        final Optional<GitHubTeamRepository> result =
                call(api -> api.checkPermissionsForRepoInOrgRepository("org", "team_slug", "owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/repos/owner/repo");
        HTTP.verifyAbsentBody(GET, "/orgs/org/teams/team_slug/repos/owner/repo");
        HTTP.verifyHeader(
                GET,
                "/orgs/org/teams/team_slug/repos/owner/repo",
                "Accept",
                "application/vnd.github.v3.repository+json");
    }

    @Test
    void addOrUpdateRepoPermissionsInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/teams/team_slug/repos/owner/repo", GitHubApiStubSupport.noContent());

        run(api -> api.addOrUpdateRepoPermissionsInOrg(
                "org", "team_slug", "owner", "repo", TeamsCatalogFixtures.upsertTeamRepositoryPermissionPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/repos/owner/repo");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/teams/team_slug/repos/owner/repo",
                GitHubApiStubSupport.json(TeamsCatalogFixtures.upsertTeamRepositoryPermissionPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/teams/team_slug/repos/owner/repo", "Content-Type", "application/json");
    }

    @Test
    void addOrUpdateRepoPermissionsInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/teams/team_slug/repos/owner/repo", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamApi> request = api -> api.addOrUpdateRepoPermissionsInOrg(
                "org", "team_slug", "owner", "repo", TeamsCatalogFixtures.upsertTeamRepositoryPermissionPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/repos/owner/repo");
    }

    @Test
    void addOrUpdateRepoPermissionsInOrgWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/teams/team_slug/repos/owner/repo", GitHubApiStubSupport.noContent());

        run(api -> api.addOrUpdateRepoPermissionsInOrg("org", "team_slug", "owner", "repo"));

        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/repos/owner/repo");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/teams/team_slug/repos/owner/repo");
    }

    @Test
    void addOrUpdateRepoPermissionsInOrgWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/teams/team_slug/repos/owner/repo", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamApi> request =
                api -> api.addOrUpdateRepoPermissionsInOrg("org", "team_slug", "owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/repos/owner/repo");
    }

    @Test
    void removeRepoInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug/repos/owner/repo", GitHubApiStubSupport.noContent());

        run(api -> api.removeRepoInOrg("org", "team_slug", "owner", "repo"));

        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug/repos/owner/repo");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/teams/team_slug/repos/owner/repo");
    }

    @Test
    void removeRepoInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug/repos/owner/repo", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamApi> request = api -> api.removeRepoInOrg("org", "team_slug", "owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug/repos/owner/repo");
    }

    @Test
    void listChildInOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/teams/team_slug/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> items =
                call(api -> api.listChildInOrg("org", "team_slug").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.team(), CommonCatalogFixtures.team());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/teams", 2);
    }

    @Test
    void getLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/teams/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final Optional<GitHubTeamFull> result = call(api -> api.getLegacy(3_000_000_000L));

        assertThat(result).contains(TeamsCatalogFixtures.teamFull());
        HTTP.verifyRequested(GET, "/teams/3000000000");
        HTTP.verifyAbsentBody(GET, "/teams/3000000000");
    }

    @Test
    void getLegacy_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/teams/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubTeamFull> result = call(api -> api.getLegacy(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/teams/3000000000");
    }

    @Test
    void updateLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/teams/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamFull.class, "team-full.json")));

        final GitHubTeamFull result =
                call(api -> api.updateLegacy(3_000_000_000L, TeamsCatalogFixtures.updateTeamLegacyPayload()));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.teamFull());
        HTTP.verifyRequested(PATCH, "/teams/3000000000");
        HTTP.verifyBody(
                PATCH, "/teams/3000000000", GitHubApiStubSupport.json(TeamsCatalogFixtures.updateTeamLegacyPayload()));
        HTTP.verifyHeader(PATCH, "/teams/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateLegacy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/teams/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamApi, Object> request =
                api -> api.updateLegacy(3_000_000_000L, TeamsCatalogFixtures.updateTeamLegacyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/teams/3000000000");
    }

    @Test
    void deleteLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/teams/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteLegacy(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/teams/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/teams/3000000000");
    }

    @Test
    void deleteLegacy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/teams/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamApi> request = api -> api.deleteLegacy(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/teams/3000000000");
    }

    @Test
    void listReposLegacy_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/teams/3000000000/repos",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header("Link", "<" + base + "/teams/3000000000/repos?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listReposLegacy(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/teams/3000000000/repos", 2);
    }

    @Test
    void checkPermissionsForRepoLegacy_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/teams/3000000000/repos/owner/repo", 200);

        final boolean exists = call(api -> api.checkPermissionsForRepoLegacy(3_000_000_000L, "owner", "repo"));

        assertThat(exists).isTrue();
    }

    @Test
    void checkPermissionsForRepoLegacyRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/teams/3000000000/repos/owner/repo",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamRepository.class, "team-repository.json")));

        final Optional<GitHubTeamRepository> result =
                call(api -> api.checkPermissionsForRepoLegacyRepository(3_000_000_000L, "owner", "repo"));

        assertThat(result).contains(TeamsCatalogFixtures.teamRepository());
        HTTP.verifyRequested(GET, "/teams/3000000000/repos/owner/repo");
        HTTP.verifyAbsentBody(GET, "/teams/3000000000/repos/owner/repo");
        HTTP.verifyHeader(
                GET, "/teams/3000000000/repos/owner/repo", "Accept", "application/vnd.github.v3.repository+json");
    }

    @Test
    void checkPermissionsForRepoLegacyRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/teams/3000000000/repos/owner/repo", GitHubApiStubSupport.notFound());

        final Optional<GitHubTeamRepository> result =
                call(api -> api.checkPermissionsForRepoLegacyRepository(3_000_000_000L, "owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/teams/3000000000/repos/owner/repo");
    }

    @Test
    void checkPermissionsForRepoLegacyRepository_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/teams/3000000000/repos/owner/repo", GitHubApiStubSupport.noContent());

        final Optional<GitHubTeamRepository> result =
                call(api -> api.checkPermissionsForRepoLegacyRepository(3_000_000_000L, "owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/teams/3000000000/repos/owner/repo");
        HTTP.verifyAbsentBody(GET, "/teams/3000000000/repos/owner/repo");
        HTTP.verifyHeader(
                GET, "/teams/3000000000/repos/owner/repo", "Accept", "application/vnd.github.v3.repository+json");
    }

    @Test
    void addOrUpdateRepoPermissionsLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/teams/3000000000/repos/owner/repo", GitHubApiStubSupport.noContent());

        run(api -> api.addOrUpdateRepoPermissionsLegacy(
                3_000_000_000L, "owner", "repo", TeamsCatalogFixtures.upsertTeamRepositoryPermissionLegacyPayload()));

        HTTP.verifyRequested(PUT, "/teams/3000000000/repos/owner/repo");
        HTTP.verifyBody(
                PUT,
                "/teams/3000000000/repos/owner/repo",
                GitHubApiStubSupport.json(TeamsCatalogFixtures.upsertTeamRepositoryPermissionLegacyPayload()));
        HTTP.verifyHeader(PUT, "/teams/3000000000/repos/owner/repo", "Content-Type", "application/json");
    }

    @Test
    void addOrUpdateRepoPermissionsLegacy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/teams/3000000000/repos/owner/repo", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamApi> request = api -> api.addOrUpdateRepoPermissionsLegacy(
                3_000_000_000L, "owner", "repo", TeamsCatalogFixtures.upsertTeamRepositoryPermissionLegacyPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/teams/3000000000/repos/owner/repo");
    }

    @Test
    void addOrUpdateRepoPermissionsLegacyWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/teams/3000000000/repos/owner/repo", GitHubApiStubSupport.noContent());

        run(api -> api.addOrUpdateRepoPermissionsLegacy(3_000_000_000L, "owner", "repo"));

        HTTP.verifyRequested(PUT, "/teams/3000000000/repos/owner/repo");
        HTTP.verifyAbsentBody(PUT, "/teams/3000000000/repos/owner/repo");
    }

    @Test
    void addOrUpdateRepoPermissionsLegacyWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/teams/3000000000/repos/owner/repo", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamApi> request =
                api -> api.addOrUpdateRepoPermissionsLegacy(3_000_000_000L, "owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/teams/3000000000/repos/owner/repo");
    }

    @Test
    void removeRepoLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/teams/3000000000/repos/owner/repo", GitHubApiStubSupport.noContent());

        run(api -> api.removeRepoLegacy(3_000_000_000L, "owner", "repo"));

        HTTP.verifyRequested(DELETE, "/teams/3000000000/repos/owner/repo");
        HTTP.verifyAbsentBody(DELETE, "/teams/3000000000/repos/owner/repo");
    }

    @Test
    void removeRepoLegacy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/teams/3000000000/repos/owner/repo", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamApi> request = api -> api.removeRepoLegacy(3_000_000_000L, "owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/teams/3000000000/repos/owner/repo");
    }

    @Test
    void listChildLegacy_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/teams/3000000000/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]")
                        .header("Link", "<" + base + "/teams/3000000000/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> items =
                call(api -> api.listChildLegacy(3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.team(), CommonCatalogFixtures.team());
        HTTP.verifyRequested(GET, "/teams/3000000000/teams", 2);
    }

    @Test
    void listForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeamFull.class, "team-full.json") + "]")
                        .header("Link", "<" + base + "/user/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeamFull.class, "team-full.json") + "]"));

        final List<GitHubTeamFull> items =
                call(api -> api.listForAuthenticatedUser().all());

        assertThat(items).containsExactly(TeamsCatalogFixtures.teamFull(), TeamsCatalogFixtures.teamFull());
        HTTP.verifyRequested(GET, "/user/teams", 2);
    }
}
