package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.GitHubManagementCredentials;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminManageGhesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminManageGhesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.ghesClient(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminManageGhesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminManageGhesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.ghesClient(HTTP)) {
            request.accept(new GitHubEnterpriseAdminManageGhesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getManageSsh_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/access/ssh",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubManageSshKey.class, "manage-ssh-key.json") + "]"));

        final List<GitHubManageSshKey> result =
                call(api -> api.getManageSsh(new GitHubManagementCredentials("secret")));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageSshKey());
        HTTP.verifyRequested(GET, "/manage/v1/access/ssh");
        HTTP.verifyAbsentBody(GET, "/manage/v1/access/ssh");
    }

    @Test
    void setManageSsh_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/manage/v1/access/ssh",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubManageSetSshResult.class, "manage-set-ssh-result.json") + "]"));

        final List<GitHubManageSetSshResult> result = call(api -> api.setManageSsh(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageSetSshPayload()));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageSetSshResult());
        HTTP.verifyRequested(POST, "/manage/v1/access/ssh");
        HTTP.verifyBody(
                POST,
                "/manage/v1/access/ssh",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.manageSetSshPayload()));
        HTTP.verifyHeader(POST, "/manage/v1/access/ssh", "Content-Type", "application/json");
    }

    @Test
    void deleteManageSsh_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/manage/v1/access/ssh",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubManageDeleteSshResult.class, "manage-delete-ssh-result.json")
                                + "]"));

        final List<GitHubManageDeleteSshResult> result = call(api -> api.deleteManageSsh(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageDeleteSshPayload()));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageDeleteSshResult());
        HTTP.verifyRequested(DELETE, "/manage/v1/access/ssh");
        HTTP.verifyBody(
                DELETE,
                "/manage/v1/access/ssh",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.manageDeleteSshPayload()));
        HTTP.verifyHeader(DELETE, "/manage/v1/access/ssh", "Content-Type", "application/json");
    }

    @Test
    void getChecksSystemRequirements_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/checks/system-requirements",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubManageSystemRequirements.class, "manage-system-requirements.json")));

        final GitHubManageSystemRequirements result =
                call(api -> api.getChecksSystemRequirements(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageSystemRequirements());
        HTTP.verifyRequested(GET, "/manage/v1/checks/system-requirements");
        HTTP.verifyAbsentBody(GET, "/manage/v1/checks/system-requirements");
    }

    @Test
    void getChecksSystemRequirements_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/checks/system-requirements", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.getChecksSystemRequirements(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/checks/system-requirements");
    }

    @Test
    void getClusterStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/cluster/status",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubManageClusterStatus.class, "manage-cluster-status.json")));

        final GitHubManageClusterStatus result =
                call(api -> api.getClusterStatus(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageClusterStatus());
        HTTP.verifyRequested(GET, "/manage/v1/cluster/status");
        HTTP.verifyAbsentBody(GET, "/manage/v1/cluster/status");
    }

    @Test
    void getClusterStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/cluster/status", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.getClusterStatus(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/cluster/status");
    }

    @Test
    void getManageConfigApplyStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/config/apply",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubManageConfigApplyStatus.class, "manage-config-apply-status.json")));

        final GitHubManageConfigApplyStatus result =
                call(api -> api.getManageConfigApplyStatus(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageConfigApplyStatus());
        HTTP.verifyRequested(GET, "/manage/v1/config/apply");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/config/apply", "run_id");
        HTTP.verifyAbsentBody(GET, "/manage/v1/config/apply");
    }

    @Test
    void getManageConfigApplyStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/config/apply", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.getManageConfigApplyStatus(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/config/apply");
    }

    @Test
    void postManageRunConfigApply_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/manage/v1/config/apply",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubManageRunConfigApplyResult.class, "manage-run-config-apply-result.json")));

        final GitHubManageRunConfigApplyResult result = call(api -> api.postManageRunConfigApply(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageRunConfigApplyPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageRunConfigApplyResult());
        HTTP.verifyRequested(POST, "/manage/v1/config/apply");
        HTTP.verifyBody(
                POST,
                "/manage/v1/config/apply",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.manageRunConfigApplyPayload()));
        HTTP.verifyHeader(POST, "/manage/v1/config/apply", "Content-Type", "application/json");
    }

    @Test
    void postManageRunConfigApply_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/manage/v1/config/apply", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request = api -> api.postManageRunConfigApply(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageRunConfigApplyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/manage/v1/config/apply");
    }

    @Test
    void postManageRunConfigApplyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/manage/v1/config/apply",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubManageRunConfigApplyResult.class, "manage-run-config-apply-result.json")));

        final GitHubManageRunConfigApplyResult result =
                call(api -> api.postManageRunConfigApply(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageRunConfigApplyResult());
        HTTP.verifyRequested(POST, "/manage/v1/config/apply");
        HTTP.verifyAbsentBody(POST, "/manage/v1/config/apply");
    }

    @Test
    void postManageRunConfigApplyWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/manage/v1/config/apply", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.postManageRunConfigApply(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/manage/v1/config/apply");
    }

    @Test
    void getManageConfigApplyEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/config/apply/events",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubManageConfigApplyEvents.class, "manage-config-apply-events.json")));

        final GitHubManageConfigApplyEvents result =
                call(api -> api.getManageConfigApplyEvents(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageConfigApplyEvents());
        HTTP.verifyRequested(GET, "/manage/v1/config/apply/events");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/config/apply/events", "last_request_id");
        HTTP.verifyAbsentBody(GET, "/manage/v1/config/apply/events");
    }

    @Test
    void getManageConfigApplyEvents_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/config/apply/events", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.getManageConfigApplyEvents(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/config/apply/events");
    }

    @Test
    void initializeInstanceConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/manage/v1/config/init", GitHubApiStubSupport.noContent());

        run(api -> api.initializeInstanceConfiguration(
                new GitHubManagementCredentials("secret"),
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/manage/v1/config/init");
    }

    @Test
    void initializeInstanceConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/manage/v1/config/init", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminManageGhesApi> request = api -> api.initializeInstanceConfiguration(
                new GitHubManagementCredentials("secret"),
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/manage/v1/config/init");
    }

    @Test
    void licenseInfo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/config/license",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubManageLicenseInfo.class, "manage-license-info.json")));

        final GitHubManageLicenseInfo result = call(api -> api.licenseInfo(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageLicenseInfo());
        HTTP.verifyRequested(GET, "/manage/v1/config/license");
        HTTP.verifyAbsentBody(GET, "/manage/v1/config/license");
    }

    @Test
    void licenseInfo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/config/license", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.licenseInfo(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/config/license");
    }

    @Test
    void licenseUpload_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/manage/v1/config/license", GitHubApiStubSupport.noContent());

        run(api -> api.licenseUpload(
                new GitHubManagementCredentials("secret"),
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(PUT, "/manage/v1/config/license");
        HTTP.verifyNoQueryParam(PUT, "/manage/v1/config/license", "apply");
    }

    @Test
    void licenseUpload_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/manage/v1/config/license", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminManageGhesApi> request = api -> api.licenseUpload(
                new GitHubManagementCredentials("secret"),
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/manage/v1/config/license");
    }

    @Test
    void licenseCheck_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/config/license/check",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubManageLicenseCheck.class, "manage-license-check.json")));

        final GitHubManageLicenseCheck result =
                call(api -> api.licenseCheck(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageLicenseCheck());
        HTTP.verifyRequested(GET, "/manage/v1/config/license/check");
        HTTP.verifyAbsentBody(GET, "/manage/v1/config/license/check");
    }

    @Test
    void licenseCheck_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/config/license/check", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.licenseCheck(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/config/license/check");
    }

    @Test
    void getConfigNodes_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/config/nodes",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubManageConfigNodes.class, "manage-config-nodes.json")));

        final GitHubManageConfigNodes result =
                call(api -> api.getConfigNodes(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageConfigNodes());
        HTTP.verifyRequested(GET, "/manage/v1/config/nodes");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/config/nodes", "uuid");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/config/nodes", "cluster_roles");
        HTTP.verifyAbsentBody(GET, "/manage/v1/config/nodes");
    }

    @Test
    void getConfigNodes_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/config/nodes", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.getConfigNodes(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/config/nodes");
    }

    @Test
    void getManageSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/config/settings",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubManageSettings.class, "manage-settings.json")));

        final GitHubManageSettings result =
                call(api -> api.getManageSettings(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageSettings());
        HTTP.verifyRequested(GET, "/manage/v1/config/settings");
        HTTP.verifyAbsentBody(GET, "/manage/v1/config/settings");
    }

    @Test
    void getManageSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/config/settings", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.getManageSettings(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/config/settings");
    }

    @Test
    void setManageSettings_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/manage/v1/config/settings", GitHubApiStubSupport.noContent());

        run(api -> api.setManageSettings(new GitHubManagementCredentials("secret"), Map.of("alpha", "x")));

        HTTP.verifyRequested(PUT, "/manage/v1/config/settings");
        HTTP.verifyBody(PUT, "/manage/v1/config/settings", GitHubApiStubSupport.json(Map.of("alpha", "x")));
        HTTP.verifyHeader(PUT, "/manage/v1/config/settings", "Content-Type", "application/json");
    }

    @Test
    void setManageSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/manage/v1/config/settings", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminManageGhesApi> request =
                api -> api.setManageSettings(new GitHubManagementCredentials("secret"), Map.of("alpha", "x"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/manage/v1/config/settings");
    }

    @Test
    void getManageMaintenance_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/maintenance",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubManageMaintenanceStatus.class, "manage-maintenance-status.json")
                        + "]"));

        final List<GitHubManageMaintenanceStatus> result =
                call(api -> api.getManageMaintenance(new GitHubManagementCredentials("secret")));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageMaintenanceStatus());
        HTTP.verifyRequested(GET, "/manage/v1/maintenance");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/maintenance", "uuid");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/maintenance", "cluster_roles");
        HTTP.verifyAbsentBody(GET, "/manage/v1/maintenance");
    }

    @Test
    void setManageMaintenance_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/manage/v1/maintenance",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubManageSetMaintenanceResult.class, "manage-set-maintenance-result.json")
                        + "]"));

        final List<GitHubManageSetMaintenanceResult> result = call(api -> api.setManageMaintenance(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageSetMaintenancePayload()));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageSetMaintenanceResult());
        HTTP.verifyRequested(POST, "/manage/v1/maintenance");
        HTTP.verifyBody(
                POST,
                "/manage/v1/maintenance",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.manageSetMaintenancePayload()));
        HTTP.verifyHeader(POST, "/manage/v1/maintenance", "Content-Type", "application/json");
    }

    @Test
    void getReplicationStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/replication/status",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubManageReplicationStatus.class, "manage-replication-status.json")));

        final GitHubManageReplicationStatus result =
                call(api -> api.getReplicationStatus(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageReplicationStatus());
        HTTP.verifyRequested(GET, "/manage/v1/replication/status");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/replication/status", "uuid");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/replication/status", "cluster_roles");
        HTTP.verifyAbsentBody(GET, "/manage/v1/replication/status");
    }

    @Test
    void getReplicationStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/replication/status", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.getReplicationStatus(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/replication/status");
    }

    @Test
    void applyManageUpgrade_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/manage/v1/upgrade/apply",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubManageApplyUpgradeResult.class, "manage-apply-upgrade-result.json")
                        + "]"));

        final List<GitHubManageApplyUpgradeResult> result = call(api -> api.applyManageUpgrade(
                new GitHubManagementCredentials("secret"), EnterpriseAdminCatalogFixtures.manageApplyUpgradePayload()));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageApplyUpgradeResult());
        HTTP.verifyRequested(POST, "/manage/v1/upgrade/apply");
        HTTP.verifyBody(
                POST,
                "/manage/v1/upgrade/apply",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.manageApplyUpgradePayload()));
        HTTP.verifyHeader(POST, "/manage/v1/upgrade/apply", "Content-Type", "application/json");
    }

    @Test
    void downloadManageUpgrade_shouldReturnOk_whenTheStatusIs200() throws Exception {
        HTTP.stub(
                POST,
                "/manage/v1/upgrade/download",
                StubHttpServer.status(200)
                        .header("Content-Type", "application/json")
                        .body(("["
                                        + FileUtils.readString(
                                                GitHubManageDownloadUpgradeNodeResult.class,
                                                "manage-download-upgrade-node-result.json")
                                        + "]")
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubDownloadManageUpgradeResult result = call(api -> api.downloadManageUpgrade(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload()));

        assertThat(result)
                .isEqualTo(new GitHubDownloadManageUpgradeResult.Ok(
                        List.of(EnterpriseAdminCatalogFixtures.manageDownloadUpgradeNodeResult())));
        HTTP.verifyRequested(POST, "/manage/v1/upgrade/download");
        HTTP.verifyBody(
                POST,
                "/manage/v1/upgrade/download",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload()));
        HTTP.verifyHeader(POST, "/manage/v1/upgrade/download", "Content-Type", "application/json");
    }

    @Test
    void downloadManageUpgrade_shouldReturnAccepted_whenTheStatusIs202() throws Exception {
        HTTP.stub(
                POST,
                "/manage/v1/upgrade/download",
                StubHttpServer.status(202)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(
                                        GitHubManageDownloadUpgradeOrchestration.class,
                                        "manage-download-upgrade-orchestration.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubDownloadManageUpgradeResult result = call(api -> api.downloadManageUpgrade(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload()));

        assertThat(result)
                .isEqualTo(new GitHubDownloadManageUpgradeResult.Accepted(
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradeOrchestration()));
        HTTP.verifyRequested(POST, "/manage/v1/upgrade/download");
        HTTP.verifyBody(
                POST,
                "/manage/v1/upgrade/download",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload()));
        HTTP.verifyHeader(POST, "/manage/v1/upgrade/download", "Content-Type", "application/json");
    }

    @Test
    void downloadManageUpgrade_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/manage/v1/upgrade/download", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request = api -> api.downloadManageUpgrade(
                new GitHubManagementCredentials("secret"),
                EnterpriseAdminCatalogFixtures.manageDownloadUpgradePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/manage/v1/upgrade/download");
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldReturnOk_whenTheStatusIs200() throws Exception {
        HTTP.stub(
                POST,
                "/manage/v1/upgrade/download",
                StubHttpServer.status(200)
                        .header("Content-Type", "application/json")
                        .body(("["
                                        + FileUtils.readString(
                                                GitHubManageDownloadUpgradeNodeResult.class,
                                                "manage-download-upgrade-node-result.json")
                                        + "]")
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubDownloadManageUpgradeResult result =
                call(api -> api.downloadManageUpgrade(new GitHubManagementCredentials("secret")));

        assertThat(result)
                .isEqualTo(new GitHubDownloadManageUpgradeResult.Ok(
                        List.of(EnterpriseAdminCatalogFixtures.manageDownloadUpgradeNodeResult())));
        HTTP.verifyRequested(POST, "/manage/v1/upgrade/download");
        HTTP.verifyAbsentBody(POST, "/manage/v1/upgrade/download");
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldReturnAccepted_whenTheStatusIs202() throws Exception {
        HTTP.stub(
                POST,
                "/manage/v1/upgrade/download",
                StubHttpServer.status(202)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(
                                        GitHubManageDownloadUpgradeOrchestration.class,
                                        "manage-download-upgrade-orchestration.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubDownloadManageUpgradeResult result =
                call(api -> api.downloadManageUpgrade(new GitHubManagementCredentials("secret")));

        assertThat(result)
                .isEqualTo(new GitHubDownloadManageUpgradeResult.Accepted(
                        EnterpriseAdminCatalogFixtures.manageDownloadUpgradeOrchestration()));
        HTTP.verifyRequested(POST, "/manage/v1/upgrade/download");
        HTTP.verifyAbsentBody(POST, "/manage/v1/upgrade/download");
    }

    @Test
    void downloadManageUpgradeWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/manage/v1/upgrade/download", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.downloadManageUpgrade(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/manage/v1/upgrade/download");
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/upgrade/download/status",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubManageUpgradeDownloadStatus.class, "manage-upgrade-download-status.json")));

        final GitHubManageUpgradeDownloadStatus result =
                call(api -> api.getManageUpgradeDownloadStatus(new GitHubManagementCredentials("secret")));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.manageUpgradeDownloadStatus());
        HTTP.verifyRequested(GET, "/manage/v1/upgrade/download/status");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/upgrade/download/status", "uuid");
        HTTP.verifyAbsentBody(GET, "/manage/v1/upgrade/download/status");
    }

    @Test
    void getManageUpgradeDownloadStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/manage/v1/upgrade/download/status", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminManageGhesApi, Object> request =
                api -> api.getManageUpgradeDownloadStatus(new GitHubManagementCredentials("secret"));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/manage/v1/upgrade/download/status");
    }

    @Test
    void getManageUpgradeStatus_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/upgrade/status",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubManageUpgradeStatus.class, "manage-upgrade-status.json") + "]"));

        final List<GitHubManageUpgradeStatus> result =
                call(api -> api.getManageUpgradeStatus(new GitHubManagementCredentials("secret")));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageUpgradeStatus());
        HTTP.verifyRequested(GET, "/manage/v1/upgrade/status");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/upgrade/status", "uuid");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/upgrade/status", "is_verbose");
        HTTP.verifyAbsentBody(GET, "/manage/v1/upgrade/status");
    }

    @Test
    void getVersion_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/manage/v1/version",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubManageVersion.class, "manage-version.json") + "]"));

        final List<GitHubManageVersion> result = call(api -> api.getVersion(new GitHubManagementCredentials("secret")));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.manageVersion());
        HTTP.verifyRequested(GET, "/manage/v1/version");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/version", "uuid");
        HTTP.verifyNoQueryParam(GET, "/manage/v1/version", "cluster_roles");
        HTTP.verifyAbsentBody(GET, "/manage/v1/version");
    }
}
