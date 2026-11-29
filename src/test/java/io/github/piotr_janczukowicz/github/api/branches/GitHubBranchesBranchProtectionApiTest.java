package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubBranchesBranchProtectionApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubBranchesBranchProtectionApi api() {
        return new GitHubBranchesBranchProtectionApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubBranchesBranchProtectionApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getBranchProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubBranchProtection.class, "branch-protection.json")));

        final Optional<GitHubBranchProtection> result = api().getBranchProtection("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchesCatalogFixtures.branchProtection());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBranchProtection_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubBranchProtection> result = api().getBranchProtection("owner", "repo", "branch");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBranchProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBranchProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBranchProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubProtectedBranch.class, "protected-branch.json")));

        final GitHubProtectedBranch result = api().updateBranchProtection(
                        "owner", "repo", "branch", BranchesCatalogFixtures.updateBranchProtectionPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranch());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/branches/branch/protection");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"required_status_checks\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateBranchProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateBranchProtection(
                        "owner", "repo", "branch", BranchesCatalogFixtures.updateBranchProtectionPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateBranchProtection_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateBranchProtection("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBranchProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubUpdateBranchProtectionPayload payload = BranchesCatalogFixtures.updateBranchProtectionPayload();

        final Throwable thrown = catchThrowable(() -> api.updateBranchProtection(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteBranchProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteBranchProtection("owner", "repo", "branch");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteBranchProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteBranchProtection("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteBranchProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteBranchProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAdminBranchProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubProtectedBranchAdminEnforced.class, "protected-branch-admin-enforced.json")));

        final Optional<GitHubProtectedBranchAdminEnforced> result =
                api().getAdminBranchProtection("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchesCatalogFixtures.protectedBranchAdminEnforced());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection/enforce_admins");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAdminBranchProtection_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubProtectedBranchAdminEnforced> result =
                api().getAdminBranchProtection("owner", "repo", "branch");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAdminBranchProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAdminBranchProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setAdminBranchProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubProtectedBranchAdminEnforced.class, "protected-branch-admin-enforced.json")));

        final GitHubProtectedBranchAdminEnforced result = api().setAdminBranchProtection("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranchAdminEnforced());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/branches/branch/protection/enforce_admins");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void setAdminBranchProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setAdminBranchProtection("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setAdminBranchProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setAdminBranchProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAdminBranchProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAdminBranchProtection("owner", "repo", "branch");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/enforce_admins");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAdminBranchProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteAdminBranchProtection("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAdminBranchProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAdminBranchProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestReviewProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubProtectedBranchPullRequestReview.class,
                                "protected-branch-pull-request-review.json")));

        final Optional<GitHubProtectedBranchPullRequestReview> result =
                api().getPullRequestReviewProtection("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchesCatalogFixtures.protectedBranchPullRequestReview());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPullRequestReviewProtection_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubProtectedBranchPullRequestReview> result =
                api().getPullRequestReviewProtection("owner", "repo", "branch");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequestReviewProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPullRequestReviewProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequestReviewProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubProtectedBranchPullRequestReview.class,
                                "protected-branch-pull-request-review.json")));

        final GitHubProtectedBranchPullRequestReview result = api().updatePullRequestReviewProtection(
                        "owner", "repo", "branch", BranchesCatalogFixtures.updatePullRequestReviewProtectionPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranchPullRequestReview());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"dismissal_restrictions\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePullRequestReviewProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePullRequestReviewProtection(
                        "owner", "repo", "branch", BranchesCatalogFixtures.updatePullRequestReviewProtectionPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePullRequestReviewProtection_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePullRequestReviewProtection("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequestReviewProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubUpdatePullRequestReviewProtectionPayload payload =
                BranchesCatalogFixtures.updatePullRequestReviewProtectionPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updatePullRequestReviewProtection(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequestReviewProtectionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubProtectedBranchPullRequestReview.class,
                                "protected-branch-pull-request-review.json")));

        final GitHubProtectedBranchPullRequestReview result =
                api().updatePullRequestReviewProtection("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranchPullRequestReview());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updatePullRequestReviewProtectionWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updatePullRequestReviewProtection("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequestReviewProtectionWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePullRequestReviewProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePullRequestReviewProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePullRequestReviewProtection("owner", "repo", "branch");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/required_pull_request_reviews");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePullRequestReviewProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deletePullRequestReviewProtection("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePullRequestReviewProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deletePullRequestReviewProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommitSignatureProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubProtectedBranchAdminEnforced.class, "protected-branch-admin-enforced.json")));

        final Optional<GitHubProtectedBranchAdminEnforced> result =
                api().getCommitSignatureProtection("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchesCatalogFixtures.protectedBranchAdminEnforced());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection/required_signatures");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCommitSignatureProtection_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubProtectedBranchAdminEnforced> result =
                api().getCommitSignatureProtection("owner", "repo", "branch");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommitSignatureProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommitSignatureProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCommitSignatureProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubProtectedBranchAdminEnforced.class, "protected-branch-admin-enforced.json")));

        final GitHubProtectedBranchAdminEnforced result =
                api().createCommitSignatureProtection("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchesCatalogFixtures.protectedBranchAdminEnforced());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/branches/branch/protection/required_signatures");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createCommitSignatureProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createCommitSignatureProtection("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCommitSignatureProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCommitSignatureProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCommitSignatureProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCommitSignatureProtection("owner", "repo", "branch");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/required_signatures");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCommitSignatureProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCommitSignatureProtection("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCommitSignatureProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCommitSignatureProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getStatusChecksProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubStatusCheckPolicy.class, "status-check-policy.json")));

        final Optional<GitHubStatusCheckPolicy> result = api().getStatusChecksProtection("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchesCatalogFixtures.statusCheckPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection/required_status_checks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getStatusChecksProtection_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubStatusCheckPolicy> result = api().getStatusChecksProtection("owner", "repo", "branch");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getStatusChecksProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getStatusChecksProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateStatusCheckProtection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubStatusCheckPolicy.class, "status-check-policy.json")));

        final GitHubStatusCheckPolicy result = api().updateStatusCheckProtection(
                        "owner", "repo", "branch", BranchesCatalogFixtures.updateStatusCheckProtectionPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchesCatalogFixtures.statusCheckPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/branches/branch/protection/required_status_checks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"strict\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateStatusCheckProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateStatusCheckProtection(
                        "owner", "repo", "branch", BranchesCatalogFixtures.updateStatusCheckProtectionPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateStatusCheckProtection_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateStatusCheckProtection("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateStatusCheckProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubUpdateStatusCheckProtectionPayload payload =
                BranchesCatalogFixtures.updateStatusCheckProtectionPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateStatusCheckProtection(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateStatusCheckProtectionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubStatusCheckPolicy.class, "status-check-policy.json")));

        final GitHubStatusCheckPolicy result = api().updateStatusCheckProtection("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchesCatalogFixtures.statusCheckPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/branches/branch/protection/required_status_checks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateStatusCheckProtectionWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateStatusCheckProtection("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateStatusCheckProtectionWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateStatusCheckProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeStatusCheckProtection_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeStatusCheckProtection("owner", "repo", "branch");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/required_status_checks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeStatusCheckProtection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeStatusCheckProtection("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeStatusCheckProtection_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeStatusCheckProtection(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllStatusCheckContexts_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[\"x\"]"));

        final List<String> result = api().getAllStatusCheckContexts("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly("x");
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllStatusCheckContexts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllStatusCheckContexts(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addStatusCheckContexts_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[\"x\"]"));

        final List<String> result = api().addStatusCheckContexts(
                        "owner", "repo", "branch", BranchesCatalogFixtures.statusCheckContextsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly("x");
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        });
    }

    @Test
    void addStatusCheckContexts_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addStatusCheckContexts("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addStatusCheckContexts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubStatusCheckContextsPayload payload = BranchesCatalogFixtures.statusCheckContextsPayload();

        final Throwable thrown = catchThrowable(() -> api.addStatusCheckContexts(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addStatusCheckContextsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[\"x\"]"));

        final List<String> result = api().addStatusCheckContexts("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly("x");
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addStatusCheckContextsWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addStatusCheckContexts(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setStatusCheckContexts_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[\"x\"]"));

        final List<String> result = api().setStatusCheckContexts(
                        "owner", "repo", "branch", BranchesCatalogFixtures.statusCheckContextsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly("x");
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        });
    }

    @Test
    void setStatusCheckContexts_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setStatusCheckContexts("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setStatusCheckContexts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubStatusCheckContextsPayload payload = BranchesCatalogFixtures.statusCheckContextsPayload();

        final Throwable thrown = catchThrowable(() -> api.setStatusCheckContexts(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setStatusCheckContextsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[\"x\"]"));

        final List<String> result = api().setStatusCheckContexts("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly("x");
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setStatusCheckContextsWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setStatusCheckContexts(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeStatusCheckContexts_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[\"x\"]"));

        final List<String> result = api().removeStatusCheckContexts(
                        "owner", "repo", "branch", BranchesCatalogFixtures.statusCheckContextsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly("x");
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        });
    }

    @Test
    void removeStatusCheckContexts_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeStatusCheckContexts("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeStatusCheckContexts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubStatusCheckContextsPayload payload = BranchesCatalogFixtures.statusCheckContextsPayload();

        final Throwable thrown = catchThrowable(() -> api.removeStatusCheckContexts(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeStatusCheckContextsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[\"x\"]"));

        final List<String> result = api().removeStatusCheckContexts("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly("x");
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/required_status_checks/contexts");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeStatusCheckContextsWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeStatusCheckContexts(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAccessRestrictions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubBranchRestrictionPolicy.class, "branch-restriction-policy.json")));

        final Optional<GitHubBranchRestrictionPolicy> result = api().getAccessRestrictions("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchesCatalogFixtures.branchRestrictionPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection/restrictions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAccessRestrictions_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubBranchRestrictionPolicy> result = api().getAccessRestrictions("owner", "repo", "branch");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAccessRestrictions(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAccessRestrictions_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAccessRestrictions("owner", "repo", "branch");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/restrictions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAccessRestrictions_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteAccessRestrictions("owner", "repo", "branch"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAccessRestrictions(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAppsWithAccessToProtectedBranch_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubIntegration.class, "integration.json") + "]"));

        final List<GitHubIntegration> result = api().getAppsWithAccessToProtectedBranch("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.integration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection/restrictions/apps");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAppsWithAccessToProtectedBranch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAppsWithAccessToProtectedBranch(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addAppAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubIntegration.class, "integration.json") + "]"));

        final List<GitHubIntegration> result = api().addAppAccessRestrictions(
                        "owner", "repo", "branch", BranchesCatalogFixtures.appAccessRestrictionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.integration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/branches/branch/protection/restrictions/apps");
        });
    }

    @Test
    void addAppAccessRestrictions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addAppAccessRestrictions("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addAppAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubAppAccessRestrictionsPayload payload = BranchesCatalogFixtures.appAccessRestrictionsPayload();

        final Throwable thrown = catchThrowable(() -> api.addAppAccessRestrictions(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setAppAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubIntegration.class, "integration.json") + "]"));

        final List<GitHubIntegration> result = api().setAppAccessRestrictions(
                        "owner", "repo", "branch", BranchesCatalogFixtures.appAccessRestrictionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.integration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/branches/branch/protection/restrictions/apps");
        });
    }

    @Test
    void setAppAccessRestrictions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setAppAccessRestrictions("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setAppAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubAppAccessRestrictionsPayload payload = BranchesCatalogFixtures.appAccessRestrictionsPayload();

        final Throwable thrown = catchThrowable(() -> api.setAppAccessRestrictions(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeAppAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubIntegration.class, "integration.json") + "]"));

        final List<GitHubIntegration> result = api().removeAppAccessRestrictions(
                        "owner", "repo", "branch", BranchesCatalogFixtures.appAccessRestrictionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.integration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/restrictions/apps");
        });
    }

    @Test
    void removeAppAccessRestrictions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeAppAccessRestrictions("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeAppAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubAppAccessRestrictionsPayload payload = BranchesCatalogFixtures.appAccessRestrictionsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.removeAppAccessRestrictions(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTeamsWithAccessToProtectedBranch_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = api().getTeamsWithAccessToProtectedBranch("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection/restrictions/teams");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTeamsWithAccessToProtectedBranch_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTeamsWithAccessToProtectedBranch(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addTeamAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = api().addTeamAccessRestrictions(
                        "owner", "repo", "branch", BranchesCatalogFixtures.teamAccessRestrictionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/branches/branch/protection/restrictions/teams");
        });
    }

    @Test
    void addTeamAccessRestrictions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addTeamAccessRestrictions("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addTeamAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubTeamAccessRestrictionsPayload payload = BranchesCatalogFixtures.teamAccessRestrictionsPayload();

        final Throwable thrown = catchThrowable(() -> api.addTeamAccessRestrictions(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addTeamAccessRestrictionsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = api().addTeamAccessRestrictions("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/branches/branch/protection/restrictions/teams");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addTeamAccessRestrictionsWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addTeamAccessRestrictions(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setTeamAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = api().setTeamAccessRestrictions(
                        "owner", "repo", "branch", BranchesCatalogFixtures.teamAccessRestrictionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/branches/branch/protection/restrictions/teams");
        });
    }

    @Test
    void setTeamAccessRestrictions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setTeamAccessRestrictions("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setTeamAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubTeamAccessRestrictionsPayload payload = BranchesCatalogFixtures.teamAccessRestrictionsPayload();

        final Throwable thrown = catchThrowable(() -> api.setTeamAccessRestrictions(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setTeamAccessRestrictionsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = api().setTeamAccessRestrictions("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/branches/branch/protection/restrictions/teams");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setTeamAccessRestrictionsWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setTeamAccessRestrictions(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeTeamAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = api().removeTeamAccessRestrictions(
                        "owner", "repo", "branch", BranchesCatalogFixtures.teamAccessRestrictionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/restrictions/teams");
        });
    }

    @Test
    void removeTeamAccessRestrictions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeTeamAccessRestrictions("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeTeamAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubTeamAccessRestrictionsPayload payload = BranchesCatalogFixtures.teamAccessRestrictionsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.removeTeamAccessRestrictions(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeTeamAccessRestrictionsWithoutBody_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> result = api().removeTeamAccessRestrictions("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.team());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/restrictions/teams");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeTeamAccessRestrictionsWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeTeamAccessRestrictions(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUsersWithAccessToProtectedBranch_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = api().getUsersWithAccessToProtectedBranch("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/branches/branch/protection/restrictions/users");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUsersWithAccessToProtectedBranch_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUsersWithAccessToProtectedBranch(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addUserAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = api().addUserAccessRestrictions(
                        "owner", "repo", "branch", BranchesCatalogFixtures.userAccessRestrictionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/branches/branch/protection/restrictions/users");
        });
    }

    @Test
    void addUserAccessRestrictions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addUserAccessRestrictions("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addUserAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubUserAccessRestrictionsPayload payload = BranchesCatalogFixtures.userAccessRestrictionsPayload();

        final Throwable thrown = catchThrowable(() -> api.addUserAccessRestrictions(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setUserAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = api().setUserAccessRestrictions(
                        "owner", "repo", "branch", BranchesCatalogFixtures.userAccessRestrictionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/branches/branch/protection/restrictions/users");
        });
    }

    @Test
    void setUserAccessRestrictions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setUserAccessRestrictions("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setUserAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubUserAccessRestrictionsPayload payload = BranchesCatalogFixtures.userAccessRestrictionsPayload();

        final Throwable thrown = catchThrowable(() -> api.setUserAccessRestrictions(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeUserAccessRestrictions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> result = api().removeUserAccessRestrictions(
                        "owner", "repo", "branch", BranchesCatalogFixtures.userAccessRestrictionsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/branches/branch/protection/restrictions/users");
        });
    }

    @Test
    void removeUserAccessRestrictions_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeUserAccessRestrictions("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeUserAccessRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchesBranchProtectionApi api = api();
        final GitHubUserAccessRestrictionsPayload payload = BranchesCatalogFixtures.userAccessRestrictionsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.removeUserAccessRestrictions(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
