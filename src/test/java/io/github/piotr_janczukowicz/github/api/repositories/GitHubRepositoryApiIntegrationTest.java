package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubFullRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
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
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubRepositoryApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoryApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoryApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubRepositoryApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubRepositoryApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/repos",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/repos?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listForOrg("org").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/orgs/org/repos", 2);
    }

    @Test
    void createInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/repos",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result =
                call(api -> api.createInOrg("org", RepositoriesCatalogFixtures.createRepositoryInOrgPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
        HTTP.verifyRequested(POST, "/orgs/org/repos");
        HTTP.verifyBody(
                POST,
                "/orgs/org/repos",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createRepositoryInOrgPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/repos", "Content-Type", "application/json");
    }

    @Test
    void createInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/repos", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request =
                api -> api.createInOrg("org", RepositoriesCatalogFixtures.createRepositoryInOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/repos");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final Optional<GitHubFullRepository> result = call(api -> api.get("owner", "repo"));

        assertThat(result).contains(CommonCatalogFixtures.fullRepository());
        HTTP.verifyRequested(GET, "/repos/owner/repo");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo", GitHubApiStubSupport.notFound());

        final Optional<GitHubFullRepository> result = call(api -> api.get("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result =
                call(api -> api.update("owner", "repo", RepositoriesCatalogFixtures.updateRepositoryPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.updateRepositoryPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request =
                api -> api.update("owner", "repo", RepositoriesCatalogFixtures.updateRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result = call(api -> api.update("owner", "repo"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request = api -> api.update("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo", GitHubApiStubSupport.noContent());

        run(api -> api.delete("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request = api -> api.delete("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo");
    }

    @Test
    void listActivities_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/activity",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubRepositoryActivity.class, "repository-activity.json")
                                        + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/activity?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRepositoryActivity.class, "repository-activity.json") + "]"));

        final List<GitHubRepositoryActivity> items =
                call(api -> api.listActivities("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        RepositoriesCatalogFixtures.repositoryActivity(),
                        RepositoriesCatalogFixtures.repositoryActivity());
        HTTP.verifyRequested(GET, "/repos/owner/repo/activity", 2);
    }

    @Test
    void checkAutomatedSecurityFixes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/automated-security-fixes",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubAutomatedSecurityFixesStatus.class, "automated-security-fixes-status.json")));

        final Optional<GitHubAutomatedSecurityFixesStatus> result =
                call(api -> api.checkAutomatedSecurityFixes("owner", "repo"));

        assertThat(result).contains(RepositoriesCatalogFixtures.automatedSecurityFixesStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/automated-security-fixes");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/automated-security-fixes");
    }

    @Test
    void checkAutomatedSecurityFixes_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/automated-security-fixes", GitHubApiStubSupport.notFound());

        final Optional<GitHubAutomatedSecurityFixesStatus> result =
                call(api -> api.checkAutomatedSecurityFixes("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/automated-security-fixes");
    }

    @Test
    void enableAutomatedSecurityFixes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/automated-security-fixes", GitHubApiStubSupport.noContent());

        run(api -> api.enableAutomatedSecurityFixes("owner", "repo"));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/automated-security-fixes");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/automated-security-fixes");
    }

    @Test
    void enableAutomatedSecurityFixes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/automated-security-fixes", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request = api -> api.enableAutomatedSecurityFixes("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/automated-security-fixes");
    }

    @Test
    void disableAutomatedSecurityFixes_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/automated-security-fixes", GitHubApiStubSupport.noContent());

        run(api -> api.disableAutomatedSecurityFixes("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/automated-security-fixes");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/automated-security-fixes");
    }

    @Test
    void disableAutomatedSecurityFixes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/automated-security-fixes", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request = api -> api.disableAutomatedSecurityFixes("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/automated-security-fixes");
    }

    @Test
    void codeownersErrors_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/codeowners/errors",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeownersErrors.class, "codeowners-errors.json")));

        final Optional<GitHubCodeownersErrors> result = call(api -> api.codeownersErrors("owner", "repo"));

        assertThat(result).contains(RepositoriesCatalogFixtures.codeownersErrors());
        HTTP.verifyRequested(GET, "/repos/owner/repo/codeowners/errors");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/codeowners/errors", "ref");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/codeowners/errors");
    }

    @Test
    void codeownersErrors_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/codeowners/errors", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeownersErrors> result = call(api -> api.codeownersErrors("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/codeowners/errors");
    }

    @Test
    void listContributors_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/contributors",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubContributor.class, "contributor.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/contributors?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubContributor.class, "contributor.json") + "]"));

        final List<GitHubContributor> items =
                call(api -> api.listContributors("owner", "repo").all());

        assertThat(items)
                .containsExactly(RepositoriesCatalogFixtures.contributor(), RepositoriesCatalogFixtures.contributor());
        HTTP.verifyRequested(GET, "/repos/owner/repo/contributors", 2);
    }

    @Test
    void createDispatchEvent_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/dispatches", GitHubApiStubSupport.noContent());

        run(api -> api.createDispatchEvent("owner", "repo", RepositoriesCatalogFixtures.createDispatchEventPayload()));

        HTTP.verifyRequested(POST, "/repos/owner/repo/dispatches");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/dispatches",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createDispatchEventPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/dispatches", "Content-Type", "application/json");
    }

    @Test
    void createDispatchEvent_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/dispatches", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request = api ->
                api.createDispatchEvent("owner", "repo", RepositoriesCatalogFixtures.createDispatchEventPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/dispatches");
    }

    @Test
    void getHashAlgorithm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/hash-algorithm",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryHashAlgorithmResponse.class, "repository-hash-algorithm-response.json")));

        final GitHubRepositoryHashAlgorithmResponse result = call(api -> api.getHashAlgorithm("owner", "repo"));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryHashAlgorithmResponse());
        HTTP.verifyRequested(GET, "/repos/owner/repo/hash-algorithm");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/hash-algorithm");
    }

    @Test
    void getHashAlgorithm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/hash-algorithm", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request = api -> api.getHashAlgorithm("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/hash-algorithm");
    }

    @Test
    void checkImmutableReleases_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/immutable-releases",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubImmutableReleasesStatus.class, "immutable-releases-status.json")));

        final Optional<GitHubImmutableReleasesStatus> result = call(api -> api.checkImmutableReleases("owner", "repo"));

        assertThat(result).contains(RepositoriesCatalogFixtures.immutableReleasesStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/immutable-releases");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/immutable-releases");
    }

    @Test
    void checkImmutableReleases_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/immutable-releases", GitHubApiStubSupport.notFound());

        final Optional<GitHubImmutableReleasesStatus> result = call(api -> api.checkImmutableReleases("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/immutable-releases");
    }

    @Test
    void enableImmutableReleases_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/immutable-releases", GitHubApiStubSupport.noContent());

        run(api -> api.enableImmutableReleases("owner", "repo"));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/immutable-releases");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/immutable-releases");
    }

    @Test
    void enableImmutableReleases_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/immutable-releases", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request = api -> api.enableImmutableReleases("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/immutable-releases");
    }

    @Test
    void disableImmutableReleases_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/immutable-releases", GitHubApiStubSupport.noContent());

        run(api -> api.disableImmutableReleases("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/immutable-releases");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/immutable-releases");
    }

    @Test
    void disableImmutableReleases_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/immutable-releases", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request = api -> api.disableImmutableReleases("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/immutable-releases");
    }

    @Test
    void listLanguages_shouldReturnTheValuesByName_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/languages", GitHubApiStubSupport.okJson("{\"alpha\":1}"));

        final Map<String, Integer> result = call(api -> api.listLanguages("owner", "repo"));

        assertThat(result).containsOnly(Map.entry("alpha", 1));
        HTTP.verifyRequested(GET, "/repos/owner/repo/languages");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/languages");
    }

    @Test
    void listLanguages_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/languages", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request = api -> api.listLanguages("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/languages");
    }

    @Test
    void checkPrivateVulnerabilityReporting_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/private-vulnerability-reporting",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPrivateVulnerabilityReportingStatus.class,
                        "private-vulnerability-reporting-status.json")));

        final GitHubPrivateVulnerabilityReportingStatus result =
                call(api -> api.checkPrivateVulnerabilityReporting("owner", "repo"));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.privateVulnerabilityReportingStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/private-vulnerability-reporting");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/private-vulnerability-reporting");
    }

    @Test
    void checkPrivateVulnerabilityReporting_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/private-vulnerability-reporting", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request =
                api -> api.checkPrivateVulnerabilityReporting("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/private-vulnerability-reporting");
    }

    @Test
    void enablePrivateVulnerabilityReporting_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/private-vulnerability-reporting", GitHubApiStubSupport.noContent());

        run(api -> api.enablePrivateVulnerabilityReporting("owner", "repo"));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/private-vulnerability-reporting");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/private-vulnerability-reporting");
    }

    @Test
    void enablePrivateVulnerabilityReporting_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/private-vulnerability-reporting", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request = api -> api.enablePrivateVulnerabilityReporting("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/private-vulnerability-reporting");
    }

    @Test
    void disablePrivateVulnerabilityReporting_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/private-vulnerability-reporting", GitHubApiStubSupport.noContent());

        run(api -> api.disablePrivateVulnerabilityReporting("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/private-vulnerability-reporting");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/private-vulnerability-reporting");
    }

    @Test
    void disablePrivateVulnerabilityReporting_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/private-vulnerability-reporting", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request =
                api -> api.disablePrivateVulnerabilityReporting("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/private-vulnerability-reporting");
    }

    @Test
    void listTags_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/tags",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubRepositoryTag.class, "repository-tag.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/tags?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRepositoryTag.class, "repository-tag.json") + "]"));

        final List<GitHubRepositoryTag> items =
                call(api -> api.listTags("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        RepositoriesCatalogFixtures.repositoryTag(), RepositoriesCatalogFixtures.repositoryTag());
        HTTP.verifyRequested(GET, "/repos/owner/repo/tags", 2);
    }

    @Test
    void listTeams_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> items =
                call(api -> api.listTeams("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.team(), CommonCatalogFixtures.team());
        HTTP.verifyRequested(GET, "/repos/owner/repo/teams", 2);
    }

    @Test
    void getAllTopics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/topics",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryTopics.class, "repository-topics.json")));

        final GitHubRepositoryTopics result = call(api -> api.getAllTopics("owner", "repo"));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryTopics());
        HTTP.verifyRequested(GET, "/repos/owner/repo/topics");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/topics", "page");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/topics", "per_page");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/topics");
    }

    @Test
    void getAllTopics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/topics", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request = api -> api.getAllTopics("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/topics");
    }

    @Test
    void replaceAllTopics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/topics",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryTopics.class, "repository-topics.json")));

        final GitHubRepositoryTopics result = call(
                api -> api.replaceAllTopics("owner", "repo", RepositoriesCatalogFixtures.replaceAllTopicsPayload()));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryTopics());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/topics");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/topics",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.replaceAllTopicsPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/topics", "Content-Type", "application/json");
    }

    @Test
    void replaceAllTopics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/topics", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request =
                api -> api.replaceAllTopics("owner", "repo", RepositoriesCatalogFixtures.replaceAllTopicsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/topics");
    }

    @Test
    void transfer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/transfer",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json")));

        final GitHubMinimalRepository result =
                call(api -> api.transfer("owner", "repo", RepositoriesCatalogFixtures.transferRepositoryPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(POST, "/repos/owner/repo/transfer");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/transfer",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.transferRepositoryPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/transfer", "Content-Type", "application/json");
    }

    @Test
    void transfer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/transfer", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request =
                api -> api.transfer("owner", "repo", RepositoriesCatalogFixtures.transferRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/transfer");
    }

    @Test
    void checkVulnerabilityAlerts_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/vulnerability-alerts", 200);

        final boolean exists = call(api -> api.checkVulnerabilityAlerts("owner", "repo"));

        assertThat(exists).isTrue();
    }

    @Test
    void enableVulnerabilityAlerts_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/vulnerability-alerts", GitHubApiStubSupport.noContent());

        run(api -> api.enableVulnerabilityAlerts("owner", "repo"));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/vulnerability-alerts");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/vulnerability-alerts");
    }

    @Test
    void enableVulnerabilityAlerts_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/vulnerability-alerts", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request = api -> api.enableVulnerabilityAlerts("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/vulnerability-alerts");
    }

    @Test
    void disableVulnerabilityAlerts_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/vulnerability-alerts", GitHubApiStubSupport.noContent());

        run(api -> api.disableVulnerabilityAlerts("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/vulnerability-alerts");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/vulnerability-alerts");
    }

    @Test
    void disableVulnerabilityAlerts_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/vulnerability-alerts", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoryApi> request = api -> api.disableVulnerabilityAlerts("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/vulnerability-alerts");
    }

    @Test
    void createUsingTemplate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/template_owner/template_repo/generate",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result = call(api -> api.createUsingTemplate(
                "template_owner", "template_repo", RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
        HTTP.verifyRequested(POST, "/repos/template_owner/template_repo/generate");
        HTTP.verifyBody(
                POST,
                "/repos/template_owner/template_repo/generate",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload()));
        HTTP.verifyHeader(POST, "/repos/template_owner/template_repo/generate", "Content-Type", "application/json");
    }

    @Test
    void createUsingTemplate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/template_owner/template_repo/generate", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request = api -> api.createUsingTemplate(
                "template_owner", "template_repo", RepositoriesCatalogFixtures.createRepositoryUsingTemplatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/template_owner/template_repo/generate");
    }

    @Test
    void listPublic_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repositories",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header("Link", "<" + base + "/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items = call(api -> api.listPublic().all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/repositories", 2);
    }

    @Test
    void listForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/repos",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]")
                        .header("Link", "<" + base + "/user/repos?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRepository.class, "repository.json") + "]"));

        final List<GitHubRepository> items =
                call(api -> api.listForAuthenticatedUser().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.repository(), CommonCatalogFixtures.repository());
        HTTP.verifyRequested(GET, "/user/repos", 2);
    }

    @Test
    void createForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/user/repos",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result = call(api -> api.createForAuthenticatedUser(
                RepositoriesCatalogFixtures.createRepositoryForAuthenticatedUserPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
        HTTP.verifyRequested(POST, "/user/repos");
        HTTP.verifyBody(
                POST,
                "/user/repos",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createRepositoryForAuthenticatedUserPayload()));
        HTTP.verifyHeader(POST, "/user/repos", "Content-Type", "application/json");
    }

    @Test
    void createForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/user/repos", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoryApi, Object> request = api -> api.createForAuthenticatedUser(
                RepositoriesCatalogFixtures.createRepositoryForAuthenticatedUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/user/repos");
    }

    @Test
    void listForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/repos",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header("Link", "<" + base + "/users/username/repos?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listForUser("username").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/users/username/repos", 2);
    }

    @Test
    void listCacheInfo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/replicas/caches",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubListCacheInfoItem.class, "list-cache-info-item.json")
                                        + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/replicas/caches?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubListCacheInfoItem.class, "list-cache-info-item.json") + "]"));

        final List<GitHubListCacheInfoItem> items =
                call(api -> api.listCacheInfo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        RepositoriesCatalogFixtures.listCacheInfoItem(),
                        RepositoriesCatalogFixtures.listCacheInfoItem());
        HTTP.verifyRequested(GET, "/repos/owner/repo/replicas/caches", 2);
    }
}
