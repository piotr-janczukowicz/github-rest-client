package io.github.piotr_janczukowicz.github.api.secretscanning;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubSecretScanningPushProtectionApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubSecretScanningPushProtectionApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubSecretScanningPushProtectionApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgPatternConfigs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/secret-scanning/pattern-configurations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningPatternConfiguration.class, "secret-scanning-pattern-configuration.json")));

        final GitHubSecretScanningPatternConfiguration result = call(api -> api.listOrgPatternConfigs("org"));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningPatternConfiguration());
        HTTP.verifyRequested(GET, "/orgs/org/secret-scanning/pattern-configurations");
        HTTP.verifyAbsentBody(GET, "/orgs/org/secret-scanning/pattern-configurations");
    }

    @Test
    void listOrgPatternConfigs_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/secret-scanning/pattern-configurations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningPushProtectionApi, Object> request =
                api -> api.listOrgPatternConfigs("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/secret-scanning/pattern-configurations");
    }

    @Test
    void updateOrgPatternConfigs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/secret-scanning/pattern-configurations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateSecretScanningPatternConfigsResult.class,
                        "update-secret-scanning-pattern-configs-result.json")));

        final GitHubUpdateSecretScanningPatternConfigsResult result = call(api -> api.updateOrgPatternConfigs(
                "org", SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsResult());
        HTTP.verifyRequested(PATCH, "/orgs/org/secret-scanning/pattern-configurations");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/secret-scanning/pattern-configurations",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload()));
        HTTP.verifyHeader(
                PATCH, "/orgs/org/secret-scanning/pattern-configurations", "Content-Type", "application/json");
    }

    @Test
    void updateOrgPatternConfigs_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/secret-scanning/pattern-configurations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningPushProtectionApi, Object> request = api -> api.updateOrgPatternConfigs(
                "org", SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/secret-scanning/pattern-configurations");
    }

    @Test
    void listEnterprisePatternConfigs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/secret-scanning/pattern-configurations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningPatternConfiguration.class, "secret-scanning-pattern-configuration.json")));

        final GitHubSecretScanningPatternConfiguration result =
                call(api -> api.listEnterprisePatternConfigs("enterprise"));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningPatternConfiguration());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/secret-scanning/pattern-configurations");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/secret-scanning/pattern-configurations");
    }

    @Test
    void listEnterprisePatternConfigs_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/enterprises/enterprise/secret-scanning/pattern-configurations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningPushProtectionApi, Object> request =
                api -> api.listEnterprisePatternConfigs("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/secret-scanning/pattern-configurations");
    }

    @Test
    void updateEnterprisePatternConfigs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/secret-scanning/pattern-configurations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateEnterprisePatternConfigsResult.class,
                        "update-enterprise-pattern-configs-result.json")));

        final GitHubUpdateEnterprisePatternConfigsResult result = call(api -> api.updateEnterprisePatternConfigs(
                "enterprise", SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.updateEnterprisePatternConfigsResult());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/secret-scanning/pattern-configurations");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/secret-scanning/pattern-configurations",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/secret-scanning/pattern-configurations",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateEnterprisePatternConfigs_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/secret-scanning/pattern-configurations",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningPushProtectionApi, Object> request =
                api -> api.updateEnterprisePatternConfigs(
                        "enterprise", SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/secret-scanning/pattern-configurations");
    }
}
