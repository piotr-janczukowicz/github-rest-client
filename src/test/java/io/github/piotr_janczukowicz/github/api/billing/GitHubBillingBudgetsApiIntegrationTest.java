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
class GitHubBillingBudgetsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubBillingBudgetsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubBillingBudgetsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAllBudgetsOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/organizations/org/settings/billing/budgets",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        final GitHubGetAllBudgets result = call(api -> api.getAllBudgetsOrg("org"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.getAllBudgets());
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/budgets");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/budgets", "page");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/budgets", "per_page");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/budgets", "scope");
        HTTP.verifyNoQueryParam(GET, "/organizations/org/settings/billing/budgets", "user");
        HTTP.verifyAbsentBody(GET, "/organizations/org/settings/billing/budgets");
    }

    @Test
    void getAllBudgetsOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/organizations/org/settings/billing/budgets", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingBudgetsApi, Object> request = api -> api.getAllBudgetsOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/budgets");
    }

    @Test
    void createOrganizationBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/organizations/org/settings/billing/budgets",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCreateBudget.class, "create-budget.json")));

        final GitHubCreateBudget result = call(
                api -> api.createOrganizationBudget("org", BillingCatalogFixtures.createOrganizationBudgetPayload()));

        assertThat(result).isEqualTo(BillingCatalogFixtures.createBudget());
        HTTP.verifyRequested(POST, "/organizations/org/settings/billing/budgets");
        HTTP.verifyBody(
                POST,
                "/organizations/org/settings/billing/budgets",
                GitHubApiStubSupport.json(BillingCatalogFixtures.createOrganizationBudgetPayload()));
        HTTP.verifyHeader(POST, "/organizations/org/settings/billing/budgets", "Content-Type", "application/json");
    }

    @Test
    void createOrganizationBudget_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/organizations/org/settings/billing/budgets", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingBudgetsApi, Object> request =
                api -> api.createOrganizationBudget("org", BillingCatalogFixtures.createOrganizationBudgetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/organizations/org/settings/billing/budgets");
    }

    @Test
    void createOrganizationBudgetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/organizations/org/settings/billing/budgets",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCreateBudget.class, "create-budget.json")));

        final GitHubCreateBudget result = call(api -> api.createOrganizationBudget("org"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.createBudget());
        HTTP.verifyRequested(POST, "/organizations/org/settings/billing/budgets");
        HTTP.verifyAbsentBody(POST, "/organizations/org/settings/billing/budgets");
    }

    @Test
    void createOrganizationBudgetWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/organizations/org/settings/billing/budgets", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingBudgetsApi, Object> request = api -> api.createOrganizationBudget("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/organizations/org/settings/billing/budgets");
    }

    @Test
    void getBudgetOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/organizations/org/settings/billing/budgets/budget_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGetBudget.class, "get-budget.json")));

        final Optional<GitHubGetBudget> result = call(api -> api.getBudgetOrg("org", "budget_id"));

        assertThat(result).contains(BillingCatalogFixtures.getBudget());
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/budgets/budget_id");
        HTTP.verifyAbsentBody(GET, "/organizations/org/settings/billing/budgets/budget_id");
    }

    @Test
    void getBudgetOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/organizations/org/settings/billing/budgets/budget_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetBudget> result = call(api -> api.getBudgetOrg("org", "budget_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/organizations/org/settings/billing/budgets/budget_id");
    }

    @Test
    void updateBudgetOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/organizations/org/settings/billing/budgets/budget_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubUpdateBudget.class, "update-budget.json")));

        final GitHubUpdateBudget result =
                call(api -> api.updateBudgetOrg("org", "budget_id", BillingCatalogFixtures.updateBudgetOrgPayload()));

        assertThat(result).isEqualTo(BillingCatalogFixtures.updateBudget());
        HTTP.verifyRequested(PATCH, "/organizations/org/settings/billing/budgets/budget_id");
        HTTP.verifyBody(
                PATCH,
                "/organizations/org/settings/billing/budgets/budget_id",
                GitHubApiStubSupport.json(BillingCatalogFixtures.updateBudgetOrgPayload()));
        HTTP.verifyHeader(
                PATCH, "/organizations/org/settings/billing/budgets/budget_id", "Content-Type", "application/json");
    }

    @Test
    void updateBudgetOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/organizations/org/settings/billing/budgets/budget_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingBudgetsApi, Object> request =
                api -> api.updateBudgetOrg("org", "budget_id", BillingCatalogFixtures.updateBudgetOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/organizations/org/settings/billing/budgets/budget_id");
    }

    @Test
    void deleteBudgetOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/organizations/org/settings/billing/budgets/budget_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubDeleteBudget.class, "delete-budget.json")));

        final GitHubDeleteBudget result = call(api -> api.deleteBudgetOrg("org", "budget_id"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.deleteBudget());
        HTTP.verifyRequested(DELETE, "/organizations/org/settings/billing/budgets/budget_id");
        HTTP.verifyAbsentBody(DELETE, "/organizations/org/settings/billing/budgets/budget_id");
    }

    @Test
    void deleteBudgetOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/organizations/org/settings/billing/budgets/budget_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingBudgetsApi, Object> request = api -> api.deleteBudgetOrg("org", "budget_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/organizations/org/settings/billing/budgets/budget_id");
    }

    @Test
    void getAllBudgets_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/budgets",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        final GitHubGetAllBudgets result = call(api -> api.getAllBudgets("enterprise"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.getAllBudgets());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/budgets");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/budgets", "page");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/budgets", "per_page");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/budgets", "scope");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/budgets", "user");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/budgets");
    }

    @Test
    void getAllBudgets_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/settings/billing/budgets", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingBudgetsApi, Object> request = api -> api.getAllBudgets("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/budgets");
    }

    @Test
    void createBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/settings/billing/budgets",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCreateBudget.class, "create-budget.json")));

        final GitHubCreateBudget result =
                call(api -> api.createBudget("enterprise", BillingCatalogFixtures.createBudgetPayload()));

        assertThat(result).isEqualTo(BillingCatalogFixtures.createBudget());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/settings/billing/budgets");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/settings/billing/budgets",
                GitHubApiStubSupport.json(BillingCatalogFixtures.createBudgetPayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/settings/billing/budgets", "Content-Type", "application/json");
    }

    @Test
    void createBudget_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/settings/billing/budgets", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingBudgetsApi, Object> request =
                api -> api.createBudget("enterprise", BillingCatalogFixtures.createBudgetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/settings/billing/budgets");
    }

    @Test
    void getBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/budgets/budget_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGetBudget.class, "get-budget.json")));

        final Optional<GitHubGetBudget> result = call(api -> api.getBudget("enterprise", "budget_id"));

        assertThat(result).contains(BillingCatalogFixtures.getBudget());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/budgets/budget_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/budgets/budget_id");
    }

    @Test
    void getBudget_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/settings/billing/budgets/budget_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetBudget> result = call(api -> api.getBudget("enterprise", "budget_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/budgets/budget_id");
    }

    @Test
    void updateBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/settings/billing/budgets/budget_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubUpdateBudget.class, "update-budget.json")));

        final GitHubUpdateBudget result =
                call(api -> api.updateBudget("enterprise", "budget_id", BillingCatalogFixtures.updateBudgetPayload()));

        assertThat(result).isEqualTo(BillingCatalogFixtures.updateBudget());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/settings/billing/budgets/budget_id");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/settings/billing/budgets/budget_id",
                GitHubApiStubSupport.json(BillingCatalogFixtures.updateBudgetPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/settings/billing/budgets/budget_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateBudget_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/settings/billing/budgets/budget_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingBudgetsApi, Object> request =
                api -> api.updateBudget("enterprise", "budget_id", BillingCatalogFixtures.updateBudgetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/settings/billing/budgets/budget_id");
    }

    @Test
    void deleteBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/settings/billing/budgets/budget_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubDeleteBudget.class, "delete-budget.json")));

        final GitHubDeleteBudget result = call(api -> api.deleteBudget("enterprise", "budget_id"));

        assertThat(result).isEqualTo(BillingCatalogFixtures.deleteBudget());
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/settings/billing/budgets/budget_id");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/settings/billing/budgets/budget_id");
    }

    @Test
    void deleteBudget_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/enterprises/enterprise/settings/billing/budgets/budget_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubBillingBudgetsApi, Object> request = api -> api.deleteBudget("enterprise", "budget_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/settings/billing/budgets/budget_id");
    }

    @Test
    void getBudgetUserStates_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGetBudgetUserStates.class, "get-budget-user-states.json")));

        final Optional<GitHubGetBudgetUserStates> result =
                call(api -> api.getBudgetUserStates("enterprise", "budget_id"));

        assertThat(result).contains(BillingCatalogFixtures.getBudgetUserStates());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states", "page");
        HTTP.verifyNoQueryParam(
                GET, "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states", "per_page");
        HTTP.verifyNoQueryParam(
                GET, "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states", "sort_order");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states", "user");
        HTTP.verifyNoQueryParam(
                GET, "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states", "threshold_lower_bound");
        HTTP.verifyNoQueryParam(
                GET, "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states", "threshold_upper_bound");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states");
    }

    @Test
    void getBudgetUserStates_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubGetBudgetUserStates> result =
                call(api -> api.getBudgetUserStates("enterprise", "budget_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/budgets/budget_id/user-states");
    }
}
