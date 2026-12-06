package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubStartIndexRequest;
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
class GitHubEnterpriseAdminScimApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminScimApi api() {
        return new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminScimApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listProvisionedGroupsEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listProvisionedGroupsEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubScimEnterpriseGroupList.class, "scim-enterprise-group-list.json")));

        final GitHubPage<GitHubScimEnterpriseGroupResponse> page = api().listProvisionedGroupsEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupList()
                            .resources());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Groups");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "1");
        });
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubScimEnterpriseGroupList.class, "scim-enterprise-group-list.json")));

        final GitHubPage<GitHubScimEnterpriseGroupResponse> page = api().listProvisionedGroupsEnterprise(
                        "enterprise", EnterpriseAdminCatalogFixtures.listProvisionedGroupsEnterpriseFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupList()
                            .resources());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Groups");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "1");
            softly.assertThat(request.uri()).hasParameter("filter", "filter");
        });
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubScimEnterpriseGroupList.class, "scim-enterprise-group-list.json")));

        final GitHubPage<GitHubScimEnterpriseGroupResponse> page =
                api().listProvisionedGroupsEnterprise("enterprise", GitHubStartIndexRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupList()
                            .resources());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Groups");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "2");
        });
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubScimEnterpriseGroupList.class, "scim-enterprise-group-list.json")));

        final GitHubPage<GitHubScimEnterpriseGroupResponse> page = api().listProvisionedGroupsEnterprise(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.listProvisionedGroupsEnterpriseFilter(),
                        GitHubStartIndexRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupList()
                            .resources());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Groups");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "2");
            softly.assertThat(request.uri()).hasParameter("filter", "filter");
        });
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listProvisionedGroupsEnterprise("enterprise", (GitHubListProvisionedGroupsEnterpriseFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listProvisionedGroupsEnterprise("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProvisionedGroupsEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listProvisionedGroupsEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listProvisionedGroupsEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProvisionedGroupsEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void provisionEnterpriseGroup_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.provisionEnterpriseGroup(
                "enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void provisionEnterpriseGroup_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.provisionEnterpriseGroup(
                "enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void provisionEnterpriseGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubScimEnterpriseGroupResponse.class, "scim-enterprise-group-response.json")));

        final GitHubScimEnterpriseGroupResponse result =
                api().provisionEnterpriseGroup("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /scim/v2/enterprises/enterprise/Groups");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"schemas\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void provisionEnterpriseGroup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().provisionEnterpriseGroup("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void provisionEnterpriseGroup_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.provisionEnterpriseGroup("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void provisionEnterpriseGroup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();
        final GitHubScimEnterpriseGroup payload = EnterpriseAdminCatalogFixtures.scimEnterpriseGroup();

        final Throwable thrown = catchThrowable(() -> api.provisionEnterpriseGroup(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getProvisioningInformationForEnterpriseGroup_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getProvisioningInformationForEnterpriseGroup("enterprise", "scim_group_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getProvisioningInformationForEnterpriseGroup_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getProvisioningInformationForEnterpriseGroup("enterprise", "scim_group_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getProvisioningInformationForEnterpriseGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubScimEnterpriseGroupResponse.class, "scim-enterprise-group-response.json")));

        final Optional<GitHubScimEnterpriseGroupResponse> result =
                api().getProvisioningInformationForEnterpriseGroup("enterprise", "scim_group_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Groups/scim_group_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void getProvisioningInformationForEnterpriseGroup_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubScimEnterpriseGroupResponse> result =
                api().getProvisioningInformationForEnterpriseGroup("enterprise", "scim_group_id");

        assertThat(result).isEmpty();
    }

    @Test
    void getProvisioningInformationForEnterpriseGroup_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubScimEnterpriseGroupResponse.class, "scim-enterprise-group-response.json")));

        api().getProvisioningInformationForEnterpriseGroup(
                        "enterprise",
                        "scim_group_id",
                        EnterpriseAdminCatalogFixtures.getProvisioningInformationForEnterpriseGroupFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("excludedAttributes", "members");
    }

    @Test
    void getProvisioningInformationForEnterpriseGroup_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getProvisioningInformationForEnterpriseGroup("enterprise", "scim_group_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getProvisioningInformationForEnterpriseGroup_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getProvisioningInformationForEnterpriseGroup(value, "scim_group_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setInformationForProvisionedEnterpriseGroup_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setInformationForProvisionedEnterpriseGroup(
                "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setInformationForProvisionedEnterpriseGroup_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setInformationForProvisionedEnterpriseGroup(
                "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setInformationForProvisionedEnterpriseGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubScimEnterpriseGroupResponse.class, "scim-enterprise-group-response.json")));

        final GitHubScimEnterpriseGroupResponse result = api().setInformationForProvisionedEnterpriseGroup(
                        "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /scim/v2/enterprises/enterprise/Groups/scim_group_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"schemas\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void setInformationForProvisionedEnterpriseGroup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setInformationForProvisionedEnterpriseGroup(
                        "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.scimEnterpriseGroup()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setInformationForProvisionedEnterpriseGroup_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.setInformationForProvisionedEnterpriseGroup("enterprise", "scim_group_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setInformationForProvisionedEnterpriseGroup_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();
        final GitHubScimEnterpriseGroup payload = EnterpriseAdminCatalogFixtures.scimEnterpriseGroup();

        final Throwable thrown =
                catchThrowable(() -> api.setInformationForProvisionedEnterpriseGroup(value, "scim_group_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAttributeForEnterpriseGroup_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAttributeForEnterpriseGroup(
                "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.patchSchema()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateAttributeForEnterpriseGroup_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAttributeForEnterpriseGroup(
                "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.patchSchema()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateAttributeForEnterpriseGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubScimEnterpriseGroupResponse.class, "scim-enterprise-group-response.json")));

        final Optional<GitHubScimEnterpriseGroupResponse> result = api().updateAttributeForEnterpriseGroup(
                        "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.patchSchema());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /scim/v2/enterprises/enterprise/Groups/scim_group_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"Operations\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void updateAttributeForEnterpriseGroup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAttributeForEnterpriseGroup(
                        "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.patchSchema()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAttributeForEnterpriseGroup_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubScimEnterpriseGroupResponse> result = api().updateAttributeForEnterpriseGroup(
                        "enterprise", "scim_group_id", EnterpriseAdminCatalogFixtures.patchSchema());

        assertThat(result).isEmpty();
    }

    @Test
    void updateAttributeForEnterpriseGroup_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateAttributeForEnterpriseGroup("enterprise", "scim_group_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateAttributeForEnterpriseGroup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();
        final GitHubPatchSchema payload = EnterpriseAdminCatalogFixtures.patchSchema();

        final Throwable thrown =
                catchThrowable(() -> api.updateAttributeForEnterpriseGroup(value, "scim_group_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteScimGroupFromEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteScimGroupFromEnterprise("enterprise", "scim_group_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteScimGroupFromEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteScimGroupFromEnterprise("enterprise", "scim_group_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteScimGroupFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteScimGroupFromEnterprise("enterprise", "scim_group_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /scim/v2/enterprises/enterprise/Groups/scim_group_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteScimGroupFromEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteScimGroupFromEnterprise("enterprise", "scim_group_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteScimGroupFromEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteScimGroupFromEnterprise(value, "scim_group_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listProvisionedIdentitiesEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listProvisionedIdentitiesEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubScimEnterpriseUserList.class, "scim-enterprise-user-list.json")));

        final GitHubPage<GitHubScimEnterpriseUserResponse> page =
                api().listProvisionedIdentitiesEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.scimEnterpriseUserList()
                            .resources());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Users");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "1");
        });
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubScimEnterpriseUserList.class, "scim-enterprise-user-list.json")));

        final GitHubPage<GitHubScimEnterpriseUserResponse> page = api().listProvisionedIdentitiesEnterprise(
                        "enterprise", EnterpriseAdminCatalogFixtures.listProvisionedIdentitiesEnterpriseFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.scimEnterpriseUserList()
                            .resources());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Users");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "1");
            softly.assertThat(request.uri()).hasParameter("filter", "filter");
        });
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubScimEnterpriseUserList.class, "scim-enterprise-user-list.json")));

        final GitHubPage<GitHubScimEnterpriseUserResponse> page =
                api().listProvisionedIdentitiesEnterprise("enterprise", GitHubStartIndexRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.scimEnterpriseUserList()
                            .resources());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Users");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "2");
        });
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubScimEnterpriseUserList.class, "scim-enterprise-user-list.json")));

        final GitHubPage<GitHubScimEnterpriseUserResponse> page = api().listProvisionedIdentitiesEnterprise(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.listProvisionedIdentitiesEnterpriseFilter(),
                        GitHubStartIndexRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.scimEnterpriseUserList()
                            .resources());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Users");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
            softly.assertThat(request.uri()).hasParameter("startIndex", "2");
            softly.assertThat(request.uri()).hasParameter("filter", "filter");
        });
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProvisionedIdentitiesEnterprise(
                "enterprise", (GitHubListProvisionedIdentitiesEnterpriseFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listProvisionedIdentitiesEnterprise("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProvisionedIdentitiesEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listProvisionedIdentitiesEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listProvisionedIdentitiesEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProvisionedIdentitiesEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void provisionEnterpriseUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.provisionEnterpriseUser("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void provisionEnterpriseUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.provisionEnterpriseUser("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void provisionEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubScimEnterpriseUserResponse.class, "scim-enterprise-user-response.json")));

        final GitHubScimEnterpriseUserResponse result =
                api().provisionEnterpriseUser("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseUser());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /scim/v2/enterprises/enterprise/Users");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"schemas\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void provisionEnterpriseUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().provisionEnterpriseUser("enterprise", EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void provisionEnterpriseUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.provisionEnterpriseUser("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void provisionEnterpriseUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();
        final GitHubScimEnterpriseUser payload = EnterpriseAdminCatalogFixtures.scimEnterpriseUser();

        final Throwable thrown = catchThrowable(() -> api.provisionEnterpriseUser(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getProvisioningInformationForEnterpriseUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getProvisioningInformationForEnterpriseUser("enterprise", "scim_user_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getProvisioningInformationForEnterpriseUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getProvisioningInformationForEnterpriseUser("enterprise", "scim_user_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getProvisioningInformationForEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubScimEnterpriseUserResponse.class, "scim-enterprise-user-response.json")));

        final Optional<GitHubScimEnterpriseUserResponse> result =
                api().getProvisioningInformationForEnterpriseUser("enterprise", "scim_user_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /scim/v2/enterprises/enterprise/Users/scim_user_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void getProvisioningInformationForEnterpriseUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubScimEnterpriseUserResponse> result =
                api().getProvisioningInformationForEnterpriseUser("enterprise", "scim_user_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getProvisioningInformationForEnterpriseUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getProvisioningInformationForEnterpriseUser(value, "scim_user_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setInformationForProvisionedEnterpriseUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setInformationForProvisionedEnterpriseUser(
                "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setInformationForProvisionedEnterpriseUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setInformationForProvisionedEnterpriseUser(
                "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setInformationForProvisionedEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubScimEnterpriseUserResponse.class, "scim-enterprise-user-response.json")));

        final GitHubScimEnterpriseUserResponse result = api().setInformationForProvisionedEnterpriseUser(
                        "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.scimEnterpriseUser());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /scim/v2/enterprises/enterprise/Users/scim_user_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"schemas\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void setInformationForProvisionedEnterpriseUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setInformationForProvisionedEnterpriseUser(
                        "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.scimEnterpriseUser()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setInformationForProvisionedEnterpriseUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.setInformationForProvisionedEnterpriseUser("enterprise", "scim_user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setInformationForProvisionedEnterpriseUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();
        final GitHubScimEnterpriseUser payload = EnterpriseAdminCatalogFixtures.scimEnterpriseUser();

        final Throwable thrown =
                catchThrowable(() -> api.setInformationForProvisionedEnterpriseUser(value, "scim_user_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAttributeForEnterpriseUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAttributeForEnterpriseUser(
                "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.patchSchema()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateAttributeForEnterpriseUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAttributeForEnterpriseUser(
                "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.patchSchema()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateAttributeForEnterpriseUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubScimEnterpriseUserResponse.class, "scim-enterprise-user-response.json")));

        final GitHubScimEnterpriseUserResponse result = api().updateAttributeForEnterpriseUser(
                        "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.patchSchema());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /scim/v2/enterprises/enterprise/Users/scim_user_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"Operations\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("application/scim+json");
        });
    }

    @Test
    void updateAttributeForEnterpriseUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAttributeForEnterpriseUser(
                        "enterprise", "scim_user_id", EnterpriseAdminCatalogFixtures.patchSchema()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAttributeForEnterpriseUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateAttributeForEnterpriseUser("enterprise", "scim_user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateAttributeForEnterpriseUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();
        final GitHubPatchSchema payload = EnterpriseAdminCatalogFixtures.patchSchema();

        final Throwable thrown =
                catchThrowable(() -> api.updateAttributeForEnterpriseUser(value, "scim_user_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteUserFromEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteUserFromEnterprise("enterprise", "scim_user_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteUserFromEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminScimApi otherFlavor =
                new GitHubEnterpriseAdminScimApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteUserFromEnterprise("enterprise", "scim_user_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteUserFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteUserFromEnterprise("enterprise", "scim_user_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /scim/v2/enterprises/enterprise/Users/scim_user_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteUserFromEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteUserFromEnterprise("enterprise", "scim_user_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteUserFromEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminScimApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteUserFromEnterprise(value, "scim_user_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
