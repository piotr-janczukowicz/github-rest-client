package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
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
class GitHubSecretScanningAlertsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubSecretScanningAlertsApi api() {
        return new GitHubSecretScanningAlertsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSecretScanningAlertsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationSecretScanningAlert> page = api().listAlertsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.organizationSecretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationSecretScanningAlert> page =
                api().listAlertsForOrg("org", SecretScanningCatalogFixtures.listSecretScanningAlertsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.organizationSecretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "open");
        });
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationSecretScanningAlert> page =
                api().listAlertsForOrg("org", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.organizationSecretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationSecretScanningAlert> page = api().listAlertsForOrg(
                        "org",
                        SecretScanningCatalogFixtures.listSecretScanningAlertsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.organizationSecretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("state", "open");
        });
    }

    @Test
    void listAlertsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAlertsForOrg("org", (GitHubListSecretScanningAlertsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAlertsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubSecretScanningAlert.class, "secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningAlert> page = api().listAlertsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.secretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubSecretScanningAlert.class, "secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningAlert> page = api().listAlertsForRepo(
                        "owner", "repo", SecretScanningCatalogFixtures.listSecretScanningAlertsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.secretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "open");
        });
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubSecretScanningAlert.class, "secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningAlert> page =
                api().listAlertsForRepo("owner", "repo", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.secretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubSecretScanningAlert.class, "secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningAlert> page = api().listAlertsForRepo(
                        "owner",
                        "repo",
                        SecretScanningCatalogFixtures.listSecretScanningAlertsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.secretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("state", "open");
        });
    }

    @Test
    void listAlertsForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAlertsForRepo("owner", "repo", (GitHubListSecretScanningAlertsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAlertsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningAlertWithMetadata.class,
                                "secret-scanning-alert-with-metadata.json")));

        final Optional<GitHubSecretScanningAlertWithMetadata> result = api().getAlert("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SecretScanningCatalogFixtures.secretScanningAlertWithMetadata());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/alerts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAlert_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubSecretScanningAlertWithMetadata> result = api().getAlert("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getAlert_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningAlertWithMetadata.class,
                                "secret-scanning-alert-with-metadata.json")));

        api().getAlert("owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.getSecretScanningAlertFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("hide_secret", "true");
    }

    @Test
    void getAlert_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAlert("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAlert_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAlert(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningAlertWithMetadata.class,
                                "secret-scanning-alert-with-metadata.json")));

        final GitHubSecretScanningAlertWithMetadata result = api().updateAlert(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningAlertWithMetadata());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/secret-scanning/alerts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateAlert_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAlert(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updateSecretScanningAlertPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAlert_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateAlert("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateAlert_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertsApi api = api();
        final GitHubUpdateSecretScanningAlertPayload payload =
                SecretScanningCatalogFixtures.updateSecretScanningAlertPayload();

        final Throwable thrown = catchThrowable(() -> api.updateAlert(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listLocationsForAlert_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubSecretScanningLocation.class, "secret-scanning-location.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningLocation> page =
                api().listLocationsForAlert("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.secretScanningLocation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/alerts/3000000000/locations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listLocationsForAlert_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubSecretScanningLocation.class, "secret-scanning-location.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningLocation> page =
                api().listLocationsForAlert("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.secretScanningLocation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/alerts/3000000000/locations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listLocationsForAlert_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listLocationsForAlert("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listLocationsForAlert_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listLocationsForAlert("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listLocationsForAlert_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listLocationsForAlert(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPushProtectionBypass_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningPushProtectionBypass.class,
                                "secret-scanning-push-protection-bypass.json")));

        final GitHubSecretScanningPushProtectionBypass result = api().createPushProtectionBypass(
                        "owner", "repo", SecretScanningCatalogFixtures.createPushProtectionBypassPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningPushProtectionBypass());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/secret-scanning/push-protection-bypasses");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"reason\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPushProtectionBypass_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createPushProtectionBypass(
                        "owner", "repo", SecretScanningCatalogFixtures.createPushProtectionBypassPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createPushProtectionBypass_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPushProtectionBypass("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPushProtectionBypass_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertsApi api = api();
        final GitHubCreatePushProtectionBypassPayload payload =
                SecretScanningCatalogFixtures.createPushProtectionBypassPayload();

        final Throwable thrown = catchThrowable(() -> api.createPushProtectionBypass(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getScanHistory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningScanHistory.class, "secret-scanning-scan-history.json")));

        final GitHubSecretScanningScanHistory result = api().getScanHistory("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningScanHistory());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/scan-history");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getScanHistory_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getScanHistory("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getScanHistory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getScanHistory(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningAlertsApi otherFlavor =
                new GitHubSecretScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAlertsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAlertsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningAlertsApi otherFlavor =
                new GitHubSecretScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAlertsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAlertsForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationSecretScanningAlert> page = api().listAlertsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.organizationSecretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationSecretScanningAlert> page = api().listAlertsForEnterprise(
                        "enterprise", SecretScanningCatalogFixtures.listAlertsForEnterpriseFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.organizationSecretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "open");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationSecretScanningAlert> page =
                api().listAlertsForEnterprise("enterprise", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.organizationSecretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]"));

        final GitHubPage<GitHubOrganizationSecretScanningAlert> page = api().listAlertsForEnterprise(
                        "enterprise",
                        SecretScanningCatalogFixtures.listAlertsForEnterpriseFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.organizationSecretScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("state", "open");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAlertsForEnterprise("enterprise", (GitHubListAlertsForEnterpriseFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAlertsForEnterprise("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAlertsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningAlertsApi otherFlavor =
                new GitHubSecretScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listPublicMonitoringAlertsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubSecretScanningAlertsApi otherFlavor =
                new GitHubSecretScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listPublicMonitoringAlertsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")
                                + "]"));

        final GitHubPage<GitHubPublicMonitoringAlert> page =
                api().listPublicMonitoringAlertsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.publicMonitoringAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/public-monitoring-alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")
                                + "]"));

        final GitHubPage<GitHubPublicMonitoringAlert> page = api().listPublicMonitoringAlertsForEnterprise(
                        "enterprise", SecretScanningCatalogFixtures.listPublicMonitoringAlertsForEnterpriseFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.publicMonitoringAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/public-monitoring-alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")
                                + "]"));

        final GitHubPage<GitHubPublicMonitoringAlert> page =
                api().listPublicMonitoringAlertsForEnterprise("enterprise", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.publicMonitoringAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/public-monitoring-alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")
                                + "]"));

        final GitHubPage<GitHubPublicMonitoringAlert> page = api().listPublicMonitoringAlertsForEnterprise(
                        "enterprise",
                        SecretScanningCatalogFixtures.listPublicMonitoringAlertsForEnterpriseFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(SecretScanningCatalogFixtures.publicMonitoringAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/public-monitoring-alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("direction", "asc");
        });
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublicMonitoringAlertsForEnterprise(
                "enterprise", (GitHubListPublicMonitoringAlertsForEnterpriseFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPublicMonitoringAlertsForEnterprise("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown =
                catchThrowable(() -> api.listPublicMonitoringAlertsForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPublicMonitoringAlertsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublicMonitoringAlertsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPublicMonitoringAlertForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningAlertsApi otherFlavor =
                new GitHubSecretScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getPublicMonitoringAlertForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPublicMonitoringAlertForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningAlertsApi otherFlavor =
                new GitHubSecretScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getPublicMonitoringAlertForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPublicMonitoringAlertForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")));

        final Optional<GitHubPublicMonitoringAlert> result =
                api().getPublicMonitoringAlertForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SecretScanningCatalogFixtures.publicMonitoringAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPublicMonitoringAlertForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPublicMonitoringAlert> result =
                api().getPublicMonitoringAlertForEnterprise("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPublicMonitoringAlertForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPublicMonitoringAlertForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePublicMonitoringAlertForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningAlertsApi otherFlavor =
                new GitHubSecretScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePublicMonitoringAlertForEnterprise(
                "enterprise",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePublicMonitoringAlertForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubSecretScanningAlertsApi otherFlavor =
                new GitHubSecretScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePublicMonitoringAlertForEnterprise(
                "enterprise",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePublicMonitoringAlertForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")));

        final GitHubPublicMonitoringAlert result = api().updatePublicMonitoringAlertForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.publicMonitoringAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePublicMonitoringAlertForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePublicMonitoringAlertForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePublicMonitoringAlertForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningAlertsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePublicMonitoringAlertForEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePublicMonitoringAlertForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubSecretScanningAlertsApi api = api();
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayload payload =
                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updatePublicMonitoringAlertForEnterprise(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
