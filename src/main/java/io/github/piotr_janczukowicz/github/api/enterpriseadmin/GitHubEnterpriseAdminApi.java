package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubEnterpriseAdminApi {

    private final LazyValue<GitHubEnterpriseAdminStatsApi> stats;
    private final LazyValue<GitHubEnterpriseAdminAiControlsApi> aiControls;
    private final LazyValue<GitHubEnterpriseAdminAnnouncementApi> announcement;
    private final LazyValue<GitHubEnterpriseAdminAuditLogApi> auditLog;
    private final LazyValue<GitHubEnterpriseAdminBypassRequestsApi> bypassRequests;
    private final LazyValue<GitHubEnterpriseAdminCodeSecurityAndAnalysisApi> codeSecurityAndAnalysis;
    private final LazyValue<GitHubEnterpriseAdminCredentialAuthorizationsApi> credentialAuthorizations;
    private final LazyValue<GitHubEnterpriseAdminCustomPropertiesApi> customProperties;
    private final LazyValue<GitHubEnterpriseAdminCustomPropertiesForOrgsApi> customPropertiesForOrgs;
    private final LazyValue<GitHubEnterpriseAdminEnterpriseRolesApi> enterpriseRoles;
    private final LazyValue<GitHubEnterpriseAdminEnterprisesApi> enterprises;
    private final LazyValue<GitHubEnterpriseAdminGlobalWebhooksApi> globalWebhooks;
    private final LazyValue<GitHubEnterpriseAdminLdapApi> ldap;
    private final LazyValue<GitHubEnterpriseAdminLicensingApi> licensing;
    private final LazyValue<GitHubEnterpriseAdminLiveMigrationsApi> liveMigrations;
    private final LazyValue<GitHubEnterpriseAdminManageGhesApi> manageGhes;
    private final LazyValue<GitHubEnterpriseAdminNetworkConfigurationsApi> networkConfigurations;
    private final LazyValue<GitHubEnterpriseAdminOrgPreReceiveHooksApi> orgPreReceiveHooks;
    private final LazyValue<GitHubEnterpriseAdminOrganizationInstallationsApi> organizationInstallations;
    private final LazyValue<GitHubEnterpriseAdminOrgsApi> orgs;
    private final LazyValue<GitHubEnterpriseAdminPreReceiveEnvironmentsApi> preReceiveEnvironments;
    private final LazyValue<GitHubEnterpriseAdminPreReceiveHooksApi> preReceiveHooks;
    private final LazyValue<GitHubEnterpriseAdminRepoPreReceiveHooksApi> repoPreReceiveHooks;
    private final LazyValue<GitHubEnterpriseAdminRulesApi> rules;
    private final LazyValue<GitHubEnterpriseAdminScimApi> scim;
    private final LazyValue<GitHubEnterpriseAdminSecurityAdvisoriesApi> securityAdvisories;
    private final LazyValue<GitHubEnterpriseAdminTokenInventoryApi> tokenInventory;
    private final LazyValue<GitHubEnterpriseAdminUsersApi> users;

    public GitHubEnterpriseAdminApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.stats = new LazyValue<>(() -> new GitHubEnterpriseAdminStatsApi(caller));
        this.aiControls = new LazyValue<>(() -> new GitHubEnterpriseAdminAiControlsApi(caller));
        this.announcement = new LazyValue<>(() -> new GitHubEnterpriseAdminAnnouncementApi(caller));
        this.auditLog = new LazyValue<>(() -> new GitHubEnterpriseAdminAuditLogApi(caller));
        this.bypassRequests = new LazyValue<>(() -> new GitHubEnterpriseAdminBypassRequestsApi(caller));
        this.codeSecurityAndAnalysis =
                new LazyValue<>(() -> new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(caller));
        this.credentialAuthorizations =
                new LazyValue<>(() -> new GitHubEnterpriseAdminCredentialAuthorizationsApi(caller));
        this.customProperties = new LazyValue<>(() -> new GitHubEnterpriseAdminCustomPropertiesApi(caller));
        this.customPropertiesForOrgs =
                new LazyValue<>(() -> new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(caller));
        this.enterpriseRoles = new LazyValue<>(() -> new GitHubEnterpriseAdminEnterpriseRolesApi(caller));
        this.enterprises = new LazyValue<>(() -> new GitHubEnterpriseAdminEnterprisesApi(caller));
        this.globalWebhooks = new LazyValue<>(() -> new GitHubEnterpriseAdminGlobalWebhooksApi(caller));
        this.ldap = new LazyValue<>(() -> new GitHubEnterpriseAdminLdapApi(caller));
        this.licensing = new LazyValue<>(() -> new GitHubEnterpriseAdminLicensingApi(caller));
        this.liveMigrations = new LazyValue<>(() -> new GitHubEnterpriseAdminLiveMigrationsApi(caller));
        this.manageGhes = new LazyValue<>(() -> new GitHubEnterpriseAdminManageGhesApi(caller));
        this.networkConfigurations = new LazyValue<>(() -> new GitHubEnterpriseAdminNetworkConfigurationsApi(caller));
        this.orgPreReceiveHooks = new LazyValue<>(() -> new GitHubEnterpriseAdminOrgPreReceiveHooksApi(caller));
        this.organizationInstallations =
                new LazyValue<>(() -> new GitHubEnterpriseAdminOrganizationInstallationsApi(caller));
        this.orgs = new LazyValue<>(() -> new GitHubEnterpriseAdminOrgsApi(caller));
        this.preReceiveEnvironments = new LazyValue<>(() -> new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(caller));
        this.preReceiveHooks = new LazyValue<>(() -> new GitHubEnterpriseAdminPreReceiveHooksApi(caller));
        this.repoPreReceiveHooks = new LazyValue<>(() -> new GitHubEnterpriseAdminRepoPreReceiveHooksApi(caller));
        this.rules = new LazyValue<>(() -> new GitHubEnterpriseAdminRulesApi(caller));
        this.scim = new LazyValue<>(() -> new GitHubEnterpriseAdminScimApi(caller));
        this.securityAdvisories = new LazyValue<>(() -> new GitHubEnterpriseAdminSecurityAdvisoriesApi(caller));
        this.tokenInventory = new LazyValue<>(() -> new GitHubEnterpriseAdminTokenInventoryApi(caller));
        this.users = new LazyValue<>(() -> new GitHubEnterpriseAdminUsersApi(caller));
    }

    public GitHubEnterpriseAdminStatsApi stats() {
        return stats.get();
    }

    public GitHubEnterpriseAdminAiControlsApi aiControls() {
        return aiControls.get();
    }

    public GitHubEnterpriseAdminAnnouncementApi announcement() {
        return announcement.get();
    }

    public GitHubEnterpriseAdminAuditLogApi auditLog() {
        return auditLog.get();
    }

    public GitHubEnterpriseAdminBypassRequestsApi bypassRequests() {
        return bypassRequests.get();
    }

    public GitHubEnterpriseAdminCodeSecurityAndAnalysisApi codeSecurityAndAnalysis() {
        return codeSecurityAndAnalysis.get();
    }

    public GitHubEnterpriseAdminCredentialAuthorizationsApi credentialAuthorizations() {
        return credentialAuthorizations.get();
    }

    public GitHubEnterpriseAdminCustomPropertiesApi customProperties() {
        return customProperties.get();
    }

    public GitHubEnterpriseAdminCustomPropertiesForOrgsApi customPropertiesForOrgs() {
        return customPropertiesForOrgs.get();
    }

    public GitHubEnterpriseAdminEnterpriseRolesApi enterpriseRoles() {
        return enterpriseRoles.get();
    }

    public GitHubEnterpriseAdminEnterprisesApi enterprises() {
        return enterprises.get();
    }

    public GitHubEnterpriseAdminGlobalWebhooksApi globalWebhooks() {
        return globalWebhooks.get();
    }

    public GitHubEnterpriseAdminLdapApi ldap() {
        return ldap.get();
    }

    public GitHubEnterpriseAdminLicensingApi licensing() {
        return licensing.get();
    }

    public GitHubEnterpriseAdminLiveMigrationsApi liveMigrations() {
        return liveMigrations.get();
    }

    public GitHubEnterpriseAdminManageGhesApi manageGhes() {
        return manageGhes.get();
    }

    public GitHubEnterpriseAdminNetworkConfigurationsApi networkConfigurations() {
        return networkConfigurations.get();
    }

    public GitHubEnterpriseAdminOrgPreReceiveHooksApi orgPreReceiveHooks() {
        return orgPreReceiveHooks.get();
    }

    public GitHubEnterpriseAdminOrganizationInstallationsApi organizationInstallations() {
        return organizationInstallations.get();
    }

    public GitHubEnterpriseAdminOrgsApi orgs() {
        return orgs.get();
    }

    public GitHubEnterpriseAdminPreReceiveEnvironmentsApi preReceiveEnvironments() {
        return preReceiveEnvironments.get();
    }

    public GitHubEnterpriseAdminPreReceiveHooksApi preReceiveHooks() {
        return preReceiveHooks.get();
    }

    public GitHubEnterpriseAdminRepoPreReceiveHooksApi repoPreReceiveHooks() {
        return repoPreReceiveHooks.get();
    }

    public GitHubEnterpriseAdminRulesApi rules() {
        return rules.get();
    }

    public GitHubEnterpriseAdminScimApi scim() {
        return scim.get();
    }

    public GitHubEnterpriseAdminSecurityAdvisoriesApi securityAdvisories() {
        return securityAdvisories.get();
    }

    public GitHubEnterpriseAdminTokenInventoryApi tokenInventory() {
        return tokenInventory.get();
    }

    public GitHubEnterpriseAdminUsersApi users() {
        return users.get();
    }
}
