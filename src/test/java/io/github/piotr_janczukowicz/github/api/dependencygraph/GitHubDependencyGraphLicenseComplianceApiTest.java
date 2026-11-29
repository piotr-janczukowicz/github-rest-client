package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubDependencyGraphLicenseComplianceApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDependencyGraphLicenseComplianceApi api() {
        return new GitHubDependencyGraphLicenseComplianceApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDependencyGraphLicenseComplianceApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getEnterpriseLicensePolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependencyGraphLicenseComplianceApi otherFlavor = new GitHubDependencyGraphLicenseComplianceApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseLicensePolicy("enterprise", "policy_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseLicensePolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependencyGraphLicenseComplianceApi otherFlavor = new GitHubDependencyGraphLicenseComplianceApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseLicensePolicy("enterprise", "policy_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseLicensePolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseLicensePolicyResponse.class,
                                "enterprise-license-policy-response.json")));

        final Optional<GitHubEnterpriseLicensePolicyResponse> result =
                api().getEnterpriseLicensePolicy("enterprise", "policy_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DependencyGraphCatalogFixtures.enterpriseLicensePolicyResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/license-compliance/policies/policy_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseLicensePolicy_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubEnterpriseLicensePolicyResponse> result =
                api().getEnterpriseLicensePolicy("enterprise", "policy_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseLicensePolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependencyGraphLicenseComplianceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseLicensePolicy(value, "policy_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setEnterpriseLicensePolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependencyGraphLicenseComplianceApi otherFlavor = new GitHubDependencyGraphLicenseComplianceApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setEnterpriseLicensePolicy(
                "enterprise", "policy_id", DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setEnterpriseLicensePolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependencyGraphLicenseComplianceApi otherFlavor = new GitHubDependencyGraphLicenseComplianceApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setEnterpriseLicensePolicy(
                "enterprise", "policy_id", DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setEnterpriseLicensePolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setEnterpriseLicensePolicy(
                        "enterprise", "policy_id", DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/license-compliance/policies/policy_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"licenses\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setEnterpriseLicensePolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setEnterpriseLicensePolicy(
                        "enterprise", "policy_id", DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setEnterpriseLicensePolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependencyGraphLicenseComplianceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setEnterpriseLicensePolicy("enterprise", "policy_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setEnterpriseLicensePolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependencyGraphLicenseComplianceApi api = api();
        final GitHubEnterpriseLicensePolicyItem payload = DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem();

        final Throwable thrown = catchThrowable(() -> api.setEnterpriseLicensePolicy(value, "policy_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkLicenseComplianceForPackages_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependencyGraphLicenseComplianceApi otherFlavor = new GitHubDependencyGraphLicenseComplianceApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.checkLicenseComplianceForPackages(
                "owner", "repo", DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void checkLicenseComplianceForPackages_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependencyGraphLicenseComplianceApi otherFlavor = new GitHubDependencyGraphLicenseComplianceApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.checkLicenseComplianceForPackages(
                "owner", "repo", DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void checkLicenseComplianceForPackages_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCheckLicenseComplianceForPackagesResponse.class,
                                "check-license-compliance-for-packages-response.json")));

        final GitHubCheckLicenseComplianceForPackagesResponse result = api().checkLicenseComplianceForPackages(
                        "owner", "repo", DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/license-compliance/package-checks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"purls\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void checkLicenseComplianceForPackages_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().checkLicenseComplianceForPackages(
                        "owner", "repo", DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void checkLicenseComplianceForPackages_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependencyGraphLicenseComplianceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkLicenseComplianceForPackages("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkLicenseComplianceForPackages_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependencyGraphLicenseComplianceApi api = api();
        final GitHubCheckLicenseComplianceForPackagesPayload payload =
                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload();

        final Throwable thrown = catchThrowable(() -> api.checkLicenseComplianceForPackages(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
