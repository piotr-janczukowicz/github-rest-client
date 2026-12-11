package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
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
class GitHubSecretScanningCustomPatternsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubSecretScanningCustomPatternsApi api() {
        return new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSecretScanningCustomPatternsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgCustomPatterns_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.listOrgCustomPatterns("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrgCustomPatterns_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.listOrgCustomPatterns("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrgCustomPatterns_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page = api().listOrgCustomPatterns("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/secret-scanning/custom-patterns");
        });
    }

    @Test
    void listOrgCustomPatterns_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page = api().listOrgCustomPatterns(
                        "org", SecretScanningCatalogFixtures.listSecretScanningCustomPatternsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/secret-scanning/custom-patterns");
            softly.assertThat(request.uri()).hasParameter("state", "published");
        });
    }

    @Test
    void listOrgCustomPatterns_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page =
                api().listOrgCustomPatterns("org", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/secret-scanning/custom-patterns");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listOrgCustomPatterns_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page = api().listOrgCustomPatterns(
                        "org",
                        SecretScanningCatalogFixtures.listSecretScanningCustomPatternsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/secret-scanning/custom-patterns");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("state", "published");
        });
    }

    @Test
    void listOrgCustomPatterns_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listOrgCustomPatterns("org", (GitHubListSecretScanningCustomPatternsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgCustomPatterns_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgCustomPatterns("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgCustomPatterns_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listOrgCustomPatterns("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgCustomPatterns(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkCreateOrgCustomPatterns_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkCreateOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkCreateOrgCustomPatterns_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkCreateOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkCreateOrgCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBulkCreateSecretScanningCustomPatternsResult.class,
                                "bulk-create-secret-scanning-custom-patterns-result.json")));

        final GitHubBulkCreateSecretScanningCustomPatternsResult result = api().bulkCreateOrgCustomPatterns(
                        "org", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/secret-scanning/custom-patterns");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"patterns\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkCreateOrgCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkCreateOrgCustomPatterns(
                        "org", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkCreateOrgCustomPatterns_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkCreateOrgCustomPatterns("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkCreateOrgCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubBulkCreateSecretScanningCustomPatternsPayload payload =
                SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkCreateOrgCustomPatterns(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkDeleteOrgCustomPatterns_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkDeleteOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkDeleteOrgCustomPatterns_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkDeleteOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkDeleteOrgCustomPatterns_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().bulkDeleteOrgCustomPatterns(
                        "org", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/secret-scanning/custom-patterns");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"patterns\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkDeleteOrgCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkDeleteOrgCustomPatterns(
                        "org", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkDeleteOrgCustomPatterns_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkDeleteOrgCustomPatterns("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkDeleteOrgCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubBulkDeleteSecretScanningCustomPatternsPayload payload =
                SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkDeleteOrgCustomPatterns(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkDryRunOrgCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkDryRunOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkDryRunOrgCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkDryRunOrgCustomPatterns(
                "org", SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkDryRunOrgCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBulkDryRunOrgCustomPatternsResponse.class,
                                "bulk-dry-run-org-custom-patterns-response.json")));

        final GitHubBulkDryRunOrgCustomPatternsResponse result = api().bulkDryRunOrgCustomPatterns(
                        "org", SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/secret-scanning/custom-patterns/dry-runs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"patterns\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkDryRunOrgCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkDryRunOrgCustomPatterns(
                        "org", SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkDryRunOrgCustomPatterns_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkDryRunOrgCustomPatterns("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkDryRunOrgCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubBulkDryRunOrgCustomPatternsPayload payload =
                SecretScanningCatalogFixtures.bulkDryRunOrgCustomPatternsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkDryRunOrgCustomPatterns(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBulkDryRunOrgCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getBulkDryRunOrgCustomPatterns("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getBulkDryRunOrgCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getBulkDryRunOrgCustomPatterns("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getBulkDryRunOrgCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningCustomPatternBulkDryRunStatus.class,
                                "secret-scanning-custom-pattern-bulk-dry-run-status.json")));

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                api().getBulkDryRunOrgCustomPatterns("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .contains(SecretScanningCatalogFixtures.secretScanningCustomPatternBulkDryRunStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBulkDryRunOrgCustomPatterns_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                api().getBulkDryRunOrgCustomPatterns("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBulkDryRunOrgCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBulkDryRunOrgCustomPatterns(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelBulkDryRunOrgCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.cancelBulkDryRunOrgCustomPatterns("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void cancelBulkDryRunOrgCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.cancelBulkDryRunOrgCustomPatterns("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void cancelBulkDryRunOrgCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCancelBulkDryRunOrgCustomPatternsResponse.class,
                                "cancel-bulk-dry-run-org-custom-patterns-response.json")));

        final GitHubCancelBulkDryRunOrgCustomPatternsResponse result =
                api().cancelBulkDryRunOrgCustomPatterns("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SecretScanningCatalogFixtures.cancelBulkDryRunOrgCustomPatternsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/secret-scanning/custom-patterns/dry-runs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void cancelBulkDryRunOrgCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().cancelBulkDryRunOrgCustomPatterns("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelBulkDryRunOrgCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cancelBulkDryRunOrgCustomPatterns(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrgCustomPattern_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateOrgCustomPattern(
                "org", 3_000_000_000L, SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateOrgCustomPattern_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateOrgCustomPattern(
                "org", 3_000_000_000L, SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateOrgCustomPattern_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningCustomPattern.class, "secret-scanning-custom-pattern.json")));

        final GitHubSecretScanningCustomPattern result = api().updateOrgCustomPattern(
                        "org",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningCustomPattern());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/secret-scanning/custom-patterns/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"pattern\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrgCustomPattern_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateOrgCustomPattern(
                        "org",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrgCustomPattern_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrgCustomPattern("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrgCustomPattern_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubUpdateSecretScanningCustomPatternPayload payload =
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrgCustomPattern(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoCustomPatterns_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.listRepoCustomPatterns("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepoCustomPatterns_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.listRepoCustomPatterns("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepoCustomPatterns_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page =
                api().listRepoCustomPatterns("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/custom-patterns");
        });
    }

    @Test
    void listRepoCustomPatterns_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page = api().listRepoCustomPatterns(
                        "owner", "repo", SecretScanningCatalogFixtures.listSecretScanningCustomPatternsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/custom-patterns");
            softly.assertThat(request.uri()).hasParameter("state", "published");
        });
    }

    @Test
    void listRepoCustomPatterns_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page =
                api().listRepoCustomPatterns("owner", "repo", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/custom-patterns");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listRepoCustomPatterns_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page = api().listRepoCustomPatterns(
                        "owner",
                        "repo",
                        SecretScanningCatalogFixtures.listSecretScanningCustomPatternsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/custom-patterns");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("state", "published");
        });
    }

    @Test
    void listRepoCustomPatterns_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepoCustomPatterns("owner", "repo", (GitHubListSecretScanningCustomPatternsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoCustomPatterns_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoCustomPatterns("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoCustomPatterns_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listRepoCustomPatterns("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoCustomPatterns(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkCreateRepoCustomPatterns_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkCreateRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkCreateRepoCustomPatterns_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkCreateRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkCreateRepoCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBulkCreateSecretScanningCustomPatternsResult.class,
                                "bulk-create-secret-scanning-custom-patterns-result.json")));

        final GitHubBulkCreateSecretScanningCustomPatternsResult result = api().bulkCreateRepoCustomPatterns(
                        "owner", "repo", SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/secret-scanning/custom-patterns");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"patterns\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkCreateRepoCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkCreateRepoCustomPatterns(
                        "owner",
                        "repo",
                        SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkCreateRepoCustomPatterns_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkCreateRepoCustomPatterns("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkCreateRepoCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubBulkCreateSecretScanningCustomPatternsPayload payload =
                SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkCreateRepoCustomPatterns(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkDeleteRepoCustomPatterns_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkDeleteRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkDeleteRepoCustomPatterns_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkDeleteRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkDeleteRepoCustomPatterns_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().bulkDeleteRepoCustomPatterns(
                        "owner", "repo", SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/secret-scanning/custom-patterns");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"patterns\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkDeleteRepoCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkDeleteRepoCustomPatterns(
                        "owner",
                        "repo",
                        SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkDeleteRepoCustomPatterns_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkDeleteRepoCustomPatterns("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkDeleteRepoCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubBulkDeleteSecretScanningCustomPatternsPayload payload =
                SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkDeleteRepoCustomPatterns(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkDryRunRepoCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkDryRunRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkDryRunRepoCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkDryRunRepoCustomPatterns(
                "owner", "repo", SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkDryRunRepoCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBulkDryRunRepoCustomPatternsResponse.class,
                                "bulk-dry-run-repo-custom-patterns-response.json")));

        final GitHubBulkDryRunRepoCustomPatternsResponse result = api().bulkDryRunRepoCustomPatterns(
                        "owner", "repo", SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/secret-scanning/custom-patterns/dry-runs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"patterns\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkDryRunRepoCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkDryRunRepoCustomPatterns(
                        "owner", "repo", SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkDryRunRepoCustomPatterns_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkDryRunRepoCustomPatterns("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkDryRunRepoCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubBulkDryRunRepoCustomPatternsPayload payload =
                SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkDryRunRepoCustomPatterns(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBulkDryRunRepoCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getBulkDryRunRepoCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getBulkDryRunRepoCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningCustomPatternBulkDryRunStatus.class,
                                "secret-scanning-custom-pattern-bulk-dry-run-status.json")));

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                api().getBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .contains(SecretScanningCatalogFixtures.secretScanningCustomPatternBulkDryRunStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBulkDryRunRepoCustomPatterns_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                api().getBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBulkDryRunRepoCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getBulkDryRunRepoCustomPatterns(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelBulkDryRunRepoCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.cancelBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void cancelBulkDryRunRepoCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.cancelBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void cancelBulkDryRunRepoCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCancelBulkDryRunRepoCustomPatternsResponse.class,
                                "cancel-bulk-dry-run-repo-custom-patterns-response.json")));

        final GitHubCancelBulkDryRunRepoCustomPatternsResponse result =
                api().cancelBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SecretScanningCatalogFixtures.cancelBulkDryRunRepoCustomPatternsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/secret-scanning/custom-patterns/dry-runs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void cancelBulkDryRunRepoCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().cancelBulkDryRunRepoCustomPatterns("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelBulkDryRunRepoCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.cancelBulkDryRunRepoCustomPatterns(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepoCustomPattern_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateRepoCustomPattern(
                "owner",
                "repo",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateRepoCustomPattern_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateRepoCustomPattern(
                "owner",
                "repo",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateRepoCustomPattern_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningCustomPattern.class, "secret-scanning-custom-pattern.json")));

        final GitHubSecretScanningCustomPattern result = api().updateRepoCustomPattern(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningCustomPattern());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/secret-scanning/custom-patterns/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"pattern\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepoCustomPattern_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepoCustomPattern(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRepoCustomPattern_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepoCustomPattern("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepoCustomPattern_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubUpdateSecretScanningCustomPatternPayload payload =
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateRepoCustomPattern(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterpriseCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterpriseCustomPatterns("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listEnterpriseCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterpriseCustomPatterns("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listEnterpriseCustomPatterns_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.listEnterpriseCustomPatterns("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listEnterpriseCustomPatterns_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.listEnterpriseCustomPatterns("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listEnterpriseCustomPatterns_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page =
                api().listEnterpriseCustomPatterns("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/custom-patterns");
        });
    }

    @Test
    void listEnterpriseCustomPatterns_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page = api().listEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.listEnterpriseCustomPatternsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/custom-patterns");
            softly.assertThat(request.uri()).hasParameter("state", "published");
        });
    }

    @Test
    void listEnterpriseCustomPatterns_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page =
                api().listEnterpriseCustomPatterns("enterprise", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/custom-patterns");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listEnterpriseCustomPatterns_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubSecretScanningCustomPatternWithDryRun.class,
                                        "secret-scanning-custom-pattern-with-dry-run.json")
                                + "]"));

        final GitHubPage<GitHubSecretScanningCustomPatternWithDryRun> page = api().listEnterpriseCustomPatterns(
                        "enterprise",
                        SecretScanningCatalogFixtures.listEnterpriseCustomPatternsFilter(),
                        GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(SecretScanningCatalogFixtures.secretScanningCustomPatternWithDryRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/custom-patterns");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("state", "published");
        });
    }

    @Test
    void listEnterpriseCustomPatterns_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listEnterpriseCustomPatterns("enterprise", (GitHubListEnterpriseCustomPatternsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterpriseCustomPatterns_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEnterpriseCustomPatterns("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterpriseCustomPatterns_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listEnterpriseCustomPatterns("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEnterpriseCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEnterpriseCustomPatterns(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkCreateEnterpriseCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkCreateEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkCreateEnterpriseCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkCreateEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkCreateEnterpriseCustomPatterns_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkCreateEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkCreateEnterpriseCustomPatterns_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkCreateEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkCreateEnterpriseCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBulkCreateEnterpriseCustomPatternsResult.class,
                                "bulk-create-enterprise-custom-patterns-result.json")));

        final GitHubBulkCreateEnterpriseCustomPatternsResult result = api().bulkCreateEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/secret-scanning/custom-patterns");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"patterns\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkCreateEnterpriseCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkCreateEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkCreateEnterpriseCustomPatterns_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkCreateEnterpriseCustomPatterns("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkCreateEnterpriseCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubBulkCreateEnterpriseCustomPatternsPayload payload =
                SecretScanningCatalogFixtures.bulkCreateEnterpriseCustomPatternsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkCreateEnterpriseCustomPatterns(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkDeleteEnterpriseCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkDeleteEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkDeleteEnterpriseCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkDeleteEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkDeleteEnterpriseCustomPatterns_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkDeleteEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkDeleteEnterpriseCustomPatterns_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.bulkDeleteEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkDeleteEnterpriseCustomPatterns_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().bulkDeleteEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/secret-scanning/custom-patterns");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"patterns\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkDeleteEnterpriseCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkDeleteEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkDeleteEnterpriseCustomPatterns_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkDeleteEnterpriseCustomPatterns("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkDeleteEnterpriseCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubBulkDeleteEnterpriseCustomPatternsPayload payload =
                SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkDeleteEnterpriseCustomPatterns(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkDryRunEnterpriseCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkDryRunEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void bulkDryRunEnterpriseCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.bulkDryRunEnterpriseCustomPatterns(
                "enterprise", SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void bulkDryRunEnterpriseCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubBulkDryRunEnterpriseCustomPatternsResponse.class,
                                "bulk-dry-run-enterprise-custom-patterns-response.json")));

        final GitHubBulkDryRunEnterpriseCustomPatternsResponse result = api().bulkDryRunEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/secret-scanning/custom-patterns/dry-runs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"patterns\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void bulkDryRunEnterpriseCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkDryRunEnterpriseCustomPatterns(
                        "enterprise", SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void bulkDryRunEnterpriseCustomPatterns_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkDryRunEnterpriseCustomPatterns("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkDryRunEnterpriseCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubBulkDryRunEnterpriseCustomPatternsPayload payload =
                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload();

        final Throwable thrown = catchThrowable(() -> api.bulkDryRunEnterpriseCustomPatterns(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBulkDryRunEnterpriseCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getBulkDryRunEnterpriseCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getBulkDryRunEnterpriseCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningCustomPatternBulkDryRunStatus.class,
                                "secret-scanning-custom-pattern-bulk-dry-run-status.json")));

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                api().getBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .contains(SecretScanningCatalogFixtures.secretScanningCustomPatternBulkDryRunStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBulkDryRunEnterpriseCustomPatterns_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubSecretScanningCustomPatternBulkDryRunStatus> result =
                api().getBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBulkDryRunEnterpriseCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBulkDryRunEnterpriseCustomPatterns(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelBulkDryRunEnterpriseCustomPatterns_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.cancelBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void cancelBulkDryRunEnterpriseCustomPatterns_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.cancelBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void cancelBulkDryRunEnterpriseCustomPatterns_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCancelBulkDryRunEnterpriseCustomPatternsResponse.class,
                                "cancel-bulk-dry-run-enterprise-custom-patterns-response.json")));

        final GitHubCancelBulkDryRunEnterpriseCustomPatternsResponse result =
                api().cancelBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SecretScanningCatalogFixtures.cancelBulkDryRunEnterpriseCustomPatternsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/secret-scanning/custom-patterns/dry-runs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void cancelBulkDryRunEnterpriseCustomPatterns_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().cancelBulkDryRunEnterpriseCustomPatterns("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelBulkDryRunEnterpriseCustomPatterns_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.cancelBulkDryRunEnterpriseCustomPatterns(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnterpriseCustomPattern_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseCustomPattern(
                "enterprise",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterpriseCustomPattern_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningCustomPatternsApi otherFlavor =
                new GitHubSecretScanningCustomPatternsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseCustomPattern(
                "enterprise",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterpriseCustomPattern_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateEnterpriseCustomPattern(
                "enterprise",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterpriseCustomPattern_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubSecretScanningCustomPatternsApi oldGhes = new GitHubSecretScanningCustomPatternsApi(
                GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.updateEnterpriseCustomPattern(
                "enterprise",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterpriseCustomPattern_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningCustomPattern.class, "secret-scanning-custom-pattern.json")));

        final GitHubSecretScanningCustomPattern result = api().updateEnterpriseCustomPattern(
                        "enterprise",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningCustomPattern());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/secret-scanning/custom-patterns/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"pattern\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnterpriseCustomPattern_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnterpriseCustomPattern(
                        "enterprise",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnterpriseCustomPattern_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnterpriseCustomPattern("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnterpriseCustomPattern_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningCustomPatternsApi api = api();
        final GitHubUpdateSecretScanningCustomPatternPayload payload =
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnterpriseCustomPattern(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
