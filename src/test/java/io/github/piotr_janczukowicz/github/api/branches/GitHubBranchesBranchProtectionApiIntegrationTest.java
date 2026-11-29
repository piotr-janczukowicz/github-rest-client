package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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
class GitHubBranchesBranchProtectionApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubBranchesBranchProtectionApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubBranchesBranchProtectionApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubBranchesBranchProtectionApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubBranchesBranchProtectionApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getBranchProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubBranchProtection.class, "branch-protection.json")));

        final Optional<GitHubBranchProtection> result = call(api -> api.getBranchProtection("owner", "repo", "branch"));

        assertThat(result).contains(BranchesCatalogFixtures.branchProtection());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection");
    }

    @Test
    void getBranchProtection_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/branches/branch/protection", GitHubApiStubSupport.notFound());

        final Optional<GitHubBranchProtection> result = call(api -> api.getBranchProtection("owner", "repo", "branch"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection");
    }

    @Test
    void updateBranchProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/branches/branch/protection",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubProtectedBranch.class, "protected-branch.json")));

        final GitHubProtectedBranch result = call(api -> api.updateBranchProtection(
                "owner", "repo", "branch", BranchesCatalogFixtures.updateBranchProtectionPayload()));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranch());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/branches/branch/protection");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/branches/branch/protection",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.updateBranchProtectionPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/branches/branch/protection", "Content-Type", "application/json");
    }

    @Test
    void updateBranchProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/branches/branch/protection", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchesBranchProtectionApi, Object> request = api -> api.updateBranchProtection(
                "owner", "repo", "branch", BranchesCatalogFixtures.updateBranchProtectionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/branches/branch/protection");
    }

    @Test
    void deleteBranchProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/branches/branch/protection", GitHubApiStubSupport.noContent());

        run(api -> api.deleteBranchProtection("owner", "repo", "branch"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/branches/branch/protection");
    }

    @Test
    void deleteBranchProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/branches/branch/protection", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubBranchesBranchProtectionApi> request =
                api -> api.deleteBranchProtection("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection");
    }

    @Test
    void getAdminBranchProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/enforce_admins",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubProtectedBranchAdminEnforced.class, "protected-branch-admin-enforced.json")));

        final Optional<GitHubProtectedBranchAdminEnforced> result =
                call(api -> api.getAdminBranchProtection("owner", "repo", "branch"));

        assertThat(result).contains(BranchesCatalogFixtures.protectedBranchAdminEnforced());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/enforce_admins");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection/enforce_admins");
    }

    @Test
    void getAdminBranchProtection_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/branches/branch/protection/enforce_admins", GitHubApiStubSupport.notFound());

        final Optional<GitHubProtectedBranchAdminEnforced> result =
                call(api -> api.getAdminBranchProtection("owner", "repo", "branch"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/enforce_admins");
    }

    @Test
    void setAdminBranchProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/protection/enforce_admins",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubProtectedBranchAdminEnforced.class, "protected-branch-admin-enforced.json")));

        final GitHubProtectedBranchAdminEnforced result =
                call(api -> api.setAdminBranchProtection("owner", "repo", "branch"));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranchAdminEnforced());
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/enforce_admins");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/branches/branch/protection/enforce_admins");
    }

    @Test
    void setAdminBranchProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/branches/branch/protection/enforce_admins", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchesBranchProtectionApi, Object> request =
                api -> api.setAdminBranchProtection("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/enforce_admins");
    }

    @Test
    void deleteAdminBranchProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/enforce_admins",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteAdminBranchProtection("owner", "repo", "branch"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/enforce_admins");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/branches/branch/protection/enforce_admins");
    }

    @Test
    void deleteAdminBranchProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/repos/owner/repo/branches/branch/protection/enforce_admins", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubBranchesBranchProtectionApi> request =
                api -> api.deleteAdminBranchProtection("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/enforce_admins");
    }

    @Test
    void getPullRequestReviewProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubProtectedBranchPullRequestReview.class, "protected-branch-pull-request-review.json")));

        final Optional<GitHubProtectedBranchPullRequestReview> result =
                call(api -> api.getPullRequestReviewProtection("owner", "repo", "branch"));

        assertThat(result).contains(BranchesCatalogFixtures.protectedBranchPullRequestReview());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
    }

    @Test
    void getPullRequestReviewProtection_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubProtectedBranchPullRequestReview> result =
                call(api -> api.getPullRequestReviewProtection("owner", "repo", "branch"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
    }

    @Test
    void updatePullRequestReviewProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubProtectedBranchPullRequestReview.class, "protected-branch-pull-request-review.json")));

        final GitHubProtectedBranchPullRequestReview result = call(api -> api.updatePullRequestReviewProtection(
                "owner", "repo", "branch", BranchesCatalogFixtures.updatePullRequestReviewProtectionPayload()));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranchPullRequestReview());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.updatePullRequestReviewProtectionPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                "Content-Type",
                "application/json");
    }

    @Test
    void updatePullRequestReviewProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchesBranchProtectionApi, Object> request =
                api -> api.updatePullRequestReviewProtection(
                        "owner", "repo", "branch", BranchesCatalogFixtures.updatePullRequestReviewProtectionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
    }

    @Test
    void updatePullRequestReviewProtectionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubProtectedBranchPullRequestReview.class, "protected-branch-pull-request-review.json")));

        final GitHubProtectedBranchPullRequestReview result =
                call(api -> api.updatePullRequestReviewProtection("owner", "repo", "branch"));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranchPullRequestReview());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
    }

    @Test
    void updatePullRequestReviewProtectionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchesBranchProtectionApi, Object> request =
                api -> api.updatePullRequestReviewProtection("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
    }

    @Test
    void deletePullRequestReviewProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                GitHubApiStubSupport.noContent());

        run(api -> api.deletePullRequestReviewProtection("owner", "repo", "branch"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
    }

    @Test
    void deletePullRequestReviewProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubBranchesBranchProtectionApi> request =
                api -> api.deletePullRequestReviewProtection("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
    }

    @Test
    void getCommitSignatureProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/required_signatures",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubProtectedBranchAdminEnforced.class, "protected-branch-admin-enforced.json")));

        final Optional<GitHubProtectedBranchAdminEnforced> result =
                call(api -> api.getCommitSignatureProtection("owner", "repo", "branch"));

        assertThat(result).contains(BranchesCatalogFixtures.protectedBranchAdminEnforced());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/required_signatures");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection/required_signatures");
    }

    @Test
    void getCommitSignatureProtection_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/required_signatures",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubProtectedBranchAdminEnforced> result =
                call(api -> api.getCommitSignatureProtection("owner", "repo", "branch"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/required_signatures");
    }

    @Test
    void createCommitSignatureProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/protection/required_signatures",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubProtectedBranchAdminEnforced.class, "protected-branch-admin-enforced.json")));

        final GitHubProtectedBranchAdminEnforced result =
                call(api -> api.createCommitSignatureProtection("owner", "repo", "branch"));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranchAdminEnforced());
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/required_signatures");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/branches/branch/protection/required_signatures");
    }

    @Test
    void createCommitSignatureProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/protection/required_signatures",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchesBranchProtectionApi, Object> request =
                api -> api.createCommitSignatureProtection("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/required_signatures");
    }

    @Test
    void deleteCommitSignatureProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_signatures",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteCommitSignatureProtection("owner", "repo", "branch"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/required_signatures");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/branches/branch/protection/required_signatures");
    }

    @Test
    void deleteCommitSignatureProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_signatures",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubBranchesBranchProtectionApi> request =
                api -> api.deleteCommitSignatureProtection("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/required_signatures");
    }

    @Test
    void getStatusChecksProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubStatusCheckPolicy.class, "status-check-policy.json")));

        final Optional<GitHubStatusCheckPolicy> result =
                call(api -> api.getStatusChecksProtection("owner", "repo", "branch"));

        assertThat(result).contains(BranchesCatalogFixtures.statusCheckPolicy());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/required_status_checks");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection/required_status_checks");
    }

    @Test
    void getStatusChecksProtection_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubStatusCheckPolicy> result =
                call(api -> api.getStatusChecksProtection("owner", "repo", "branch"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/required_status_checks");
    }

    @Test
    void updateStatusCheckProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubStatusCheckPolicy.class, "status-check-policy.json")));

        final GitHubStatusCheckPolicy result = call(api -> api.updateStatusCheckProtection(
                "owner", "repo", "branch", BranchesCatalogFixtures.updateStatusCheckProtectionPayload()));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.statusCheckPolicy());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/branches/branch/protection/required_status_checks");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.updateStatusCheckProtectionPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateStatusCheckProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchesBranchProtectionApi, Object> request = api -> api.updateStatusCheckProtection(
                "owner", "repo", "branch", BranchesCatalogFixtures.updateStatusCheckProtectionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/branches/branch/protection/required_status_checks");
    }

    @Test
    void updateStatusCheckProtectionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubStatusCheckPolicy.class, "status-check-policy.json")));

        final GitHubStatusCheckPolicy result = call(api -> api.updateStatusCheckProtection("owner", "repo", "branch"));

        assertThat(result).isEqualTo(BranchesCatalogFixtures.statusCheckPolicy());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/branches/branch/protection/required_status_checks");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/branches/branch/protection/required_status_checks");
    }

    @Test
    void updateStatusCheckProtectionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBranchesBranchProtectionApi, Object> request =
                api -> api.updateStatusCheckProtection("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/branches/branch/protection/required_status_checks");
    }

    @Test
    void removeStatusCheckProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeStatusCheckProtection("owner", "repo", "branch"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/required_status_checks");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/branches/branch/protection/required_status_checks");
    }

    @Test
    void removeStatusCheckProtection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_status_checks",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubBranchesBranchProtectionApi> request =
                api -> api.removeStatusCheckProtection("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/required_status_checks");
    }

    @Test
    void getAllStatusCheckContexts_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.okJson("[\"x\"]"));

        final List<String> result = call(api -> api.getAllStatusCheckContexts("owner", "repo", "branch"));

        assertThat(result).containsExactly("x");
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
    }

    @Test
    void addStatusCheckContexts_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.okJson("[\"x\"]"));

        final List<String> result = call(api -> api.addStatusCheckContexts(
                "owner", "repo", "branch", BranchesCatalogFixtures.statusCheckContextsPayload()));

        assertThat(result).containsExactly("x");
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.statusCheckContextsPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                "Content-Type",
                "application/json");
    }

    @Test
    void addStatusCheckContextsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.okJson("[\"x\"]"));

        final List<String> result = call(api -> api.addStatusCheckContexts("owner", "repo", "branch"));

        assertThat(result).containsExactly("x");
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
    }

    @Test
    void setStatusCheckContexts_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.okJson("[\"x\"]"));

        final List<String> result = call(api -> api.setStatusCheckContexts(
                "owner", "repo", "branch", BranchesCatalogFixtures.statusCheckContextsPayload()));

        assertThat(result).containsExactly("x");
        HTTP.verifyRequested(PUT, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.statusCheckContextsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                "Content-Type",
                "application/json");
    }

    @Test
    void setStatusCheckContextsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.okJson("[\"x\"]"));

        final List<String> result = call(api -> api.setStatusCheckContexts("owner", "repo", "branch"));

        assertThat(result).containsExactly("x");
        HTTP.verifyRequested(PUT, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
    }

    @Test
    void removeStatusCheckContexts_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.okJson("[\"x\"]"));

        final List<String> result = call(api -> api.removeStatusCheckContexts(
                "owner", "repo", "branch", BranchesCatalogFixtures.statusCheckContextsPayload()));

        assertThat(result).containsExactly("x");
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.statusCheckContextsPayload()));
        HTTP.verifyHeader(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeStatusCheckContextsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts",
                GitHubApiStubSupport.okJson("[\"x\"]"));

        final List<String> result = call(api -> api.removeStatusCheckContexts("owner", "repo", "branch"));

        assertThat(result).containsExactly("x");
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
    }

    @Test
    void getAccessRestrictions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/restrictions",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubBranchRestrictionPolicy.class, "branch-restriction-policy.json")));

        final Optional<GitHubBranchRestrictionPolicy> result =
                call(api -> api.getAccessRestrictions("owner", "repo", "branch"));

        assertThat(result).contains(BranchesCatalogFixtures.branchRestrictionPolicy());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/restrictions");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection/restrictions");
    }

    @Test
    void getAccessRestrictions_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/branches/branch/protection/restrictions", GitHubApiStubSupport.notFound());

        final Optional<GitHubBranchRestrictionPolicy> result =
                call(api -> api.getAccessRestrictions("owner", "repo", "branch"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/restrictions");
    }

    @Test
    void deleteAccessRestrictions_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/repos/owner/repo/branches/branch/protection/restrictions", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAccessRestrictions("owner", "repo", "branch"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/restrictions");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/branches/branch/protection/restrictions");
    }

    @Test
    void deleteAccessRestrictions_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/branches/branch/protection/restrictions", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubBranchesBranchProtectionApi> request =
                api -> api.deleteAccessRestrictions("owner", "repo", "branch");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/restrictions");
    }

    @Test
    void getAppsWithAccessToProtectedBranch_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIntegration.class, "integration.json") + "]"));

        final List<GitHubIntegration> result =
                call(api -> api.getAppsWithAccessToProtectedBranch("owner", "repo", "branch"));

        assertThat(result).containsExactly(CommonCatalogFixtures.integration());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/restrictions/apps");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection/restrictions/apps");
    }

    @Test
    void addAppAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIntegration.class, "integration.json") + "]"));

        final List<GitHubIntegration> result = call(api -> api.addAppAccessRestrictions(
                "owner", "repo", "branch", BranchesCatalogFixtures.appAccessRestrictionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.integration());
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/restrictions/apps");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.appAccessRestrictionsPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                "Content-Type",
                "application/json");
    }

    @Test
    void setAppAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIntegration.class, "integration.json") + "]"));

        final List<GitHubIntegration> result = call(api -> api.setAppAccessRestrictions(
                "owner", "repo", "branch", BranchesCatalogFixtures.appAccessRestrictionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.integration());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/branches/branch/protection/restrictions/apps");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.appAccessRestrictionsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeAppAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIntegration.class, "integration.json") + "]"));

        final List<GitHubIntegration> result = call(api -> api.removeAppAccessRestrictions(
                "owner", "repo", "branch", BranchesCatalogFixtures.appAccessRestrictionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.integration());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/restrictions/apps");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.appAccessRestrictionsPayload()));
        HTTP.verifyHeader(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/apps",
                "Content-Type",
                "application/json");
    }

    @Test
    void getTeamsWithAccessToProtectedBranch_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = call(api -> api.getTeamsWithAccessToProtectedBranch("owner", "repo", "branch"));

        assertThat(result).containsExactly(CommonCatalogFixtures.team());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
    }

    @Test
    void addTeamAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = call(api -> api.addTeamAccessRestrictions(
                "owner", "repo", "branch", BranchesCatalogFixtures.teamAccessRestrictionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.team());
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.teamAccessRestrictionsPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void addTeamAccessRestrictionsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = call(api -> api.addTeamAccessRestrictions("owner", "repo", "branch"));

        assertThat(result).containsExactly(CommonCatalogFixtures.team());
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
    }

    @Test
    void setTeamAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = call(api -> api.setTeamAccessRestrictions(
                "owner", "repo", "branch", BranchesCatalogFixtures.teamAccessRestrictionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.team());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.teamAccessRestrictionsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void setTeamAccessRestrictionsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = call(api -> api.setTeamAccessRestrictions("owner", "repo", "branch"));

        assertThat(result).containsExactly(CommonCatalogFixtures.team());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
    }

    @Test
    void removeTeamAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = call(api -> api.removeTeamAccessRestrictions(
                "owner", "repo", "branch", BranchesCatalogFixtures.teamAccessRestrictionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.team());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.teamAccessRestrictionsPayload()));
        HTTP.verifyHeader(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeTeamAccessRestrictionsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = call(api -> api.removeTeamAccessRestrictions("owner", "repo", "branch"));

        assertThat(result).containsExactly(CommonCatalogFixtures.team());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/branches/branch/protection/restrictions/teams");
    }

    @Test
    void getUsersWithAccessToProtectedBranch_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result =
                call(api -> api.getUsersWithAccessToProtectedBranch("owner", "repo", "branch"));

        assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/repos/owner/repo/branches/branch/protection/restrictions/users");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/branches/branch/protection/restrictions/users");
    }

    @Test
    void addUserAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = call(api -> api.addUserAccessRestrictions(
                "owner", "repo", "branch", BranchesCatalogFixtures.userAccessRestrictionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(POST, "/repos/owner/repo/branches/branch/protection/restrictions/users");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.userAccessRestrictionsPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                "Content-Type",
                "application/json");
    }

    @Test
    void setUserAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = call(api -> api.setUserAccessRestrictions(
                "owner", "repo", "branch", BranchesCatalogFixtures.userAccessRestrictionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/branches/branch/protection/restrictions/users");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.userAccessRestrictionsPayload()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeUserAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = call(api -> api.removeUserAccessRestrictions(
                "owner", "repo", "branch", BranchesCatalogFixtures.userAccessRestrictionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/branches/branch/protection/restrictions/users");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                GitHubApiStubSupport.json(BranchesCatalogFixtures.userAccessRestrictionsPayload()));
        HTTP.verifyHeader(
                DELETE,
                "/repos/owner/repo/branches/branch/protection/restrictions/users",
                "Content-Type",
                "application/json");
    }
}
