package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubActionsPoliciesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsPoliciesApi api() {
        return new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsPoliciesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getOrgActionsPolicies_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getOrgActionsPolicies("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrgActionsPolicies_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getOrgActionsPolicies("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrgActionsPolicies_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final GitHubPage<GitHubActionsPolicy> page = api().getOrgActionsPolicies("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsPolicies().policies());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/policies");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getOrgActionsPolicies_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final GitHubPage<GitHubActionsPolicy> page =
                api().getOrgActionsPolicies("org", ActionsCatalogFixtures.getOrgActionsPoliciesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsPolicies().policies());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/policies");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("has_parents", "true");
        });
    }

    @Test
    void getOrgActionsPolicies_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final GitHubPage<GitHubActionsPolicy> page = api().getOrgActionsPolicies("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsPolicies().policies());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/policies");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getOrgActionsPolicies_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final GitHubPage<GitHubActionsPolicy> page = api().getOrgActionsPolicies(
                        "org", ActionsCatalogFixtures.getOrgActionsPoliciesFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsPolicies().policies());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/policies");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("has_parents", "true");
        });
    }

    @Test
    void getOrgActionsPolicies_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getOrgActionsPolicies("org", (GitHubGetOrgActionsPoliciesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgActionsPolicies_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgActionsPolicies("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgActionsPolicies_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsPoliciesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getOrgActionsPolicies("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgActionsPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgActionsPolicies(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrgActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(
                () -> oldGhes.createOrgActionsPolicy("org", ActionsCatalogFixtures.createOrgActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrgActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(
                () -> oldGhes.createOrgActionsPolicy("org", ActionsCatalogFixtures.createOrgActionsPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrgActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result =
                api().createOrgActionsPolicy("org", ActionsCatalogFixtures.createOrgActionsPolicyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/actions/policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrgActionsPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createOrgActionsPolicy("org", ActionsCatalogFixtures.createOrgActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrgActionsPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOrgActionsPolicy("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrgActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();
        final GitHubCreateOrgActionsPolicyPayload payload = ActionsCatalogFixtures.createOrgActionsPolicyPayload();

        final Throwable thrown = catchThrowable(() -> api.createOrgActionsPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getOrgActionsPolicy("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrgActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getOrgActionsPolicy("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrgActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final Optional<GitHubActionsPolicy> result = api().getOrgActionsPolicy("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.actionsPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgActionsPolicy_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsPolicy> result = api().getOrgActionsPolicy("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgActionsPolicy(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrgActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateOrgActionsPolicy(
                "org", 3_000_000_000L, ActionsCatalogFixtures.updateOrgActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateOrgActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateOrgActionsPolicy(
                "org", 3_000_000_000L, ActionsCatalogFixtures.updateOrgActionsPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateOrgActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result = api().updateOrgActionsPolicy(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.updateOrgActionsPolicyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrgActionsPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateOrgActionsPolicy(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.updateOrgActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrgActionsPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrgActionsPolicy("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrgActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();
        final GitHubUpdateOrgActionsPolicyPayload payload = ActionsCatalogFixtures.updateOrgActionsPolicyPayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrgActionsPolicy(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteOrgActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.deleteOrgActionsPolicy("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteOrgActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.deleteOrgActionsPolicy("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteOrgActionsPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteOrgActionsPolicy("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteOrgActionsPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteOrgActionsPolicy("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteOrgActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteOrgActionsPolicy(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepoActionsPolicies_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getRepoActionsPolicies("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepoActionsPolicies_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getRepoActionsPolicies("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepoActionsPolicies_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final GitHubPage<GitHubActionsPolicy> page = api().getRepoActionsPolicies("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsPolicies().policies());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/policies");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getRepoActionsPolicies_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final GitHubPage<GitHubActionsPolicy> page =
                api().getRepoActionsPolicies("owner", "repo", ActionsCatalogFixtures.getRepoActionsPoliciesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsPolicies().policies());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/policies");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("has_parents", "true");
        });
    }

    @Test
    void getRepoActionsPolicies_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final GitHubPage<GitHubActionsPolicy> page =
                api().getRepoActionsPolicies("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsPolicies().policies());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/policies");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getRepoActionsPolicies_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicies.class, "actions-policies.json")));

        final GitHubPage<GitHubActionsPolicy> page = api().getRepoActionsPolicies(
                        "owner",
                        "repo",
                        ActionsCatalogFixtures.getRepoActionsPoliciesFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsPolicies().policies());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/policies");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("has_parents", "true");
        });
    }

    @Test
    void getRepoActionsPolicies_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getRepoActionsPolicies("owner", "repo", (GitHubGetRepoActionsPoliciesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepoActionsPolicies_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getRepoActionsPolicies("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepoActionsPolicies_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsPoliciesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getRepoActionsPolicies("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepoActionsPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepoActionsPolicies(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepoActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.createRepoActionsPolicy(
                "owner", "repo", ActionsCatalogFixtures.createRepoActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createRepoActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.createRepoActionsPolicy(
                "owner", "repo", ActionsCatalogFixtures.createRepoActionsPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRepoActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result =
                api().createRepoActionsPolicy("owner", "repo", ActionsCatalogFixtures.createRepoActionsPolicyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/actions/policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepoActionsPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepoActionsPolicy(
                        "owner", "repo", ActionsCatalogFixtures.createRepoActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRepoActionsPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepoActionsPolicy("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepoActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();
        final GitHubCreateRepoActionsPolicyPayload payload = ActionsCatalogFixtures.createRepoActionsPolicyPayload();

        final Throwable thrown = catchThrowable(() -> api.createRepoActionsPolicy(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepoActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getRepoActionsPolicy("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepoActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getRepoActionsPolicy("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepoActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final Optional<GitHubActionsPolicy> result = api().getRepoActionsPolicy("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.actionsPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepoActionsPolicy_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsPolicy> result = api().getRepoActionsPolicy("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepoActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepoActionsPolicy(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepoActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateRepoActionsPolicy(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.updateRepoActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateRepoActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateRepoActionsPolicy(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.updateRepoActionsPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateRepoActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result = api().updateRepoActionsPolicy(
                        "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.updateRepoActionsPolicyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepoActionsPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepoActionsPolicy(
                        "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.updateRepoActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRepoActionsPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepoActionsPolicy("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepoActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();
        final GitHubUpdateRepoActionsPolicyPayload payload = ActionsCatalogFixtures.updateRepoActionsPolicyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepoActionsPolicy(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepoActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.deleteRepoActionsPolicy("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteRepoActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.deleteRepoActionsPolicy("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteRepoActionsPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepoActionsPolicy("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/actions/policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepoActionsPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRepoActionsPolicy("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepoActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepoActionsPolicy(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseActionsPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseActionsPolicies("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseActionsPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseActionsPolicies("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseActionsPolicies_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getEnterpriseActionsPolicies("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseActionsPolicies_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getEnterpriseActionsPolicies("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseActionsPolicies_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsPoliciesForEnterprise.class, "actions-policies-for-enterprise.json")));

        final GitHubPage<GitHubActionsPolicy> page = api().getEnterpriseActionsPolicies("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.actionsPoliciesForEnterprise()
                            .policies());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/policies");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getEnterpriseActionsPolicies_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsPoliciesForEnterprise.class, "actions-policies-for-enterprise.json")));

        final GitHubPage<GitHubActionsPolicy> page =
                api().getEnterpriseActionsPolicies("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.actionsPoliciesForEnterprise()
                            .policies());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/policies");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getEnterpriseActionsPolicies_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseActionsPolicies("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseActionsPolicies_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsPoliciesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseActionsPolicies("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseActionsPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseActionsPolicies(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createEnterpriseActionsPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createEnterpriseActionsPolicy(
                "enterprise", ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createEnterpriseActionsPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createEnterpriseActionsPolicy(
                "enterprise", ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createEnterpriseActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.createEnterpriseActionsPolicy(
                "enterprise", ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createEnterpriseActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.createEnterpriseActionsPolicy(
                "enterprise", ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createEnterpriseActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result = api().createEnterpriseActionsPolicy(
                        "enterprise", ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/actions/policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createEnterpriseActionsPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createEnterpriseActionsPolicy(
                        "enterprise", ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createEnterpriseActionsPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createEnterpriseActionsPolicy("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createEnterpriseActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();
        final GitHubCreateEnterpriseActionsPolicyPayload payload =
                ActionsCatalogFixtures.createEnterpriseActionsPolicyPayload();

        final Throwable thrown = catchThrowable(() -> api.createEnterpriseActionsPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseActionsPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseActionsPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.getEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final Optional<GitHubActionsPolicy> result = api().getEnterpriseActionsPolicy("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.actionsPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseActionsPolicy_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsPolicy> result = api().getEnterpriseActionsPolicy("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseActionsPolicy(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnterpriseActionsPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseActionsPolicy(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterpriseActionsPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseActionsPolicy(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterpriseActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateEnterpriseActionsPolicy(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterpriseActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateEnterpriseActionsPolicy(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterpriseActionsPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsPolicy.class, "actions-policy.json")));

        final GitHubActionsPolicy result = api().updateEnterpriseActionsPolicy(
                        "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnterpriseActionsPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnterpriseActionsPolicy(
                        "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnterpriseActionsPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnterpriseActionsPolicy("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnterpriseActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();
        final GitHubUpdateEnterpriseActionsPolicyPayload payload =
                ActionsCatalogFixtures.updateEnterpriseActionsPolicyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnterpriseActionsPolicy(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteEnterpriseActionsPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteEnterpriseActionsPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsPoliciesApi otherFlavor =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteEnterpriseActionsPolicy_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown =
                catchThrowable(() -> oldGhes.deleteEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteEnterpriseActionsPolicy_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsPoliciesApi oldGhes =
                new GitHubActionsPoliciesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown =
                catchThrowable(() -> oldGhes.deleteEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteEnterpriseActionsPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteEnterpriseActionsPolicy("enterprise", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/actions/policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteEnterpriseActionsPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteEnterpriseActionsPolicy("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteEnterpriseActionsPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsPoliciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteEnterpriseActionsPolicy(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
