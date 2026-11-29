package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubEnterpriseAdminApi {

    private final LazyValue<GitHubEnterpriseAdminScimApi> scim;
    private final LazyValue<GitHubEnterpriseAdminEnterpriseRolesApi> enterpriseRoles;
    private final LazyValue<GitHubEnterpriseAdminOrganizationInstallationsApi> organizationInstallations;
    private final LazyValue<GitHubEnterpriseAdminAuditLogApi> auditLog;
    private final LazyValue<GitHubEnterpriseAdminCustomPropertiesForOrgsApi> customPropertiesForOrgs;
    private final LazyValue<GitHubEnterpriseAdminLicensingApi> licensing;
    private final LazyValue<GitHubEnterpriseAdminLdapApi> ldap;
    private final LazyValue<GitHubEnterpriseAdminManageGhesApi> manageGhes;
    private final LazyValue<GitHubEnterpriseAdminLiveMigrationsApi> liveMigrations;
    private final LazyValue<GitHubEnterpriseAdminGlobalWebhooksApi> globalWebhooks;
    private final LazyValue<GitHubEnterpriseAdminUsersApi> users;
    private final LazyValue<GitHubEnterpriseAdminPreReceiveEnvironmentsApi> preReceiveEnvironments;
    private final LazyValue<GitHubEnterpriseAdminPreReceiveHooksApi> preReceiveHooks;
    private final LazyValue<GitHubEnterpriseAdminOrgPreReceiveHooksApi> orgPreReceiveHooks;
    private final LazyValue<GitHubEnterpriseAdminRepoPreReceiveHooksApi> repoPreReceiveHooks;
    private final LazyValue<GitHubEnterpriseAdminOrgsApi> orgs;
    private final LazyValue<GitHubEnterpriseAdminAnnouncementApi> announcement;
    private final LazyValue<GitHubEnterpriseAdminAiControlsApi> aiControls;
    private final LazyValue<GitHubEnterpriseAdminCredentialAuthorizationsApi> credentialAuthorizations;
    private final LazyValue<GitHubEnterpriseAdminNetworkConfigurationsApi> networkConfigurations;
    private final LazyValue<GitHubEnterpriseAdminAdminStatsApi> adminStats;
    private final LazyValue<GitHubEnterpriseAdminEnterprisesApi> enterprises;
    private final LazyValue<GitHubEnterpriseAdminBypassRequestsApi> bypassRequests;
    private final LazyValue<GitHubEnterpriseAdminCodeSecurityAndAnalysisApi> codeSecurityAndAnalysis;
    private final LazyValue<GitHubEnterpriseAdminCustomPropertiesApi> customProperties;
    private final LazyValue<GitHubEnterpriseAdminRulesApi> rules;
    private final LazyValue<GitHubEnterpriseAdminSecurityAdvisoriesApi> securityAdvisories;
    private final LazyValue<GitHubEnterpriseAdminTokenInventoryApi> tokenInventory;

    public GitHubEnterpriseAdminApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.scim = new LazyValue<>(() -> new GitHubEnterpriseAdminScimApi(caller));
        this.enterpriseRoles = new LazyValue<>(() -> new GitHubEnterpriseAdminEnterpriseRolesApi(caller));
        this.organizationInstallations =
                new LazyValue<>(() -> new GitHubEnterpriseAdminOrganizationInstallationsApi(caller));
        this.auditLog = new LazyValue<>(() -> new GitHubEnterpriseAdminAuditLogApi(caller));
        this.customPropertiesForOrgs =
                new LazyValue<>(() -> new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(caller));
        this.licensing = new LazyValue<>(() -> new GitHubEnterpriseAdminLicensingApi(caller));
        this.ldap = new LazyValue<>(() -> new GitHubEnterpriseAdminLdapApi(caller));
        this.manageGhes = new LazyValue<>(() -> new GitHubEnterpriseAdminManageGhesApi(caller));
        this.liveMigrations = new LazyValue<>(() -> new GitHubEnterpriseAdminLiveMigrationsApi(caller));
        this.globalWebhooks = new LazyValue<>(() -> new GitHubEnterpriseAdminGlobalWebhooksApi(caller));
        this.users = new LazyValue<>(() -> new GitHubEnterpriseAdminUsersApi(caller));
        this.preReceiveEnvironments = new LazyValue<>(() -> new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(caller));
        this.preReceiveHooks = new LazyValue<>(() -> new GitHubEnterpriseAdminPreReceiveHooksApi(caller));
        this.orgPreReceiveHooks = new LazyValue<>(() -> new GitHubEnterpriseAdminOrgPreReceiveHooksApi(caller));
        this.repoPreReceiveHooks = new LazyValue<>(() -> new GitHubEnterpriseAdminRepoPreReceiveHooksApi(caller));
        this.orgs = new LazyValue<>(() -> new GitHubEnterpriseAdminOrgsApi(caller));
        this.announcement = new LazyValue<>(() -> new GitHubEnterpriseAdminAnnouncementApi(caller));
        this.aiControls = new LazyValue<>(() -> new GitHubEnterpriseAdminAiControlsApi(caller));
        this.credentialAuthorizations =
                new LazyValue<>(() -> new GitHubEnterpriseAdminCredentialAuthorizationsApi(caller));
        this.networkConfigurations = new LazyValue<>(() -> new GitHubEnterpriseAdminNetworkConfigurationsApi(caller));
        this.adminStats = new LazyValue<>(() -> new GitHubEnterpriseAdminAdminStatsApi(caller));
        this.enterprises = new LazyValue<>(() -> new GitHubEnterpriseAdminEnterprisesApi(caller));
        this.bypassRequests = new LazyValue<>(() -> new GitHubEnterpriseAdminBypassRequestsApi(caller));
        this.codeSecurityAndAnalysis =
                new LazyValue<>(() -> new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(caller));
        this.customProperties = new LazyValue<>(() -> new GitHubEnterpriseAdminCustomPropertiesApi(caller));
        this.rules = new LazyValue<>(() -> new GitHubEnterpriseAdminRulesApi(caller));
        this.securityAdvisories = new LazyValue<>(() -> new GitHubEnterpriseAdminSecurityAdvisoriesApi(caller));
        this.tokenInventory = new LazyValue<>(() -> new GitHubEnterpriseAdminTokenInventoryApi(caller));
    }

    public GitHubEnterpriseAdminScimApi scim() {
        return scim.get();
    }

    public GitHubEnterpriseAdminEnterpriseRolesApi enterpriseRoles() {
        return enterpriseRoles.get();
    }

    public GitHubEnterpriseAdminOrganizationInstallationsApi organizationInstallations() {
        return organizationInstallations.get();
    }

    public GitHubEnterpriseAdminAuditLogApi auditLog() {
        return auditLog.get();
    }

    public GitHubEnterpriseAdminCustomPropertiesForOrgsApi customPropertiesForOrgs() {
        return customPropertiesForOrgs.get();
    }

    public GitHubEnterpriseAdminLicensingApi licensing() {
        return licensing.get();
    }

    public GitHubEnterpriseAdminLdapApi ldap() {
        return ldap.get();
    }

    public GitHubEnterpriseAdminManageGhesApi manageGhes() {
        return manageGhes.get();
    }

    public GitHubEnterpriseAdminLiveMigrationsApi liveMigrations() {
        return liveMigrations.get();
    }

    public GitHubEnterpriseAdminGlobalWebhooksApi globalWebhooks() {
        return globalWebhooks.get();
    }

    public GitHubEnterpriseAdminUsersApi users() {
        return users.get();
    }

    public GitHubEnterpriseAdminPreReceiveEnvironmentsApi preReceiveEnvironments() {
        return preReceiveEnvironments.get();
    }

    public GitHubEnterpriseAdminPreReceiveHooksApi preReceiveHooks() {
        return preReceiveHooks.get();
    }

    public GitHubEnterpriseAdminOrgPreReceiveHooksApi orgPreReceiveHooks() {
        return orgPreReceiveHooks.get();
    }

    public GitHubEnterpriseAdminRepoPreReceiveHooksApi repoPreReceiveHooks() {
        return repoPreReceiveHooks.get();
    }

    public GitHubEnterpriseAdminOrgsApi orgs() {
        return orgs.get();
    }

    public GitHubEnterpriseAdminAnnouncementApi announcement() {
        return announcement.get();
    }

    public GitHubEnterpriseAdminAiControlsApi aiControls() {
        return aiControls.get();
    }

    public GitHubEnterpriseAdminCredentialAuthorizationsApi credentialAuthorizations() {
        return credentialAuthorizations.get();
    }

    public GitHubEnterpriseAdminNetworkConfigurationsApi networkConfigurations() {
        return networkConfigurations.get();
    }

    public GitHubEnterpriseAdminAdminStatsApi adminStats() {
        return adminStats.get();
    }

    public GitHubEnterpriseAdminEnterprisesApi enterprises() {
        return enterprises.get();
    }

    public GitHubEnterpriseAdminBypassRequestsApi bypassRequests() {
        return bypassRequests.get();
    }

    public GitHubEnterpriseAdminCodeSecurityAndAnalysisApi codeSecurityAndAnalysis() {
        return codeSecurityAndAnalysis.get();
    }

    public GitHubEnterpriseAdminCustomPropertiesApi customProperties() {
        return customProperties.get();
    }

    public GitHubEnterpriseAdminRulesApi rules() {
        return rules.get();
    }

    public GitHubEnterpriseAdminSecurityAdvisoriesApi securityAdvisories() {
        return securityAdvisories.get();
    }

    public GitHubEnterpriseAdminTokenInventoryApi tokenInventory() {
        return tokenInventory.get();
    }
}
