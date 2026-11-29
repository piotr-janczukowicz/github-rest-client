package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubEnterpriseAdminOrgsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminOrgsApi api() {
        return new GitHubEnterpriseAdminOrgsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminOrgsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrgsApi otherFlavor =
                new GitHubEnterpriseAdminOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.createOrg(EnterpriseAdminCatalogFixtures.createOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrgsApi otherFlavor =
                new GitHubEnterpriseAdminOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.createOrg(EnterpriseAdminCatalogFixtures.createOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")));

        final GitHubOrganizationSimple result = api().createOrg(EnterpriseAdminCatalogFixtures.createOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /admin/organizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"login\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createOrg(EnterpriseAdminCatalogFixtures.createOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOrg(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrgName_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrgsApi otherFlavor =
                new GitHubEnterpriseAdminOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateOrgName("org", EnterpriseAdminCatalogFixtures.updateOrgNamePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateOrgName_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrgsApi otherFlavor =
                new GitHubEnterpriseAdminOrgsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateOrgName("org", EnterpriseAdminCatalogFixtures.updateOrgNamePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateOrgName_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubUpdateOrgName.class, "update-org-name.json")));

        final GitHubUpdateOrgName result =
                api().updateOrgName("org", EnterpriseAdminCatalogFixtures.updateOrgNamePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.updateOrgName());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /admin/organizations/org");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"login\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrgName_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateOrgName("org", EnterpriseAdminCatalogFixtures.updateOrgNamePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrgName_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminOrgsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrgName("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrgName_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminOrgsApi api = api();
        final GitHubUpdateOrgNamePayload payload = EnterpriseAdminCatalogFixtures.updateOrgNamePayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrgName(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
