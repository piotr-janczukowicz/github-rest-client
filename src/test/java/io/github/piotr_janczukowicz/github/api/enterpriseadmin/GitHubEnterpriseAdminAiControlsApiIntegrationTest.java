package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminAiControlsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminAiControlsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminAiControlsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getEnterpriseAppsModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/apps/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetEnterpriseAppsModelPoliciesResponse.class,
                        "get-enterprise-apps-model-policies-response.json")));

        final GitHubGetEnterpriseAppsModelPoliciesResponse result =
                call(api -> api.getEnterpriseAppsModelPolicies("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getEnterpriseAppsModelPoliciesResponse());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/apps/model-policies");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/apps/model-policies");
    }

    @Test
    void getEnterpriseAppsModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/apps/model-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAiControlsApi, Object> request =
                api -> api.getEnterpriseAppsModelPolicies("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/apps/model-policies");
    }

    @Test
    void updateEnterpriseAppsModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/copilot/apps/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateEnterpriseAppsModelPoliciesResponse.class,
                        "update-enterprise-apps-model-policies-response.json")));

        final GitHubUpdateEnterpriseAppsModelPoliciesResponse result =
                call(api -> api.updateEnterpriseAppsModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesResponse());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/copilot/apps/model-policies");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/copilot/apps/model-policies",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload()));
        HTTP.verifyHeader(
                PATCH, "/enterprises/enterprise/copilot/apps/model-policies", "Content-Type", "application/json");
    }

    @Test
    void updateEnterpriseAppsModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/copilot/apps/model-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAiControlsApi, Object> request =
                api -> api.updateEnterpriseAppsModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/copilot/apps/model-policies");
    }

    @Test
    void getEnterpriseFeaturePolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/feature-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetEnterpriseFeaturePoliciesResponse.class,
                        "get-enterprise-feature-policies-response.json")));

        final GitHubGetEnterpriseFeaturePoliciesResponse result =
                call(api -> api.getEnterpriseFeaturePolicies("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getEnterpriseFeaturePoliciesResponse());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/feature-policies");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/feature-policies");
    }

    @Test
    void getEnterpriseFeaturePolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/feature-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAiControlsApi, Object> request =
                api -> api.getEnterpriseFeaturePolicies("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/feature-policies");
    }

    @Test
    void updateEnterpriseFeaturePolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/copilot/feature-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateEnterpriseFeaturePoliciesResponse.class,
                        "update-enterprise-feature-policies-response.json")));

        final GitHubUpdateEnterpriseFeaturePoliciesResponse result = call(api -> api.updateEnterpriseFeaturePolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesResponse());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/copilot/feature-policies");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/copilot/feature-policies",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload()));
        HTTP.verifyHeader(
                PATCH, "/enterprises/enterprise/copilot/feature-policies", "Content-Type", "application/json");
    }

    @Test
    void updateEnterpriseFeaturePolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/copilot/feature-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAiControlsApi, Object> request =
                api -> api.updateEnterpriseFeaturePolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/copilot/feature-policies");
    }

    @Test
    void getEnterpriseFusionModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/fusion/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetEnterpriseFusionModelPoliciesResponse.class,
                        "get-enterprise-fusion-model-policies-response.json")));

        final GitHubGetEnterpriseFusionModelPoliciesResponse result =
                call(api -> api.getEnterpriseFusionModelPolicies("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getEnterpriseFusionModelPoliciesResponse());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/fusion/model-policies");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/fusion/model-policies");
    }

    @Test
    void getEnterpriseFusionModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/fusion/model-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAiControlsApi, Object> request =
                api -> api.getEnterpriseFusionModelPolicies("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/fusion/model-policies");
    }

    @Test
    void updateEnterpriseFusionModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/copilot/fusion/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateEnterpriseFusionModelPoliciesResponse.class,
                        "update-enterprise-fusion-model-policies-response.json")));

        final GitHubUpdateEnterpriseFusionModelPoliciesResponse result =
                call(api -> api.updateEnterpriseFusionModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesResponse());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/copilot/fusion/model-policies");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/copilot/fusion/model-policies",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload()));
        HTTP.verifyHeader(
                PATCH, "/enterprises/enterprise/copilot/fusion/model-policies", "Content-Type", "application/json");
    }

    @Test
    void updateEnterpriseFusionModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/copilot/fusion/model-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAiControlsApi, Object> request =
                api -> api.updateEnterpriseFusionModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/copilot/fusion/model-policies");
    }

    @Test
    void getEnterpriseModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetEnterpriseModelPoliciesResponse.class,
                        "get-enterprise-model-policies-response.json")));

        final GitHubGetEnterpriseModelPoliciesResponse result =
                call(api -> api.getEnterpriseModelPolicies("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getEnterpriseModelPoliciesResponse());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/model-policies");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/model-policies");
    }

    @Test
    void getEnterpriseModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/model-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAiControlsApi, Object> request =
                api -> api.getEnterpriseModelPolicies("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/model-policies");
    }

    @Test
    void updateEnterpriseModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/copilot/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateEnterpriseModelPoliciesResponse.class,
                        "update-enterprise-model-policies-response.json")));

        final GitHubUpdateEnterpriseModelPoliciesResponse result = call(api -> api.updateEnterpriseModelPolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesResponse());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/copilot/model-policies");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/copilot/model-policies",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload()));
        HTTP.verifyHeader(PATCH, "/enterprises/enterprise/copilot/model-policies", "Content-Type", "application/json");
    }

    @Test
    void updateEnterpriseModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/copilot/model-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAiControlsApi, Object> request = api -> api.updateEnterpriseModelPolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/copilot/model-policies");
    }

    @Test
    void getEnterpriseTeamModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams/3000000000/copilot/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetEnterpriseTeamModelPoliciesResponse.class,
                        "get-enterprise-team-model-policies-response.json")));

        final Optional<GitHubGetEnterpriseTeamModelPoliciesResponse> result =
                call(api -> api.getEnterpriseTeamModelPolicies("enterprise", 3_000_000_000L));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.getEnterpriseTeamModelPoliciesResponse());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/3000000000/copilot/model-policies");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/teams/3000000000/copilot/model-policies");
    }

    @Test
    void getEnterpriseTeamModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/teams/3000000000/copilot/model-policies",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubGetEnterpriseTeamModelPoliciesResponse> result =
                call(api -> api.getEnterpriseTeamModelPolicies("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/teams/3000000000/copilot/model-policies");
    }

    @Test
    void updateEnterpriseTeamModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/teams/3000000000/copilot/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateEnterpriseTeamModelPoliciesResponse.class,
                        "update-enterprise-team-model-policies-response.json")));

        final GitHubUpdateEnterpriseTeamModelPoliciesResponse result =
                call(api -> api.updateEnterpriseTeamModelPolicies(
                        "enterprise",
                        3_000_000_000L,
                        EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesResponse());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/teams/3000000000/copilot/model-policies");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/teams/3000000000/copilot/model-policies",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/teams/3000000000/copilot/model-policies",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateEnterpriseTeamModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/teams/3000000000/copilot/model-policies",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAiControlsApi, Object> request =
                api -> api.updateEnterpriseTeamModelPolicies(
                        "enterprise",
                        3_000_000_000L,
                        EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/teams/3000000000/copilot/model-policies");
    }
}
