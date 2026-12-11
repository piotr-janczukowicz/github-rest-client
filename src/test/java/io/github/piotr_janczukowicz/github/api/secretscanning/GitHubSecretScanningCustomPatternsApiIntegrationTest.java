package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitHubSecretScanningCustomPatternsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubSecretScanningCustomPatternsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubSecretScanningCustomPatternsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubSecretScanningCustomPatternsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubSecretScanningCustomPatternsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgCustomPatterns_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/secret-scanning/custom-patterns",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/secret-scanning/custom-patterns?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubSecretScanningCustomPatternWithDryRun.class,
                                "secret-scanning-custom-pattern-with-dry-run.json")
                        + "]"));

        final List<GitHubSecretScanningCustomPatternWithDryRun> items =
                call(api -> api.listOrgCustomPatterns("org").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun(),
                        SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
        HTTP.verifyRequested(GET, "/orgs/org/secret-scanning/custom-patterns", 2);
    }

    @Test
    void bulkCreateOrgCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/secret-scanning/custom-patterns",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBulkCreateSecretScanningCustomPatternsResult.class,
                        "bulk-create-secret-scanning-custom-patterns-result.json")));

        final GitHubBulkCreateSecretScanningCustomPatternsResult result = call(api -> api.bulkCreateOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsResult());
        HTTP.verifyRequested(POST, "/orgs/org/secret-scanning/custom-patterns");
        HTTP.verifyBody(
                POST,
                "/orgs/org/secret-scanning/custom-patterns",
                GitHubApiStubSupport.json(
                        SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/secret-scanning/custom-patterns", "Content-Type", "application/json");
    }

    @Test
    void bulkCreateOrgCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/secret-scanning/custom-patterns", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.bulkCreateOrgCustomPatterns(
                        "org", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/secret-scanning/custom-patterns");
    }

    @Test
    void bulkDeleteOrgCustomPatterns_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/secret-scanning/custom-patterns", GitHubApiStubSupport.noContent());

        run(api -> api.bulkDeleteOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));

        HTTP.verifyRequested(DELETE, "/orgs/org/secret-scanning/custom-patterns");
        HTTP.verifyBody(
                DELETE,
                "/orgs/org/secret-scanning/custom-patterns",
                GitHubApiStubSupport.json(
                        SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));
        HTTP.verifyHeader(DELETE, "/orgs/org/secret-scanning/custom-patterns", "Content-Type", "application/json");
    }

    @Test
    void bulkDeleteOrgCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/secret-scanning/custom-patterns", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubSecretScanningCustomPatternsApi> request = api -> api.bulkDeleteOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/secret-scanning/custom-patterns");
    }

    @Test
    void bulkDryRunOrgCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/secret-scanning/custom-patterns/dry-runs",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBulkDryRunOrgCustomPatternsResponse.class,
                        "bulk-dry-run-org-custom-patterns-response.json")));

        final GitHubBulkDryRunOrgCustomPatternsResponse result = call(api -> api.bulkDryRunOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsResponse());
        HTTP.verifyRequested(POST, "/orgs/org/secret-scanning/custom-patterns/dry-runs");
        HTTP.verifyBody(
                POST,
                "/orgs/org/secret-scanning/custom-patterns/dry-runs",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsPayload()));
        HTTP.verifyHeader(
                POST, "/orgs/org/secret-scanning/custom-patterns/dry-runs", "Content-Type", "application/json");
    }

    @Test
    void bulkDryRunOrgCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/secret-scanning/custom-patterns/dry-runs", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.bulkDryRunOrgCustomPatterns(
                        "org", SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/secret-scanning/custom-patterns/dry-runs");
    }

    @Test
    void getBulkDryRunOrgCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningCustomPatternBulkDryRunStatus.class,
                        "secret-scanning-custom-pattern-bulk-dry-run-status.json")));

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                call(api -> api.getBulkDryRunOrgCustomPatterns("org", 3_000_000_000L));

        assertThat(result).contains(SecretScanningCatalogFixtures.secretScanningCustomPatternBulkDryRunStatus());
        HTTP.verifyRequested(GET, "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void getBulkDryRunOrgCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                call(api -> api.getBulkDryRunOrgCustomPatterns("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void cancelBulkDryRunOrgCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCancelBulkDryRunOrgCustomPatternsResponse.class,
                        "cancel-bulk-dry-run-org-custom-patterns-response.json")));

        final GitHubCancelBulkDryRunOrgCustomPatternsResponse result =
                call(api -> api.cancelBulkDryRunOrgCustomPatterns("org", 3_000_000_000L));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.cancelBulkDryRunOrgCustomPatternsResponse());
        HTTP.verifyRequested(DELETE, "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void cancelBulkDryRunOrgCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.cancelBulkDryRunOrgCustomPatterns("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void updateOrgCustomPattern_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/secret-scanning/custom-patterns/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningCustomPattern.class, "secret-scanning-custom-pattern.json")));

        final GitHubSecretScanningCustomPattern result = call(api -> api.updateOrgCustomPattern(
                "org", 3_000_000_000L, SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningCustomPattern());
        HTTP.verifyRequested(PATCH, "/orgs/org/secret-scanning/custom-patterns/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/secret-scanning/custom-patterns/3000000000",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));
        HTTP.verifyHeader(
                PATCH, "/orgs/org/secret-scanning/custom-patterns/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateOrgCustomPattern_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/secret-scanning/custom-patterns/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request = api -> api.updateOrgCustomPattern(
                "org", 3_000_000_000L, SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/secret-scanning/custom-patterns/3000000000");
    }

    @Test
    void listRepoCustomPatterns_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/secret-scanning/custom-patterns",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/secret-scanning/custom-patterns?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubSecretScanningCustomPatternWithDryRun.class,
                                "secret-scanning-custom-pattern-with-dry-run.json")
                        + "]"));

        final List<GitHubSecretScanningCustomPatternWithDryRun> items =
                call(api -> api.listRepoCustomPatterns("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun(),
                        SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
        HTTP.verifyRequested(GET, "/repos/owner/repo/secret-scanning/custom-patterns", 2);
    }

    @Test
    void bulkCreateRepoCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/secret-scanning/custom-patterns",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBulkCreateSecretScanningCustomPatternsResult.class,
                        "bulk-create-secret-scanning-custom-patterns-result.json")));

        final GitHubBulkCreateSecretScanningCustomPatternsResult result = call(api -> api.bulkCreateRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsResult());
        HTTP.verifyRequested(POST, "/repos/owner/repo/secret-scanning/custom-patterns");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/secret-scanning/custom-patterns",
                GitHubApiStubSupport.json(
                        SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/secret-scanning/custom-patterns", "Content-Type", "application/json");
    }

    @Test
    void bulkCreateRepoCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/secret-scanning/custom-patterns", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.bulkCreateRepoCustomPatterns(
                        "owner", "repo", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/secret-scanning/custom-patterns");
    }

    @Test
    void bulkDeleteRepoCustomPatterns_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/secret-scanning/custom-patterns", GitHubApiStubSupport.noContent());

        run(api -> api.bulkDeleteRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/secret-scanning/custom-patterns");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/secret-scanning/custom-patterns",
                GitHubApiStubSupport.json(
                        SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));
        HTTP.verifyHeader(
                DELETE, "/repos/owner/repo/secret-scanning/custom-patterns", "Content-Type", "application/json");
    }

    @Test
    void bulkDeleteRepoCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/secret-scanning/custom-patterns", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubSecretScanningCustomPatternsApi> request = api -> api.bulkDeleteRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/secret-scanning/custom-patterns");
    }

    @Test
    void bulkDryRunRepoCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBulkDryRunRepoCustomPatternsResponse.class,
                        "bulk-dry-run-repo-custom-patterns-response.json")));

        final GitHubBulkDryRunRepoCustomPatternsResponse result = call(api -> api.bulkDryRunRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsResponse());
        HTTP.verifyRequested(POST, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs", "Content-Type", "application/json");
    }

    @Test
    void bulkDryRunRepoCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.bulkDryRunRepoCustomPatterns(
                        "owner", "repo", SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs");
    }

    @Test
    void getBulkDryRunRepoCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningCustomPatternBulkDryRunStatus.class,
                        "secret-scanning-custom-pattern-bulk-dry-run-status.json")));

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                call(api -> api.getBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(SecretScanningCatalogFixtures.secretScanningCustomPatternBulkDryRunStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void getBulkDryRunRepoCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                call(api -> api.getBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void cancelBulkDryRunRepoCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCancelBulkDryRunRepoCustomPatternsResponse.class,
                        "cancel-bulk-dry-run-repo-custom-patterns-response.json")));

        final GitHubCancelBulkDryRunRepoCustomPatternsResponse result =
                call(api -> api.cancelBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.cancelBulkDryRunRepoCustomPatternsResponse());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void cancelBulkDryRunRepoCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.cancelBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void updateRepoCustomPattern_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/secret-scanning/custom-patterns/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningCustomPattern.class, "secret-scanning-custom-pattern.json")));

        final GitHubSecretScanningCustomPattern result = call(api -> api.updateRepoCustomPattern(
                "owner",
                "repo",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningCustomPattern());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/secret-scanning/custom-patterns/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/secret-scanning/custom-patterns/3000000000",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/repos/owner/repo/secret-scanning/custom-patterns/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepoCustomPattern_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH, "/repos/owner/repo/secret-scanning/custom-patterns/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request = api -> api.updateRepoCustomPattern(
                "owner",
                "repo",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/secret-scanning/custom-patterns/3000000000");
    }

    @Test
    void listEnterpriseCustomPatterns_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/secret-scanning/custom-patterns",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/secret-scanning/custom-patterns?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubSecretScanningCustomPatternWithDryRun.class,
                                "secret-scanning-custom-pattern-with-dry-run.json")
                        + "]"));

        final List<GitHubSecretScanningCustomPatternWithDryRun> items =
                call(api -> api.listEnterpriseCustomPatterns("enterprise").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun(),
                        SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/secret-scanning/custom-patterns", 2);
    }

    @Test
    void bulkCreateEnterpriseCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/secret-scanning/custom-patterns",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBulkCreateEnterpriseCustomPatternsResult.class,
                        "bulk-create-enterprise-custom-patterns-result.json")));

        final GitHubBulkCreateEnterpriseCustomPatternsResult result =
                call(api -> api.bulkCreateEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsResult());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/secret-scanning/custom-patterns");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/secret-scanning/custom-patterns",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload()));
        HTTP.verifyHeader(
                POST, "/enterprises/enterprise/secret-scanning/custom-patterns", "Content-Type", "application/json");
    }

    @Test
    void bulkCreateEnterpriseCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/secret-scanning/custom-patterns", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.bulkCreateEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/secret-scanning/custom-patterns");
    }

    @Test
    void bulkDeleteEnterpriseCustomPatterns_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/secret-scanning/custom-patterns", GitHubApiStubSupport.noContent());

        run(api -> api.bulkDeleteEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload()));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/secret-scanning/custom-patterns");
        HTTP.verifyBody(
                DELETE,
                "/enterprises/enterprise/secret-scanning/custom-patterns",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload()));
        HTTP.verifyHeader(
                DELETE, "/enterprises/enterprise/secret-scanning/custom-patterns", "Content-Type", "application/json");
    }

    @Test
    void bulkDeleteEnterpriseCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/secret-scanning/custom-patterns", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubSecretScanningCustomPatternsApi> request = api -> api.bulkDeleteEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/secret-scanning/custom-patterns");
    }

    @Test
    void bulkDryRunEnterpriseCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBulkDryRunEnterpriseCustomPatternsResponse.class,
                        "bulk-dry-run-enterprise-custom-patterns-response.json")));

        final GitHubBulkDryRunEnterpriseCustomPatternsResponse result =
                call(api -> api.bulkDryRunEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs",
                "Content-Type",
                "application/json");
    }

    @Test
    void bulkDryRunEnterpriseCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.bulkDryRunEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs");
    }

    @Test
    void getBulkDryRunEnterpriseCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningCustomPatternBulkDryRunStatus.class,
                        "secret-scanning-custom-pattern-bulk-dry-run-status.json")));

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                call(api -> api.getBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L));

        assertThat(result).contains(SecretScanningCatalogFixtures.secretScanningCustomPatternBulkDryRunStatus());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void getBulkDryRunEnterpriseCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                call(api -> api.getBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void cancelBulkDryRunEnterpriseCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCancelBulkDryRunEnterpriseCustomPatternsResponse.class,
                        "cancel-bulk-dry-run-enterprise-custom-patterns-response.json")));

        final GitHubCancelBulkDryRunEnterpriseCustomPatternsResponse result =
                call(api -> api.cancelBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.cancelBulkDryRunEnterpriseCustomPatternsResponse());
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void cancelBulkDryRunEnterpriseCustomPatterns_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.cancelBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000");
    }

    @Test
    void updateEnterpriseCustomPattern_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/secret-scanning/custom-patterns/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningCustomPattern.class, "secret-scanning-custom-pattern.json")));

        final GitHubSecretScanningCustomPattern result = call(api -> api.updateEnterpriseCustomPattern(
                "enterprise",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningCustomPattern());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/secret-scanning/custom-patterns/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/secret-scanning/custom-patterns/3000000000",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/secret-scanning/custom-patterns/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateEnterpriseCustomPattern_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/secret-scanning/custom-patterns/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningCustomPatternsApi, Object> request =
                api -> api.updateEnterpriseCustomPattern(
                        "enterprise",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/secret-scanning/custom-patterns/3000000000");
    }
}
