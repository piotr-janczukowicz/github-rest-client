package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubFullRepository;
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
class GitHubSecurityAdvisoriesRepositoryAdvisoriesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubSecurityAdvisoriesRepositoryAdvisoriesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgRepositoryAdvisories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/security-advisories",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")
                                        + "]")
                        .header("Link", "<" + base + "/orgs/org/security-advisories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final List<GitHubRepositoryAdvisory> items =
                call(api -> api.listOrgRepositoryAdvisories("org").all());

        assertThat(items)
                .containsExactly(
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisory(),
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
        HTTP.verifyRequested(GET, "/orgs/org/security-advisories", 2);
    }

    @Test
    void listRepositoryAdvisories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/security-advisories",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")
                                        + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/security-advisories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json") + "]"));

        final List<GitHubRepositoryAdvisory> items =
                call(api -> api.listRepositoryAdvisories("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisory(),
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
        HTTP.verifyRequested(GET, "/repos/owner/repo/security-advisories", 2);
    }

    @Test
    void createRepositoryAdvisory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/security-advisories",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")));

        final GitHubRepositoryAdvisory result = call(api -> api.createRepositoryAdvisory(
                "owner", "repo", SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload()));

        assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/security-advisories",
                GitHubApiStubSupport.json(SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/security-advisories", "Content-Type", "application/json");
    }

    @Test
    void createRepositoryAdvisory_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/security-advisories", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi, Object> request =
                api -> api.createRepositoryAdvisory(
                        "owner", "repo", SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories");
    }

    @Test
    void createPrivateVulnerabilityReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/security-advisories/reports",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")));

        final GitHubRepositoryAdvisory result = call(api -> api.createPrivateVulnerabilityReport(
                "owner", "repo", SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload()));

        assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories/reports");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/security-advisories/reports",
                GitHubApiStubSupport.json(SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/security-advisories/reports", "Content-Type", "application/json");
    }

    @Test
    void createPrivateVulnerabilityReport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/security-advisories/reports", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi, Object> request =
                api -> api.createPrivateVulnerabilityReport(
                        "owner", "repo", SecurityAdvisoriesCatalogFixtures.createPrivateVulnerabilityReportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories/reports");
    }

    @Test
    void getRepositoryAdvisory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/security-advisories/ghsa_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")));

        final Optional<GitHubRepositoryAdvisory> result =
                call(api -> api.getRepositoryAdvisory("owner", "repo", "ghsa_id"));

        assertThat(result).contains(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
        HTTP.verifyRequested(GET, "/repos/owner/repo/security-advisories/ghsa_id");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/security-advisories/ghsa_id");
    }

    @Test
    void getRepositoryAdvisory_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/security-advisories/ghsa_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubRepositoryAdvisory> result =
                call(api -> api.getRepositoryAdvisory("owner", "repo", "ghsa_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/security-advisories/ghsa_id");
    }

    @Test
    void updateRepositoryAdvisory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/security-advisories/ghsa_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryAdvisory.class, "repository-advisory.json")));

        final GitHubRepositoryAdvisory result = call(api -> api.updateRepositoryAdvisory(
                "owner", "repo", "ghsa_id", SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload()));

        assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/security-advisories/ghsa_id");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/security-advisories/ghsa_id",
                GitHubApiStubSupport.json(SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/security-advisories/ghsa_id", "Content-Type", "application/json");
    }

    @Test
    void updateRepositoryAdvisory_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/security-advisories/ghsa_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi, Object> request =
                api -> api.updateRepositoryAdvisory(
                        "owner",
                        "repo",
                        "ghsa_id",
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/security-advisories/ghsa_id");
    }

    @Test
    void listRepositoryAdvisoryComments_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/security-advisories/ghsa_id/comments",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/security-advisories/ghsa_id/comments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")
                        + "]"));

        final List<GitHubRepositoryAdvisoryComment> items = call(api ->
                api.listRepositoryAdvisoryComments("owner", "repo", "ghsa_id").all());

        assertThat(items)
                .containsExactly(
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment(),
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/security-advisories/ghsa_id/comments", 2);
    }

    @Test
    void createRepositoryAdvisoryComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/security-advisories/ghsa_id/comments",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")));

        final GitHubRepositoryAdvisoryComment result = call(api -> api.createRepositoryAdvisoryComment(
                "owner",
                "repo",
                "ghsa_id",
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload()));

        assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories/ghsa_id/comments");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/security-advisories/ghsa_id/comments",
                GitHubApiStubSupport.json(SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/security-advisories/ghsa_id/comments", "Content-Type", "application/json");
    }

    @Test
    void createRepositoryAdvisoryComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/security-advisories/ghsa_id/comments", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi, Object> request =
                api -> api.createRepositoryAdvisoryComment(
                        "owner",
                        "repo",
                        "ghsa_id",
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories/ghsa_id/comments");
    }

    @Test
    void getRepositoryAdvisoryComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")));

        final Optional<GitHubRepositoryAdvisoryComment> result =
                call(api -> api.getRepositoryAdvisoryComment("owner", "repo", "ghsa_id", 3_000_000_000L));

        assertThat(result).contains(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000");
    }

    @Test
    void getRepositoryAdvisoryComment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubRepositoryAdvisoryComment> result =
                call(api -> api.getRepositoryAdvisoryComment("owner", "repo", "ghsa_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000");
    }

    @Test
    void updateRepositoryAdvisoryComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryAdvisoryComment.class, "repository-advisory-comment.json")));

        final GitHubRepositoryAdvisoryComment result = call(api -> api.updateRepositoryAdvisoryComment(
                "owner",
                "repo",
                "ghsa_id",
                3_000_000_000L,
                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload()));

        assertThat(result).isEqualTo(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryComment());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000",
                GitHubApiStubSupport.json(SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepositoryAdvisoryComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi, Object> request =
                api -> api.updateRepositoryAdvisoryComment(
                        "owner",
                        "repo",
                        "ghsa_id",
                        3_000_000_000L,
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/security-advisories/ghsa_id/comments/3000000000");
    }

    @Test
    void createRepositoryAdvisoryCveRequest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/security-advisories/ghsa_id/cve", GitHubApiStubSupport.noContent());

        run(api -> api.createRepositoryAdvisoryCveRequest("owner", "repo", "ghsa_id"));

        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories/ghsa_id/cve");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/security-advisories/ghsa_id/cve");
    }

    @Test
    void createRepositoryAdvisoryCveRequest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/security-advisories/ghsa_id/cve", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi> request =
                api -> api.createRepositoryAdvisoryCveRequest("owner", "repo", "ghsa_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories/ghsa_id/cve");
    }

    @Test
    void createFork_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/security-advisories/ghsa_id/forks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result = call(api -> api.createFork("owner", "repo", "ghsa_id"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories/ghsa_id/forks");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/security-advisories/ghsa_id/forks");
    }

    @Test
    void createFork_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/security-advisories/ghsa_id/forks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecurityAdvisoriesRepositoryAdvisoriesApi, Object> request =
                api -> api.createFork("owner", "repo", "ghsa_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/security-advisories/ghsa_id/forks");
    }
}
