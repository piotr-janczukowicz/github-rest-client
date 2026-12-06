package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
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
class GitHubOrganizationsPersonalAccessTokensApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsPersonalAccessTokensApi api() {
        return new GitHubOrganizationsPersonalAccessTokensApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsPersonalAccessTokensApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPatGrantRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationPatGrantRequest.class, "organization-pat-grant-request.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationPatGrantRequest> page = api().listPatGrantRequests("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.organizationPatGrantRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/personal-access-token-requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPatGrantRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationPatGrantRequest.class, "organization-pat-grant-request.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationPatGrantRequest> page = api().listPatGrantRequests(
                        "org", OrganizationsCatalogFixtures.organizationsPersonalAccessTokensFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.organizationPatGrantRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/personal-access-token-requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created_at");
        });
    }

    @Test
    void listPatGrantRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationPatGrantRequest.class, "organization-pat-grant-request.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationPatGrantRequest> page =
                api().listPatGrantRequests("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.organizationPatGrantRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/personal-access-token-requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPatGrantRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationPatGrantRequest.class, "organization-pat-grant-request.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationPatGrantRequest> page = api().listPatGrantRequests(
                        "org",
                        OrganizationsCatalogFixtures.organizationsPersonalAccessTokensFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.organizationPatGrantRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/personal-access-token-requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created_at");
        });
    }

    @Test
    void listPatGrantRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPatGrantRequests("org", (GitHubOrganizationsPersonalAccessTokensFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPatGrantRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPatGrantRequests("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPatGrantRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPatGrantRequests("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPatGrantRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPatGrantRequests(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reviewPatGrantRequestsInBulk_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reviewPatGrantRequestsInBulk("org", OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/personal-access-token-requests");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"pat_request_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reviewPatGrantRequestsInBulk_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reviewPatGrantRequestsInBulk(
                        "org", OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reviewPatGrantRequestsInBulk_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.reviewPatGrantRequestsInBulk("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reviewPatGrantRequestsInBulk_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();
        final GitHubReviewPatGrantRequestsInBulkPayload payload =
                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload();

        final Throwable thrown = catchThrowable(() -> api.reviewPatGrantRequestsInBulk(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reviewPatGrantRequest_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reviewPatGrantRequest("org", 3_000_000_000L, OrganizationsCatalogFixtures.reviewPatGrantRequestPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/personal-access-token-requests/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"action\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reviewPatGrantRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reviewPatGrantRequest(
                        "org", 3_000_000_000L, OrganizationsCatalogFixtures.reviewPatGrantRequestPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reviewPatGrantRequest_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.reviewPatGrantRequest("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reviewPatGrantRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();
        final GitHubReviewPatGrantRequestPayload payload = OrganizationsCatalogFixtures.reviewPatGrantRequestPayload();

        final Throwable thrown = catchThrowable(() -> api.reviewPatGrantRequest(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPatGrantRequestRepositories_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listPatGrantRequestRepositories("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/personal-access-token-requests/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPatGrantRequestRepositories_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listPatGrantRequestRepositories("org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/personal-access-token-requests/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPatGrantRequestRepositories_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPatGrantRequestRepositories("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPatGrantRequestRepositories_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listPatGrantRequestRepositories("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPatGrantRequestRepositories_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPatGrantRequestRepositories(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPatGrants_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationPatGrant.class, "organization-pat-grant.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationPatGrant> page = api().listPatGrants("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.organizationPatGrant());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/personal-access-tokens");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPatGrants_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationPatGrant.class, "organization-pat-grant.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationPatGrant> page =
                api().listPatGrants("org", OrganizationsCatalogFixtures.organizationsPersonalAccessTokensFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.organizationPatGrant());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/personal-access-tokens");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created_at");
        });
    }

    @Test
    void listPatGrants_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationPatGrant.class, "organization-pat-grant.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationPatGrant> page = api().listPatGrants("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.organizationPatGrant());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/personal-access-tokens");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPatGrants_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationPatGrant.class, "organization-pat-grant.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationPatGrant> page = api().listPatGrants(
                        "org",
                        OrganizationsCatalogFixtures.organizationsPersonalAccessTokensFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.organizationPatGrant());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/personal-access-tokens");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created_at");
        });
    }

    @Test
    void listPatGrants_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listPatGrants("org", (GitHubOrganizationsPersonalAccessTokensFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPatGrants_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPatGrants("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPatGrants_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPatGrants("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPatGrants_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPatGrants(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePatAccesses_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updatePatAccesses("org", OrganizationsCatalogFixtures.updatePatAccessesPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/personal-access-tokens");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"action\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePatAccesses_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updatePatAccesses("org", OrganizationsCatalogFixtures.updatePatAccessesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePatAccesses_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePatAccesses("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePatAccesses_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();
        final GitHubUpdatePatAccessesPayload payload = OrganizationsCatalogFixtures.updatePatAccessesPayload();

        final Throwable thrown = catchThrowable(() -> api.updatePatAccesses(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePatAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updatePatAccess("org", 3_000_000_000L, OrganizationsCatalogFixtures.updatePatAccessPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/personal-access-tokens/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"action\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePatAccess_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updatePatAccess("org", 3_000_000_000L, OrganizationsCatalogFixtures.updatePatAccessPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePatAccess_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePatAccess("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePatAccess_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();
        final GitHubUpdatePatAccessPayload payload = OrganizationsCatalogFixtures.updatePatAccessPayload();

        final Throwable thrown = catchThrowable(() -> api.updatePatAccess(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPatGrantRepositories_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page = api().listPatGrantRepositories("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/personal-access-tokens/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPatGrantRepositories_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listPatGrantRepositories("org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.minimalRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/personal-access-tokens/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPatGrantRepositories_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPatGrantRepositories("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPatGrantRepositories_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPatGrantRepositories("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPatGrantRepositories_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsPersonalAccessTokensApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPatGrantRepositories(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
