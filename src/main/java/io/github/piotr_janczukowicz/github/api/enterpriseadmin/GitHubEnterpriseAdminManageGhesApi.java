package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubManagementCredentials;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class GitHubEnterpriseAdminManageGhesApi extends GitHubResourceApi {
    private static final String GHES_VERSIONS_SINCE_3_22 = "3.22";
    private static final String PARAM_CREDENTIALS = "credentials";
    private static final String OPERATION_ENTERPRISE_ADMIN_DOWNLOAD_MANAGE_UPGRADE =
            "enterprise-admin/download-manage-upgrade";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate GET_MANAGE_SSH = PathTemplate.of("/manage/v1/access/ssh");
    private static final PathTemplate GET_CHECKS_SYSTEM_REQUIREMENTS =
            PathTemplate.of("/manage/v1/checks/system-requirements");
    private static final PathTemplate GET_CLUSTER_STATUS = PathTemplate.of("/manage/v1/cluster/status");
    private static final PathTemplate GET_MANAGE_CONFIG_APPLY_STATUS = PathTemplate.of("/manage/v1/config/apply");
    private static final PathTemplate GET_MANAGE_CONFIG_APPLY_EVENTS =
            PathTemplate.of("/manage/v1/config/apply/events");
    private static final PathTemplate INITIALIZE_INSTANCE_CONFIGURATION = PathTemplate.of("/manage/v1/config/init");
    private static final PathTemplate LICENSE_INFO = PathTemplate.of("/manage/v1/config/license");
    private static final PathTemplate LICENSE_CHECK = PathTemplate.of("/manage/v1/config/license/check");
    private static final PathTemplate GET_CONFIG_NODES = PathTemplate.of("/manage/v1/config/nodes");
    private static final PathTemplate GET_MANAGE_SETTINGS = PathTemplate.of("/manage/v1/config/settings");
    private static final PathTemplate GET_MANAGE_MAINTENANCE = PathTemplate.of("/manage/v1/maintenance");
    private static final PathTemplate GET_REPLICATION_STATUS = PathTemplate.of("/manage/v1/replication/status");
    private static final PathTemplate APPLY_MANAGE_UPGRADE = PathTemplate.of("/manage/v1/upgrade/apply");
    private static final PathTemplate DOWNLOAD_MANAGE_UPGRADE = PathTemplate.of("/manage/v1/upgrade/download");
    private static final PathTemplate GET_MANAGE_UPGRADE_DOWNLOAD_STATUS =
            PathTemplate.of("/manage/v1/upgrade/download/status");
    private static final PathTemplate GET_MANAGE_UPGRADE_STATUS = PathTemplate.of("/manage/v1/upgrade/status");
    private static final PathTemplate GET_VERSION = PathTemplate.of("/manage/v1/version");
    private static final JsonType<List<GitHubManageSshKey>> MANAGE_SSH_KEY_LIST_TYPE =
            JsonTypes.listOf(GitHubManageSshKey.class);
    private static final JsonType<List<GitHubManageSetSshResult>> MANAGE_SET_SSH_RESULT_LIST_TYPE =
            JsonTypes.listOf(GitHubManageSetSshResult.class);
    private static final JsonType<List<GitHubManageDeleteSshResult>> MANAGE_DELETE_SSH_RESULT_LIST_TYPE =
            JsonTypes.listOf(GitHubManageDeleteSshResult.class);
    private static final JsonType<List<GitHubManageMaintenanceStatus>> MANAGE_MAINTENANCE_STATUS_LIST_TYPE =
            JsonTypes.listOf(GitHubManageMaintenanceStatus.class);
    private static final JsonType<List<GitHubManageSetMaintenanceResult>> MANAGE_SET_MAINTENANCE_RESULT_LIST_TYPE =
            JsonTypes.listOf(GitHubManageSetMaintenanceResult.class);
    private static final JsonType<List<GitHubManageApplyUpgradeResult>> MANAGE_APPLY_UPGRADE_RESULT_LIST_TYPE =
            JsonTypes.listOf(GitHubManageApplyUpgradeResult.class);
    private static final JsonType<List<GitHubManageDownloadUpgradeNodeResult>>
            MANAGE_DOWNLOAD_UPGRADE_NODE_RESULT_LIST_TYPE =
                    JsonTypes.listOf(GitHubManageDownloadUpgradeNodeResult.class);
    private static final JsonType<List<GitHubManageUpgradeStatus>> MANAGE_UPGRADE_STATUS_LIST_TYPE =
            JsonTypes.listOf(GitHubManageUpgradeStatus.class);
    private static final JsonType<List<GitHubManageVersion>> MANAGE_VERSION_LIST_TYPE =
            JsonTypes.listOf(GitHubManageVersion.class);

    public GitHubEnterpriseAdminManageGhesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get manage ssh ({@code GET /manage/v1/access/ssh}).
     *
     * @param credentials management console credentials
     * @return the items
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public List<GitHubManageSshKey> getManageSsh(final GitHubManagementCredentials credentials) throws IOException {
        requireFlavor("enterprise-admin/get-manage-ssh", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_MANAGE_SSH.expand(), credentials), MANAGE_SSH_KEY_LIST_TYPE);
    }

    /**
     * Set manage ssh ({@code POST /manage/v1/access/ssh}).
     *
     * @param credentials management console credentials
     * @param payload the request body
     * @return the items
     * @throws NullPointerException if {@code credentials} or {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @SuppressWarnings("PMD.LinguisticNaming")
    public List<GitHubManageSetSshResult> setManageSsh(
            final GitHubManagementCredentials credentials, final GitHubManageSetSshPayload payload) throws IOException {
        requireFlavor("enterprise-admin/set-manage-ssh", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(payload, PARAM_PAYLOAD);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.json(console.managementCall(HttpMethod.POST, GET_MANAGE_SSH.expand(), credentials), payload),
                MANAGE_SET_SSH_RESULT_LIST_TYPE);
    }

    /**
     * Delete manage ssh ({@code DELETE /manage/v1/access/ssh}).
     *
     * @param credentials management console credentials
     * @param payload the request body
     * @return the items
     * @throws NullPointerException if {@code credentials} or {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public List<GitHubManageDeleteSshResult> deleteManageSsh(
            final GitHubManagementCredentials credentials, final GitHubManageDeleteSshPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/delete-manage-ssh", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(payload, PARAM_PAYLOAD);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.json(console.managementCall(HttpMethod.DELETE, GET_MANAGE_SSH.expand(), credentials), payload),
                MANAGE_DELETE_SSH_RESULT_LIST_TYPE);
    }

    /**
     * Get checks system requirements ({@code GET /manage/v1/checks/system-requirements}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageSystemRequirements getChecksSystemRequirements(final GitHubManagementCredentials credentials)
            throws IOException {
        requireFlavor("enterprise-admin/get-checks-system-requirements", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_CHECKS_SYSTEM_REQUIREMENTS.expand(), credentials),
                GitHubManageSystemRequirements.class);
    }

    /**
     * Get cluster status ({@code GET /manage/v1/cluster/status}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageClusterStatus getClusterStatus(final GitHubManagementCredentials credentials)
            throws IOException {
        requireFlavor("enterprise-admin/get-cluster-status", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_CLUSTER_STATUS.expand(), credentials),
                GitHubManageClusterStatus.class);
    }

    /**
     * Get manage config apply status ({@code GET /manage/v1/config/apply}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageConfigApplyStatus getManageConfigApplyStatus(final GitHubManagementCredentials credentials)
            throws IOException {
        return getManageConfigApplyStatus(credentials, GitHubGetManageConfigApplyStatusFilter.empty());
    }

    /**
     * Get manage config apply status ({@code GET /manage/v1/config/apply}).
     *
     * @param credentials management console credentials
     * @param filter the optional query parameters
     * @return the resource
     * @throws NullPointerException if {@code credentials} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageConfigApplyStatus getManageConfigApplyStatus(
            final GitHubManagementCredentials credentials, final GitHubGetManageConfigApplyStatusFilter filter)
            throws IOException {
        requireFlavor("enterprise-admin/get-manage-config-apply-status", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(filter, PARAM_FILTER);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_MANAGE_CONFIG_APPLY_STATUS.expand(), credentials)
                        .withQuery(filter.toQueryParameters()),
                GitHubManageConfigApplyStatus.class);
    }

    /**
     * Post manage run config apply ({@code POST /manage/v1/config/apply}).
     *
     * @param credentials management console credentials
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code credentials} or {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageRunConfigApplyResult postManageRunConfigApply(
            final GitHubManagementCredentials credentials, final GitHubManageRunConfigApplyPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/post-manage-run-config-apply", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(payload, PARAM_PAYLOAD);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.json(
                        console.managementCall(HttpMethod.POST, GET_MANAGE_CONFIG_APPLY_STATUS.expand(), credentials),
                        payload),
                GitHubManageRunConfigApplyResult.class);
    }

    /**
     * Post manage run config apply ({@code POST /manage/v1/config/apply}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageRunConfigApplyResult postManageRunConfigApply(final GitHubManagementCredentials credentials)
            throws IOException {
        requireFlavor("enterprise-admin/post-manage-run-config-apply", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.POST, GET_MANAGE_CONFIG_APPLY_STATUS.expand(), credentials),
                GitHubManageRunConfigApplyResult.class);
    }

    /**
     * Get manage config apply events ({@code GET /manage/v1/config/apply/events}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageConfigApplyEvents getManageConfigApplyEvents(final GitHubManagementCredentials credentials)
            throws IOException {
        return getManageConfigApplyEvents(credentials, GitHubGetManageConfigApplyEventsFilter.empty());
    }

    /**
     * Get manage config apply events ({@code GET /manage/v1/config/apply/events}).
     *
     * @param credentials management console credentials
     * @param filter the optional query parameters
     * @return the resource
     * @throws NullPointerException if {@code credentials} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageConfigApplyEvents getManageConfigApplyEvents(
            final GitHubManagementCredentials credentials, final GitHubGetManageConfigApplyEventsFilter filter)
            throws IOException {
        requireFlavor("enterprise-admin/get-manage-config-apply-events", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(filter, PARAM_FILTER);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_MANAGE_CONFIG_APPLY_EVENTS.expand(), credentials)
                        .withQuery(filter.toQueryParameters()),
                GitHubManageConfigApplyEvents.class);
    }

    /**
     * Initialize instance configuration ({@code POST /manage/v1/config/init}).
     *
     * @param credentials management console credentials
     * @param form the form to send
     * @throws NullPointerException if {@code credentials} or {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void initializeInstanceConfiguration(
            final GitHubManagementCredentials credentials, final MultipartFormData form) throws IOException {
        requireFlavor("enterprise-admin/initialize-instance-configuration", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(form, "form");
        final GitHubCaller console = caller.management();
        console.send(console.multipart(
                console.managementCall(HttpMethod.POST, INITIALIZE_INSTANCE_CONFIGURATION.expand(), credentials),
                form));
    }

    /**
     * License info ({@code GET /manage/v1/config/license}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageLicenseInfo licenseInfo(final GitHubManagementCredentials credentials) throws IOException {
        requireFlavor("enterprise-admin/license-info", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, LICENSE_INFO.expand(), credentials),
                GitHubManageLicenseInfo.class);
    }

    /**
     * License upload ({@code PUT /manage/v1/config/license}).
     *
     * @param credentials management console credentials
     * @param form the form to send
     * @throws NullPointerException if {@code credentials} or {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void licenseUpload(final GitHubManagementCredentials credentials, final MultipartFormData form)
            throws IOException {
        licenseUpload(credentials, form, GitHubLicenseUploadFilter.empty());
    }

    /**
     * License upload ({@code PUT /manage/v1/config/license}).
     *
     * @param credentials management console credentials
     * @param form the form to send
     * @param filter the optional query parameters
     * @throws NullPointerException if {@code credentials}, {@code form} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void licenseUpload(
            final GitHubManagementCredentials credentials,
            final MultipartFormData form,
            final GitHubLicenseUploadFilter filter)
            throws IOException {
        requireFlavor("enterprise-admin/license-upload", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(form, "form");
        requireNonNull(filter, PARAM_FILTER);
        final GitHubCaller console = caller.management();
        console.send(console.multipart(
                console.managementCall(HttpMethod.PUT, LICENSE_INFO.expand(), credentials)
                        .withQuery(filter.toQueryParameters()),
                form));
    }

    /**
     * License check ({@code GET /manage/v1/config/license/check}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageLicenseCheck licenseCheck(final GitHubManagementCredentials credentials) throws IOException {
        requireFlavor("enterprise-admin/license-check", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, LICENSE_CHECK.expand(), credentials),
                GitHubManageLicenseCheck.class);
    }

    /**
     * Get config nodes ({@code GET /manage/v1/config/nodes}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageConfigNodes getConfigNodes(final GitHubManagementCredentials credentials) throws IOException {
        return getConfigNodes(credentials, GitHubGetConfigNodesFilter.empty());
    }

    /**
     * Get config nodes ({@code GET /manage/v1/config/nodes}).
     *
     * @param credentials management console credentials
     * @param filter the optional query parameters
     * @return the resource
     * @throws NullPointerException if {@code credentials} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageConfigNodes getConfigNodes(
            final GitHubManagementCredentials credentials, final GitHubGetConfigNodesFilter filter) throws IOException {
        requireFlavor("enterprise-admin/get-config-nodes", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(filter, PARAM_FILTER);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_CONFIG_NODES.expand(), credentials)
                        .withQuery(filter.toQueryParameters()),
                GitHubManageConfigNodes.class);
    }

    /**
     * Get manage settings ({@code GET /manage/v1/config/settings}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageSettings getManageSettings(final GitHubManagementCredentials credentials) throws IOException {
        requireFlavor("enterprise-admin/get-manage-settings", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_MANAGE_SETTINGS.expand(), credentials),
                GitHubManageSettings.class);
    }

    /**
     * Set manage settings ({@code PUT /manage/v1/config/settings}).
     *
     * @param credentials management console credentials
     * @param body the request body
     * @throws NullPointerException if {@code credentials} or {@code body} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void setManageSettings(final GitHubManagementCredentials credentials, final Map<String, ?> body)
            throws IOException {
        requireFlavor("enterprise-admin/set-manage-settings", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(body, "body");
        final GitHubCaller console = caller.management();
        console.send(
                console.json(console.managementCall(HttpMethod.PUT, GET_MANAGE_SETTINGS.expand(), credentials), body));
    }

    /**
     * Get manage maintenance ({@code GET /manage/v1/maintenance}).
     *
     * @param credentials management console credentials
     * @return the items
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public List<GitHubManageMaintenanceStatus> getManageMaintenance(final GitHubManagementCredentials credentials)
            throws IOException {
        return getManageMaintenance(credentials, GitHubGetManageMaintenanceFilter.empty());
    }

    /**
     * Get manage maintenance ({@code GET /manage/v1/maintenance}).
     *
     * @param credentials management console credentials
     * @param filter the optional query parameters
     * @return the items
     * @throws NullPointerException if {@code credentials} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public List<GitHubManageMaintenanceStatus> getManageMaintenance(
            final GitHubManagementCredentials credentials, final GitHubGetManageMaintenanceFilter filter)
            throws IOException {
        requireFlavor("enterprise-admin/get-manage-maintenance", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(filter, PARAM_FILTER);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_MANAGE_MAINTENANCE.expand(), credentials)
                        .withQuery(filter.toQueryParameters()),
                MANAGE_MAINTENANCE_STATUS_LIST_TYPE);
    }

    /**
     * Set manage maintenance ({@code POST /manage/v1/maintenance}).
     *
     * @param credentials management console credentials
     * @param payload the request body
     * @return the items
     * @throws NullPointerException if {@code credentials} or {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @SuppressWarnings("PMD.LinguisticNaming")
    public List<GitHubManageSetMaintenanceResult> setManageMaintenance(
            final GitHubManagementCredentials credentials, final GitHubManageSetMaintenancePayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/set-manage-maintenance", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(payload, PARAM_PAYLOAD);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.json(
                        console.managementCall(HttpMethod.POST, GET_MANAGE_MAINTENANCE.expand(), credentials), payload),
                MANAGE_SET_MAINTENANCE_RESULT_LIST_TYPE);
    }

    /**
     * Get replication status ({@code GET /manage/v1/replication/status}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageReplicationStatus getReplicationStatus(final GitHubManagementCredentials credentials)
            throws IOException {
        return getReplicationStatus(credentials, GitHubGetReplicationStatusFilter.empty());
    }

    /**
     * Get replication status ({@code GET /manage/v1/replication/status}).
     *
     * @param credentials management console credentials
     * @param filter the optional query parameters
     * @return the resource
     * @throws NullPointerException if {@code credentials} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubManageReplicationStatus getReplicationStatus(
            final GitHubManagementCredentials credentials, final GitHubGetReplicationStatusFilter filter)
            throws IOException {
        requireFlavor("enterprise-admin/get-replication-status", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(filter, PARAM_FILTER);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_REPLICATION_STATUS.expand(), credentials)
                        .withQuery(filter.toQueryParameters()),
                GitHubManageReplicationStatus.class);
    }

    /**
     * Apply manage upgrade ({@code POST /manage/v1/upgrade/apply}).
     *
     * @param credentials management console credentials
     * @param payload the request body
     * @return the items
     * @throws NullPointerException if {@code credentials} or {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_22)
    public List<GitHubManageApplyUpgradeResult> applyManageUpgrade(
            final GitHubManagementCredentials credentials, final GitHubManageApplyUpgradePayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/apply-manage-upgrade", GitHubFlavor.GHES);
        requireGhesVersion("enterprise-admin/apply-manage-upgrade", GHES_VERSIONS_SINCE_3_22, "");
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(payload, PARAM_PAYLOAD);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.json(
                        console.managementCall(HttpMethod.POST, APPLY_MANAGE_UPGRADE.expand(), credentials), payload),
                MANAGE_APPLY_UPGRADE_RESULT_LIST_TYPE);
    }

    /**
     * Download manage upgrade ({@code POST /manage/v1/upgrade/download}).
     *
     * @param credentials management console credentials
     * @param payload the request body
     * @return the answer, one record per success status
     * @throws NullPointerException if {@code credentials} or {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_22)
    public GitHubDownloadManageUpgradeResult downloadManageUpgrade(
            final GitHubManagementCredentials credentials, final GitHubManageDownloadUpgradePayload payload)
            throws IOException {
        requireFlavor(OPERATION_ENTERPRISE_ADMIN_DOWNLOAD_MANAGE_UPGRADE, GitHubFlavor.GHES);
        requireGhesVersion(OPERATION_ENTERPRISE_ADMIN_DOWNLOAD_MANAGE_UPGRADE, GHES_VERSIONS_SINCE_3_22, "");
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(payload, PARAM_PAYLOAD);
        final GitHubCaller console = caller.management();
        return console.<GitHubDownloadManageUpgradeResult>fetchByStatus(
                console.json(
                        console.managementCall(HttpMethod.POST, DOWNLOAD_MANAGE_UPGRADE.expand(), credentials),
                        payload),
                answer -> new GitHubDownloadManageUpgradeResult.Ok(
                        answer.as(MANAGE_DOWNLOAD_UPGRADE_NODE_RESULT_LIST_TYPE)),
                Map.of(
                        HttpStatus.ACCEPTED,
                        answer -> new GitHubDownloadManageUpgradeResult.Accepted(
                                answer.as(GitHubManageDownloadUpgradeOrchestration.class))));
    }

    /**
     * Download manage upgrade ({@code POST /manage/v1/upgrade/download}).
     *
     * @param credentials management console credentials
     * @return the answer, one record per success status
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_22)
    public GitHubDownloadManageUpgradeResult downloadManageUpgrade(final GitHubManagementCredentials credentials)
            throws IOException {
        requireFlavor(OPERATION_ENTERPRISE_ADMIN_DOWNLOAD_MANAGE_UPGRADE, GitHubFlavor.GHES);
        requireGhesVersion(OPERATION_ENTERPRISE_ADMIN_DOWNLOAD_MANAGE_UPGRADE, GHES_VERSIONS_SINCE_3_22, "");
        requireNonNull(credentials, PARAM_CREDENTIALS);
        final GitHubCaller console = caller.management();
        return console.<GitHubDownloadManageUpgradeResult>fetchByStatus(
                console.managementCall(HttpMethod.POST, DOWNLOAD_MANAGE_UPGRADE.expand(), credentials),
                answer -> new GitHubDownloadManageUpgradeResult.Ok(
                        answer.as(MANAGE_DOWNLOAD_UPGRADE_NODE_RESULT_LIST_TYPE)),
                Map.of(
                        HttpStatus.ACCEPTED,
                        answer -> new GitHubDownloadManageUpgradeResult.Accepted(
                                answer.as(GitHubManageDownloadUpgradeOrchestration.class))));
    }

    /**
     * Get manage upgrade download status ({@code GET /manage/v1/upgrade/download/status}).
     *
     * @param credentials management console credentials
     * @return the resource
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_22)
    public GitHubManageUpgradeDownloadStatus getManageUpgradeDownloadStatus(
            final GitHubManagementCredentials credentials) throws IOException {
        return getManageUpgradeDownloadStatus(credentials, GitHubGetManageUpgradeDownloadStatusFilter.empty());
    }

    /**
     * Get manage upgrade download status ({@code GET /manage/v1/upgrade/download/status}).
     *
     * @param credentials management console credentials
     * @param filter the optional query parameters
     * @return the resource
     * @throws NullPointerException if {@code credentials} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_22)
    public GitHubManageUpgradeDownloadStatus getManageUpgradeDownloadStatus(
            final GitHubManagementCredentials credentials, final GitHubGetManageUpgradeDownloadStatusFilter filter)
            throws IOException {
        requireFlavor("enterprise-admin/get-manage-upgrade-download-status", GitHubFlavor.GHES);
        requireGhesVersion("enterprise-admin/get-manage-upgrade-download-status", GHES_VERSIONS_SINCE_3_22, "");
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(filter, PARAM_FILTER);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_MANAGE_UPGRADE_DOWNLOAD_STATUS.expand(), credentials)
                        .withQuery(filter.toQueryParameters()),
                GitHubManageUpgradeDownloadStatus.class);
    }

    /**
     * Get manage upgrade status ({@code GET /manage/v1/upgrade/status}).
     *
     * @param credentials management console credentials
     * @return the items
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_22)
    public List<GitHubManageUpgradeStatus> getManageUpgradeStatus(final GitHubManagementCredentials credentials)
            throws IOException {
        return getManageUpgradeStatus(credentials, GitHubGetManageUpgradeStatusFilter.empty());
    }

    /**
     * Get manage upgrade status ({@code GET /manage/v1/upgrade/status}).
     *
     * @param credentials management console credentials
     * @param filter the optional query parameters
     * @return the items
     * @throws NullPointerException if {@code credentials} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_22)
    public List<GitHubManageUpgradeStatus> getManageUpgradeStatus(
            final GitHubManagementCredentials credentials, final GitHubGetManageUpgradeStatusFilter filter)
            throws IOException {
        requireFlavor("enterprise-admin/get-manage-upgrade-status", GitHubFlavor.GHES);
        requireGhesVersion("enterprise-admin/get-manage-upgrade-status", GHES_VERSIONS_SINCE_3_22, "");
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(filter, PARAM_FILTER);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_MANAGE_UPGRADE_STATUS.expand(), credentials)
                        .withQuery(filter.toQueryParameters()),
                MANAGE_UPGRADE_STATUS_LIST_TYPE);
    }

    /**
     * Get version ({@code GET /manage/v1/version}).
     *
     * @param credentials management console credentials
     * @return the items
     * @throws NullPointerException if {@code credentials} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public List<GitHubManageVersion> getVersion(final GitHubManagementCredentials credentials) throws IOException {
        return getVersion(credentials, GitHubGetVersionFilter.empty());
    }

    /**
     * Get version ({@code GET /manage/v1/version}).
     *
     * @param credentials management console credentials
     * @param filter the optional query parameters
     * @return the items
     * @throws NullPointerException if {@code credentials} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public List<GitHubManageVersion> getVersion(
            final GitHubManagementCredentials credentials, final GitHubGetVersionFilter filter) throws IOException {
        requireFlavor("enterprise-admin/get-version", GitHubFlavor.GHES);
        requireNonNull(credentials, PARAM_CREDENTIALS);
        requireNonNull(filter, PARAM_FILTER);
        final GitHubCaller console = caller.management();
        return console.fetch(
                console.managementCall(HttpMethod.GET, GET_VERSION.expand(), credentials)
                        .withQuery(filter.toQueryParameters()),
                MANAGE_VERSION_LIST_TYPE);
    }
}
