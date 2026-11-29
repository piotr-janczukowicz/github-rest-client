package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDependencyGraphLicenseComplianceApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDependencyGraphLicenseComplianceApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDependencyGraphLicenseComplianceApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubDependencyGraphLicenseComplianceApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubDependencyGraphLicenseComplianceApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getEnterpriseLicensePolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/license-compliance/policies/policy_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseLicensePolicyResponse.class, "enterprise-license-policy-response.json")));

        final Optional<GitHubEnterpriseLicensePolicyResponse> result =
                call(api -> api.getEnterpriseLicensePolicy("enterprise", "policy_id"));

        assertThat(result).contains(DependencyGraphCatalogFixtures.enterpriseLicensePolicyResponse());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/license-compliance/policies/policy_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/license-compliance/policies/policy_id");
    }

    @Test
    void getEnterpriseLicensePolicy_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/enterprises/enterprise/license-compliance/policies/policy_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubEnterpriseLicensePolicyResponse> result =
                call(api -> api.getEnterpriseLicensePolicy("enterprise", "policy_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/license-compliance/policies/policy_id");
    }

    @Test
    void setEnterpriseLicensePolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT, "/enterprises/enterprise/license-compliance/policies/policy_id", GitHubApiStubSupport.noContent());

        run(api -> api.setEnterpriseLicensePolicy(
                "enterprise", "policy_id", DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem()));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/license-compliance/policies/policy_id");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/license-compliance/policies/policy_id",
                GitHubApiStubSupport.json(DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/license-compliance/policies/policy_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void setEnterpriseLicensePolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/enterprises/enterprise/license-compliance/policies/policy_id", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDependencyGraphLicenseComplianceApi> request = api -> api.setEnterpriseLicensePolicy(
                "enterprise", "policy_id", DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/license-compliance/policies/policy_id");
    }

    @Test
    void checkLicenseComplianceForPackages_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/license-compliance/package-checks",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCheckLicenseComplianceForPackagesResponse.class,
                        "check-license-compliance-for-packages-response.json")));

        final GitHubCheckLicenseComplianceForPackagesResponse result =
                call(api -> api.checkLicenseComplianceForPackages(
                        "owner", "repo", DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload()));

        assertThat(result).isEqualTo(DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesResponse());
        HTTP.verifyRequested(POST, "/repos/owner/repo/license-compliance/package-checks");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/license-compliance/package-checks",
                GitHubApiStubSupport.json(DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/license-compliance/package-checks", "Content-Type", "application/json");
    }

    @Test
    void checkLicenseComplianceForPackages_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/license-compliance/package-checks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependencyGraphLicenseComplianceApi, Object> request =
                api -> api.checkLicenseComplianceForPackages(
                        "owner", "repo", DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/license-compliance/package-checks");
    }
}
