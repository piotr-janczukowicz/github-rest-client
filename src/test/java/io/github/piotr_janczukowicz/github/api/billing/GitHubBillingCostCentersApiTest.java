package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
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
class GitHubBillingCostCentersApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubBillingCostCentersApi api() {
        return new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubBillingCostCentersApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAllCostCenters_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAllCostCenters("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAllCostCenters_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAllCostCenters("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAllCostCenters_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubGetAllCostCenters.class, "get-all-cost-centers.json")));

        final GitHubGetAllCostCenters result = api().getAllCostCenters("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.getAllCostCenters());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/cost-centers");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAllCostCenters_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAllCostCenters("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getAllCostCenters_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubGetAllCostCenters.class, "get-all-cost-centers.json")));

        api().getAllCostCenters("enterprise", BillingCatalogFixtures.getAllCostCentersFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("state", "active");
    }

    @Test
    void getAllCostCenters_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllCostCenters("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllCostCenters_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllCostCenters(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCostCenter_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createCostCenter("enterprise", BillingCatalogFixtures.createCostCenterPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createCostCenter_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createCostCenter("enterprise", BillingCatalogFixtures.createCostCenterPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCreateCostCenterResponse.class, "create-cost-center-response.json")));

        final GitHubCreateCostCenterResponse result =
                api().createCostCenter("enterprise", BillingCatalogFixtures.createCostCenterPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.createCostCenterResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/settings/billing/cost-centers");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCostCenter_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createCostCenter("enterprise", BillingCatalogFixtures.createCostCenterPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createCostCenter_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCostCenter("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCostCenter_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingCostCentersApi api = api();
        final GitHubCreateCostCenterPayload payload = BillingCatalogFixtures.createCostCenterPayload();

        final Throwable thrown = catchThrowable(() -> api.createCostCenter(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCostCenterMembership_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCostCenterMembership(
                "enterprise",
                GitHubGetCostCenterMembershipFilter.of(GitHubGetCostCenterMembershipResourceType.USER, "name")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCostCenterMembership_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCostCenterMembership(
                "enterprise",
                GitHubGetCostCenterMembershipFilter.of(GitHubGetCostCenterMembershipResourceType.USER, "name")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCostCenterMembership_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingCostCenterMembership.class, "billing-cost-center-membership.json")));

        final GitHubBillingCostCenterMembership result = api().getCostCenterMembership(
                        "enterprise",
                        GitHubGetCostCenterMembershipFilter.of(GitHubGetCostCenterMembershipResourceType.USER, "name"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.billingCostCenterMembership());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/cost-centers/memberships");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("resource_type", "user");
        });
    }

    @Test
    void getCostCenterMembership_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getCostCenterMembership(
                        "enterprise",
                        GitHubGetCostCenterMembershipFilter.of(
                                GitHubGetCostCenterMembershipResourceType.USER, "name")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getCostCenterMembership_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBillingCostCenterMembership.class, "billing-cost-center-membership.json")));

        api().getCostCenterMembership("enterprise", BillingCatalogFixtures.getCostCenterMembershipFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("resource_type", "user");
    }

    @Test
    void getCostCenterMembership_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCostCenterMembership("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCostCenterMembership_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingCostCentersApi api = api();
        final GitHubGetCostCenterMembershipFilter filter =
                GitHubGetCostCenterMembershipFilter.of(GitHubGetCostCenterMembershipResourceType.USER, "name");

        final Throwable thrown = catchThrowable(() -> api.getCostCenterMembership(value, filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCostCenter_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCostCenter("enterprise", "cost_center_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCostCenter_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCostCenter("enterprise", "cost_center_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetCostCenter.class, "get-cost-center.json")));

        final Optional<GitHubGetCostCenter> result = api().getCostCenter("enterprise", "cost_center_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BillingCatalogFixtures.getCostCenter());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCostCenter_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetCostCenter> result = api().getCostCenter("enterprise", "cost_center_id");

        assertThat(result).isEmpty();
    }

    @Test
    void getCostCenter_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetCostCenter.class, "get-cost-center.json")));

        api().getCostCenter("enterprise", "cost_center_id", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getCostCenter_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCostCenter("enterprise", "cost_center_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCostCenter_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubBillingCostCentersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getCostCenter("enterprise", "cost_center_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCostCenter_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCostCenter(value, "cost_center_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCostCenter_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.updateCostCenterPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateCostCenter_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.updateCostCenterPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUpdateCostCenter.class, "update-cost-center.json")));

        final GitHubUpdateCostCenter result = api().updateCostCenter(
                        "enterprise", "cost_center_id", BillingCatalogFixtures.updateCostCenterPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.updateCostCenter());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCostCenter_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCostCenter(
                        "enterprise", "cost_center_id", BillingCatalogFixtures.updateCostCenterPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateCostCenter_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCostCenter("enterprise", "cost_center_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCostCenter_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingCostCentersApi api = api();
        final GitHubUpdateCostCenterPayload payload = BillingCatalogFixtures.updateCostCenterPayload();

        final Throwable thrown = catchThrowable(() -> api.updateCostCenter(value, "cost_center_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCostCenter_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCostCenter("enterprise", "cost_center_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCostCenter_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCostCenter("enterprise", "cost_center_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubDeleteCostCenter.class, "delete-cost-center.json")));

        final GitHubDeleteCostCenter result = api().deleteCostCenter("enterprise", "cost_center_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.deleteCostCenter());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCostCenter_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCostCenter("enterprise", "cost_center_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCostCenter_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCostCenter(value, "cost_center_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addResourceToCostCenter_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addResourceToCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.addResourceToCostCenterPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addResourceToCostCenter_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addResourceToCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.addResourceToCostCenterPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addResourceToCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubAddResourceToCostCenterResponse.class,
                                "add-resource-to-cost-center-response.json")));

        final GitHubAddResourceToCostCenterResponse result = api().addResourceToCostCenter(
                        "enterprise", "cost_center_id", BillingCatalogFixtures.addResourceToCostCenterPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.addResourceToCostCenterResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"users\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addResourceToCostCenter_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addResourceToCostCenter(
                        "enterprise", "cost_center_id", BillingCatalogFixtures.addResourceToCostCenterPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addResourceToCostCenter_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addResourceToCostCenter("enterprise", "cost_center_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addResourceToCostCenter_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingCostCentersApi api = api();
        final GitHubAddResourceToCostCenterPayload payload = BillingCatalogFixtures.addResourceToCostCenterPayload();

        final Throwable thrown = catchThrowable(() -> api.addResourceToCostCenter(value, "cost_center_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeResourceFromCostCenter_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeResourceFromCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.removeResourceFromCostCenterPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeResourceFromCostCenter_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingCostCentersApi otherFlavor =
                new GitHubBillingCostCentersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeResourceFromCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.removeResourceFromCostCenterPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeResourceFromCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRemoveResourceFromCostCenterResponse.class,
                                "remove-resource-from-cost-center-response.json")));

        final GitHubRemoveResourceFromCostCenterResponse result = api().removeResourceFromCostCenter(
                        "enterprise", "cost_center_id", BillingCatalogFixtures.removeResourceFromCostCenterPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.removeResourceFromCostCenterResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"users\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void removeResourceFromCostCenter_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeResourceFromCostCenter(
                        "enterprise", "cost_center_id", BillingCatalogFixtures.removeResourceFromCostCenterPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void removeResourceFromCostCenter_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBillingCostCentersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeResourceFromCostCenter("enterprise", "cost_center_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeResourceFromCostCenter_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingCostCentersApi api = api();
        final GitHubRemoveResourceFromCostCenterPayload payload =
                BillingCatalogFixtures.removeResourceFromCostCenterPayload();

        final Throwable thrown =
                catchThrowable(() -> api.removeResourceFromCostCenter(value, "cost_center_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
