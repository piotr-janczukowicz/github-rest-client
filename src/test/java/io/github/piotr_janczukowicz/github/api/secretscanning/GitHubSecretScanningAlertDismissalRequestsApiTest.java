package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
class GitHubSecretScanningAlertDismissalRequestsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubSecretScanningAlertDismissalRequestsApi api() {
        return new GitHubSecretScanningAlertDismissalRequestsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSecretScanningAlertDismissalRequestsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listEnterpriseDismissalRequests_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterpriseDismissalRequests("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listEnterpriseDismissalRequests_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterpriseDismissalRequests("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listEnterpriseDismissalRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page =
                api().listEnterpriseDismissalRequests("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listEnterpriseDismissalRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page = api().listEnterpriseDismissalRequests(
                        "enterprise", SecretScanningCatalogFixtures.listEnterpriseDismissalRequestsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("organization_name", "organization_name");
        });
    }

    @Test
    void listEnterpriseDismissalRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page =
                api().listEnterpriseDismissalRequests("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listEnterpriseDismissalRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page = api().listEnterpriseDismissalRequests(
                        "enterprise",
                        SecretScanningCatalogFixtures.listEnterpriseDismissalRequestsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("organization_name", "organization_name");
        });
    }

    @Test
    void listEnterpriseDismissalRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listEnterpriseDismissalRequests("enterprise", (GitHubListEnterpriseDismissalRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterpriseDismissalRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEnterpriseDismissalRequests("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterpriseDismissalRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listEnterpriseDismissalRequests("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEnterpriseDismissalRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEnterpriseDismissalRequests(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgDismissalRequests_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgDismissalRequests("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrgDismissalRequests_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgDismissalRequests("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrgDismissalRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page = api().listOrgDismissalRequests("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgDismissalRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page =
                api().listOrgDismissalRequests("org", SecretScanningCatalogFixtures.listOrgDismissalRequestsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("repository_name", "repository_name");
        });
    }

    @Test
    void listOrgDismissalRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page =
                api().listOrgDismissalRequests("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgDismissalRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page = api().listOrgDismissalRequests(
                        "org",
                        SecretScanningCatalogFixtures.listOrgDismissalRequestsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("repository_name", "repository_name");
        });
    }

    @Test
    void listOrgDismissalRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listOrgDismissalRequests("org", (GitHubListOrgDismissalRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgDismissalRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgDismissalRequests("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgDismissalRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listOrgDismissalRequests("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgDismissalRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgDismissalRequests(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoDismissalRequests_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoDismissalRequests("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepoDismissalRequests_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoDismissalRequests("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepoDismissalRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page = api().listRepoDismissalRequests("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepoDismissalRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page = api().listRepoDismissalRequests(
                        "owner", "repo", SecretScanningCatalogFixtures.listRepoDismissalRequestsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("reviewer", "reviewer");
        });
    }

    @Test
    void listRepoDismissalRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page =
                api().listRepoDismissalRequests("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoDismissalRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningDismissalRequest.class,
                                        "secret-scanning-dismissal-request.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningDismissalRequest> page = api().listRepoDismissalRequests(
                        "owner",
                        "repo",
                        SecretScanningCatalogFixtures.listRepoDismissalRequestsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/secret-scanning");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("reviewer", "reviewer");
        });
    }

    @Test
    void listRepoDismissalRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepoDismissalRequests("owner", "repo", (GitHubListRepoDismissalRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoDismissalRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoDismissalRequests("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoDismissalRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listRepoDismissalRequests("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoDismissalRequests_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoDismissalRequests(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDismissalRequest_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getDismissalRequest("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getDismissalRequest_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getDismissalRequest("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getDismissalRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningDismissalRequest.class, "secret-scanning-dismissal-request.json")));

        final Optional<GitHubSecretScanningDismissalRequest> result =
                api().getDismissalRequest("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SecretScanningCatalogFixtures.secretScanningDismissalRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dismissal-requests/secret-scanning/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDismissalRequest_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubSecretScanningDismissalRequest> result =
                api().getDismissalRequest("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDismissalRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDismissalRequest(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reviewDismissalRequest_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reviewDismissalRequest(
                "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewDismissalRequestPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void reviewDismissalRequest_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi otherFlavor =
                new GitHubSecretScanningAlertDismissalRequestsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reviewDismissalRequest(
                "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewDismissalRequestPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void reviewDismissalRequest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubReviewDismissalRequestResult.class, "review-dismissal-request-result.json")));

        final GitHubReviewDismissalRequestResult result = api().reviewDismissalRequest(
                        "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.reviewDismissalRequestPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.reviewDismissalRequestResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/dismissal-requests/secret-scanning/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"status\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reviewDismissalRequest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reviewDismissalRequest(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.reviewDismissalRequestPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reviewDismissalRequest_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.reviewDismissalRequest("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reviewDismissalRequest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertDismissalRequestsApi api = api();
        final GitHubReviewDismissalRequestPayload payload =
                SecretScanningCatalogFixtures.reviewDismissalRequestPayload();

        final Throwable thrown =
                catchThrowable(() -> api.reviewDismissalRequest(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
