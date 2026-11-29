package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubBillingCostCentersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubBillingCostCentersApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubBillingCostCentersApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAllCostCenters_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/cost-centers",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGetAllCostCenters.class, "get-all-cost-centers.json")));

        final GitHubGetAllCostCenters result = call(api -> api.getAllCostCenters("enterprise"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.getAllCostCenters());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/cost-centers");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/cost-centers", "state");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/cost-centers");
    }

    @Test
    void getAllCostCenters_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/settings/billing/cost-centers", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingCostCentersApi, Object> request = api -> api.getAllCostCenters("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/cost-centers");
    }

    @Test
    void createCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/settings/billing/cost-centers",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCreateCostCenterResponse.class, "create-cost-center-response.json")));

        final GitHubCreateCostCenterResponse result =
                call(api -> api.createCostCenter("enterprise", BillingCatalogFixtures.createCostCenterPayload()));

        assertThat(result).isEqualTo(BillingCatalogFixtures.createCostCenterResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/settings/billing/cost-centers");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/settings/billing/cost-centers",
                GitHubApiStubSupport.json(BillingCatalogFixtures.createCostCenterPayload()));
        HTTP.verifyHeader(
                POST, "/enterprises/enterprise/settings/billing/cost-centers", "Content-Type", "application/json");
    }

    @Test
    void createCostCenter_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/settings/billing/cost-centers", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingCostCentersApi, Object> request =
                api -> api.createCostCenter("enterprise", BillingCatalogFixtures.createCostCenterPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/settings/billing/cost-centers");
    }

    @Test
    void getCostCenterMembership_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/cost-centers/memberships",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubBillingCostCenterMembership.class, "billing-cost-center-membership.json")));

        final GitHubBillingCostCenterMembership result = call(api -> api.getCostCenterMembership(
                "enterprise",
                GitHubGetCostCenterMembershipFilter.of(GitHubGetCostCenterMembershipResourceType.USER, "name")));

        assertThat(result).isEqualTo(BillingCatalogFixtures.billingCostCenterMembership());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/cost-centers/memberships");
        HTTP.verifyQueryParam(
                GET, "/enterprises/enterprise/settings/billing/cost-centers/memberships", "resource_type", "user");
        HTTP.verifyQueryParam(GET, "/enterprises/enterprise/settings/billing/cost-centers/memberships", "name", "name");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/cost-centers/memberships");
    }

    @Test
    void getCostCenterMembership_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/cost-centers/memberships",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingCostCentersApi, Object> request = api -> api.getCostCenterMembership(
                "enterprise",
                GitHubGetCostCenterMembershipFilter.of(GitHubGetCostCenterMembershipResourceType.USER, "name"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/cost-centers/memberships");
    }

    @Test
    void getCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGetCostCenter.class, "get-cost-center.json")));

        final Optional<GitHubGetCostCenter> result = call(api -> api.getCostCenter("enterprise", "cost_center_id"));

        assertThat(result).contains(BillingCatalogFixtures.getCostCenter());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id", "page");
        HTTP.verifyNoQueryParam(
                GET, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id", "per_page");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
    }

    @Test
    void getCostCenter_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubGetCostCenter> result = call(api -> api.getCostCenter("enterprise", "cost_center_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
    }

    @Test
    void updateCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubUpdateCostCenter.class, "update-cost-center.json")));

        final GitHubUpdateCostCenter result = call(api ->
                api.updateCostCenter("enterprise", "cost_center_id", BillingCatalogFixtures.updateCostCenterPayload()));

        assertThat(result).isEqualTo(BillingCatalogFixtures.updateCostCenter());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id",
                GitHubApiStubSupport.json(BillingCatalogFixtures.updateCostCenterPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateCostCenter_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingCostCentersApi, Object> request = api ->
                api.updateCostCenter("enterprise", "cost_center_id", BillingCatalogFixtures.updateCostCenterPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
    }

    @Test
    void deleteCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDeleteCostCenter.class, "delete-cost-center.json")));

        final GitHubDeleteCostCenter result = call(api -> api.deleteCostCenter("enterprise", "cost_center_id"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.deleteCostCenter());
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
    }

    @Test
    void deleteCostCenter_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingCostCentersApi, Object> request =
                api -> api.deleteCostCenter("enterprise", "cost_center_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id");
    }

    @Test
    void addResourceToCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubAddResourceToCostCenterResponse.class, "add-resource-to-cost-center-response.json")));

        final GitHubAddResourceToCostCenterResponse result = call(api -> api.addResourceToCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.addResourceToCostCenterPayload()));

        assertThat(result).isEqualTo(BillingCatalogFixtures.addResourceToCostCenterResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource",
                GitHubApiStubSupport.json(BillingCatalogFixtures.addResourceToCostCenterPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource",
                "Content-Type",
                "application/json");
    }

    @Test
    void addResourceToCostCenter_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingCostCentersApi, Object> request = api -> api.addResourceToCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.addResourceToCostCenterPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource");
    }

    @Test
    void removeResourceFromCostCenter_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRemoveResourceFromCostCenterResponse.class,
                        "remove-resource-from-cost-center-response.json")));

        final GitHubRemoveResourceFromCostCenterResponse result = call(api -> api.removeResourceFromCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.removeResourceFromCostCenterPayload()));

        assertThat(result).isEqualTo(BillingCatalogFixtures.removeResourceFromCostCenterResponse());
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource");
        HTTP.verifyBody(
                DELETE,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource",
                GitHubApiStubSupport.json(BillingCatalogFixtures.removeResourceFromCostCenterPayload()));
        HTTP.verifyHeader(
                DELETE,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeResourceFromCostCenter_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingCostCentersApi, Object> request = api -> api.removeResourceFromCostCenter(
                "enterprise", "cost_center_id", BillingCatalogFixtures.removeResourceFromCostCenterPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/settings/billing/cost-centers/cost_center_id/resource");
    }
}
