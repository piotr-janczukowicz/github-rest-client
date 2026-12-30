package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubManagementCredentials;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseAdminManageGhesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminManageGhesApi api() {
        return new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.consoleCaller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminManageGhesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getManageSsh_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageSsh(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getManageSsh_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageSsh(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getManageSsh_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubManageSshKey.class, "manage-ssh-key.json") + "]"));

        final List<GitHubManageSshKey> result = api().getManageSsh(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageSshKey());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/access/ssh");
        });
    }

    @Test
    void setManageSsh_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setManageSsh(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageSetSshPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setManageSsh_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setManageSsh(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageSetSshPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setManageSsh_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubManageSetSshResult.class, "manage-set-ssh-result.json")
                                + "]"));

        final List<GitHubManageSetSshResult> result = api().setManageSsh(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.manageSetSshPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageSetSshResult());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/access/ssh");
        });
    }

    @Test
    void setManageSsh_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.setManageSsh(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteManageSsh_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteManageSsh(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageDeleteSshPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteManageSsh_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteManageSsh(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageDeleteSshPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteManageSsh_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubManageDeleteSshResult.class, "manage-delete-ssh-result.json")
                                + "]"));

        final List<GitHubManageDeleteSshResult> result = api().deleteManageSsh(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.manageDeleteSshPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageDeleteSshResult());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /manage/v1/access/ssh");
        });
    }

    @Test
    void deleteManageSsh_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.deleteManageSsh(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getChecksSystemRequirements_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getChecksSystemRequirements(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getChecksSystemRequirements_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getChecksSystemRequirements(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getChecksSystemRequirements_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubManageSystemRequirements.class, "manage-system-requirements.json")));

        final GitHubManageSystemRequirements result =
                api().getChecksSystemRequirements(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageSystemRequirements());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /manage/v1/checks/system-requirements");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getChecksSystemRequirements_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getChecksSystemRequirements(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getClusterStatus_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getClusterStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getClusterStatus_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getClusterStatus(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getClusterStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubManageClusterStatus.class, "manage-cluster-status.json")));

        final GitHubManageClusterStatus result = api().getClusterStatus(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageClusterStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/cluster/status");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getClusterStatus_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getClusterStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getManageConfigApplyStatus_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageConfigApplyStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getManageConfigApplyStatus_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageConfigApplyStatus(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getManageConfigApplyStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubManageConfigApplyStatus.class, "manage-config-apply-status.json")));

        final GitHubManageConfigApplyStatus result =
                api().getManageConfigApplyStatus(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageConfigApplyStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/config/apply");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getManageConfigApplyStatus_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getManageConfigApplyStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getManageConfigApplyStatus_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubManageConfigApplyStatus.class, "manage-config-apply-status.json")));

        api().getManageConfigApplyStatus(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.getManageConfigApplyStatusFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("run_id", "run_id");
    }

    @Test
    void getManageConfigApplyStatus_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.getManageConfigApplyStatus(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void postManageRunConfigApply_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.postManageRunConfigApply(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageRunConfigApplyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void postManageRunConfigApply_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.postManageRunConfigApply(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageRunConfigApplyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void postManageRunConfigApply_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubManageRunConfigApplyResult.class, "manage-run-config-apply-result.json")));

        final GitHubManageRunConfigApplyResult result = api().postManageRunConfigApply(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.manageRunConfigApplyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageRunConfigApplyResult());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/config/apply");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"run_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void postManageRunConfigApply_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().postManageRunConfigApply(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.manageRunConfigApplyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void postManageRunConfigApply_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.postManageRunConfigApply(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void postManageRunConfigApplyWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.postManageRunConfigApply(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void postManageRunConfigApplyWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.postManageRunConfigApply(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void postManageRunConfigApplyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubManageRunConfigApplyResult.class, "manage-run-config-apply-result.json")));

        final GitHubManageRunConfigApplyResult result =
                api().postManageRunConfigApply(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageRunConfigApplyResult());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/config/apply");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void postManageRunConfigApplyWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().postManageRunConfigApply(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getManageConfigApplyEvents_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageConfigApplyEvents(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getManageConfigApplyEvents_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageConfigApplyEvents(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getManageConfigApplyEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubManageConfigApplyEvents.class, "manage-config-apply-events.json")));

        final GitHubManageConfigApplyEvents result =
                api().getManageConfigApplyEvents(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageConfigApplyEvents());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/config/apply/events");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getManageConfigApplyEvents_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getManageConfigApplyEvents(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getManageConfigApplyEvents_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubManageConfigApplyEvents.class, "manage-config-apply-events.json")));

        api().getManageConfigApplyEvents(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.getManageConfigApplyEventsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("last_request_id", "last_request_id");
    }

    @Test
    void getManageConfigApplyEvents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.getManageConfigApplyEvents(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void initializeInstanceConfiguration_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.initializeInstanceConfiguration(
                new GitHubManagementCredentials("secret"),
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void initializeInstanceConfiguration_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.initializeInstanceConfiguration(
                new GitHubManagementCredentials("secret"),
                MultipartFormData.builder().text("field", "value").build()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void initializeInstanceConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().initializeInstanceConfiguration(
                        new GitHubManagementCredentials("secret"),
                        MultipartFormData.builder().text("field", "value").build());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/config/init");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void initializeInstanceConfiguration_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().initializeInstanceConfiguration(
                        new GitHubManagementCredentials("secret"),
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void licenseInfo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.licenseInfo(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void licenseInfo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.licenseInfo(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void licenseInfo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubManageLicenseInfo.class, "manage-license-info.json")));

        final GitHubManageLicenseInfo result = api().licenseInfo(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageLicenseInfo());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/config/license");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void licenseInfo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().licenseInfo(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void licenseUpload_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.licenseUpload(
                new GitHubManagementCredentials("secret"),
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void licenseUpload_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.licenseUpload(
                new GitHubManagementCredentials("secret"),
                MultipartFormData.builder().text("field", "value").build()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void licenseUpload_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().licenseUpload(
                        new GitHubManagementCredentials("secret"),
                        MultipartFormData.builder().text("field", "value").build());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /manage/v1/config/license");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void licenseUpload_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().licenseUpload(
                        new GitHubManagementCredentials("secret"),
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void licenseUpload_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().licenseUpload(
                        new GitHubManagementCredentials("secret"),
                        MultipartFormData.builder().text("field", "value").build(),
                        EnterpriseAdminCatalogFixtures.licenseUploadFilter());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("apply", "true");
    }

    @Test
    void licenseUpload_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown = catchThrowable(() -> api.licenseUpload(credentials, form, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void licenseCheck_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.licenseCheck(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void licenseCheck_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.licenseCheck(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void licenseCheck_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubManageLicenseCheck.class, "manage-license-check.json")));

        final GitHubManageLicenseCheck result = api().licenseCheck(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageLicenseCheck());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/config/license/check");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void licenseCheck_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().licenseCheck(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getConfigNodes_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getConfigNodes(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getConfigNodes_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getConfigNodes(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getConfigNodes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubManageConfigNodes.class, "manage-config-nodes.json")));

        final GitHubManageConfigNodes result = api().getConfigNodes(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageConfigNodes());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/config/nodes");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getConfigNodes_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getConfigNodes(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getConfigNodes_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubManageConfigNodes.class, "manage-config-nodes.json")));

        api().getConfigNodes(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.getConfigNodesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("uuid", "uuid");
    }

    @Test
    void getConfigNodes_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.getConfigNodes(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getManageSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageSettings(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getManageSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageSettings(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getManageSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubManageSettings.class, "manage-settings.json")));

        final GitHubManageSettings result = api().getManageSettings(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageSettings());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/config/settings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getManageSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getManageSettings(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setManageSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setManageSettings(new GitHubManagementCredentials("secret"), Map.of("alpha", "x")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setManageSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setManageSettings(new GitHubManagementCredentials("secret"), Map.of("alpha", "x")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setManageSettings_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setManageSettings(new GitHubManagementCredentials("secret"), Map.of("alpha", "x"));

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /manage/v1/config/settings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEqualTo("{\"alpha\":\"x\"}");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setManageSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setManageSettings(new GitHubManagementCredentials("secret"), Map.of("alpha", "x")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setManageSettings_shouldRefuseNull_whenBodyIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.setManageSettings(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getManageMaintenance_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageMaintenance(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getManageMaintenance_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageMaintenance(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getManageMaintenance_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubManageMaintenanceStatus.class, "manage-maintenance-status.json")
                                + "]"));

        final List<GitHubManageMaintenanceStatus> result =
                api().getManageMaintenance(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageMaintenanceStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/maintenance");
        });
    }

    @Test
    void getManageMaintenance_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.getManageMaintenance(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setManageMaintenance_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setManageMaintenance(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageSetMaintenancePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setManageMaintenance_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setManageMaintenance(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageSetMaintenancePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setManageMaintenance_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubManageSetMaintenanceResult.class, "manage-set-maintenance-result.json")
                                + "]"));

        final List<GitHubManageSetMaintenanceResult> result = api().setManageMaintenance(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.manageSetMaintenancePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageSetMaintenanceResult());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/maintenance");
        });
    }

    @Test
    void setManageMaintenance_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.setManageMaintenance(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getReplicationStatus_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getReplicationStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getReplicationStatus_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getReplicationStatus(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getReplicationStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubManageReplicationStatus.class, "manage-replication-status.json")));

        final GitHubManageReplicationStatus result =
                api().getReplicationStatus(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageReplicationStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/replication/status");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getReplicationStatus_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getReplicationStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getReplicationStatus_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubManageReplicationStatus.class, "manage-replication-status.json")));

        api().getReplicationStatus(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.getReplicationStatusFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("uuid", "uuid");
    }

    @Test
    void getReplicationStatus_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.getReplicationStatus(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void applyManageUpgrade_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.applyManageUpgrade(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageApplyUpgradePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void applyManageUpgrade_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.applyManageUpgrade(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageApplyUpgradePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void applyManageUpgrade_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown = catchThrowable(() -> oldGhes.applyManageUpgrade(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageApplyUpgradePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void applyManageUpgrade_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown = catchThrowable(() -> oldGhes.applyManageUpgrade(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageApplyUpgradePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void applyManageUpgrade_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubManageApplyUpgradeResult.class, "manage-apply-upgrade-result.json")
                                + "]"));

        final List<GitHubManageApplyUpgradeResult> result = api().applyManageUpgrade(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.manageApplyUpgradePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageApplyUpgradeResult());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/upgrade/apply");
        });
    }

    @Test
    void applyManageUpgrade_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.applyManageUpgrade(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void downloadManageUpgrade_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.downloadManageUpgrade(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void downloadManageUpgrade_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.downloadManageUpgrade(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void downloadManageUpgrade_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown = catchThrowable(() -> oldGhes.downloadManageUpgrade(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void downloadManageUpgrade_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown = catchThrowable(() -> oldGhes.downloadManageUpgrade(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void downloadManageUpgrade_shouldReturnOk_whenTheStatusIs200() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubManageDownloadUpgradeNodeResult.class,
                                        "manage-download-upgrade-node-result.json")
                                + "]"));

        final GitHubDownloadManageUpgradeResult result = api().downloadManageUpgrade(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(new GitHubDownloadManageUpgradeResult.Ok(
                            List.of(EnterpriseAdminCatalogFixtures.manageDownloadUpgradeNodeResult())));
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/upgrade/download");
        });
    }

    @Test
    void downloadManageUpgrade_shouldReturnAccepted_whenTheStatusIs202() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        202,
                        FileUtils.readString(
                                GitHubManageDownloadUpgradeOrchestration.class,
                                "manage-download-upgrade-orchestration.json")));

        final GitHubDownloadManageUpgradeResult result = api().downloadManageUpgrade(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(new GitHubDownloadManageUpgradeResult.Accepted(
                            EnterpriseAdminCatalogFixtures.manageDownloadUpgradeOrchestration()));
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/upgrade/download");
        });
    }

    @Test
    void downloadManageUpgrade_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().downloadManageUpgrade(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void downloadManageUpgrade_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.downloadManageUpgrade(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.downloadManageUpgrade(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.downloadManageUpgrade(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown =
                catchThrowable(() -> oldGhes.downloadManageUpgrade(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown =
                catchThrowable(() -> oldGhes.downloadManageUpgrade(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldReturnOk_whenTheStatusIs200() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubManageDownloadUpgradeNodeResult.class,
                                        "manage-download-upgrade-node-result.json")
                                + "]"));

        final GitHubDownloadManageUpgradeResult result =
                api().downloadManageUpgrade(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(new GitHubDownloadManageUpgradeResult.Ok(
                            List.of(EnterpriseAdminCatalogFixtures.manageDownloadUpgradeNodeResult())));
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/upgrade/download");
        });
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldReturnAccepted_whenTheStatusIs202() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        202,
                        FileUtils.readString(
                                GitHubManageDownloadUpgradeOrchestration.class,
                                "manage-download-upgrade-orchestration.json")));

        final GitHubDownloadManageUpgradeResult result =
                api().downloadManageUpgrade(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(new GitHubDownloadManageUpgradeResult.Accepted(
                            EnterpriseAdminCatalogFixtures.manageDownloadUpgradeOrchestration()));
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /manage/v1/upgrade/download");
        });
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().downloadManageUpgrade(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getManageUpgradeDownloadStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getManageUpgradeDownloadStatus(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown =
                catchThrowable(() -> oldGhes.getManageUpgradeDownloadStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown =
                catchThrowable(() -> oldGhes.getManageUpgradeDownloadStatus(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubManageUpgradeDownloadStatus.class, "manage-upgrade-download-status.json")));

        final GitHubManageUpgradeDownloadStatus result =
                api().getManageUpgradeDownloadStatus(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageUpgradeDownloadStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/upgrade/download/status");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getManageUpgradeDownloadStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubManageUpgradeDownloadStatus.class, "manage-upgrade-download-status.json")));

        api().getManageUpgradeDownloadStatus(
                        new GitHubManagementCredentials("secret"),
                        EnterpriseAdminCatalogFixtures.getManageUpgradeDownloadStatusFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("uuid", "uuid");
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.getManageUpgradeDownloadStatus(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getManageUpgradeStatus_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageUpgradeStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getManageUpgradeStatus_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getManageUpgradeStatus(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getManageUpgradeStatus_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown =
                catchThrowable(() -> oldGhes.getManageUpgradeStatus(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getManageUpgradeStatus_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi oldGhes =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 21)));

        final Throwable thrown =
                catchThrowable(() -> oldGhes.getManageUpgradeStatus(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getManageUpgradeStatus_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubManageUpgradeStatus.class, "manage-upgrade-status.json")
                                + "]"));

        final List<GitHubManageUpgradeStatus> result =
                api().getManageUpgradeStatus(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageUpgradeStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/upgrade/status");
        });
    }

    @Test
    void getManageUpgradeStatus_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.getManageUpgradeStatus(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getVersion_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getVersion(new GitHubManagementCredentials("secret")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getVersion_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi otherFlavor =
                new GitHubEnterpriseAdminManageGhesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getVersion(new GitHubManagementCredentials("secret")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getVersion_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubManageVersion.class, "manage-version.json") + "]"));

        final List<GitHubManageVersion> result = api().getVersion(new GitHubManagementCredentials("secret"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageVersion());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /manage/v1/version");
        });
    }

    @Test
    void getVersion_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminManageGhesApi api = api();
        final GitHubManagementCredentials credentials = new GitHubManagementCredentials("secret");

        final Throwable thrown = catchThrowable(() -> api.getVersion(credentials, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
