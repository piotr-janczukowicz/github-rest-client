package io.github.piotr_janczukowicz.github.api.actions;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubActionsCacheApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsCacheApi api() {
        return new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsCacheApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getActionsCacheRetentionLimitForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheRetentionLimitForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getActionsCacheRetentionLimitForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheRetentionLimitForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getActionsCacheRetentionLimitForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheRetentionLimitForEnterprise.class,
                                "actions-cache-retention-limit-for-enterprise.json")));

        final GitHubActionsCacheRetentionLimitForEnterprise result =
                api().getActionsCacheRetentionLimitForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/cache/retention-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheRetentionLimitForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheRetentionLimitForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheRetentionLimitForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheRetentionLimitForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setActionsCacheRetentionLimitForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheRetentionLimitForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setActionsCacheRetentionLimitForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheRetentionLimitForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setActionsCacheRetentionLimitForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setActionsCacheRetentionLimitForEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/cache/retention-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"max_cache_retention_days\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setActionsCacheRetentionLimitForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setActionsCacheRetentionLimitForEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setActionsCacheRetentionLimitForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setActionsCacheRetentionLimitForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setActionsCacheRetentionLimitForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubActionsCacheRetentionLimitForEnterprise payload =
                ActionsCatalogFixtures.actionsCacheRetentionLimitForEnterprise();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheRetentionLimitForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheStorageLimitForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheStorageLimitForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getActionsCacheStorageLimitForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheStorageLimitForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getActionsCacheStorageLimitForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheStorageLimitForEnterprise.class,
                                "actions-cache-storage-limit-for-enterprise.json")));

        final GitHubActionsCacheStorageLimitForEnterprise result =
                api().getActionsCacheStorageLimitForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/cache/storage-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheStorageLimitForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheStorageLimitForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheStorageLimitForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheStorageLimitForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setActionsCacheStorageLimitForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheStorageLimitForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setActionsCacheStorageLimitForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheStorageLimitForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setActionsCacheStorageLimitForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setActionsCacheStorageLimitForEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/cache/storage-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"max_cache_size_gb\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setActionsCacheStorageLimitForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setActionsCacheStorageLimitForEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setActionsCacheStorageLimitForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheStorageLimitForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setActionsCacheStorageLimitForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubActionsCacheStorageLimitForEnterprise payload =
                ActionsCatalogFixtures.actionsCacheStorageLimitForEnterprise();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheStorageLimitForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheRetentionLimitForOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getActionsCacheRetentionLimitForOrganization("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getActionsCacheRetentionLimitForOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getActionsCacheRetentionLimitForOrganization("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getActionsCacheRetentionLimitForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheRetentionLimitForOrganization.class,
                                "actions-cache-retention-limit-for-organization.json")));

        final GitHubActionsCacheRetentionLimitForOrganization result =
                api().getActionsCacheRetentionLimitForOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /organizations/org/actions/cache/retention-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheRetentionLimitForOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheRetentionLimitForOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheRetentionLimitForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheRetentionLimitForOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setActionsCacheRetentionLimitForOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheRetentionLimitForOrganization(
                "org", ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setActionsCacheRetentionLimitForOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheRetentionLimitForOrganization(
                "org", ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setActionsCacheRetentionLimitForOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setActionsCacheRetentionLimitForOrganization(
                        "org", ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /organizations/org/actions/cache/retention-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"max_cache_retention_days\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setActionsCacheRetentionLimitForOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setActionsCacheRetentionLimitForOrganization(
                        "org", ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setActionsCacheRetentionLimitForOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheRetentionLimitForOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setActionsCacheRetentionLimitForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubActionsCacheRetentionLimitForOrganization payload =
                ActionsCatalogFixtures.actionsCacheRetentionLimitForOrganization();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheRetentionLimitForOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheStorageLimitForOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getActionsCacheStorageLimitForOrganization("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getActionsCacheStorageLimitForOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getActionsCacheStorageLimitForOrganization("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getActionsCacheStorageLimitForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheStorageLimitForOrganization.class,
                                "actions-cache-storage-limit-for-organization.json")));

        final GitHubActionsCacheStorageLimitForOrganization result =
                api().getActionsCacheStorageLimitForOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /organizations/org/actions/cache/storage-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheStorageLimitForOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheStorageLimitForOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheStorageLimitForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheStorageLimitForOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setActionsCacheStorageLimitForOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheStorageLimitForOrganization(
                "org", ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setActionsCacheStorageLimitForOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheStorageLimitForOrganization(
                "org", ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setActionsCacheStorageLimitForOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setActionsCacheStorageLimitForOrganization(
                        "org", ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /organizations/org/actions/cache/storage-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"max_cache_size_gb\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setActionsCacheStorageLimitForOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setActionsCacheStorageLimitForOrganization(
                        "org", ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setActionsCacheStorageLimitForOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheStorageLimitForOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setActionsCacheStorageLimitForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubActionsCacheStorageLimitForOrganization payload =
                ActionsCatalogFixtures.actionsCacheStorageLimitForOrganization();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheStorageLimitForOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheUsageForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheUsageOrgEnterprise.class,
                                "actions-cache-usage-org-enterprise.json")));

        final GitHubActionsCacheUsageOrgEnterprise result = api().getActionsCacheUsageForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsageOrgEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/cache/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheUsageForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheUsageForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheUsageForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheUsageForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheUsageByRepoForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsCacheUsages.class, "actions-cache-usages.json")));

        final GitHubPage<GitHubActionsCacheUsageByRepository> page = api().getActionsCacheUsageByRepoForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsCacheUsages().repositoryCacheUsages());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/cache/usage-by-repository");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getActionsCacheUsageByRepoForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsCacheUsages.class, "actions-cache-usages.json")));

        final GitHubPage<GitHubActionsCacheUsageByRepository> page =
                api().getActionsCacheUsageByRepoForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsCacheUsages().repositoryCacheUsages());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/cache/usage-by-repository");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getActionsCacheUsageByRepoForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheUsageByRepoForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheUsageByRepoForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheUsageByRepoForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheUsageByRepoForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheUsageByRepoForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheRetentionLimitForRepository_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheRetentionLimitForRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getActionsCacheRetentionLimitForRepository_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheRetentionLimitForRepository("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getActionsCacheRetentionLimitForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheRetentionLimitForRepository.class,
                                "actions-cache-retention-limit-for-repository.json")));

        final GitHubActionsCacheRetentionLimitForRepository result =
                api().getActionsCacheRetentionLimitForRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/cache/retention-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheRetentionLimitForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getActionsCacheRetentionLimitForRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheRetentionLimitForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheRetentionLimitForRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setActionsCacheRetentionLimitForRepository_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheRetentionLimitForRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setActionsCacheRetentionLimitForRepository_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheRetentionLimitForRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setActionsCacheRetentionLimitForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setActionsCacheRetentionLimitForRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/cache/retention-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"max_cache_retention_days\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setActionsCacheRetentionLimitForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setActionsCacheRetentionLimitForRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setActionsCacheRetentionLimitForRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setActionsCacheRetentionLimitForRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setActionsCacheRetentionLimitForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubActionsCacheRetentionLimitForRepository payload =
                ActionsCatalogFixtures.actionsCacheRetentionLimitForRepository();

        final Throwable thrown =
                catchThrowable(() -> api.setActionsCacheRetentionLimitForRepository(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheStorageLimitForRepository_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheStorageLimitForRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getActionsCacheStorageLimitForRepository_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheStorageLimitForRepository("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getActionsCacheStorageLimitForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheStorageLimitForRepository.class,
                                "actions-cache-storage-limit-for-repository.json")));

        final GitHubActionsCacheStorageLimitForRepository result =
                api().getActionsCacheStorageLimitForRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheStorageLimitForRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/cache/storage-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheStorageLimitForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheStorageLimitForRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheStorageLimitForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheStorageLimitForRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setActionsCacheStorageLimitForRepository_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheStorageLimitForRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheStorageLimitForRepository()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setActionsCacheStorageLimitForRepository_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheStorageLimitForRepository(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheStorageLimitForRepository()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setActionsCacheStorageLimitForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setActionsCacheStorageLimitForRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsCacheStorageLimitForRepository());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/cache/storage-limit");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"max_cache_size_gb\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setActionsCacheStorageLimitForRepository_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setActionsCacheStorageLimitForRepository(
                        "owner", "repo", ActionsCatalogFixtures.actionsCacheStorageLimitForRepository()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setActionsCacheStorageLimitForRepository_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setActionsCacheStorageLimitForRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setActionsCacheStorageLimitForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubActionsCacheStorageLimitForRepository payload =
                ActionsCatalogFixtures.actionsCacheStorageLimitForRepository();

        final Throwable thrown =
                catchThrowable(() -> api.setActionsCacheStorageLimitForRepository(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheUsage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheUsageByRepository.class, "actions-cache-usage-by-repository.json")));

        final GitHubActionsCacheUsageByRepository result = api().getActionsCacheUsage("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsageByRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/cache/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheUsage_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheUsage("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheUsage_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheUsage(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheList_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsCacheList.class, "actions-cache-list.json")));

        final GitHubPage<GitHubActionsCache> page = api().getActionsCacheList("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsCacheList().actionsCaches());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/caches");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getActionsCacheList_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsCacheList.class, "actions-cache-list.json")));

        final GitHubPage<GitHubActionsCache> page =
                api().getActionsCacheList("owner", "repo", ActionsCatalogFixtures.listActionsCachesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsCacheList().actionsCaches());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/caches");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void getActionsCacheList_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsCacheList.class, "actions-cache-list.json")));

        final GitHubPage<GitHubActionsCache> page =
                api().getActionsCacheList("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsCacheList().actionsCaches());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/caches");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getActionsCacheList_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsCacheList.class, "actions-cache-list.json")));

        final GitHubPage<GitHubActionsCache> page = api().getActionsCacheList(
                        "owner",
                        "repo",
                        ActionsCatalogFixtures.listActionsCachesFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsCacheList().actionsCaches());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/caches");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("ref", "ref");
        });
    }

    @Test
    void getActionsCacheList_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getActionsCacheList("owner", "repo", (GitHubListActionsCachesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheList_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getActionsCacheList("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheList_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheList("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheList_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheList(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteActionsCacheByKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsCacheList.class, "actions-cache-list.json")));

        final GitHubActionsCacheList result =
                api().deleteActionsCacheByKey("owner", "repo", GitHubDeleteActionsCacheByKeyFilter.of("key"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheList());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /repos/owner/repo/actions/caches");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("key", "key");
        });
    }

    @Test
    void deleteActionsCacheByKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteActionsCacheByKey("owner", "repo", GitHubDeleteActionsCacheByKeyFilter.of("key")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deleteActionsCacheByKey_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsCacheList.class, "actions-cache-list.json")));

        api().deleteActionsCacheByKey("owner", "repo", ActionsCatalogFixtures.deleteActionsCacheByKeyFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("ref", "ref");
    }

    @Test
    void deleteActionsCacheByKey_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteActionsCacheByKey("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteActionsCacheByKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubDeleteActionsCacheByKeyFilter filter = GitHubDeleteActionsCacheByKeyFilter.of("key");

        final Throwable thrown = catchThrowable(() -> api.deleteActionsCacheByKey(value, "repo", filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteActionsCacheById_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteActionsCacheById("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/actions/caches/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteActionsCacheById_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteActionsCacheById("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteActionsCacheById_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteActionsCacheById(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheUsageForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getActionsCacheUsageForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getActionsCacheUsageForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getActionsCacheUsageForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getActionsCacheUsageForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheUsageOrgEnterprise.class,
                                "actions-cache-usage-org-enterprise.json")));

        final GitHubActionsCacheUsageOrgEnterprise result = api().getActionsCacheUsageForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsageOrgEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/cache/usage");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheUsageForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheUsageForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheUsageForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheUsageForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheUsagePolicyForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheUsagePolicyForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getActionsCacheUsagePolicyForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getActionsCacheUsagePolicyForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getActionsCacheUsagePolicyForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheUsagePolicyEnterprise.class,
                                "actions-cache-usage-policy-enterprise.json")));

        final GitHubActionsCacheUsagePolicyEnterprise result =
                api().getActionsCacheUsagePolicyForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/cache/usage-policy");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheUsagePolicyForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheUsagePolicyForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheUsagePolicyForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheUsagePolicyForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setActionsCacheUsagePolicyForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheUsagePolicyForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setActionsCacheUsagePolicyForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheUsagePolicyForEnterprise(
                "enterprise", ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setActionsCacheUsagePolicyForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setActionsCacheUsagePolicyForEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/actions/cache/usage-policy");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repo_cache_size_limit_in_gb\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setActionsCacheUsagePolicyForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setActionsCacheUsagePolicyForEnterprise(
                        "enterprise", ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setActionsCacheUsagePolicyForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheUsagePolicyForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setActionsCacheUsagePolicyForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubActionsCacheUsagePolicyEnterprise payload =
                ActionsCatalogFixtures.actionsCacheUsagePolicyEnterprise();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheUsagePolicyForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getActionsCacheUsagePolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getActionsCacheUsagePolicy("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getActionsCacheUsagePolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getActionsCacheUsagePolicy("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getActionsCacheUsagePolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCacheUsagePolicyForRepository.class,
                                "actions-cache-usage-policy-for-repository.json")));

        final GitHubActionsCacheUsagePolicyForRepository result = api().getActionsCacheUsagePolicy("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/cache/usage-policy");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getActionsCacheUsagePolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getActionsCacheUsagePolicy("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getActionsCacheUsagePolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getActionsCacheUsagePolicy(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setActionsCacheUsagePolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheUsagePolicy(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setActionsCacheUsagePolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsCacheApi otherFlavor =
                new GitHubActionsCacheApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setActionsCacheUsagePolicy(
                "owner", "repo", ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setActionsCacheUsagePolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setActionsCacheUsagePolicy(
                        "owner", "repo", ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/actions/cache/usage-policy");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repo_cache_size_limit_in_gb\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setActionsCacheUsagePolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setActionsCacheUsagePolicy(
                        "owner", "repo", ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setActionsCacheUsagePolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsCacheApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheUsagePolicy("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setActionsCacheUsagePolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsCacheApi api = api();
        final GitHubActionsCacheUsagePolicyForRepository payload =
                ActionsCatalogFixtures.actionsCacheUsagePolicyForRepository();

        final Throwable thrown = catchThrowable(() -> api.setActionsCacheUsagePolicy(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
