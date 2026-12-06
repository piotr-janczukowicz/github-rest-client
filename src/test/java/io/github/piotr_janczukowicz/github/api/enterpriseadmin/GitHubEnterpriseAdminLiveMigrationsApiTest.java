package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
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
class GitHubEnterpriseAdminLiveMigrationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminLiveMigrationsApi api() {
        return new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminLiveMigrationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void liveMigrationList_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::liveMigrationList);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationList_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::liveMigrationList);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationList_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubLiveMigrationList.class, "live-migration-list.json")));

        final GitHubLiveMigrationList result = api().liveMigrationList();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.liveMigrationList());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprise/live-migrations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void liveMigrationList_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().liveMigrationList());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void liveMigrationList_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubLiveMigrationList.class, "live-migration-list.json")));

        api().liveMigrationList(EnterpriseAdminCatalogFixtures.liveMigrationListFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page_size", "1");
    }

    @Test
    void liveMigrationList_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubLiveMigrationList.class, "live-migration-list.json")));

        api().liveMigrationList(GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("after", "c");
    }

    @Test
    void liveMigrationList_shouldSendThePageRequest_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubLiveMigrationList.class, "live-migration-list.json")));

        api().liveMigrationList(
                        EnterpriseAdminCatalogFixtures.liveMigrationListFilter(), GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("after", "c");
    }

    @Test
    void liveMigrationList_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationList((GitHubLiveMigrationListFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationList_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationList((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationList_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationList(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationCreate_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.liveMigrationCreate(EnterpriseAdminCatalogFixtures.liveMigrationCreatePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationCreate_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.liveMigrationCreate(EnterpriseAdminCatalogFixtures.liveMigrationCreatePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationCreate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubLiveMigrationCreateResponse.class, "live-migration-create-response.json")));

        final GitHubLiveMigrationCreateResponse result =
                api().liveMigrationCreate(EnterpriseAdminCatalogFixtures.liveMigrationCreatePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.liveMigrationCreateResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /enterprise/live-migrations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"source_organization_login\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void liveMigrationCreate_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().liveMigrationCreate(EnterpriseAdminCatalogFixtures.liveMigrationCreatePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void liveMigrationCreate_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationCreate(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationGet_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationGet("migration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationGet_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationGet("migration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationGet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubLiveMigrationDetails.class, "live-migration-details.json")));

        final Optional<GitHubLiveMigrationDetails> result = api().liveMigrationGet("migration_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.liveMigrationDetails());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprise/live-migrations/migration_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void liveMigrationGet_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubLiveMigrationDetails> result = api().liveMigrationGet("migration_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void liveMigrationGet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationGet(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("migrationId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationCancel_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationCancel("migration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationCancel_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationCancel("migration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationCancel_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().liveMigrationCancel("migration_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprise/live-migrations/migration_id/cancel");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void liveMigrationCancel_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().liveMigrationCancel("migration_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void liveMigrationCancel_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationCancel(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("migrationId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationCutover_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationCutover(
                "migration_id", EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationCutover_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationCutover(
                "migration_id", EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationCutover_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().liveMigrationCutover("migration_id", EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprise/live-migrations/migration_id/cutover");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"force\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void liveMigrationCutover_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().liveMigrationCutover(
                        "migration_id", EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void liveMigrationCutover_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationCutover("migration_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void liveMigrationCutover_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();
        final GitHubLiveMigrationCutoverPayload payload = EnterpriseAdminCatalogFixtures.liveMigrationCutoverPayload();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationCutover(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("migrationId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationCutoverWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationCutover("migration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationCutoverWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationCutover("migration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationCutoverWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().liveMigrationCutover("migration_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprise/live-migrations/migration_id/cutover");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void liveMigrationCutoverWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().liveMigrationCutover("migration_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void liveMigrationCutoverWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationCutover(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("migrationId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationPause_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationPause("migration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationPause_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationPause("migration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationPause_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().liveMigrationPause("migration_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprise/live-migrations/migration_id/pause");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void liveMigrationPause_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().liveMigrationPause("migration_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void liveMigrationPause_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationPause(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("migrationId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationResume_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationResume("migration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationResume_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationResume("migration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationResume_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().liveMigrationResume("migration_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprise/live-migrations/migration_id/resume");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void liveMigrationResume_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().liveMigrationResume("migration_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void liveMigrationResume_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationResume(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("migrationId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationRevertCutover_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationRevertCutover("migration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationRevertCutover_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationRevertCutover("migration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationRevertCutover_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubLiveMigrationRevertCutoverResult.class,
                                "live-migration-revert-cutover-result.json")));

        final GitHubLiveMigrationRevertCutoverResult result = api().liveMigrationRevertCutover("migration_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.liveMigrationRevertCutoverResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprise/live-migrations/migration_id/revert-cutover");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void liveMigrationRevertCutover_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().liveMigrationRevertCutover("migration_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void liveMigrationRevertCutover_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationRevertCutover(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("migrationId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void liveMigrationStart_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationStart("migration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void liveMigrationStart_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi otherFlavor =
                new GitHubEnterpriseAdminLiveMigrationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.liveMigrationStart("migration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void liveMigrationStart_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().liveMigrationStart("migration_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprise/live-migrations/migration_id/start");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void liveMigrationStart_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().liveMigrationStart("migration_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void liveMigrationStart_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLiveMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.liveMigrationStart(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("migrationId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
