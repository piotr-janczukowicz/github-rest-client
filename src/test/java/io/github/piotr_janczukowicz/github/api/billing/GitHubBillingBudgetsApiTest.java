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
class GitHubBillingBudgetsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubBillingBudgetsApi api() {
        return new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubBillingBudgetsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAllBudgetsOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAllBudgetsOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAllBudgetsOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAllBudgetsOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAllBudgetsOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        final GitHubGetAllBudgets result = api().getAllBudgetsOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.getAllBudgets());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /organizations/org/settings/billing/budgets");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAllBudgetsOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAllBudgetsOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getAllBudgetsOrg_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        api().getAllBudgetsOrg("org", BillingCatalogFixtures.getAllBudgetsOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("scope", "enterprise");
    }

    @Test
    void getAllBudgetsOrg_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        api().getAllBudgetsOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getAllBudgetsOrg_shouldSendThePageRequest_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        api().getAllBudgetsOrg("org", BillingCatalogFixtures.getAllBudgetsOrgFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getAllBudgetsOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllBudgetsOrg("org", (GitHubGetAllBudgetsOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllBudgetsOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllBudgetsOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllBudgetsOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubBillingBudgetsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getAllBudgetsOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllBudgetsOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllBudgetsOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrganizationBudget_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createOrganizationBudget("org", BillingCatalogFixtures.createOrganizationBudgetPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrganizationBudget_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createOrganizationBudget("org", BillingCatalogFixtures.createOrganizationBudgetPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrganizationBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCreateBudget.class, "create-budget.json")));

        final GitHubCreateBudget result =
                api().createOrganizationBudget("org", BillingCatalogFixtures.createOrganizationBudgetPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.createBudget());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /organizations/org/settings/billing/budgets");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"budget_amount\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrganizationBudget_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createOrganizationBudget("org", BillingCatalogFixtures.createOrganizationBudgetPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrganizationBudget_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOrganizationBudget("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrganizationBudget_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();
        final GitHubCreateOrganizationBudgetPayload payload = BillingCatalogFixtures.createOrganizationBudgetPayload();

        final Throwable thrown = catchThrowable(() -> api.createOrganizationBudget(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrganizationBudgetWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrganizationBudget("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrganizationBudgetWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrganizationBudget("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrganizationBudgetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCreateBudget.class, "create-budget.json")));

        final GitHubCreateBudget result = api().createOrganizationBudget("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.createBudget());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /organizations/org/settings/billing/budgets");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createOrganizationBudgetWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrganizationBudget("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrganizationBudgetWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOrganizationBudget(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBudgetOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getBudgetOrg("org", "budget_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getBudgetOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getBudgetOrg("org", "budget_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getBudgetOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetBudget.class, "get-budget.json")));

        final Optional<GitHubGetBudget> result = api().getBudgetOrg("org", "budget_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BillingCatalogFixtures.getBudget());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /organizations/org/settings/billing/budgets/budget_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBudgetOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetBudget> result = api().getBudgetOrg("org", "budget_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBudgetOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBudgetOrg(value, "budget_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBudgetOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateBudgetOrg("org", "budget_id", BillingCatalogFixtures.updateBudgetOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateBudgetOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateBudgetOrg("org", "budget_id", BillingCatalogFixtures.updateBudgetOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateBudgetOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubUpdateBudget.class, "update-budget.json")));

        final GitHubUpdateBudget result =
                api().updateBudgetOrg("org", "budget_id", BillingCatalogFixtures.updateBudgetOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.updateBudget());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /organizations/org/settings/billing/budgets/budget_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"budget_amount\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateBudgetOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateBudgetOrg("org", "budget_id", BillingCatalogFixtures.updateBudgetOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateBudgetOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateBudgetOrg("org", "budget_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBudgetOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();
        final GitHubUpdateBudgetOrgPayload payload = BillingCatalogFixtures.updateBudgetOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.updateBudgetOrg(value, "budget_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteBudgetOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteBudgetOrg("org", "budget_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteBudgetOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHEC));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteBudgetOrg("org", "budget_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteBudgetOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubDeleteBudget.class, "delete-budget.json")));

        final GitHubDeleteBudget result = api().deleteBudgetOrg("org", "budget_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.deleteBudget());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /organizations/org/settings/billing/budgets/budget_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteBudgetOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteBudgetOrg("org", "budget_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteBudgetOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteBudgetOrg(value, "budget_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllBudgets_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAllBudgets("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAllBudgets_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAllBudgets("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAllBudgets_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        final GitHubGetAllBudgets result = api().getAllBudgets("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.getAllBudgets());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/budgets");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAllBudgets_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAllBudgets("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getAllBudgets_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        api().getAllBudgets("enterprise", BillingCatalogFixtures.getAllBudgetsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("scope", "enterprise");
    }

    @Test
    void getAllBudgets_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        api().getAllBudgets("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getAllBudgets_shouldSendThePageRequest_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetAllBudgets.class, "get-all-budgets.json")));

        api().getAllBudgets("enterprise", BillingCatalogFixtures.getAllBudgetsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getAllBudgets_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getAllBudgets("enterprise", (GitHubGetAllBudgetsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllBudgets_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllBudgets("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAllBudgets_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubBillingBudgetsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getAllBudgets("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllBudgets_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAllBudgets(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createBudget_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createBudget("enterprise", BillingCatalogFixtures.createBudgetPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createBudget_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createBudget("enterprise", BillingCatalogFixtures.createBudgetPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCreateBudget.class, "create-budget.json")));

        final GitHubCreateBudget result =
                api().createBudget("enterprise", BillingCatalogFixtures.createBudgetPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.createBudget());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/settings/billing/budgets");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"budget_amount\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createBudget_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createBudget("enterprise", BillingCatalogFixtures.createBudgetPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createBudget_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createBudget("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createBudget_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();
        final GitHubCreateBudgetPayload payload = BillingCatalogFixtures.createBudgetPayload();

        final Throwable thrown = catchThrowable(() -> api.createBudget(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBudget_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getBudget("enterprise", "budget_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getBudget_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getBudget("enterprise", "budget_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGetBudget.class, "get-budget.json")));

        final Optional<GitHubGetBudget> result = api().getBudget("enterprise", "budget_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BillingCatalogFixtures.getBudget());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/budgets/budget_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBudget_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetBudget> result = api().getBudget("enterprise", "budget_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBudget_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBudget(value, "budget_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBudget_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.updateBudget("enterprise", "budget_id", BillingCatalogFixtures.updateBudgetPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateBudget_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.updateBudget("enterprise", "budget_id", BillingCatalogFixtures.updateBudgetPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubUpdateBudget.class, "update-budget.json")));

        final GitHubUpdateBudget result =
                api().updateBudget("enterprise", "budget_id", BillingCatalogFixtures.updateBudgetPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.updateBudget());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/settings/billing/budgets/budget_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"budget_amount\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateBudget_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateBudget("enterprise", "budget_id", BillingCatalogFixtures.updateBudgetPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateBudget_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateBudget("enterprise", "budget_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBudget_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();
        final GitHubUpdateBudgetPayload payload = BillingCatalogFixtures.updateBudgetPayload();

        final Throwable thrown = catchThrowable(() -> api.updateBudget(value, "budget_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteBudget_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteBudget("enterprise", "budget_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteBudget_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteBudget("enterprise", "budget_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteBudget_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubDeleteBudget.class, "delete-budget.json")));

        final GitHubDeleteBudget result = api().deleteBudget("enterprise", "budget_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BillingCatalogFixtures.deleteBudget());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/settings/billing/budgets/budget_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteBudget_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteBudget("enterprise", "budget_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteBudget_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteBudget(value, "budget_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBudgetUserStates_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getBudgetUserStates("enterprise", "budget_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getBudgetUserStates_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubBillingBudgetsApi otherFlavor =
                new GitHubBillingBudgetsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getBudgetUserStates("enterprise", "budget_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getBudgetUserStates_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubGetBudgetUserStates.class, "get-budget-user-states.json")));

        final Optional<GitHubGetBudgetUserStates> result = api().getBudgetUserStates("enterprise", "budget_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BillingCatalogFixtures.getBudgetUserStates());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/settings/billing/budgets/budget_id/user-states");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBudgetUserStates_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetBudgetUserStates> result = api().getBudgetUserStates("enterprise", "budget_id");

        assertThat(result).isEmpty();
    }

    @Test
    void getBudgetUserStates_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubGetBudgetUserStates.class, "get-budget-user-states.json")));

        api().getBudgetUserStates("enterprise", "budget_id", BillingCatalogFixtures.getBudgetUserStatesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("sort_order", "0");
    }

    @Test
    void getBudgetUserStates_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubGetBudgetUserStates.class, "get-budget-user-states.json")));

        api().getBudgetUserStates("enterprise", "budget_id", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getBudgetUserStates_shouldSendThePageRequest_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubGetBudgetUserStates.class, "get-budget-user-states.json")));

        api().getBudgetUserStates(
                        "enterprise",
                        "budget_id",
                        BillingCatalogFixtures.getBudgetUserStatesFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getBudgetUserStates_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getBudgetUserStates("enterprise", "budget_id", (GitHubGetBudgetUserStatesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBudgetUserStates_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getBudgetUserStates("enterprise", "budget_id", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBudgetUserStates_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubBillingBudgetsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getBudgetUserStates("enterprise", "budget_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBudgetUserStates_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBillingBudgetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBudgetUserStates(value, "budget_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
