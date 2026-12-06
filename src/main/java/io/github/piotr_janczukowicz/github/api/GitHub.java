package io.github.piotr_janczukowicz.github.api;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.actions.GitHubActionsApi;
import io.github.piotr_janczukowicz.github.api.activity.GitHubActivityApi;
import io.github.piotr_janczukowicz.github.api.agentautomations.GitHubAgentAutomationsApi;
import io.github.piotr_janczukowicz.github.api.agents.GitHubAgentsApi;
import io.github.piotr_janczukowicz.github.api.agenttasks.GitHubAgentTasksApi;
import io.github.piotr_janczukowicz.github.api.announcementbanners.GitHubAnnouncementBannersApi;
import io.github.piotr_janczukowicz.github.api.apps.GitHubAppsApi;
import io.github.piotr_janczukowicz.github.api.billing.GitHubBillingApi;
import io.github.piotr_janczukowicz.github.api.branches.GitHubBranchesApi;
import io.github.piotr_janczukowicz.github.api.campaigns.GitHubCampaignsApi;
import io.github.piotr_janczukowicz.github.api.checks.GitHubChecksApi;
import io.github.piotr_janczukowicz.github.api.classroom.GitHubClassroomApi;
import io.github.piotr_janczukowicz.github.api.codequality.GitHubCodeQualityApi;
import io.github.piotr_janczukowicz.github.api.codescanning.GitHubCodeScanningApi;
import io.github.piotr_janczukowicz.github.api.codesecurity.GitHubCodeSecurityApi;
import io.github.piotr_janczukowicz.github.api.codesofconduct.GitHubCodesOfConductApi;
import io.github.piotr_janczukowicz.github.api.codespaces.GitHubCodespacesApi;
import io.github.piotr_janczukowicz.github.api.collaborators.GitHubCollaboratorsApi;
import io.github.piotr_janczukowicz.github.api.commits.GitHubCommitsApi;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubCopilotApi;
import io.github.piotr_janczukowicz.github.api.copilotspaces.GitHubCopilotSpacesApi;
import io.github.piotr_janczukowicz.github.api.credentials.GitHubCredentialsApi;
import io.github.piotr_janczukowicz.github.api.dependabot.GitHubDependabotApi;
import io.github.piotr_janczukowicz.github.api.dependencygraph.GitHubDependencyGraphApi;
import io.github.piotr_janczukowicz.github.api.deploykeys.GitHubDeployKeysApi;
import io.github.piotr_janczukowicz.github.api.deployments.GitHubDeploymentsApi;
import io.github.piotr_janczukowicz.github.api.emojis.GitHubEmojisApi;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubEnterpriseAdminApi;
import io.github.piotr_janczukowicz.github.api.enterpriseteams.GitHubEnterpriseTeamsApi;
import io.github.piotr_janczukowicz.github.api.generic.GitHubGenericApi;
import io.github.piotr_janczukowicz.github.api.gists.GitHubGistsApi;
import io.github.piotr_janczukowicz.github.api.gitdatabase.GitHubGitDatabaseApi;
import io.github.piotr_janczukowicz.github.api.gitignore.GitHubGitignoreApi;
import io.github.piotr_janczukowicz.github.api.interactions.GitHubInteractionsApi;
import io.github.piotr_janczukowicz.github.api.issues.GitHubIssuesApi;
import io.github.piotr_janczukowicz.github.api.licenses.GitHubLicensesApi;
import io.github.piotr_janczukowicz.github.api.markdown.GitHubMarkdownApi;
import io.github.piotr_janczukowicz.github.api.meta.GitHubMetaApi;
import io.github.piotr_janczukowicz.github.api.metrics.GitHubMetricsApi;
import io.github.piotr_janczukowicz.github.api.migrations.GitHubMigrationsApi;
import io.github.piotr_janczukowicz.github.api.oauthauthorizations.GitHubOauthAuthorizationsApi;
import io.github.piotr_janczukowicz.github.api.organizations.GitHubOrganizationsApi;
import io.github.piotr_janczukowicz.github.api.packages.GitHubPackagesApi;
import io.github.piotr_janczukowicz.github.api.pages.GitHubPagesApi;
import io.github.piotr_janczukowicz.github.api.privateregistries.GitHubPrivateRegistriesApi;
import io.github.piotr_janczukowicz.github.api.projects.GitHubProjectsApi;
import io.github.piotr_janczukowicz.github.api.pullrequests.GitHubPullRequestsApi;
import io.github.piotr_janczukowicz.github.api.ratelimit.GitHubRateLimitApi;
import io.github.piotr_janczukowicz.github.api.reactions.GitHubReactionsApi;
import io.github.piotr_janczukowicz.github.api.releases.GitHubReleasesApi;
import io.github.piotr_janczukowicz.github.api.repositories.GitHubRepositoriesApi;
import io.github.piotr_janczukowicz.github.api.scim.GitHubScimApi;
import io.github.piotr_janczukowicz.github.api.search.GitHubSearchApi;
import io.github.piotr_janczukowicz.github.api.secretscanning.GitHubSecretScanningApi;
import io.github.piotr_janczukowicz.github.api.securityadvisories.GitHubSecurityAdvisoriesApi;
import io.github.piotr_janczukowicz.github.api.teams.GitHubTeamsApi;
import io.github.piotr_janczukowicz.github.api.users.GitHubUsersApi;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHub {

    private final LazyValue<GitHubActionsApi> actions;
    private final LazyValue<GitHubActivityApi> activity;
    private final LazyValue<GitHubAgentAutomationsApi> agentAutomations;
    private final LazyValue<GitHubAgentsApi> agents;
    private final LazyValue<GitHubAgentTasksApi> agentTasks;
    private final LazyValue<GitHubAnnouncementBannersApi> announcementBanners;
    private final LazyValue<GitHubAppsApi> apps;
    private final LazyValue<GitHubBillingApi> billing;
    private final LazyValue<GitHubBranchesApi> branches;
    private final LazyValue<GitHubCampaignsApi> campaigns;
    private final LazyValue<GitHubChecksApi> checks;
    private final LazyValue<GitHubClassroomApi> classroom;
    private final LazyValue<GitHubCodeQualityApi> codeQuality;
    private final LazyValue<GitHubCodeScanningApi> codeScanning;
    private final LazyValue<GitHubCodeSecurityApi> codeSecurity;
    private final LazyValue<GitHubCodesOfConductApi> codesOfConduct;
    private final LazyValue<GitHubCodespacesApi> codespaces;
    private final LazyValue<GitHubCollaboratorsApi> collaborators;
    private final LazyValue<GitHubCommitsApi> commits;
    private final LazyValue<GitHubCopilotApi> copilot;
    private final LazyValue<GitHubCopilotSpacesApi> copilotSpaces;
    private final LazyValue<GitHubCredentialsApi> credentials;
    private final LazyValue<GitHubDependabotApi> dependabot;
    private final LazyValue<GitHubDependencyGraphApi> dependencyGraph;
    private final LazyValue<GitHubDeployKeysApi> deployKeys;
    private final LazyValue<GitHubDeploymentsApi> deployments;
    private final LazyValue<GitHubEmojisApi> emojis;
    private final LazyValue<GitHubEnterpriseAdminApi> enterpriseAdmin;
    private final LazyValue<GitHubEnterpriseTeamsApi> enterpriseTeams;
    private final LazyValue<GitHubGenericApi> generic;
    private final LazyValue<GitHubGistsApi> gists;
    private final LazyValue<GitHubGitDatabaseApi> gitDatabase;
    private final LazyValue<GitHubGitignoreApi> gitignore;
    private final LazyValue<GitHubInteractionsApi> interactions;
    private final LazyValue<GitHubIssuesApi> issues;
    private final LazyValue<GitHubLicensesApi> licenses;
    private final LazyValue<GitHubMarkdownApi> markdown;
    private final LazyValue<GitHubMetaApi> meta;
    private final LazyValue<GitHubMetricsApi> metrics;
    private final LazyValue<GitHubMigrationsApi> migrations;
    private final LazyValue<GitHubOauthAuthorizationsApi> oauthAuthorizations;
    private final LazyValue<GitHubOrganizationsApi> organizations;
    private final LazyValue<GitHubPackagesApi> packages;
    private final LazyValue<GitHubPagesApi> pages;
    private final LazyValue<GitHubPrivateRegistriesApi> privateRegistries;
    private final LazyValue<GitHubProjectsApi> projects;
    private final LazyValue<GitHubPullRequestsApi> pullRequests;
    private final LazyValue<GitHubRateLimitApi> rateLimit;
    private final LazyValue<GitHubReactionsApi> reactions;
    private final LazyValue<GitHubReleasesApi> releases;
    private final LazyValue<GitHubRepositoriesApi> repositories;
    private final LazyValue<GitHubScimApi> scim;
    private final LazyValue<GitHubSearchApi> search;
    private final LazyValue<GitHubSecretScanningApi> secretScanning;
    private final LazyValue<GitHubSecurityAdvisoriesApi> securityAdvisories;
    private final LazyValue<GitHubTeamsApi> teams;
    private final LazyValue<GitHubUsersApi> users;

    public GitHub(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.actions = new LazyValue<>(() -> new GitHubActionsApi(caller));
        this.activity = new LazyValue<>(() -> new GitHubActivityApi(caller));
        this.agentAutomations = new LazyValue<>(() -> new GitHubAgentAutomationsApi(caller));
        this.agents = new LazyValue<>(() -> new GitHubAgentsApi(caller));
        this.agentTasks = new LazyValue<>(() -> new GitHubAgentTasksApi(caller));
        this.announcementBanners = new LazyValue<>(() -> new GitHubAnnouncementBannersApi(caller));
        this.apps = new LazyValue<>(() -> new GitHubAppsApi(caller));
        this.billing = new LazyValue<>(() -> new GitHubBillingApi(caller));
        this.branches = new LazyValue<>(() -> new GitHubBranchesApi(caller));
        this.campaigns = new LazyValue<>(() -> new GitHubCampaignsApi(caller));
        this.checks = new LazyValue<>(() -> new GitHubChecksApi(caller));
        this.classroom = new LazyValue<>(() -> new GitHubClassroomApi(caller));
        this.codeQuality = new LazyValue<>(() -> new GitHubCodeQualityApi(caller));
        this.codeScanning = new LazyValue<>(() -> new GitHubCodeScanningApi(caller));
        this.codeSecurity = new LazyValue<>(() -> new GitHubCodeSecurityApi(caller));
        this.codesOfConduct = new LazyValue<>(() -> new GitHubCodesOfConductApi(caller));
        this.codespaces = new LazyValue<>(() -> new GitHubCodespacesApi(caller));
        this.collaborators = new LazyValue<>(() -> new GitHubCollaboratorsApi(caller));
        this.commits = new LazyValue<>(() -> new GitHubCommitsApi(caller));
        this.copilot = new LazyValue<>(() -> new GitHubCopilotApi(caller));
        this.copilotSpaces = new LazyValue<>(() -> new GitHubCopilotSpacesApi(caller));
        this.credentials = new LazyValue<>(() -> new GitHubCredentialsApi(caller));
        this.dependabot = new LazyValue<>(() -> new GitHubDependabotApi(caller));
        this.dependencyGraph = new LazyValue<>(() -> new GitHubDependencyGraphApi(caller));
        this.deployKeys = new LazyValue<>(() -> new GitHubDeployKeysApi(caller));
        this.deployments = new LazyValue<>(() -> new GitHubDeploymentsApi(caller));
        this.emojis = new LazyValue<>(() -> new GitHubEmojisApi(caller));
        this.enterpriseAdmin = new LazyValue<>(() -> new GitHubEnterpriseAdminApi(caller));
        this.enterpriseTeams = new LazyValue<>(() -> new GitHubEnterpriseTeamsApi(caller));
        this.generic = new LazyValue<>(() -> new GitHubGenericApi(caller));
        this.gists = new LazyValue<>(() -> new GitHubGistsApi(caller));
        this.gitDatabase = new LazyValue<>(() -> new GitHubGitDatabaseApi(caller));
        this.gitignore = new LazyValue<>(() -> new GitHubGitignoreApi(caller));
        this.interactions = new LazyValue<>(() -> new GitHubInteractionsApi(caller));
        this.issues = new LazyValue<>(() -> new GitHubIssuesApi(caller));
        this.licenses = new LazyValue<>(() -> new GitHubLicensesApi(caller));
        this.markdown = new LazyValue<>(() -> new GitHubMarkdownApi(caller));
        this.meta = new LazyValue<>(() -> new GitHubMetaApi(caller));
        this.metrics = new LazyValue<>(() -> new GitHubMetricsApi(caller));
        this.migrations = new LazyValue<>(() -> new GitHubMigrationsApi(caller));
        this.oauthAuthorizations = new LazyValue<>(() -> new GitHubOauthAuthorizationsApi(caller));
        this.organizations = new LazyValue<>(() -> new GitHubOrganizationsApi(caller));
        this.packages = new LazyValue<>(() -> new GitHubPackagesApi(caller));
        this.pages = new LazyValue<>(() -> new GitHubPagesApi(caller));
        this.privateRegistries = new LazyValue<>(() -> new GitHubPrivateRegistriesApi(caller));
        this.projects = new LazyValue<>(() -> new GitHubProjectsApi(caller));
        this.pullRequests = new LazyValue<>(() -> new GitHubPullRequestsApi(caller));
        this.rateLimit = new LazyValue<>(() -> new GitHubRateLimitApi(caller));
        this.reactions = new LazyValue<>(() -> new GitHubReactionsApi(caller));
        this.releases = new LazyValue<>(() -> new GitHubReleasesApi(caller));
        this.repositories = new LazyValue<>(() -> new GitHubRepositoriesApi(caller));
        this.scim = new LazyValue<>(() -> new GitHubScimApi(caller));
        this.search = new LazyValue<>(() -> new GitHubSearchApi(caller));
        this.secretScanning = new LazyValue<>(() -> new GitHubSecretScanningApi(caller));
        this.securityAdvisories = new LazyValue<>(() -> new GitHubSecurityAdvisoriesApi(caller));
        this.teams = new LazyValue<>(() -> new GitHubTeamsApi(caller));
        this.users = new LazyValue<>(() -> new GitHubUsersApi(caller));
    }

    public static GitHub of(final GitHubClient client) {
        return new GitHub(GitHubCaller.of(client));
    }

    public GitHubActionsApi actions() {
        return actions.get();
    }

    public GitHubActivityApi activity() {
        return activity.get();
    }

    public GitHubAgentAutomationsApi agentAutomations() {
        return agentAutomations.get();
    }

    public GitHubAgentsApi agents() {
        return agents.get();
    }

    public GitHubAgentTasksApi agentTasks() {
        return agentTasks.get();
    }

    public GitHubAnnouncementBannersApi announcementBanners() {
        return announcementBanners.get();
    }

    public GitHubAppsApi apps() {
        return apps.get();
    }

    public GitHubBillingApi billing() {
        return billing.get();
    }

    public GitHubBranchesApi branches() {
        return branches.get();
    }

    public GitHubCampaignsApi campaigns() {
        return campaigns.get();
    }

    public GitHubChecksApi checks() {
        return checks.get();
    }

    public GitHubClassroomApi classroom() {
        return classroom.get();
    }

    public GitHubCodeQualityApi codeQuality() {
        return codeQuality.get();
    }

    public GitHubCodeScanningApi codeScanning() {
        return codeScanning.get();
    }

    public GitHubCodeSecurityApi codeSecurity() {
        return codeSecurity.get();
    }

    public GitHubCodesOfConductApi codesOfConduct() {
        return codesOfConduct.get();
    }

    public GitHubCodespacesApi codespaces() {
        return codespaces.get();
    }

    public GitHubCollaboratorsApi collaborators() {
        return collaborators.get();
    }

    public GitHubCommitsApi commits() {
        return commits.get();
    }

    public GitHubCopilotApi copilot() {
        return copilot.get();
    }

    public GitHubCopilotSpacesApi copilotSpaces() {
        return copilotSpaces.get();
    }

    public GitHubCredentialsApi credentials() {
        return credentials.get();
    }

    public GitHubDependabotApi dependabot() {
        return dependabot.get();
    }

    public GitHubDependencyGraphApi dependencyGraph() {
        return dependencyGraph.get();
    }

    public GitHubDeployKeysApi deployKeys() {
        return deployKeys.get();
    }

    public GitHubDeploymentsApi deployments() {
        return deployments.get();
    }

    public GitHubEmojisApi emojis() {
        return emojis.get();
    }

    public GitHubEnterpriseAdminApi enterpriseAdmin() {
        return enterpriseAdmin.get();
    }

    public GitHubEnterpriseTeamsApi enterpriseTeams() {
        return enterpriseTeams.get();
    }

    public GitHubGenericApi generic() {
        return generic.get();
    }

    public GitHubGistsApi gists() {
        return gists.get();
    }

    public GitHubGitDatabaseApi gitDatabase() {
        return gitDatabase.get();
    }

    public GitHubGitignoreApi gitignore() {
        return gitignore.get();
    }

    public GitHubInteractionsApi interactions() {
        return interactions.get();
    }

    public GitHubIssuesApi issues() {
        return issues.get();
    }

    public GitHubLicensesApi licenses() {
        return licenses.get();
    }

    public GitHubMarkdownApi markdown() {
        return markdown.get();
    }

    public GitHubMetaApi meta() {
        return meta.get();
    }

    public GitHubMetricsApi metrics() {
        return metrics.get();
    }

    public GitHubMigrationsApi migrations() {
        return migrations.get();
    }

    public GitHubOauthAuthorizationsApi oauthAuthorizations() {
        return oauthAuthorizations.get();
    }

    public GitHubOrganizationsApi organizations() {
        return organizations.get();
    }

    public GitHubPackagesApi packages() {
        return packages.get();
    }

    public GitHubPagesApi pages() {
        return pages.get();
    }

    public GitHubPrivateRegistriesApi privateRegistries() {
        return privateRegistries.get();
    }

    public GitHubProjectsApi projects() {
        return projects.get();
    }

    public GitHubPullRequestsApi pullRequests() {
        return pullRequests.get();
    }

    public GitHubRateLimitApi rateLimit() {
        return rateLimit.get();
    }

    public GitHubReactionsApi reactions() {
        return reactions.get();
    }

    public GitHubReleasesApi releases() {
        return releases.get();
    }

    public GitHubRepositoriesApi repositories() {
        return repositories.get();
    }

    public GitHubScimApi scim() {
        return scim.get();
    }

    public GitHubSearchApi search() {
        return search.get();
    }

    public GitHubSecretScanningApi secretScanning() {
        return secretScanning.get();
    }

    public GitHubSecurityAdvisoriesApi securityAdvisories() {
        return securityAdvisories.get();
    }

    public GitHubTeamsApi teams() {
        return teams.get();
    }

    public GitHubUsersApi users() {
        return users.get();
    }
}
