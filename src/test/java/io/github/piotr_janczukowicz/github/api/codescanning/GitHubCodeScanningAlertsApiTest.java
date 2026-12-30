package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitHubCodeScanningAlertsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodeScanningAlertsApi api() {
        return new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodeScanningAlertsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAiScanEnablementForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAiScanEnablementForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAiScanEnablementForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAiScanEnablementForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAiScanEnablementForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningAiScanOrgSettings.class, "code-scanning-ai-scan-org-settings.json")));

        final GitHubCodeScanningAiScanOrgSettings result = api().getAiScanEnablementForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAiScanOrgSettings());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/code-scanning/ai-scan");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAiScanEnablementForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAiScanEnablementForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAiScanEnablementForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAiScanEnablementForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAiScanEnablementForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAiScanEnablementForOrg(
                "org", CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateAiScanEnablementForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAiScanEnablementForOrg(
                "org", CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateAiScanEnablementForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningAiScanOrgSettings.class, "code-scanning-ai-scan-org-settings.json")));

        final GitHubCodeScanningAiScanOrgSettings result = api().updateAiScanEnablementForOrg(
                        "org", CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAiScanOrgSettings());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/code-scanning/ai-scan");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"pr_scan\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateAiScanEnablementForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAiScanEnablementForOrg(
                        "org", CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAiScanEnablementForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateAiScanEnablementForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateAiScanEnablementForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubCodeScanningAiScanOrgEnablementUpdate payload =
                CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate();

        final Throwable thrown = catchThrowable(() -> api.updateAiScanEnablementForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningOrganizationAlertItems> page = api().listAlertsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/code-scanning/alerts");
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
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningOrganizationAlertItems> page =
                api().listAlertsForOrg("org", CodeScanningCatalogFixtures.listAlertsForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/code-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("tool_name", "tool_name");
        });
    }

    @Test
    void listAlertsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningOrganizationAlertItems> page =
                api().listAlertsForOrg("org", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/code-scanning/alerts");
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
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningOrganizationAlertItems> page = api().listAlertsForOrg(
                        "org", CodeScanningCatalogFixtures.listAlertsForOrgFilter(), GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/code-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("tool_name", "tool_name");
        });
    }

    @Test
    void listAlertsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg("org", (GitHubListAlertsForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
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
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAgenticAutofix_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createAgenticAutofix(
                "owner", "repo", CodeScanningCatalogFixtures.createAgenticAutofixPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createAgenticAutofix_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createAgenticAutofix(
                "owner", "repo", CodeScanningCatalogFixtures.createAgenticAutofixPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createAgenticAutofix_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createAgenticAutofix("owner", "repo", CodeScanningCatalogFixtures.createAgenticAutofixPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/code-scanning/agentic-autofixes");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"alert_numbers\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createAgenticAutofix_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createAgenticAutofix("owner", "repo", CodeScanningCatalogFixtures.createAgenticAutofixPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createAgenticAutofix_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createAgenticAutofix("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createAgenticAutofix_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubCreateAgenticAutofixPayload payload = CodeScanningCatalogFixtures.createAgenticAutofixPayload();

        final Throwable thrown = catchThrowable(() -> api.createAgenticAutofix(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAiScanEnablement_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAiScanEnablement("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAiScanEnablement_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAiScanEnablement("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAiScanEnablement_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningAiScanEnablement.class, "code-scanning-ai-scan-enablement.json")));

        final GitHubCodeScanningAiScanEnablement result = api().getAiScanEnablement("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAiScanEnablement());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/ai-scan");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAiScanEnablement_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAiScanEnablement("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAiScanEnablement_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAiScanEnablement(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAiScanEnablement_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAiScanEnablement(
                "owner", "repo", CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateAiScanEnablement_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAiScanEnablement(
                "owner", "repo", CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateAiScanEnablement_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningAiScanEnablement.class, "code-scanning-ai-scan-enablement.json")));

        final GitHubCodeScanningAiScanEnablement result = api().updateAiScanEnablement(
                        "owner", "repo", CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAiScanEnablement());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/code-scanning/ai-scan");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"pr_scan\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateAiScanEnablement_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAiScanEnablement(
                        "owner", "repo", CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAiScanEnablement_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateAiScanEnablement("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateAiScanEnablement_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubCodeScanningAiScanEnablementUpdate payload =
                CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate();

        final Throwable thrown = catchThrowable(() -> api.updateAiScanEnablement(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeScanningAlertItems.class, "code-scanning-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertItems> page = api().listAlertsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeScanningCatalogFixtures.codeScanningAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeScanningAlertItems.class, "code-scanning-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertItems> page =
                api().listAlertsForRepo("owner", "repo", CodeScanningCatalogFixtures.listAlertsForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeScanningCatalogFixtures.codeScanningAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("tool_name", "tool_name");
        });
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeScanningAlertItems.class, "code-scanning-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertItems> page =
                api().listAlertsForRepo("owner", "repo", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeScanningCatalogFixtures.codeScanningAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listAlertsForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeScanningAlertItems.class, "code-scanning-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertItems> page = api().listAlertsForRepo(
                        "owner",
                        "repo",
                        CodeScanningCatalogFixtures.listAlertsForRepoFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeScanningCatalogFixtures.codeScanningAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("tool_name", "tool_name");
        });
    }

    @Test
    void listAlertsForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAlertsForRepo("owner", "repo", (GitHubListAlertsForRepoFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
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
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeScanningAlert.class, "code-scanning-alert.json")));

        final Optional<GitHubCodeScanningAlert> result = api().getAlert("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAlert_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeScanningAlert> result = api().getAlert("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAlert_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAlert(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeScanningAlert.class, "code-scanning-alert.json")));

        final GitHubCodeScanningAlert result =
                api().updateAlert("owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.updateAlertPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAlert());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/code-scanning/alerts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateAlert_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateAlert("owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.updateAlertPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAlert_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateAlert("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateAlert_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubUpdateAlertPayload payload = CodeScanningCatalogFixtures.updateAlertPayload();

        final Throwable thrown = catchThrowable(() -> api.updateAlert(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAutofix_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAutofix("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAutofix_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAutofix("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAutofix_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodeScanningAutofix.class, "code-scanning-autofix.json")));

        final Optional<GitHubCodeScanningAutofix> result = api().getAutofix("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningAutofix());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts/3000000000/autofix");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAutofix_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeScanningAutofix> result = api().getAutofix("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAutofix_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAutofix(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAutofix_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createAutofix("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createAutofix_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createAutofix("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createAutofix_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodeScanningAutofix.class, "code-scanning-autofix.json")));

        final GitHubCodeScanningAutofix result = api().createAutofix("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAutofix());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/code-scanning/alerts/3000000000/autofix");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createAutofix_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createAutofix("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createAutofix_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createAutofix(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void commitAutofix_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.commitAutofix(
                "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.codeScanningAutofixCommits()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void commitAutofix_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.commitAutofix(
                "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.codeScanningAutofixCommits()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void commitAutofix_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningAutofixCommitsResponse.class,
                                "code-scanning-autofix-commits-response.json")));

        final GitHubCodeScanningAutofixCommitsResponse result = api().commitAutofix(
                        "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.codeScanningAutofixCommits());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAutofixCommitsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"target_ref\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void commitAutofix_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().commitAutofix(
                        "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.codeScanningAutofixCommits()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void commitAutofix_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.commitAutofix("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void commitAutofix_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubCodeScanningAutofixCommits payload = CodeScanningCatalogFixtures.codeScanningAutofixCommits();

        final Throwable thrown = catchThrowable(() -> api.commitAutofix(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void commitAutofixWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.commitAutofix("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void commitAutofixWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.commitAutofix("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void commitAutofixWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningAutofixCommitsResponse.class,
                                "code-scanning-autofix-commits-response.json")));

        final GitHubCodeScanningAutofixCommitsResponse result = api().commitAutofix("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAutofixCommitsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void commitAutofixWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().commitAutofix("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void commitAutofixWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.commitAutofix(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertInstances_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertInstanceList.class,
                                        "code-scanning-alert-instance-list.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertInstanceList> page =
                api().listAlertInstances("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertInstanceList());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts/3000000000/instances");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAlertInstances_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertInstanceList.class,
                                        "code-scanning-alert-instance-list.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertInstanceList> page = api().listAlertInstances(
                        "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.listAlertInstancesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertInstanceList());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts/3000000000/instances");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void listAlertInstances_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertInstanceList.class,
                                        "code-scanning-alert-instance-list.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertInstanceList> page =
                api().listAlertInstances("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertInstanceList());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts/3000000000/instances");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAlertInstances_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertInstanceList.class,
                                        "code-scanning-alert-instance-list.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAlertInstanceList> page = api().listAlertInstances(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        CodeScanningCatalogFixtures.listAlertInstancesFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningAlertInstanceList());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/alerts/3000000000/instances");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void listAlertInstances_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAlertInstances("owner", "repo", 3_000_000_000L, (GitHubListAlertInstancesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertInstances_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAlertInstances("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertInstances_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listAlertInstances("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAlertInstances_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertInstances(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRecentAnalyses_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeScanningAnalysis.class, "code-scanning-analysis.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAnalysis> page = api().listRecentAnalyses("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeScanningCatalogFixtures.codeScanningAnalysis());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/analyses");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRecentAnalyses_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeScanningAnalysis.class, "code-scanning-analysis.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAnalysis> page =
                api().listRecentAnalyses("owner", "repo", CodeScanningCatalogFixtures.listRecentAnalysesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeScanningCatalogFixtures.codeScanningAnalysis());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/analyses");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("tool_name", "tool_name");
        });
    }

    @Test
    void listRecentAnalyses_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeScanningAnalysis.class, "code-scanning-analysis.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAnalysis> page =
                api().listRecentAnalyses("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeScanningCatalogFixtures.codeScanningAnalysis());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/analyses");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRecentAnalyses_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCodeScanningAnalysis.class, "code-scanning-analysis.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningAnalysis> page = api().listRecentAnalyses(
                        "owner",
                        "repo",
                        CodeScanningCatalogFixtures.listRecentAnalysesFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CodeScanningCatalogFixtures.codeScanningAnalysis());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/analyses");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("tool_name", "tool_name");
        });
    }

    @Test
    void listRecentAnalyses_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRecentAnalyses("owner", "repo", (GitHubListRecentAnalysesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRecentAnalyses_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRecentAnalyses("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRecentAnalyses_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listRecentAnalyses("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRecentAnalyses_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRecentAnalyses(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAnalysis_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodeScanningAnalysis.class, "code-scanning-analysis.json")));

        final Optional<GitHubCodeScanningAnalysis> result = api().getAnalysis("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningAnalysis());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/analyses/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAnalysis_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeScanningAnalysis> result = api().getAnalysis("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAnalysis_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAnalysis(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAnalysisSarif_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final Optional<String> text = api().getAnalysisSarif("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/analyses/3000000000");
            softly.assertThat(request.headers().get("Accept")).contains("application/sarif+json");
        });
    }

    @Test
    void getAnalysisSarif_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<String> text = api().getAnalysisSarif("owner", "repo", 3_000_000_000L);

        assertThat(text).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAnalysisSarif_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAnalysisSarif(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAnalysis_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningAnalysisDeletion.class, "code-scanning-analysis-deletion.json")));

        final GitHubCodeScanningAnalysisDeletion result = api().deleteAnalysis("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAnalysisDeletion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/code-scanning/analyses/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAnalysis_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteAnalysis("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deleteAnalysis_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningAnalysisDeletion.class, "code-scanning-analysis-deletion.json")));

        api().deleteAnalysis("owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.deleteAnalysisFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("confirm_delete", "confirm_delete");
    }

    @Test
    void deleteAnalysis_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAnalysis("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAnalysis_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAnalysis(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCodeqlDatabases_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCodeqlDatabases("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCodeqlDatabases_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCodeqlDatabases("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCodeqlDatabases_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningCodeqlDatabase.class, "code-scanning-codeql-database.json")
                                + "]"));

        final List<GitHubCodeScanningCodeqlDatabase> result = api().listCodeqlDatabases("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CodeScanningCatalogFixtures.codeScanningCodeqlDatabase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/codeql/databases");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCodeqlDatabases_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCodeqlDatabases(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCodeqlDatabase_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCodeqlDatabase("owner", "repo", "language"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCodeqlDatabase_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCodeqlDatabase("owner", "repo", "language"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCodeqlDatabase_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningCodeqlDatabase.class, "code-scanning-codeql-database.json")));

        final Optional<GitHubCodeScanningCodeqlDatabase> result = api().getCodeqlDatabase("owner", "repo", "language");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningCodeqlDatabase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/codeql/databases/language");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCodeqlDatabase_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeScanningCodeqlDatabase> result = api().getCodeqlDatabase("owner", "repo", "language");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCodeqlDatabase_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCodeqlDatabase(value, "repo", "language"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCodeqlDatabaseZip_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getCodeqlDatabaseZip("owner", "repo", "language", OutputStream.nullOutputStream()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCodeqlDatabaseZip_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getCodeqlDatabaseZip("owner", "repo", "language", OutputStream.nullOutputStream()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCodeqlDatabaseZip_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getCodeqlDatabaseZip("owner", "repo", "language", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/zip");
        });
    }

    @Test
    void getCodeqlDatabaseZip_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getCodeqlDatabaseZip("owner", "repo", "language", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("application/zip");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCodeqlDatabaseZip_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getCodeqlDatabaseZip(value, "repo", "language", out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCodeqlDatabase_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCodeqlDatabase("owner", "repo", "language"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCodeqlDatabase_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCodeqlDatabase("owner", "repo", "language"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCodeqlDatabase_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCodeqlDatabase("owner", "repo", "language");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/code-scanning/codeql/databases/language");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCodeqlDatabase_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCodeqlDatabase("owner", "repo", "language"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCodeqlDatabase_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCodeqlDatabase(value, "repo", "language"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createVariantAnalysis_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createVariantAnalysis(
                "owner", "repo", CodeScanningCatalogFixtures.createVariantAnalysisPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createVariantAnalysis_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createVariantAnalysis(
                "owner", "repo", CodeScanningCatalogFixtures.createVariantAnalysisPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createVariantAnalysis_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningVariantAnalysis.class, "code-scanning-variant-analysis.json")));

        final GitHubCodeScanningVariantAnalysis result = api().createVariantAnalysis(
                        "owner", "repo", CodeScanningCatalogFixtures.createVariantAnalysisPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningVariantAnalysis());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/code-scanning/codeql/variant-analyses");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"language\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createVariantAnalysis_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createVariantAnalysis(
                        "owner", "repo", CodeScanningCatalogFixtures.createVariantAnalysisPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createVariantAnalysis_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createVariantAnalysis("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createVariantAnalysis_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubCreateVariantAnalysisPayload payload = CodeScanningCatalogFixtures.createVariantAnalysisPayload();

        final Throwable thrown = catchThrowable(() -> api.createVariantAnalysis(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getVariantAnalysis_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getVariantAnalysis("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getVariantAnalysis_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getVariantAnalysis("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getVariantAnalysis_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningVariantAnalysis.class, "code-scanning-variant-analysis.json")));

        final Optional<GitHubCodeScanningVariantAnalysis> result =
                api().getVariantAnalysis("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningVariantAnalysis());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getVariantAnalysis_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeScanningVariantAnalysis> result =
                api().getVariantAnalysis("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getVariantAnalysis_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getVariantAnalysis(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getVariantAnalysisRepoTask_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.getVariantAnalysisRepoTask("owner", "repo", 3_000_000_000L, "repo_owner", "repo_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getVariantAnalysisRepoTask_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.getVariantAnalysisRepoTask("owner", "repo", 3_000_000_000L, "repo_owner", "repo_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getVariantAnalysisRepoTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningVariantAnalysisRepoTask.class,
                                "code-scanning-variant-analysis-repo-task.json")));

        final Optional<GitHubCodeScanningVariantAnalysisRepoTask> result =
                api().getVariantAnalysisRepoTask("owner", "repo", 3_000_000_000L, "repo_owner", "repo_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepoTask());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "GET /repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000/repos/repo_owner/repo_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getVariantAnalysisRepoTask_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeScanningVariantAnalysisRepoTask> result =
                api().getVariantAnalysisRepoTask("owner", "repo", 3_000_000_000L, "repo_owner", "repo_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getVariantAnalysisRepoTask_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getVariantAnalysisRepoTask(value, "repo", 3_000_000_000L, "repo_owner", "repo_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDefaultSetup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningDefaultSetup.class, "code-scanning-default-setup.json")));

        final GitHubCodeScanningDefaultSetup result = api().getDefaultSetup("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningDefaultSetup());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/default-setup");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDefaultSetup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getDefaultSetup("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDefaultSetup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDefaultSetup(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateDefaultSetup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningDefaultSetupUpdateResponse.class,
                                "code-scanning-default-setup-update-response.json")));

        final Optional<GitHubCodeScanningDefaultSetupUpdateResponse> result =
                api().updateDefaultSetup("owner", "repo", CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdateResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/code-scanning/default-setup");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateDefaultSetup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateDefaultSetup(
                        "owner", "repo", CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateDefaultSetup_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCodeScanningDefaultSetupUpdateResponse> result =
                api().updateDefaultSetup("owner", "repo", CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate());

        assertThat(result).isEmpty();
    }

    @Test
    void updateDefaultSetup_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateDefaultSetup("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateDefaultSetup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubCodeScanningDefaultSetupUpdate payload =
                CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate();

        final Throwable thrown = catchThrowable(() -> api.updateDefaultSetup(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void uploadSarif_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningSarifsReceipt.class, "code-scanning-sarifs-receipt.json")));

        final GitHubCodeScanningSarifsReceipt result =
                api().uploadSarif("owner", "repo", CodeScanningCatalogFixtures.uploadSarifPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningSarifsReceipt());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/code-scanning/sarifs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"commit_sha\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void uploadSarif_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().uploadSarif("owner", "repo", CodeScanningCatalogFixtures.uploadSarifPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void uploadSarif_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.uploadSarif("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void uploadSarif_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
        final GitHubUploadSarifPayload payload = CodeScanningCatalogFixtures.uploadSarifPayload();

        final Throwable thrown = catchThrowable(() -> api.uploadSarif(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSarif_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodeScanningSarifsStatus.class, "code-scanning-sarifs-status.json")));

        final Optional<GitHubCodeScanningSarifsStatus> result = api().getSarif("owner", "repo", "sarif_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningSarifsStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/code-scanning/sarifs/sarif_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSarif_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeScanningSarifsStatus> result = api().getSarif("owner", "repo", "sarif_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSarif_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSarif(value, "repo", "sarif_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAlertsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAlertsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodeScanningAlertsApi otherFlavor =
                new GitHubCodeScanningAlertsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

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
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningOrganizationAlertItems> page = api().listAlertsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-scanning/alerts");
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
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningOrganizationAlertItems> page = api().listAlertsForEnterprise(
                        "enterprise", CodeScanningCatalogFixtures.listAlertsForEnterpriseFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("tool_name", "tool_name");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningOrganizationAlertItems> page =
                api().listAlertsForEnterprise("enterprise", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-scanning/alerts");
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
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]"));

        final GitHubPage<GitHubCodeScanningOrganizationAlertItems> page = api().listAlertsForEnterprise(
                        "enterprise",
                        CodeScanningCatalogFixtures.listAlertsForEnterpriseFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code-scanning/alerts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("tool_name", "tool_name");
        });
    }

    @Test
    void listAlertsForEnterprise_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAlertsForEnterprise("enterprise", (GitHubListAlertsForEnterpriseFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAlertsForEnterprise("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAlertsForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodeScanningAlertsApi api = api();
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
        final GitHubCodeScanningAlertsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAlertsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
