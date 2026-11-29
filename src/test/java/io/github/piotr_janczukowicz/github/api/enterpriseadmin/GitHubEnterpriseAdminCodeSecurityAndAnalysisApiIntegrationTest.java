package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminCodeSecurityAndAnalysisApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminCodeSecurityAndAnalysisApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminCodeSecurityAndAnalysisApi> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getSecurityAnalysisSettingsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/code_security_and_analysis",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseSecurityAnalysisSettings.class, "enterprise-security-analysis-settings.json")));

        final GitHubEnterpriseSecurityAnalysisSettings result =
                call(api -> api.getSecurityAnalysisSettingsForEnterprise("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseSecurityAnalysisSettings());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/code_security_and_analysis");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/code_security_and_analysis");
    }

    @Test
    void getSecurityAnalysisSettingsForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/code_security_and_analysis", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCodeSecurityAndAnalysisApi, Object> request =
                api -> api.getSecurityAnalysisSettingsForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/code_security_and_analysis");
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/enterprises/enterprise/code_security_and_analysis", GitHubApiStubSupport.noContent());

        run(api -> api.patchSecurityAnalysisSettingsForEnterprise(
                "enterprise", EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload()));

        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/code_security_and_analysis");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/code_security_and_analysis",
                GitHubApiStubSupport.json(
                        EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload()));
        HTTP.verifyHeader(
                PATCH, "/enterprises/enterprise/code_security_and_analysis", "Content-Type", "application/json");
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/code_security_and_analysis", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminCodeSecurityAndAnalysisApi> request =
                api -> api.patchSecurityAnalysisSettingsForEnterprise(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/code_security_and_analysis");
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterpriseWithoutBody_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PATCH, "/enterprises/enterprise/code_security_and_analysis", GitHubApiStubSupport.noContent());

        run(api -> api.patchSecurityAnalysisSettingsForEnterprise("enterprise"));

        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/code_security_and_analysis");
        HTTP.verifyAbsentBody(PATCH, "/enterprises/enterprise/code_security_and_analysis");
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterpriseWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/code_security_and_analysis", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminCodeSecurityAndAnalysisApi> request =
                api -> api.patchSecurityAnalysisSettingsForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/code_security_and_analysis");
    }

    @Test
    void postSecurityProductEnablementForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/enterprises/enterprise/advanced_security/enable_all", GitHubApiStubSupport.noContent());

        run(api -> api.postSecurityProductEnablementForEnterprise(
                "enterprise",
                GitHubEnterpriseSecurityProduct.ADVANCED_SECURITY,
                GitHubEnterpriseSecurityProductEnablement.ENABLE_ALL));

        HTTP.verifyRequested(POST, "/enterprises/enterprise/advanced_security/enable_all");
        HTTP.verifyAbsentBody(POST, "/enterprises/enterprise/advanced_security/enable_all");
    }

    @Test
    void postSecurityProductEnablementForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/advanced_security/enable_all", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminCodeSecurityAndAnalysisApi> request =
                api -> api.postSecurityProductEnablementForEnterprise(
                        "enterprise",
                        GitHubEnterpriseSecurityProduct.ADVANCED_SECURITY,
                        GitHubEnterpriseSecurityProductEnablement.ENABLE_ALL);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/advanced_security/enable_all");
    }
}
