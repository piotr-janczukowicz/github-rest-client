package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotCodeReviewApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotCodeReviewApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotCodeReviewApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCopilotCodeReviewApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCopilotCodeReviewApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getEnterpriseCodeReviewPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/policies/code-review",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseCopilotCodeReviewPolicy.class, "enterprise-copilot-code-review-policy.json")));

        final GitHubEnterpriseCopilotCodeReviewPolicy result =
                call(api -> api.getEnterpriseCodeReviewPolicy("enterprise"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.enterpriseCopilotCodeReviewPolicy());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/policies/code-review");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/policies/code-review");
    }

    @Test
    void getEnterpriseCodeReviewPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/policies/code-review", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCodeReviewApi, Object> request =
                api -> api.getEnterpriseCodeReviewPolicy("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/policies/code-review");
    }

    @Test
    void setEnterpriseCodeReviewPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/enterprises/enterprise/copilot/policies/code-review", GitHubApiStubSupport.noContent());

        run(api -> api.setEnterpriseCodeReviewPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/policies/code-review");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/copilot/policies/code-review",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/copilot/policies/code-review", "Content-Type", "application/json");
    }

    @Test
    void setEnterpriseCodeReviewPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/copilot/policies/code-review", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodeReviewApi> request = api -> api.setEnterpriseCodeReviewPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/policies/code-review");
    }

    @Test
    void getOrganizationCodeReviewRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/code-review/runner",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCopilotCodeReviewRunner.class,
                        "organization-copilot-code-review-runner.json")));

        final GitHubOrganizationCopilotCodeReviewRunner result =
                call(api -> api.getOrganizationCodeReviewRunner("org"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewRunner());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/code-review/runner");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/code-review/runner");
    }

    @Test
    void getOrganizationCodeReviewRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/code-review/runner", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCodeReviewApi, Object> request =
                api -> api.getOrganizationCodeReviewRunner("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/code-review/runner");
    }

    @Test
    void setOrganizationCodeReviewRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/copilot/code-review/runner",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCopilotCodeReviewRunner.class,
                        "organization-copilot-code-review-runner.json")));

        final GitHubOrganizationCopilotCodeReviewRunner result = call(api -> api.setOrganizationCodeReviewRunner(
                "org", CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewRunner());
        HTTP.verifyRequested(PUT, "/orgs/org/copilot/code-review/runner");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/copilot/code-review/runner",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/copilot/code-review/runner", "Content-Type", "application/json");
    }

    @Test
    void setOrganizationCodeReviewRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/copilot/code-review/runner", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCodeReviewApi, Object> request = api -> api.setOrganizationCodeReviewRunner(
                "org", CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/copilot/code-review/runner");
    }

    @Test
    void getOrganizationCodeReviewSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/code-review/settings",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCopilotCodeReviewSettings.class,
                        "organization-copilot-code-review-settings.json")));

        final GitHubOrganizationCopilotCodeReviewSettings result =
                call(api -> api.getOrganizationCodeReviewSettings("org"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewSettings());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/code-review/settings");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/code-review/settings");
    }

    @Test
    void getOrganizationCodeReviewSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/code-review/settings", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCodeReviewApi, Object> request =
                api -> api.getOrganizationCodeReviewSettings("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/code-review/settings");
    }

    @Test
    void updateOrganizationCodeReviewSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/copilot/code-review/settings",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCopilotCodeReviewSettings.class,
                        "organization-copilot-code-review-settings.json")));

        final GitHubOrganizationCopilotCodeReviewSettings result = call(api -> api.updateOrganizationCodeReviewSettings(
                "org", CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewSettings());
        HTTP.verifyRequested(PATCH, "/orgs/org/copilot/code-review/settings");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/copilot/code-review/settings",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/copilot/code-review/settings", "Content-Type", "application/json");
    }

    @Test
    void updateOrganizationCodeReviewSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/copilot/code-review/settings", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCodeReviewApi, Object> request = api -> api.updateOrganizationCodeReviewSettings(
                "org", CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/copilot/code-review/settings");
    }

    @Test
    void getOrganizationCodeReviewPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/policies/code-review",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCopilotCodeReviewPolicy.class,
                        "organization-copilot-code-review-policy.json")));

        final GitHubOrganizationCopilotCodeReviewPolicy result =
                call(api -> api.getOrganizationCodeReviewPolicy("org"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewPolicy());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/policies/code-review");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/policies/code-review");
    }

    @Test
    void getOrganizationCodeReviewPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/policies/code-review", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCodeReviewApi, Object> request =
                api -> api.getOrganizationCodeReviewPolicy("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/policies/code-review");
    }

    @Test
    void setOrganizationCodeReviewPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/copilot/policies/code-review", GitHubApiStubSupport.noContent());

        run(api -> api.setOrganizationCodeReviewPolicy(
                "org", CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/copilot/policies/code-review");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/copilot/policies/code-review",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/copilot/policies/code-review", "Content-Type", "application/json");
    }

    @Test
    void setOrganizationCodeReviewPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/copilot/policies/code-review", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCodeReviewApi> request = api -> api.setOrganizationCodeReviewPolicy(
                "org", CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/copilot/policies/code-review");
    }

    @Test
    void getRepositoryCodeReviewSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/copilot/code-review/settings",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryCopilotCodeReviewSettings.class,
                        "repository-copilot-code-review-settings.json")));

        final GitHubRepositoryCopilotCodeReviewSettings result =
                call(api -> api.getRepositoryCodeReviewSettings("owner", "repo"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.repositoryCopilotCodeReviewSettings());
        HTTP.verifyRequested(GET, "/repos/owner/repo/copilot/code-review/settings");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/copilot/code-review/settings");
    }

    @Test
    void getRepositoryCodeReviewSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/copilot/code-review/settings", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCodeReviewApi, Object> request =
                api -> api.getRepositoryCodeReviewSettings("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/copilot/code-review/settings");
    }

    @Test
    void updateRepositoryCodeReviewSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/copilot/code-review/settings",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRepositoryCopilotCodeReviewSettings.class,
                        "repository-copilot-code-review-settings.json")));

        final GitHubRepositoryCopilotCodeReviewSettings result = call(api -> api.updateRepositoryCodeReviewSettings(
                "owner", "repo", CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.repositoryCopilotCodeReviewSettings());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/copilot/code-review/settings");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/copilot/code-review/settings",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/copilot/code-review/settings", "Content-Type", "application/json");
    }

    @Test
    void updateRepositoryCodeReviewSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/copilot/code-review/settings", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCodeReviewApi, Object> request = api -> api.updateRepositoryCodeReviewSettings(
                "owner", "repo", CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/copilot/code-review/settings");
    }
}
