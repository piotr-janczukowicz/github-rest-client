package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAppPermissionsBuilder {

    private GitHubAppPermissionReadWrite actions;
    private GitHubAppPermissionReadWrite administration;
    private GitHubAppPermissionReadWrite artifactMetadata;
    private GitHubAppPermissionReadWrite attestations;
    private GitHubAppPermissionReadWrite checks;
    private GitHubAppPermissionReadWrite codeQuality;
    private GitHubAppPermissionReadWrite codespaces;
    private GitHubAppPermissionReadWrite contents;
    private GitHubAppPermissionReadWrite dependabotSecrets;
    private GitHubAppPermissionReadWrite deployments;
    private GitHubAppPermissionReadWrite discussions;
    private GitHubAppPermissionReadWrite environments;
    private GitHubAppPermissionReadWrite issues;
    private GitHubAppPermissionReadWrite mergeQueues;
    private GitHubAppPermissionReadWrite metadata;
    private GitHubAppPermissionReadWrite packages;
    private GitHubAppPermissionReadWrite pages;
    private GitHubAppPermissionReadWrite pullRequests;
    private GitHubAppPermissionReadWrite repositoryCustomProperties;
    private GitHubAppPermissionReadWrite repositoryHooks;
    private GitHubAppPermissionReadWriteAdmin repositoryProjects;
    private GitHubAppPermissionReadWrite secretScanningAlerts;
    private GitHubAppPermissionReadWrite secrets;
    private GitHubAppPermissionReadWrite securityEvents;
    private GitHubAppPermissionReadWrite singleFile;
    private GitHubAppPermissionReadWrite statuses;
    private GitHubAppPermissionReadWrite vulnerabilityAlerts;
    private GitHubAppPermissionWrite workflows;
    private GitHubAppPermissionReadWrite customPropertiesForOrganizations;
    private GitHubAppPermissionReadWrite members;
    private GitHubAppPermissionReadWrite organizationAdministration;
    private GitHubAppPermissionReadWrite organizationCustomRoles;
    private GitHubAppPermissionReadWrite organizationCustomOrgRoles;
    private GitHubAppPermissionReadWriteAdmin organizationCustomProperties;
    private GitHubAppPermissionReadWrite organizationCopilotSeatManagement;
    private GitHubAppPermissionReadWrite organizationCopilotAgentSettings;
    private GitHubAppPermissionRead organizationCopilotRequests;
    private GitHubAppPermissionReadWriteAdmin organizationExternalPropertiesForRepos;
    private GitHubAppPermissionReadWrite organizationAnnouncementBanners;
    private GitHubAppPermissionRead organizationEvents;
    private GitHubAppPermissionReadWrite organizationHooks;
    private GitHubAppPermissionReadWrite organizationPersonalAccessTokens;
    private GitHubAppPermissionReadWrite organizationPersonalAccessTokenRequests;
    private GitHubAppPermissionRead organizationPlan;
    private GitHubAppPermissionReadWriteAdmin organizationProjects;
    private GitHubAppPermissionReadWrite organizationPackages;
    private GitHubAppPermissionReadWrite organizationSecrets;
    private GitHubAppPermissionReadWrite organizationSelfHostedRunners;
    private GitHubAppPermissionReadWrite organizationUserBlocking;
    private GitHubAppPermissionReadWrite emailAddresses;
    private GitHubAppPermissionReadWrite followers;
    private GitHubAppPermissionReadWrite gitSshKeys;
    private GitHubAppPermissionReadWrite gpgKeys;
    private GitHubAppPermissionReadWrite interactionLimits;
    private GitHubAppPermissionWrite profile;
    private GitHubAppPermissionReadWrite starring;
    private GitHubAppPermissionReadWriteAdmin enterpriseCustomPropertiesForOrganizations;
    private GitHubAppPermissionReadWrite enterpriseAdministration;
    private GitHubAppPermissionReadWrite enterpriseOrganizationInstallations;
    private GitHubAppPermissionReadWrite enterpriseOrganizationInstallationRepositories;
    private GitHubAppPermissionReadWrite enterpriseCustomProperties;

    private GitHubAppPermissionsBuilder() {}

    public static GitHubAppPermissionsBuilder builder() {
        return new GitHubAppPermissionsBuilder();
    }

    public static GitHubAppPermissionsBuilder builder(final GitHubAppPermissions from) {
        return new GitHubAppPermissionsBuilder()
                .actions(from.actions())
                .administration(from.administration())
                .artifactMetadata(from.artifactMetadata())
                .attestations(from.attestations())
                .checks(from.checks())
                .codeQuality(from.codeQuality())
                .codespaces(from.codespaces())
                .contents(from.contents())
                .dependabotSecrets(from.dependabotSecrets())
                .deployments(from.deployments())
                .discussions(from.discussions())
                .environments(from.environments())
                .issues(from.issues())
                .mergeQueues(from.mergeQueues())
                .metadata(from.metadata())
                .packages(from.packages())
                .pages(from.pages())
                .pullRequests(from.pullRequests())
                .repositoryCustomProperties(from.repositoryCustomProperties())
                .repositoryHooks(from.repositoryHooks())
                .repositoryProjects(from.repositoryProjects())
                .secretScanningAlerts(from.secretScanningAlerts())
                .secrets(from.secrets())
                .securityEvents(from.securityEvents())
                .singleFile(from.singleFile())
                .statuses(from.statuses())
                .vulnerabilityAlerts(from.vulnerabilityAlerts())
                .workflows(from.workflows())
                .customPropertiesForOrganizations(from.customPropertiesForOrganizations())
                .members(from.members())
                .organizationAdministration(from.organizationAdministration())
                .organizationCustomRoles(from.organizationCustomRoles())
                .organizationCustomOrgRoles(from.organizationCustomOrgRoles())
                .organizationCustomProperties(from.organizationCustomProperties())
                .organizationCopilotSeatManagement(from.organizationCopilotSeatManagement())
                .organizationCopilotAgentSettings(from.organizationCopilotAgentSettings())
                .organizationCopilotRequests(from.organizationCopilotRequests())
                .organizationExternalPropertiesForRepos(from.organizationExternalPropertiesForRepos())
                .organizationAnnouncementBanners(from.organizationAnnouncementBanners())
                .organizationEvents(from.organizationEvents())
                .organizationHooks(from.organizationHooks())
                .organizationPersonalAccessTokens(from.organizationPersonalAccessTokens())
                .organizationPersonalAccessTokenRequests(from.organizationPersonalAccessTokenRequests())
                .organizationPlan(from.organizationPlan())
                .organizationProjects(from.organizationProjects())
                .organizationPackages(from.organizationPackages())
                .organizationSecrets(from.organizationSecrets())
                .organizationSelfHostedRunners(from.organizationSelfHostedRunners())
                .organizationUserBlocking(from.organizationUserBlocking())
                .emailAddresses(from.emailAddresses())
                .followers(from.followers())
                .gitSshKeys(from.gitSshKeys())
                .gpgKeys(from.gpgKeys())
                .interactionLimits(from.interactionLimits())
                .profile(from.profile())
                .starring(from.starring())
                .enterpriseCustomPropertiesForOrganizations(from.enterpriseCustomPropertiesForOrganizations())
                .enterpriseAdministration(from.enterpriseAdministration())
                .enterpriseOrganizationInstallations(from.enterpriseOrganizationInstallations())
                .enterpriseOrganizationInstallationRepositories(from.enterpriseOrganizationInstallationRepositories())
                .enterpriseCustomProperties(from.enterpriseCustomProperties());
    }

    public GitHubAppPermissionsBuilder actions(final GitHubAppPermissionReadWrite actions) {
        this.actions = actions;
        return this;
    }

    public GitHubAppPermissionsBuilder administration(final GitHubAppPermissionReadWrite administration) {
        this.administration = administration;
        return this;
    }

    public GitHubAppPermissionsBuilder artifactMetadata(final GitHubAppPermissionReadWrite artifactMetadata) {
        this.artifactMetadata = artifactMetadata;
        return this;
    }

    public GitHubAppPermissionsBuilder attestations(final GitHubAppPermissionReadWrite attestations) {
        this.attestations = attestations;
        return this;
    }

    public GitHubAppPermissionsBuilder checks(final GitHubAppPermissionReadWrite checks) {
        this.checks = checks;
        return this;
    }

    public GitHubAppPermissionsBuilder codeQuality(final GitHubAppPermissionReadWrite codeQuality) {
        this.codeQuality = codeQuality;
        return this;
    }

    public GitHubAppPermissionsBuilder codespaces(final GitHubAppPermissionReadWrite codespaces) {
        this.codespaces = codespaces;
        return this;
    }

    public GitHubAppPermissionsBuilder contents(final GitHubAppPermissionReadWrite contents) {
        this.contents = contents;
        return this;
    }

    public GitHubAppPermissionsBuilder dependabotSecrets(final GitHubAppPermissionReadWrite dependabotSecrets) {
        this.dependabotSecrets = dependabotSecrets;
        return this;
    }

    public GitHubAppPermissionsBuilder deployments(final GitHubAppPermissionReadWrite deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitHubAppPermissionsBuilder discussions(final GitHubAppPermissionReadWrite discussions) {
        this.discussions = discussions;
        return this;
    }

    public GitHubAppPermissionsBuilder environments(final GitHubAppPermissionReadWrite environments) {
        this.environments = environments;
        return this;
    }

    public GitHubAppPermissionsBuilder issues(final GitHubAppPermissionReadWrite issues) {
        this.issues = issues;
        return this;
    }

    public GitHubAppPermissionsBuilder mergeQueues(final GitHubAppPermissionReadWrite mergeQueues) {
        this.mergeQueues = mergeQueues;
        return this;
    }

    public GitHubAppPermissionsBuilder metadata(final GitHubAppPermissionReadWrite metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubAppPermissionsBuilder packages(final GitHubAppPermissionReadWrite packages) {
        this.packages = packages;
        return this;
    }

    public GitHubAppPermissionsBuilder pages(final GitHubAppPermissionReadWrite pages) {
        this.pages = pages;
        return this;
    }

    public GitHubAppPermissionsBuilder pullRequests(final GitHubAppPermissionReadWrite pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubAppPermissionsBuilder repositoryCustomProperties(final GitHubAppPermissionReadWrite repositoryCustomProperties) {
        this.repositoryCustomProperties = repositoryCustomProperties;
        return this;
    }

    public GitHubAppPermissionsBuilder repositoryHooks(final GitHubAppPermissionReadWrite repositoryHooks) {
        this.repositoryHooks = repositoryHooks;
        return this;
    }

    public GitHubAppPermissionsBuilder repositoryProjects(final GitHubAppPermissionReadWriteAdmin repositoryProjects) {
        this.repositoryProjects = repositoryProjects;
        return this;
    }

    public GitHubAppPermissionsBuilder secretScanningAlerts(final GitHubAppPermissionReadWrite secretScanningAlerts) {
        this.secretScanningAlerts = secretScanningAlerts;
        return this;
    }

    public GitHubAppPermissionsBuilder secrets(final GitHubAppPermissionReadWrite secrets) {
        this.secrets = secrets;
        return this;
    }

    public GitHubAppPermissionsBuilder securityEvents(final GitHubAppPermissionReadWrite securityEvents) {
        this.securityEvents = securityEvents;
        return this;
    }

    public GitHubAppPermissionsBuilder singleFile(final GitHubAppPermissionReadWrite singleFile) {
        this.singleFile = singleFile;
        return this;
    }

    public GitHubAppPermissionsBuilder statuses(final GitHubAppPermissionReadWrite statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubAppPermissionsBuilder vulnerabilityAlerts(final GitHubAppPermissionReadWrite vulnerabilityAlerts) {
        this.vulnerabilityAlerts = vulnerabilityAlerts;
        return this;
    }

    public GitHubAppPermissionsBuilder workflows(final GitHubAppPermissionWrite workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubAppPermissionsBuilder customPropertiesForOrganizations(final GitHubAppPermissionReadWrite customPropertiesForOrganizations) {
        this.customPropertiesForOrganizations = customPropertiesForOrganizations;
        return this;
    }

    public GitHubAppPermissionsBuilder members(final GitHubAppPermissionReadWrite members) {
        this.members = members;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationAdministration(final GitHubAppPermissionReadWrite organizationAdministration) {
        this.organizationAdministration = organizationAdministration;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationCustomRoles(final GitHubAppPermissionReadWrite organizationCustomRoles) {
        this.organizationCustomRoles = organizationCustomRoles;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationCustomOrgRoles(final GitHubAppPermissionReadWrite organizationCustomOrgRoles) {
        this.organizationCustomOrgRoles = organizationCustomOrgRoles;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationCustomProperties(final GitHubAppPermissionReadWriteAdmin organizationCustomProperties) {
        this.organizationCustomProperties = organizationCustomProperties;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationCopilotSeatManagement(final GitHubAppPermissionReadWrite organizationCopilotSeatManagement) {
        this.organizationCopilotSeatManagement = organizationCopilotSeatManagement;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationCopilotAgentSettings(final GitHubAppPermissionReadWrite organizationCopilotAgentSettings) {
        this.organizationCopilotAgentSettings = organizationCopilotAgentSettings;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationCopilotRequests(final GitHubAppPermissionRead organizationCopilotRequests) {
        this.organizationCopilotRequests = organizationCopilotRequests;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationExternalPropertiesForRepos(final GitHubAppPermissionReadWriteAdmin organizationExternalPropertiesForRepos) {
        this.organizationExternalPropertiesForRepos = organizationExternalPropertiesForRepos;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationAnnouncementBanners(final GitHubAppPermissionReadWrite organizationAnnouncementBanners) {
        this.organizationAnnouncementBanners = organizationAnnouncementBanners;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationEvents(final GitHubAppPermissionRead organizationEvents) {
        this.organizationEvents = organizationEvents;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationHooks(final GitHubAppPermissionReadWrite organizationHooks) {
        this.organizationHooks = organizationHooks;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationPersonalAccessTokens(final GitHubAppPermissionReadWrite organizationPersonalAccessTokens) {
        this.organizationPersonalAccessTokens = organizationPersonalAccessTokens;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationPersonalAccessTokenRequests(final GitHubAppPermissionReadWrite organizationPersonalAccessTokenRequests) {
        this.organizationPersonalAccessTokenRequests = organizationPersonalAccessTokenRequests;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationPlan(final GitHubAppPermissionRead organizationPlan) {
        this.organizationPlan = organizationPlan;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationProjects(final GitHubAppPermissionReadWriteAdmin organizationProjects) {
        this.organizationProjects = organizationProjects;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationPackages(final GitHubAppPermissionReadWrite organizationPackages) {
        this.organizationPackages = organizationPackages;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationSecrets(final GitHubAppPermissionReadWrite organizationSecrets) {
        this.organizationSecrets = organizationSecrets;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationSelfHostedRunners(final GitHubAppPermissionReadWrite organizationSelfHostedRunners) {
        this.organizationSelfHostedRunners = organizationSelfHostedRunners;
        return this;
    }

    public GitHubAppPermissionsBuilder organizationUserBlocking(final GitHubAppPermissionReadWrite organizationUserBlocking) {
        this.organizationUserBlocking = organizationUserBlocking;
        return this;
    }

    public GitHubAppPermissionsBuilder emailAddresses(final GitHubAppPermissionReadWrite emailAddresses) {
        this.emailAddresses = emailAddresses;
        return this;
    }

    public GitHubAppPermissionsBuilder followers(final GitHubAppPermissionReadWrite followers) {
        this.followers = followers;
        return this;
    }

    public GitHubAppPermissionsBuilder gitSshKeys(final GitHubAppPermissionReadWrite gitSshKeys) {
        this.gitSshKeys = gitSshKeys;
        return this;
    }

    public GitHubAppPermissionsBuilder gpgKeys(final GitHubAppPermissionReadWrite gpgKeys) {
        this.gpgKeys = gpgKeys;
        return this;
    }

    public GitHubAppPermissionsBuilder interactionLimits(final GitHubAppPermissionReadWrite interactionLimits) {
        this.interactionLimits = interactionLimits;
        return this;
    }

    public GitHubAppPermissionsBuilder profile(final GitHubAppPermissionWrite profile) {
        this.profile = profile;
        return this;
    }

    public GitHubAppPermissionsBuilder starring(final GitHubAppPermissionReadWrite starring) {
        this.starring = starring;
        return this;
    }

    public GitHubAppPermissionsBuilder enterpriseCustomPropertiesForOrganizations(final GitHubAppPermissionReadWriteAdmin enterpriseCustomPropertiesForOrganizations) {
        this.enterpriseCustomPropertiesForOrganizations = enterpriseCustomPropertiesForOrganizations;
        return this;
    }

    public GitHubAppPermissionsBuilder enterpriseAdministration(final GitHubAppPermissionReadWrite enterpriseAdministration) {
        this.enterpriseAdministration = enterpriseAdministration;
        return this;
    }

    public GitHubAppPermissionsBuilder enterpriseOrganizationInstallations(final GitHubAppPermissionReadWrite enterpriseOrganizationInstallations) {
        this.enterpriseOrganizationInstallations = enterpriseOrganizationInstallations;
        return this;
    }

    public GitHubAppPermissionsBuilder enterpriseOrganizationInstallationRepositories(final GitHubAppPermissionReadWrite enterpriseOrganizationInstallationRepositories) {
        this.enterpriseOrganizationInstallationRepositories = enterpriseOrganizationInstallationRepositories;
        return this;
    }

    public GitHubAppPermissionsBuilder enterpriseCustomProperties(final GitHubAppPermissionReadWrite enterpriseCustomProperties) {
        this.enterpriseCustomProperties = enterpriseCustomProperties;
        return this;
    }

    public GitHubAppPermissions build() {
        return new GitHubAppPermissions(actions, administration, artifactMetadata, attestations, checks, codeQuality, codespaces, contents, dependabotSecrets, deployments, discussions, environments, issues, mergeQueues, metadata, packages, pages, pullRequests, repositoryCustomProperties, repositoryHooks, repositoryProjects, secretScanningAlerts, secrets, securityEvents, singleFile, statuses, vulnerabilityAlerts, workflows, customPropertiesForOrganizations, members, organizationAdministration, organizationCustomRoles, organizationCustomOrgRoles, organizationCustomProperties, organizationCopilotSeatManagement, organizationCopilotAgentSettings, organizationCopilotRequests, organizationExternalPropertiesForRepos, organizationAnnouncementBanners, organizationEvents, organizationHooks, organizationPersonalAccessTokens, organizationPersonalAccessTokenRequests, organizationPlan, organizationProjects, organizationPackages, organizationSecrets, organizationSelfHostedRunners, organizationUserBlocking, emailAddresses, followers, gitSshKeys, gpgKeys, interactionLimits, profile, starring, enterpriseCustomPropertiesForOrganizations, enterpriseAdministration, enterpriseOrganizationInstallations, enterpriseOrganizationInstallationRepositories, enterpriseCustomProperties);
    }
}
