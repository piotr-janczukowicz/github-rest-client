package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentReviewerType;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class ActionsCatalogFixtures {

    private ActionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubActionsArtifactAndLogRetention actionsArtifactAndLogRetention() {
        return GitHubActionsArtifactAndLogRetentionBuilder.builder().days(1).build();
    }

    public static GitHubActionsArtifactAndLogRetentionResponse actionsArtifactAndLogRetentionResponse() {
        return GitHubActionsArtifactAndLogRetentionResponseBuilder.builder()
                .days(1)
                .maximumAllowedDays(1)
                .build();
    }

    public static GitHubActionsCache actionsCache() {
        return GitHubActionsCacheBuilder.builder()
                .id(3_000_000_000L)
                .ref("refs/heads/main")
                .key("Linux-node-958aff96db2d75d67787d1e634ae70b659de937b")
                .version("73885106f58cc52a7df9ec4d4a5622a5614813162cb516c759a30af6bf56e6f0")
                .lastAccessedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .sizeInBytes(3_000_000_000L)
                .build();
    }

    public static GitHubActionsCacheList actionsCacheList() {
        return GitHubActionsCacheListBuilder.builder()
                .totalCount(1)
                .actionsCaches(List.of(actionsCache()))
                .build();
    }

    public static GitHubActionsCacheRetentionLimitForEnterprise actionsCacheRetentionLimitForEnterprise() {
        return GitHubActionsCacheRetentionLimitForEnterpriseBuilder.builder()
                .maxCacheRetentionDays(1)
                .build();
    }

    public static GitHubActionsCacheRetentionLimitForOrganization actionsCacheRetentionLimitForOrganization() {
        return GitHubActionsCacheRetentionLimitForOrganizationBuilder.builder()
                .maxCacheRetentionDays(1)
                .build();
    }

    public static GitHubActionsCacheRetentionLimitForRepository actionsCacheRetentionLimitForRepository() {
        return GitHubActionsCacheRetentionLimitForRepositoryBuilder.builder()
                .maxCacheRetentionDays(1)
                .build();
    }

    public static GitHubActionsCacheStorageLimitForEnterprise actionsCacheStorageLimitForEnterprise() {
        return GitHubActionsCacheStorageLimitForEnterpriseBuilder.builder()
                .maxCacheSizeGb(1)
                .build();
    }

    public static GitHubActionsCacheStorageLimitForOrganization actionsCacheStorageLimitForOrganization() {
        return GitHubActionsCacheStorageLimitForOrganizationBuilder.builder()
                .maxCacheSizeGb(1)
                .build();
    }

    public static GitHubActionsCacheStorageLimitForRepository actionsCacheStorageLimitForRepository() {
        return GitHubActionsCacheStorageLimitForRepositoryBuilder.builder()
                .maxCacheSizeGb(1)
                .build();
    }

    public static GitHubActionsCacheUsageByRepository actionsCacheUsageByRepository() {
        return GitHubActionsCacheUsageByRepositoryBuilder.builder()
                .fullName("octo-org/Hello-World")
                .activeCachesSizeInBytes(3_000_000_000L)
                .activeCachesCount(1)
                .build();
    }

    public static GitHubActionsCacheUsageOrgEnterprise actionsCacheUsageOrgEnterprise() {
        return GitHubActionsCacheUsageOrgEnterpriseBuilder.builder()
                .totalActiveCachesCount(1)
                .totalActiveCachesSizeInBytes(3_000_000_000L)
                .build();
    }

    public static GitHubActionsCacheUsagePolicyEnterprise actionsCacheUsagePolicyEnterprise() {
        return GitHubActionsCacheUsagePolicyEnterpriseBuilder.builder()
                .repoCacheSizeLimitInGb(1)
                .maxRepoCacheSizeLimitInGb(1)
                .build();
    }

    public static GitHubActionsCacheUsagePolicyForRepository actionsCacheUsagePolicyForRepository() {
        return GitHubActionsCacheUsagePolicyForRepositoryBuilder.builder()
                .repoCacheSizeLimitInGb(1)
                .build();
    }

    public static GitHubActionsCacheUsages actionsCacheUsages() {
        return GitHubActionsCacheUsagesBuilder.builder()
                .totalCount(1)
                .repositoryCacheUsages(List.of(actionsCacheUsageByRepository()))
                .build();
    }

    public static GitHubActionsCustomImageVersions actionsCustomImageVersions() {
        return GitHubActionsCustomImageVersionsBuilder.builder()
                .totalCount(1)
                .imageVersions(List.of(actionsHostedRunnerCustomImageVersion()))
                .build();
    }

    public static GitHubActionsCustomImageVersionsForEnterprise actionsCustomImageVersionsForEnterprise() {
        return GitHubActionsCustomImageVersionsForEnterpriseBuilder.builder()
                .totalCount(1)
                .imageVersions(List.of(actionsHostedRunnerCustomImageVersion()))
                .build();
    }

    public static GitHubActionsCustomImages actionsCustomImages() {
        return GitHubActionsCustomImagesBuilder.builder()
                .totalCount(1)
                .images(List.of(actionsHostedRunnerCustomImage()))
                .build();
    }

    public static GitHubActionsCustomImagesForEnterprise actionsCustomImagesForEnterprise() {
        return GitHubActionsCustomImagesForEnterpriseBuilder.builder()
                .totalCount(1)
                .images(List.of(actionsHostedRunnerCustomImage()))
                .build();
    }

    public static GitHubActionsEnterprisePermissions actionsEnterprisePermissions() {
        return GitHubActionsEnterprisePermissionsBuilder.builder()
                .enabledOrganizations(GitHubEnabledOrganizations.ALL)
                .selectedOrganizationsUrl("selected_organizations_url")
                .allowedActions(GitHubAllowedActions.ALL)
                .selectedActionsUrl("selected_actions_url")
                .shaPinningRequired(true)
                .build();
    }

    public static GitHubActionsForkPrContributorApproval actionsForkPrContributorApproval() {
        return GitHubActionsForkPrContributorApprovalBuilder.builder()
                .approvalPolicy(GitHubForkPrContributorApprovalPolicy.FIRST_TIME_CONTRIBUTORS_NEW_TO_GITHUB)
                .build();
    }

    public static GitHubActionsForkPrWorkflowsPrivateRepos actionsForkPrWorkflowsPrivateRepos() {
        return GitHubActionsForkPrWorkflowsPrivateReposBuilder.builder()
                .runWorkflowsFromForkPullRequests(true)
                .sendWriteTokensToWorkflows(true)
                .sendSecretsAndVariables(true)
                .requireApprovalForForkPrWorkflows(true)
                .build();
    }

    public static GitHubActionsForkPrWorkflowsPrivateReposRequest actionsForkPrWorkflowsPrivateReposRequest() {
        return GitHubActionsForkPrWorkflowsPrivateReposRequestBuilder.builder()
                .runWorkflowsFromForkPullRequests(true)
                .sendWriteTokensToWorkflows(true)
                .sendSecretsAndVariables(true)
                .requireApprovalForForkPrWorkflows(true)
                .build();
    }

    public static GitHubActionsGetDefaultWorkflowPermissions actionsGetDefaultWorkflowPermissions() {
        return GitHubActionsGetDefaultWorkflowPermissionsBuilder.builder()
                .defaultWorkflowPermissions(GitHubActionsDefaultWorkflowPermissions.READ)
                .canApprovePullRequestReviews(true)
                .build();
    }

    public static GitHubActionsGitHubOwnedImagesForEnterprise actionsGitHubOwnedImagesForEnterprise() {
        return GitHubActionsGitHubOwnedImagesForEnterpriseBuilder.builder()
                .totalCount(1)
                .images(List.of(actionsHostedRunnerCuratedImage()))
                .build();
    }

    public static GitHubActionsHostedRunner actionsHostedRunner() {
        return GitHubActionsHostedRunnerBuilder.builder()
                .id(3_000_000_000L)
                .name("my-github-hosted-runner")
                .runnerGroupId(3_000_000_000L)
                .imageDetails(actionsHostedRunnerPoolImage())
                .machineSizeDetails(actionsHostedRunnerMachineSpec())
                .status(GitHubHostedRunnerStatus.READY)
                .platform("linux-x64")
                .maximumRunners(1)
                .publicIpEnabled(true)
                .publicIps(List.of(publicIp()))
                .lastActiveOn(Instant.parse("2026-01-01T00:00:00Z"))
                .imageGen(true)
                .build();
    }

    public static GitHubActionsHostedRunnerCuratedImage actionsHostedRunnerCuratedImage() {
        return GitHubActionsHostedRunnerCuratedImageBuilder.builder()
                .id("ubuntu-20.04")
                .platform("linux-x64")
                .sizeGb(1)
                .displayName("display_name")
                .source(GitHubHostedRunnerImageSource.GITHUB)
                .build();
    }

    public static GitHubActionsHostedRunnerCustomImage actionsHostedRunnerCustomImage() {
        return GitHubActionsHostedRunnerCustomImageBuilder.builder()
                .id(3_000_000_000L)
                .platform("linux-x64")
                .totalVersionsSize(3_000_000_000L)
                .name("CustomImage")
                .source("custom")
                .versionsCount(1)
                .latestVersion("1.3.0")
                .state("Ready")
                .build();
    }

    public static GitHubActionsHostedRunnerCustomImageVersion actionsHostedRunnerCustomImageVersion() {
        return GitHubActionsHostedRunnerCustomImageVersionBuilder.builder()
                .version("1.0.0")
                .state("Ready")
                .sizeGb(1)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .stateDetails("None")
                .build();
    }

    public static GitHubActionsHostedRunnerImages actionsHostedRunnerImages() {
        return GitHubActionsHostedRunnerImagesBuilder.builder()
                .totalCount(1)
                .images(List.of(actionsHostedRunnerCuratedImage()))
                .build();
    }

    public static GitHubActionsHostedRunnerLimits actionsHostedRunnerLimits() {
        return GitHubActionsHostedRunnerLimitsBuilder.builder()
                .publicIps(actionsHostedRunnerLimitsPublicIps())
                .build();
    }

    public static GitHubActionsHostedRunnerLimitsPublicIps actionsHostedRunnerLimitsPublicIps() {
        return GitHubActionsHostedRunnerLimitsPublicIpsBuilder.builder()
                .maximum(1)
                .currentUsage(1)
                .build();
    }

    public static GitHubActionsHostedRunnerMachineSpec actionsHostedRunnerMachineSpec() {
        return GitHubActionsHostedRunnerMachineSpecBuilder.builder()
                .id("8-core")
                .cpuCores(1)
                .memoryGb(1)
                .storageGb(1)
                .build();
    }

    public static GitHubActionsHostedRunnerMachineSpecs actionsHostedRunnerMachineSpecs() {
        return GitHubActionsHostedRunnerMachineSpecsBuilder.builder()
                .totalCount(1)
                .machineSpecs(List.of(actionsHostedRunnerMachineSpec()))
                .build();
    }

    public static GitHubActionsHostedRunnerMachineSpecsForEnterprise actionsHostedRunnerMachineSpecsForEnterprise() {
        return GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder.builder()
                .totalCount(1)
                .machineSpecs(List.of(actionsHostedRunnerMachineSpec()))
                .build();
    }

    public static GitHubActionsHostedRunnerPlatforms actionsHostedRunnerPlatforms() {
        return GitHubActionsHostedRunnerPlatformsBuilder.builder()
                .totalCount(1)
                .platforms(List.of("platform"))
                .build();
    }

    public static GitHubActionsHostedRunnerPlatformsForEnterprise actionsHostedRunnerPlatformsForEnterprise() {
        return GitHubActionsHostedRunnerPlatformsForEnterpriseBuilder.builder()
                .totalCount(1)
                .platforms(List.of("platform"))
                .build();
    }

    public static GitHubActionsHostedRunnerPoolImage actionsHostedRunnerPoolImage() {
        return GitHubActionsHostedRunnerPoolImageBuilder.builder()
                .id("ubuntu-20.04")
                .sizeGb(1)
                .displayName("display_name")
                .source(GitHubHostedRunnerImageSource.GITHUB)
                .version("latest")
                .build();
    }

    public static GitHubActionsHostedRunners actionsHostedRunners() {
        return GitHubActionsHostedRunnersBuilder.builder()
                .totalCount(1)
                .runners(List.of(actionsHostedRunner()))
                .build();
    }

    public static GitHubActionsHostedRunnersForEnterprise actionsHostedRunnersForEnterprise() {
        return GitHubActionsHostedRunnersForEnterpriseBuilder.builder()
                .totalCount(1)
                .runners(List.of(actionsHostedRunner()))
                .build();
    }

    public static GitHubActionsOidcCustomIssuerPolicyForEnterprise actionsOidcCustomIssuerPolicyForEnterprise() {
        return GitHubActionsOidcCustomIssuerPolicyForEnterpriseBuilder.builder()
                .includeEnterpriseSlug(true)
                .build();
    }

    public static GitHubActionsOrganizationPermissions actionsOrganizationPermissions() {
        return GitHubActionsOrganizationPermissionsBuilder.builder()
                .enabledRepositories(GitHubEnabledRepositories.ALL)
                .selectedRepositoriesUrl("selected_repositories_url")
                .allowedActions(GitHubAllowedActions.ALL)
                .selectedActionsUrl("selected_actions_url")
                .shaPinningRequired(true)
                .build();
    }

    public static GitHubActionsPartnerImagesForEnterprise actionsPartnerImagesForEnterprise() {
        return GitHubActionsPartnerImagesForEnterpriseBuilder.builder()
                .totalCount(1)
                .images(List.of(actionsHostedRunnerCuratedImage()))
                .build();
    }

    public static GitHubActionsPolicies actionsPolicies() {
        return GitHubActionsPoliciesBuilder.builder()
                .totalCount(1)
                .policies(List.of(actionsPolicy()))
                .build();
    }

    public static GitHubActionsPoliciesForEnterprise actionsPoliciesForEnterprise() {
        return GitHubActionsPoliciesForEnterpriseBuilder.builder()
                .totalCount(1)
                .policies(List.of(actionsPolicy()))
                .build();
    }

    public static GitHubActionsPolicy actionsPolicy() {
        return GitHubActionsPolicyBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .target(GitHubActionsPolicyTarget.ACTIONS)
                .sourceType(GitHubActionsPolicySourceType.REPOSITORY)
                .source("source")
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .conditions(actionsPolicyConditions())
                .rules(List.of(actionsRuleRestrictActionsActors()))
                .nodeId("node_id")
                .links(actionsPolicyLinks())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubActionsPolicyConditions actionsPolicyConditions() {
        return GitHubActionsPolicyConditionsBuilder.builder()
                .workflowPath(actionsPolicyWorkflowPathConditionWorkflowPath())
                .build();
    }

    public static GitHubActionsPolicyEnterpriseConditions actionsPolicyEnterpriseConditions() {
        return GitHubActionsPolicyEnterpriseConditionsBuilder.builder()
                .organizationName(
                        CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationNameTargetOrganizationName())
                .repositoryName(CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                .workflowPath(actionsPolicyWorkflowPathConditionWorkflowPath())
                .build();
    }

    public static GitHubActionsPolicyLink actionsPolicyLink() {
        return GitHubActionsPolicyLinkBuilder.builder().href("href").build();
    }

    public static GitHubActionsPolicyLinks actionsPolicyLinks() {
        return GitHubActionsPolicyLinksBuilder.builder()
                .self(actionsPolicyLink())
                .html(actionsPolicyLink())
                .build();
    }

    public static GitHubActionsPolicyOrgConditions actionsPolicyOrgConditions() {
        return GitHubActionsPolicyOrgConditionsBuilder.builder()
                .repositoryName(CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                .workflowPath(actionsPolicyWorkflowPathConditionWorkflowPath())
                .build();
    }

    public static GitHubActionsPolicyRepoConditions actionsPolicyRepoConditions() {
        return GitHubActionsPolicyRepoConditionsBuilder.builder()
                .workflowPath(actionsPolicyWorkflowPathConditionWorkflowPath())
                .build();
    }

    public static GitHubActionsPolicyWorkflowPathCondition actionsPolicyWorkflowPathCondition() {
        return GitHubActionsPolicyWorkflowPathConditionBuilder.builder()
                .workflowPath(actionsPolicyWorkflowPathConditionWorkflowPath())
                .build();
    }

    public static GitHubActionsPolicyWorkflowPathConditionWorkflowPath
            actionsPolicyWorkflowPathConditionWorkflowPath() {
        return GitHubActionsPolicyWorkflowPathConditionWorkflowPathBuilder.builder()
                .include(List.of("include"))
                .exclude(List.of("exclude"))
                .build();
    }

    public static GitHubActionsRepositoryPermissions actionsRepositoryPermissions() {
        return GitHubActionsRepositoryPermissionsBuilder.builder()
                .enabled(true)
                .allowedActions(GitHubAllowedActions.ALL)
                .selectedActionsUrl("selected_actions_url")
                .shaPinningRequired(true)
                .build();
    }

    public static GitHubActionsRuleParamsActor actionsRuleParamsActor() {
        return GitHubActionsRuleParamsActorBuilder.builder()
                .id(3_000_000_000L)
                .type(GitHubActionsRuleParamsActorType.USER)
                .build();
    }

    public static GitHubActionsRuleRequireLockfile actionsRuleRequireLockfile() {
        return GitHubActionsRuleRequireLockfileBuilder.builder()
                .type(GitHubActionsRuleRequireLockfileType.REQUIRE_LOCKFILE)
                .build();
    }

    public static GitHubActionsRuleRestrictActionEvents actionsRuleRestrictActionEvents() {
        return GitHubActionsRuleRestrictActionEventsBuilder.builder()
                .type(GitHubActionsRuleRestrictActionEventsType.RESTRICT_ACTION_EVENTS)
                .parameters(actionsRuleRestrictActionEventsParameters())
                .build();
    }

    public static GitHubActionsRuleRestrictActionEventsParameters actionsRuleRestrictActionEventsParameters() {
        return GitHubActionsRuleRestrictActionEventsParametersBuilder.builder()
                .allowedEvents(List.of(GitHubActionsRuleRestrictActionEventsAllowedEvent.BRANCH_PROTECTION_RULE))
                .build();
    }

    public static GitHubActionsRuleRestrictActionsActors actionsRuleRestrictActionsActors() {
        return GitHubActionsRuleRestrictActionsActorsBuilder.builder()
                .type(GitHubActionsRuleRestrictActionsActorsType.RESTRICT_ACTIONS_ACTORS)
                .parameters(actionsRuleRestrictActionsActorsParameters())
                .build();
    }

    public static GitHubActionsRuleRestrictActionsActorsParameters actionsRuleRestrictActionsActorsParameters() {
        return GitHubActionsRuleRestrictActionsActorsParametersBuilder.builder()
                .allowedActors(List.of(actionsRuleParamsActor()))
                .build();
    }

    public static GitHubActionsSecrets actionsSecrets() {
        return GitHubActionsSecretsBuilder.builder()
                .totalCount(1)
                .secrets(List.of(CommonCatalogFixtures.actionsSecret()))
                .build();
    }

    public static GitHubActionsSetDefaultWorkflowPermissions actionsSetDefaultWorkflowPermissions() {
        return GitHubActionsSetDefaultWorkflowPermissionsBuilder.builder()
                .defaultWorkflowPermissions(GitHubActionsDefaultWorkflowPermissions.READ)
                .canApprovePullRequestReviews(true)
                .build();
    }

    public static GitHubActionsVariables actionsVariables() {
        return GitHubActionsVariablesBuilder.builder()
                .totalCount(1)
                .variables(List.of(CommonCatalogFixtures.actionsVariable()))
                .build();
    }

    public static GitHubActionsWorkflowAccessToRepository actionsWorkflowAccessToRepository() {
        return GitHubActionsWorkflowAccessToRepositoryBuilder.builder()
                .accessLevel(GitHubWorkflowAccessLevel.NONE)
                .build();
    }

    public static GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayload
            addCustomLabelsToSelfHostedRunnerForEnterprisePayload() {
        return GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayloadBuilder.builder()
                .labels(List.of("label"))
                .build();
    }

    public static GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayload
            addCustomLabelsToSelfHostedRunnerForOrgPayload() {
        return GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayloadBuilder.builder()
                .labels(List.of("label"))
                .build();
    }

    public static GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload
            addCustomLabelsToSelfHostedRunnerForRepoPayload() {
        return GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayloadBuilder.builder()
                .labels(List.of("label"))
                .build();
    }

    public static GitHubArtifact artifact() {
        return GitHubArtifactBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOkNoZWNrU3VpdGU1")
                .name("AdventureWorks.Framework")
                .sizeInBytes(3_000_000_000L)
                .url("https://api.github.com/repos/github/hello-world/actions/artifacts/5")
                .archiveDownloadUrl("https://api.github.com/repos/github/hello-world/actions/artifacts/5/zip")
                .expired(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .digest("sha256:cfc3236bdad15b5898bca8408945c9e19e1917da8704adc20eaa618444290a8c")
                .workflowRun(artifactWorkflowRun())
                .build();
    }

    public static GitHubArtifactWorkflowRun artifactWorkflowRun() {
        return GitHubArtifactWorkflowRunBuilder.builder()
                .id(3_000_000_000L)
                .repositoryId(3_000_000_000L)
                .headRepositoryId(3_000_000_000L)
                .headBranch("main")
                .headSha("009b8a3a9ccbb128af87f9b1c0f4c62e8a304f6d")
                .build();
    }

    public static GitHubArtifacts artifacts() {
        return GitHubArtifactsBuilder.builder()
                .totalCount(1)
                .artifacts(List.of(artifact()))
                .build();
    }

    public static GitHubAuthenticationToken authenticationToken() {
        return GitHubAuthenticationTokenBuilder.builder()
                .token("v1.1f699f1069f60xxx")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(Map.of("key", "value"))
                .repositories(List.of(CommonCatalogFixtures.repository()))
                .singleFile("config.yaml")
                .repositorySelection(GitHubAuthenticationTokenRepositorySelection.ALL)
                .build();
    }

    public static GitHubConcurrencyGroup concurrencyGroup() {
        return GitHubConcurrencyGroupBuilder.builder()
                .groupName("group_name")
                .groupUrl("group_url")
                .totalCount(1)
                .groupMembers(List.of(concurrencyGroupMember()))
                .build();
    }

    public static GitHubConcurrencyGroupList concurrencyGroupList() {
        return GitHubConcurrencyGroupListBuilder.builder()
                .totalCount(1)
                .concurrencyGroups(List.of(concurrencyGroupListEntry()))
                .build();
    }

    public static GitHubConcurrencyGroupListEntry concurrencyGroupListEntry() {
        return GitHubConcurrencyGroupListEntryBuilder.builder()
                .groupName("group_name")
                .groupUrl("group_url")
                .lastAcquiredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubConcurrencyGroupMember concurrencyGroupMember() {
        return GitHubConcurrencyGroupMemberBuilder.builder()
                .runId(3_000_000_000L)
                .runName("run_name")
                .runUrl("run_url")
                .runHtmlUrl("run_html_url")
                .jobId(3_000_000_000L)
                .jobName("job_name")
                .jobUrl("job_url")
                .jobHtmlUrl("job_html_url")
                .status(GitHubConcurrencyGroupMemberStatus.IN_PROGRESS)
                .build();
    }

    public static GitHubConcurrencyGroupRunList concurrencyGroupRunList() {
        return GitHubConcurrencyGroupRunListBuilder.builder()
                .totalCount(1)
                .concurrencyGroups(List.of(concurrencyGroupRunListEntry()))
                .build();
    }

    public static GitHubConcurrencyGroupRunListEntry concurrencyGroupRunListEntry() {
        return GitHubConcurrencyGroupRunListEntryBuilder.builder()
                .groupName("group_name")
                .groupUrl("group_url")
                .groupMembers(List.of(concurrencyGroupRunMember()))
                .build();
    }

    public static GitHubConcurrencyGroupRunMember concurrencyGroupRunMember() {
        return GitHubConcurrencyGroupRunMemberBuilder.builder()
                .runId(3_000_000_000L)
                .runName("run_name")
                .runUrl("run_url")
                .runHtmlUrl("run_html_url")
                .position(1)
                .positionUrl("position_url")
                .jobId(3_000_000_000L)
                .jobName("job_name")
                .jobUrl("job_url")
                .jobHtmlUrl("job_html_url")
                .status(GitHubConcurrencyGroupMemberStatus.IN_PROGRESS)
                .build();
    }

    public static GitHubCreateEnterpriseActionsPolicyPayload createEnterpriseActionsPolicyPayload() {
        return GitHubCreateEnterpriseActionsPolicyPayloadBuilder.builder()
                .name("name")
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .conditions(actionsPolicyEnterpriseConditions())
                .rules(List.of(actionsRuleRestrictActionsActors()))
                .build();
    }

    public static GitHubCreateEnvironmentVariablePayload createEnvironmentVariablePayload() {
        return GitHubCreateEnvironmentVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .build();
    }

    public static GitHubCreateHostedRunnerEnterpriseImage createHostedRunnerEnterpriseImage() {
        return GitHubCreateHostedRunnerEnterpriseImageBuilder.builder()
                .id("id")
                .source(GitHubCreateHostedRunnerEnterpriseImageSource.GITHUB)
                .version(OptionalNull.of("version"))
                .build();
    }

    public static GitHubCreateHostedRunnerForEnterprisePayload createHostedRunnerForEnterprisePayload() {
        return GitHubCreateHostedRunnerForEnterprisePayloadBuilder.builder()
                .name("name")
                .image(createHostedRunnerEnterpriseImage())
                .size("size")
                .runnerGroupId(3_000_000_000L)
                .maximumRunners(1)
                .enableStaticIp(true)
                .imageGen(true)
                .build();
    }

    public static GitHubCreateHostedRunnerForOrgPayload createHostedRunnerForOrgPayload() {
        return GitHubCreateHostedRunnerForOrgPayloadBuilder.builder()
                .name("name")
                .image(createHostedRunnerImage())
                .size("size")
                .runnerGroupId(3_000_000_000L)
                .maximumRunners(1)
                .enableStaticIp(true)
                .imageGen(true)
                .build();
    }

    public static GitHubCreateHostedRunnerImage createHostedRunnerImage() {
        return GitHubCreateHostedRunnerImageBuilder.builder()
                .id("id")
                .source(GitHubHostedRunnerImageSource.GITHUB)
                .version(OptionalNull.of("version"))
                .build();
    }

    public static GitHubCreateOrUpdateEnvironmentSecretPayload createOrUpdateEnvironmentSecretPayload() {
        return GitHubCreateOrUpdateEnvironmentSecretPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .build();
    }

    public static GitHubCreateOrUpdateOrgSecretPayload createOrUpdateOrgSecretPayload() {
        return GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .visibility(GitHubOrgSecretVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubCreateOrUpdateRepoSecretPayload createOrUpdateRepoSecretPayload() {
        return GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .build();
    }

    public static GitHubCreateOrgActionsPolicyPayload createOrgActionsPolicyPayload() {
        return GitHubCreateOrgActionsPolicyPayloadBuilder.builder()
                .name("name")
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .conditions(actionsPolicyOrgConditions())
                .rules(List.of(actionsRuleRestrictActionsActors()))
                .build();
    }

    public static GitHubCreateOrgVariablePayload createOrgVariablePayload() {
        return GitHubCreateOrgVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .visibility(GitHubOrgVariableVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubCreateRepoActionsPolicyPayload createRepoActionsPolicyPayload() {
        return GitHubCreateRepoActionsPolicyPayloadBuilder.builder()
                .name("name")
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .conditions(actionsPolicyRepoConditions())
                .rules(List.of(actionsRuleRestrictActionsActors()))
                .build();
    }

    public static GitHubCreateRepoVariablePayload createRepoVariablePayload() {
        return GitHubCreateRepoVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .build();
    }

    public static GitHubCreateSelfHostedRunnerGroupForEnterprisePayload
            createSelfHostedRunnerGroupForEnterprisePayload() {
        return GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder()
                .name("name")
                .visibility(GitHubRunnerGroupVisibilityForEnterprise.SELECTED)
                .selectedOrganizationIds(List.of(3_000_000_000L))
                .runners(List.of(3_000_000_000L))
                .allowsPublicRepositories(true)
                .restrictedToWorkflows(true)
                .selectedWorkflows(List.of("octo-org/octo-repo/.github/workflows/deploy.yaml@main"))
                .networkConfigurationId("network_configuration_id")
                .build();
    }

    public static GitHubCreateSelfHostedRunnerGroupForOrgPayload createSelfHostedRunnerGroupForOrgPayload() {
        return GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder.builder()
                .name("name")
                .visibility(GitHubRunnerGroupVisibility.SELECTED)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .runners(List.of(3_000_000_000L))
                .allowsPublicRepositories(true)
                .restrictedToWorkflows(true)
                .selectedWorkflows(List.of("octo-org/octo-repo/.github/workflows/deploy.yaml@main"))
                .networkConfigurationId("network_configuration_id")
                .build();
    }

    public static GitHubCreateWorkflowDispatchPayload createWorkflowDispatchPayload() {
        return GitHubCreateWorkflowDispatchPayloadBuilder.builder()
                .ref("ref")
                .inputs(Map.of("key", "value"))
                .build();
    }

    public static GitHubDeleteActionsCacheByKeyFilter deleteActionsCacheByKeyFilter() {
        return GitHubDeleteActionsCacheByKeyFilterBuilder.builder()
                .key("key")
                .ref("ref")
                .build();
    }

    public static GitHubEnvironmentApprovals environmentApprovals() {
        return GitHubEnvironmentApprovalsBuilder.builder()
                .environments(List.of(environmentApprovalsEnvironment()))
                .state(GitHubEnvironmentApprovalState.APPROVED)
                .user(CommonCatalogFixtures.simpleUser())
                .comment("Ship it!")
                .build();
    }

    public static GitHubEnvironmentApprovalsEnvironment environmentApprovalsEnvironment() {
        return GitHubEnvironmentApprovalsEnvironmentBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDExOkVudmlyb25tZW50NTY3ODA0Mjg=")
                .name("staging")
                .url("https://api.github.com/repos/github/hello-world/environments/staging")
                .htmlUrl("https://github.com/github/hello-world/deployments/activity_log?environments_filter=staging")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubGenerateRunnerJitconfigForEnterprisePayload generateRunnerJitconfigForEnterprisePayload() {
        return GitHubGenerateRunnerJitconfigForEnterprisePayloadBuilder.builder()
                .name("name")
                .runnerGroupId(3_000_000_000L)
                .labels(List.of("label"))
                .workFolder("work_folder")
                .build();
    }

    public static GitHubGenerateRunnerJitconfigForOrgPayload generateRunnerJitconfigForOrgPayload() {
        return GitHubGenerateRunnerJitconfigForOrgPayloadBuilder.builder()
                .name("name")
                .runnerGroupId(3_000_000_000L)
                .labels(List.of("label"))
                .workFolder("work_folder")
                .build();
    }

    public static GitHubGenerateRunnerJitconfigForRepoPayload generateRunnerJitconfigForRepoPayload() {
        return GitHubGenerateRunnerJitconfigForRepoPayloadBuilder.builder()
                .name("name")
                .runnerGroupId(3_000_000_000L)
                .labels(List.of("label"))
                .workFolder("work_folder")
                .build();
    }

    public static GitHubGetConcurrencyGroupForRepositoryFilter getConcurrencyGroupForRepositoryFilter() {
        return GitHubGetConcurrencyGroupForRepositoryFilterBuilder.builder()
                .aheadOfRun(1)
                .aheadOfJob(1)
                .build();
    }

    public static GitHubGetOrgActionsPoliciesFilter getOrgActionsPoliciesFilter() {
        return GitHubGetOrgActionsPoliciesFilterBuilder.builder()
                .hasParents(true)
                .build();
    }

    public static GitHubGetRepoActionsPoliciesFilter getRepoActionsPoliciesFilter() {
        return GitHubGetRepoActionsPoliciesFilterBuilder.builder()
                .hasParents(true)
                .build();
    }

    public static GitHubGetWorkflowRunAttemptFilter getWorkflowRunAttemptFilter() {
        return GitHubGetWorkflowRunAttemptFilterBuilder.builder()
                .excludePullRequests(true)
                .build();
    }

    public static GitHubGetWorkflowRunFilter getWorkflowRunFilter() {
        return GitHubGetWorkflowRunFilterBuilder.builder()
                .excludePullRequests(true)
                .build();
    }

    public static GitHubJob job() {
        return GitHubJobBuilder.builder()
                .id(3_000_000_000L)
                .runId(3_000_000_000L)
                .runUrl("https://api.github.com/repos/github/hello-world/actions/runs/5")
                .runAttempt(1)
                .nodeId("MDg6Q2hlY2tSdW40")
                .headSha("009b8a3a9ccbb128af87f9b1c0f4c62e8a304f6d")
                .url("https://api.github.com/repos/github/hello-world/actions/jobs/21")
                .htmlUrl("https://github.com/github/hello-world/runs/4")
                .status(GitHubJobStatus.QUEUED)
                .conclusion(GitHubJobConclusion.SUCCESS)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .name("test-coverage")
                .steps(List.of(jobStep()))
                .checkRunUrl("https://api.github.com/repos/github/hello-world/check-runs/4")
                .labels(List.of("label"))
                .runnerId(3_000_000_000L)
                .runnerName("my runner")
                .runnerGroupId(3_000_000_000L)
                .runnerGroupName("my runner group")
                .workflowName("Build")
                .headBranch("main")
                .build();
    }

    public static GitHubJobStep jobStep() {
        return GitHubJobStepBuilder.builder()
                .status(GitHubJobStepStatus.QUEUED)
                .conclusion("success")
                .name("test-coverage")
                .number(1)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubJobs jobs() {
        return GitHubJobsBuilder.builder().totalCount(1).jobs(List.of(job())).build();
    }

    public static GitHubListActionsCachesFilter listActionsCachesFilter() {
        return GitHubListActionsCachesFilterBuilder.builder()
                .ref("ref")
                .key("key")
                .sort(GitHubActionsCacheListSort.CREATED_AT)
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubListArtifactsForRepoFilter listArtifactsForRepoFilter() {
        return GitHubListArtifactsForRepoFilterBuilder.builder().name("name").build();
    }

    public static GitHubListJobsForWorkflowRunFilter listJobsForWorkflowRunFilter() {
        return GitHubListJobsForWorkflowRunFilterBuilder.builder()
                .filter(GitHubJobFilterMode.LATEST)
                .build();
    }

    public static GitHubListSelfHostedRunnerGroupsForEnterpriseFilter listSelfHostedRunnerGroupsForEnterpriseFilter() {
        return GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder.builder()
                .visibleToOrganization("visible_to_organization")
                .build();
    }

    public static GitHubListSelfHostedRunnerGroupsForOrgFilter listSelfHostedRunnerGroupsForOrgFilter() {
        return GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder.builder()
                .visibleToRepository("visible_to_repository")
                .build();
    }

    public static GitHubListSelfHostedRunnersForEnterpriseFilter listSelfHostedRunnersForEnterpriseFilter() {
        return GitHubListSelfHostedRunnersForEnterpriseFilterBuilder.builder()
                .name("name")
                .build();
    }

    public static GitHubListSelfHostedRunnersForOrgFilter listSelfHostedRunnersForOrgFilter() {
        return GitHubListSelfHostedRunnersForOrgFilterBuilder.builder()
                .name("name")
                .build();
    }

    public static GitHubListSelfHostedRunnersForRepoFilter listSelfHostedRunnersForRepoFilter() {
        return GitHubListSelfHostedRunnersForRepoFilterBuilder.builder()
                .name("name")
                .build();
    }

    public static GitHubListWorkflowRunArtifactsFilter listWorkflowRunArtifactsFilter() {
        return GitHubListWorkflowRunArtifactsFilterBuilder.builder()
                .name("name")
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubListWorkflowRunsFilter listWorkflowRunsFilter() {
        return GitHubListWorkflowRunsFilterBuilder.builder()
                .actor("actor")
                .branch("branch")
                .event("event")
                .status(GitHubWorkflowRunStatus.COMPLETED)
                .created(Instant.parse("2026-01-01T00:00:00Z"))
                .excludePullRequests(true)
                .checkSuiteId(3_000_000_000L)
                .headSha("head_sha")
                .build();
    }

    public static GitHubListWorkflowRunsForRepoFilter listWorkflowRunsForRepoFilter() {
        return GitHubListWorkflowRunsForRepoFilterBuilder.builder()
                .actor("actor")
                .branch("branch")
                .event("event")
                .status(GitHubWorkflowRunStatus.COMPLETED)
                .created(Instant.parse("2026-01-01T00:00:00Z"))
                .excludePullRequests(true)
                .checkSuiteId(3_000_000_000L)
                .headSha("head_sha")
                .build();
    }

    public static GitHubOidcCustomPropertyInclusion oidcCustomPropertyInclusion() {
        return GitHubOidcCustomPropertyInclusionBuilder.builder()
                .customPropertyName("custom_property_name")
                .inclusionSource(GitHubOidcCustomPropertyInclusionSource.ORGANIZATION)
                .build();
    }

    public static GitHubOidcCustomPropertyInclusionInput oidcCustomPropertyInclusionInput() {
        return GitHubOidcCustomPropertyInclusionInputBuilder.builder()
                .customPropertyName("custom_property_name")
                .build();
    }

    public static GitHubOidcCustomSub oidcCustomSub() {
        return GitHubOidcCustomSubBuilder.builder()
                .includeClaimKeys(List.of("include_claim_key"))
                .useImmutableSubject(true)
                .build();
    }

    public static GitHubOidcCustomSubRepo oidcCustomSubRepo() {
        return GitHubOidcCustomSubRepoBuilder.builder()
                .useDefault(true)
                .includeClaimKeys(List.of("include_claim_key"))
                .useImmutableSubject(true)
                .subClaimPrefix("sub_claim_prefix")
                .build();
    }

    public static GitHubOrganizationActionsSecrets organizationActionsSecrets() {
        return GitHubOrganizationActionsSecretsBuilder.builder()
                .totalCount(1)
                .secrets(List.of(CommonCatalogFixtures.organizationActionsSecret()))
                .build();
    }

    public static GitHubOrganizationActionsVariables organizationActionsVariables() {
        return GitHubOrganizationActionsVariablesBuilder.builder()
                .totalCount(1)
                .variables(List.of(CommonCatalogFixtures.organizationActionsVariable()))
                .build();
    }

    public static GitHubPendingDeployment pendingDeployment() {
        return GitHubPendingDeploymentBuilder.builder()
                .environment(pendingDeploymentEnvironment())
                .waitTimer(1)
                .waitTimerStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .currentUserCanApprove(true)
                .reviewers(List.of(pendingDeploymentReviewerEntry()))
                .build();
    }

    public static GitHubPendingDeploymentEnvironment pendingDeploymentEnvironment() {
        return GitHubPendingDeploymentEnvironmentBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDExOkVudmlyb25tZW50NTY3ODA0Mjg=")
                .name("staging")
                .url("https://api.github.com/repos/github/hello-world/environments/staging")
                .htmlUrl("https://github.com/github/hello-world/deployments/activity_log?environments_filter=staging")
                .build();
    }

    public static GitHubPendingDeploymentReviewerEntry pendingDeploymentReviewerEntry() {
        return GitHubPendingDeploymentReviewerEntryBuilder.builder()
                .type(GitHubDeploymentReviewerType.USER)
                .reviewer(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubPublicIp publicIp() {
        return GitHubPublicIpBuilder.builder()
                .enabled(true)
                .prefix("20.80.208.150")
                .length(1)
                .build();
    }

    public static GitHubReRunJobForWorkflowRunPayload reRunJobForWorkflowRunPayload() {
        return GitHubReRunJobForWorkflowRunPayloadBuilder.builder()
                .enableDebugLogging(true)
                .enableDebugger(true)
                .build();
    }

    public static GitHubReRunWorkflowFailedJobsPayload reRunWorkflowFailedJobsPayload() {
        return GitHubReRunWorkflowFailedJobsPayloadBuilder.builder()
                .enableDebugLogging(true)
                .build();
    }

    public static GitHubReRunWorkflowPayload reRunWorkflowPayload() {
        return GitHubReRunWorkflowPayloadBuilder.builder()
                .enableDebugLogging(true)
                .build();
    }

    public static GitHubReferencedWorkflow referencedWorkflow() {
        return GitHubReferencedWorkflowBuilder.builder()
                .path("path")
                .sha("sha")
                .ref("ref")
                .build();
    }

    public static GitHubReviewCustomGatesCommentRequired reviewCustomGatesCommentRequired() {
        return GitHubReviewCustomGatesCommentRequiredBuilder.builder()
                .environmentName("environment_name")
                .comment("comment")
                .build();
    }

    public static GitHubReviewCustomGatesForRunPayload reviewCustomGatesForRunPayload() {
        return GitHubReviewCustomGatesForRunPayloadBuilder.builder()
                .environmentName("environment_name")
                .comment("comment")
                .build();
    }

    public static GitHubReviewCustomGatesStateRequired reviewCustomGatesStateRequired() {
        return GitHubReviewCustomGatesStateRequiredBuilder.builder()
                .environmentName("environment_name")
                .state(GitHubReviewCustomGatesState.APPROVED)
                .comment("comment")
                .build();
    }

    public static GitHubReviewPendingDeploymentsForRunPayload reviewPendingDeploymentsForRunPayload() {
        return GitHubReviewPendingDeploymentsForRunPayloadBuilder.builder()
                .environmentIds(List.of(3_000_000_000L))
                .state(GitHubReviewCustomGatesState.APPROVED)
                .comment("Ship it!")
                .build();
    }

    public static GitHubRunner runner() {
        return GitHubRunnerBuilder.builder()
                .id(3_000_000_000L)
                .runnerGroupId(3_000_000_000L)
                .name("iMac")
                .os("macos")
                .status("online")
                .busy(true)
                .labels(List.of(runnerLabel()))
                .ephemeral(true)
                .version("2.323.0")
                .build();
    }

    public static GitHubRunnerApplication runnerApplication() {
        return GitHubRunnerApplicationBuilder.builder()
                .os("os")
                .architecture("architecture")
                .downloadUrl("download_url")
                .filename("filename")
                .tempDownloadToken("temp_download_token")
                .sha256Checksum("sha256_checksum")
                .build();
    }

    public static GitHubRunnerGroupHostedRunners runnerGroupHostedRunners() {
        return GitHubRunnerGroupHostedRunnersBuilder.builder()
                .totalCount(1)
                .runners(List.of(actionsHostedRunner()))
                .build();
    }

    public static GitHubRunnerGroupOrganizationsForEnterprise runnerGroupOrganizationsForEnterprise() {
        return GitHubRunnerGroupOrganizationsForEnterpriseBuilder.builder()
                .totalCount(1)
                .organizations(List.of(CommonCatalogFixtures.organizationSimple()))
                .build();
    }

    public static GitHubRunnerGroupRepositories runnerGroupRepositories() {
        return GitHubRunnerGroupRepositoriesBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.minimalRepository()))
                .build();
    }

    public static GitHubRunnerGroupRunners runnerGroupRunners() {
        return GitHubRunnerGroupRunnersBuilder.builder()
                .totalCount(1)
                .runners(List.of(runner()))
                .build();
    }

    public static GitHubRunnerGroupRunnersForEnterprise runnerGroupRunnersForEnterprise() {
        return GitHubRunnerGroupRunnersForEnterpriseBuilder.builder()
                .totalCount(1)
                .runners(List.of(runner()))
                .build();
    }

    public static GitHubRunnerGroups runnerGroups() {
        return GitHubRunnerGroupsBuilder.builder()
                .totalCount(1)
                .runnerGroups(List.of(runnerGroupsOrg()))
                .build();
    }

    public static GitHubRunnerGroupsEnterprise runnerGroupsEnterprise() {
        return GitHubRunnerGroupsEnterpriseBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .visibility("visibility")
                .isDefault(true)
                .selectedOrganizationsUrl("selected_organizations_url")
                .runnersUrl("runners_url")
                .hostedRunnersUrl("hosted_runners_url")
                .networkConfigurationId("network_configuration_id")
                .allowsPublicRepositories(true)
                .workflowRestrictionsReadOnly(true)
                .restrictedToWorkflows(true)
                .selectedWorkflows(List.of("octo-org/octo-repo/.github/workflows/deploy.yaml@main"))
                .build();
    }

    public static GitHubRunnerGroupsForEnterprise runnerGroupsForEnterprise() {
        return GitHubRunnerGroupsForEnterpriseBuilder.builder()
                .totalCount(1)
                .runnerGroups(List.of(runnerGroupsEnterprise()))
                .build();
    }

    public static GitHubRunnerGroupsOrg runnerGroupsOrg() {
        return GitHubRunnerGroupsOrgBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .visibility("visibility")
                .isDefault(true)
                .selectedRepositoriesUrl("selected_repositories_url")
                .runnersUrl("runners_url")
                .hostedRunnersUrl("hosted_runners_url")
                .networkConfigurationId("network_configuration_id")
                .inherited(true)
                .inheritedAllowsPublicRepositories(true)
                .allowsPublicRepositories(true)
                .workflowRestrictionsReadOnly(true)
                .restrictedToWorkflows(true)
                .selectedWorkflows(List.of("octo-org/octo-repo/.github/workflows/deploy.yaml@main"))
                .build();
    }

    public static GitHubRunnerJitConfig runnerJitConfig() {
        return GitHubRunnerJitConfigBuilder.builder()
                .runner(runner())
                .encodedJitConfig("encoded_jit_config")
                .build();
    }

    public static GitHubRunnerJitConfigForEnterprise runnerJitConfigForEnterprise() {
        return GitHubRunnerJitConfigForEnterpriseBuilder.builder()
                .runner(runner())
                .encodedJitConfig("encoded_jit_config")
                .build();
    }

    public static GitHubRunnerLabel runnerLabel() {
        return GitHubRunnerLabelBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .type(GitHubRunnerLabelType.READ_ONLY)
                .build();
    }

    public static GitHubRunnerLabels runnerLabels() {
        return GitHubRunnerLabelsBuilder.builder()
                .totalCount(1)
                .labels(List.of(runnerLabel()))
                .build();
    }

    public static GitHubRunnerLabelsForEnterprise runnerLabelsForEnterprise() {
        return GitHubRunnerLabelsForEnterpriseBuilder.builder()
                .totalCount(1)
                .labels(List.of(runnerLabel()))
                .build();
    }

    public static GitHubRunnerVersionDeprecation runnerVersionDeprecation() {
        return GitHubRunnerVersionDeprecationBuilder.builder()
                .runnerVersion("2.328.0")
                .registrationDeprecatesAt(Instant.parse("2026-01-01T00:00:00Z"))
                .runtimeDeprecatesAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubRunnerVersionDeprecationForEnterprise runnerVersionDeprecationForEnterprise() {
        return GitHubRunnerVersionDeprecationForEnterpriseBuilder.builder()
                .runnerVersion("2.328.0")
                .registrationDeprecatesAt(Instant.parse("2026-01-01T00:00:00Z"))
                .runtimeDeprecatesAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubRunners runners() {
        return GitHubRunnersBuilder.builder()
                .totalCount(1)
                .runners(List.of(runner()))
                .build();
    }

    public static GitHubRunnersForEnterprise runnersForEnterprise() {
        return GitHubRunnersForEnterpriseBuilder.builder()
                .totalCount(1)
                .runners(List.of(runner()))
                .build();
    }

    public static GitHubSelectedActions selectedActions() {
        return GitHubSelectedActionsBuilder.builder()
                .githubOwnedAllowed(true)
                .verifiedAllowed(true)
                .patternsAllowed(List.of("patterns_allowed"))
                .build();
    }

    public static GitHubSelectedOrganizationsEnabledActions selectedOrganizationsEnabledActions() {
        return GitHubSelectedOrganizationsEnabledActionsBuilder.builder()
                .totalCount(1)
                .organizations(List.of(CommonCatalogFixtures.organizationSimple()))
                .build();
    }

    public static GitHubSelectedRepositories selectedRepositories() {
        return GitHubSelectedRepositoriesBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.minimalRepository()))
                .build();
    }

    public static GitHubSelectedRepositoriesEnabledActions selectedRepositoriesEnabledActions() {
        return GitHubSelectedRepositoriesEnabledActionsBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.repository()))
                .build();
    }

    public static GitHubSelectedRepositoriesSelfHostedRunners selectedRepositoriesSelfHostedRunners() {
        return GitHubSelectedRepositoriesSelfHostedRunnersBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.repository()))
                .build();
    }

    public static GitHubSelfHostedRunnersPermissionsForEnterprise selfHostedRunnersPermissionsForEnterprise() {
        return GitHubSelfHostedRunnersPermissionsForEnterpriseBuilder.builder()
                .disableSelfHostedRunnersForAllOrgs(true)
                .build();
    }

    public static GitHubSelfHostedRunnersSettings selfHostedRunnersSettings() {
        return GitHubSelfHostedRunnersSettingsBuilder.builder()
                .enabledRepositories(GitHubSelfHostedRunnersEnabledRepositories.ALL)
                .selectedRepositoriesUrl("selected_repositories_url")
                .build();
    }

    public static GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload
            setCustomLabelsForSelfHostedRunnerForEnterprisePayload() {
        return GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayloadBuilder.builder()
                .labels(List.of("label"))
                .build();
    }

    public static GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayload
            setCustomLabelsForSelfHostedRunnerForOrgPayload() {
        return GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayloadBuilder.builder()
                .labels(List.of("label"))
                .build();
    }

    public static GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload
            setCustomLabelsForSelfHostedRunnerForRepoPayload() {
        return GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayloadBuilder.builder()
                .labels(List.of("label"))
                .build();
    }

    public static GitHubSetCustomOidcSubClaimForRepoPayload setCustomOidcSubClaimForRepoPayload() {
        return GitHubSetCustomOidcSubClaimForRepoPayloadBuilder.builder()
                .useDefault(true)
                .includeClaimKeys(List.of("include_claim_key"))
                .useImmutableSubject(true)
                .build();
    }

    public static GitHubSetGithubActionsPermissionsEnterprisePayload setGithubActionsPermissionsEnterprisePayload() {
        return GitHubSetGithubActionsPermissionsEnterprisePayloadBuilder.builder()
                .enabledOrganizations(GitHubEnabledOrganizations.ALL)
                .allowedActions(GitHubAllowedActions.ALL)
                .shaPinningRequired(true)
                .build();
    }

    public static GitHubSetGithubActionsPermissionsOrganizationPayload
            setGithubActionsPermissionsOrganizationPayload() {
        return GitHubSetGithubActionsPermissionsOrganizationPayloadBuilder.builder()
                .enabledRepositories(GitHubEnabledRepositories.ALL)
                .allowedActions(GitHubAllowedActions.ALL)
                .shaPinningRequired(true)
                .build();
    }

    public static GitHubSetGithubActionsPermissionsRepositoryPayload setGithubActionsPermissionsRepositoryPayload() {
        return GitHubSetGithubActionsPermissionsRepositoryPayloadBuilder.builder()
                .enabled(true)
                .allowedActions(GitHubAllowedActions.ALL)
                .shaPinningRequired(true)
                .build();
    }

    public static GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayload
            setOrgAccessToSelfHostedRunnerGroupInEnterprisePayload() {
        return GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder.builder()
                .selectedOrganizationIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayload
            setRepoAccessToSelfHostedRunnerGroupInOrgPayload() {
        return GitHubSetRepoAccessToSelfHostedRunnerGroupInOrgPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload
            setSelectedOrganizationsEnabledGithubActionsEnterprisePayload() {
        return GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder.builder()
                .selectedOrganizationIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelectedReposForOrgSecretPayload setSelectedReposForOrgSecretPayload() {
        return GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelectedReposForOrgVariablePayload setSelectedReposForOrgVariablePayload() {
        return GitHubSetSelectedReposForOrgVariablePayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload
            setSelectedRepositoriesEnabledGithubActionsOrganizationPayload() {
        return GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload
            setSelectedRepositoriesSelfHostedRunnersOrganizationPayload() {
        return GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelfHostedRunnersInGroupForEnterprisePayload
            setSelfHostedRunnersInGroupForEnterprisePayload() {
        return GitHubSetSelfHostedRunnersInGroupForEnterprisePayloadBuilder.builder()
                .runners(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelfHostedRunnersInGroupForOrgPayload setSelfHostedRunnersInGroupForOrgPayload() {
        return GitHubSetSelfHostedRunnersInGroupForOrgPayloadBuilder.builder()
                .runners(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetSelfHostedRunnersPermissionsEnterprisePayload
            setSelfHostedRunnersPermissionsEnterprisePayload() {
        return GitHubSetSelfHostedRunnersPermissionsEnterprisePayloadBuilder.builder()
                .disableSelfHostedRunnersForAllOrgs(true)
                .build();
    }

    public static GitHubSetSelfHostedRunnersPermissionsOrganizationPayload
            setSelfHostedRunnersPermissionsOrganizationPayload() {
        return GitHubSetSelfHostedRunnersPermissionsOrganizationPayloadBuilder.builder()
                .enabledRepositories(GitHubSelfHostedRunnersEnabledRepositories.ALL)
                .build();
    }

    public static GitHubUpdateEnterpriseActionsPolicyPayload updateEnterpriseActionsPolicyPayload() {
        return GitHubUpdateEnterpriseActionsPolicyPayloadBuilder.builder()
                .name("name")
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .conditions(actionsPolicyEnterpriseConditions())
                .rules(List.of(actionsRuleRestrictActionsActors()))
                .build();
    }

    public static GitHubUpdateEnvironmentVariablePayload updateEnvironmentVariablePayload() {
        return GitHubUpdateEnvironmentVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .build();
    }

    public static GitHubUpdateHostedRunnerForEnterprisePayload updateHostedRunnerForEnterprisePayload() {
        return GitHubUpdateHostedRunnerForEnterprisePayloadBuilder.builder()
                .name("name")
                .runnerGroupId(3_000_000_000L)
                .maximumRunners(1)
                .enableStaticIp(true)
                .size("size")
                .imageSource(GitHubUpdateHostedRunnerEnterpriseImageSource.GITHUB)
                .imageId("image_id")
                .imageVersion(OptionalNull.of("image_version"))
                .imageGen(true)
                .build();
    }

    public static GitHubUpdateHostedRunnerForOrgPayload updateHostedRunnerForOrgPayload() {
        return GitHubUpdateHostedRunnerForOrgPayloadBuilder.builder()
                .name("name")
                .runnerGroupId(3_000_000_000L)
                .maximumRunners(1)
                .enableStaticIp(true)
                .size("size")
                .imageSource(GitHubHostedRunnerImageSource.GITHUB)
                .imageId("image_id")
                .imageVersion(OptionalNull.of("image_version"))
                .imageGen(true)
                .build();
    }

    public static GitHubUpdateOidcCustomSubTemplateForOrgPayload updateOidcCustomSubTemplateForOrgPayload() {
        return GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder.builder()
                .includeClaimKeys(List.of("include_claim_key"))
                .useImmutableSubject(true)
                .build();
    }

    public static GitHubUpdateOrgActionsPolicyPayload updateOrgActionsPolicyPayload() {
        return GitHubUpdateOrgActionsPolicyPayloadBuilder.builder()
                .name("name")
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .conditions(actionsPolicyOrgConditions())
                .rules(List.of(actionsRuleRestrictActionsActors()))
                .build();
    }

    public static GitHubUpdateOrgVariablePayload updateOrgVariablePayload() {
        return GitHubUpdateOrgVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .visibility(GitHubOrgVariableVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubUpdateRepoActionsPolicyPayload updateRepoActionsPolicyPayload() {
        return GitHubUpdateRepoActionsPolicyPayloadBuilder.builder()
                .name("name")
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .conditions(actionsPolicyRepoConditions())
                .rules(List.of(actionsRuleRestrictActionsActors()))
                .build();
    }

    public static GitHubUpdateRepoVariablePayload updateRepoVariablePayload() {
        return GitHubUpdateRepoVariablePayloadBuilder.builder()
                .name("name")
                .value("value")
                .build();
    }

    public static GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload
            updateSelfHostedRunnerGroupForEnterprisePayload() {
        return GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder.builder()
                .name("name")
                .visibility(GitHubRunnerGroupVisibilityForEnterprise.SELECTED)
                .allowsPublicRepositories(true)
                .restrictedToWorkflows(true)
                .selectedWorkflows(List.of("octo-org/octo-repo/.github/workflows/deploy.yaml@main"))
                .networkConfigurationId(OptionalNull.of("network_configuration_id"))
                .build();
    }

    public static GitHubUpdateSelfHostedRunnerGroupForOrgPayload updateSelfHostedRunnerGroupForOrgPayload() {
        return GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder.builder()
                .name("name")
                .visibility(GitHubRunnerGroupVisibility.SELECTED)
                .allowsPublicRepositories(true)
                .restrictedToWorkflows(true)
                .selectedWorkflows(List.of("octo-org/octo-repo/.github/workflows/deploy.yaml@main"))
                .networkConfigurationId(OptionalNull.of("network_configuration_id"))
                .build();
    }

    public static GitHubWorkflow workflow() {
        return GitHubWorkflowBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDg6V29ya2Zsb3cxMg==")
                .name("CI")
                .path("ruby.yaml")
                .state(GitHubWorkflowState.ACTIVE)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("https://api.github.com/repos/actions/setup-ruby/workflows/5")
                .htmlUrl("https://github.com/actions/setup-ruby/blob/master/.github/workflows/ruby.yaml")
                .badgeUrl("https://github.com/actions/setup-ruby/workflows/CI/badge.svg")
                .deletedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubWorkflowDispatchResponse workflowDispatchResponse() {
        return GitHubWorkflowDispatchResponseBuilder.builder()
                .workflowRunId(3_000_000_000L)
                .runUrl("run_url")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubWorkflowRun workflowRun() {
        return GitHubWorkflowRunBuilder.builder()
                .id(3_000_000_000L)
                .name("Build")
                .nodeId("MDEwOkNoZWNrU3VpdGU1")
                .checkSuiteId(3_000_000_000L)
                .checkSuiteNodeId("MDEwOkNoZWNrU3VpdGU0Mg==")
                .headBranch("master")
                .headSha("009b8a3a9ccbb128af87f9b1c0f4c62e8a304f6d")
                .path("octocat/octo-repo/.github/workflows/ci.yml@main")
                .runNumber(1)
                .runAttempt(1)
                .referencedWorkflows(List.of(referencedWorkflow()))
                .event("push")
                .status(GitHubCheckSuiteStatus.QUEUED)
                .conclusion(GitHubCheckSuiteConclusion.SUCCESS)
                .workflowId(3_000_000_000L)
                .url("https://api.github.com/repos/github/hello-world/actions/runs/5")
                .htmlUrl("https://github.com/github/hello-world/suites/4")
                .pullRequests(List.of(CommonCatalogFixtures.pullRequestMinimal()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .actor(CommonCatalogFixtures.simpleUser())
                .triggeringActor(CommonCatalogFixtures.simpleUser())
                .runStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .jobsUrl("https://api.github.com/repos/github/hello-world/actions/runs/5/jobs")
                .logsUrl("https://api.github.com/repos/github/hello-world/actions/runs/5/logs")
                .checkSuiteUrl("https://api.github.com/repos/github/hello-world/check-suites/12")
                .artifactsUrl("https://api.github.com/repos/github/hello-world/actions/runs/5/rerun/artifacts")
                .cancelUrl("https://api.github.com/repos/github/hello-world/actions/runs/5/cancel")
                .rerunUrl("https://api.github.com/repos/github/hello-world/actions/runs/5/rerun")
                .previousAttemptUrl("https://api.github.com/repos/github/hello-world/actions/runs/5/attempts/3")
                .workflowUrl("https://api.github.com/repos/github/hello-world/actions/workflows/main.yaml")
                .headCommit(CommonCatalogFixtures.simpleCommit())
                .repository(CommonCatalogFixtures.minimalRepository())
                .headRepository(CommonCatalogFixtures.minimalRepository())
                .headRepositoryId(3_000_000_000L)
                .displayTitle("Simple Workflow")
                .build();
    }

    public static GitHubWorkflowRunUsage workflowRunUsage() {
        return GitHubWorkflowRunUsageBuilder.builder()
                .billable(workflowRunUsageBillable())
                .runDurationMs(3_000_000_000L)
                .build();
    }

    public static GitHubWorkflowRunUsageBillable workflowRunUsageBillable() {
        return GitHubWorkflowRunUsageBillableBuilder.builder()
                .ubuntu(workflowRunUsageBillableOs())
                .macos(workflowRunUsageBillableOs())
                .windows(workflowRunUsageBillableOs())
                .build();
    }

    public static GitHubWorkflowRunUsageBillableOs workflowRunUsageBillableOs() {
        return GitHubWorkflowRunUsageBillableOsBuilder.builder()
                .totalMs(3_000_000_000L)
                .jobs(1)
                .jobRuns(List.of(workflowRunUsageJobRun()))
                .build();
    }

    public static GitHubWorkflowRunUsageJobRun workflowRunUsageJobRun() {
        return GitHubWorkflowRunUsageJobRunBuilder.builder()
                .jobId(3_000_000_000L)
                .durationMs(3_000_000_000L)
                .build();
    }

    public static GitHubWorkflowRuns workflowRuns() {
        return GitHubWorkflowRunsBuilder.builder()
                .totalCount(1)
                .workflowRuns(List.of(workflowRun()))
                .build();
    }

    public static GitHubWorkflowUsage workflowUsage() {
        return GitHubWorkflowUsageBuilder.builder()
                .billable(workflowUsageBillable())
                .build();
    }

    public static GitHubWorkflowUsageBillable workflowUsageBillable() {
        return GitHubWorkflowUsageBillableBuilder.builder()
                .ubuntu(workflowUsageBillableOs())
                .macos(workflowUsageBillableOs())
                .windows(workflowUsageBillableOs())
                .build();
    }

    public static GitHubWorkflowUsageBillableOs workflowUsageBillableOs() {
        return GitHubWorkflowUsageBillableOsBuilder.builder()
                .totalMs(3_000_000_000L)
                .build();
    }

    public static GitHubWorkflows workflows() {
        return GitHubWorkflowsBuilder.builder()
                .totalCount(1)
                .workflows(List.of(workflow()))
                .build();
    }
}
