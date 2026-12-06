package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetTarget;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteEvaluateStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteListResult;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamOwnershipType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfigInsecureSsl;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class OrganizationsCatalogFixtures {

    private OrganizationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubApiInsightsRouteStat apiInsightsRouteStat() {
        return GitHubApiInsightsRouteStatBuilder.builder()
                .httpMethod("http_method")
                .apiRoute("api_route")
                .totalRequestCount(3_000_000_000L)
                .rateLimitedRequestCount(3_000_000_000L)
                .lastRateLimitedTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .lastRequestTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubApiInsightsRouteStatsFilter apiInsightsRouteStatsFilter() {
        return GitHubApiInsightsRouteStatsFilterBuilder.builder()
                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .direction(GitHubDirection.ASC)
                .sort(List.of(GitHubApiInsightsRouteStatsSort.LAST_RATE_LIMITED_TIMESTAMP))
                .apiRouteSubstring("api_route_substring")
                .build();
    }

    public static GitHubApiInsightsSubjectStat apiInsightsSubjectStat() {
        return GitHubApiInsightsSubjectStatBuilder.builder()
                .subjectType("subject_type")
                .subjectName("subject_name")
                .subjectId(3_000_000_000L)
                .totalRequestCount(1)
                .rateLimitedRequestCount(1)
                .lastRateLimitedTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .lastRequestTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubApiInsightsSubjectStatsFilter apiInsightsSubjectStatsFilter() {
        return GitHubApiInsightsSubjectStatsFilterBuilder.builder()
                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .direction(GitHubDirection.ASC)
                .sort(List.of(GitHubApiInsightsSort.LAST_RATE_LIMITED_TIMESTAMP))
                .subjectNameSubstring("subject_name_substring")
                .build();
    }

    public static GitHubApiInsightsSummaryStats apiInsightsSummaryStats() {
        return GitHubApiInsightsSummaryStatsBuilder.builder()
                .totalRequestCount(3_000_000_000L)
                .rateLimitedRequestCount(3_000_000_000L)
                .build();
    }

    public static GitHubApiInsightsTimeStat apiInsightsTimeStat() {
        return GitHubApiInsightsTimeStatBuilder.builder()
                .timestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .totalRequestCount(3_000_000_000L)
                .rateLimitedRequestCount(3_000_000_000L)
                .build();
    }

    public static GitHubApiInsightsTimeStatsFilter apiInsightsTimeStatsFilter() {
        return GitHubApiInsightsTimeStatsFilterBuilder.builder()
                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .timestampIncrement("timestamp_increment")
                .build();
    }

    public static GitHubApiInsightsTimeWindowFilter apiInsightsTimeWindowFilter() {
        return GitHubApiInsightsTimeWindowFilterBuilder.builder()
                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubApiInsightsUserStat apiInsightsUserStat() {
        return GitHubApiInsightsUserStatBuilder.builder()
                .actorType("actor_type")
                .actorName("actor_name")
                .actorId(3_000_000_000L)
                .integrationId(3_000_000_000L)
                .oauthApplicationId(3_000_000_000L)
                .totalRequestCount(1)
                .rateLimitedRequestCount(1)
                .lastRateLimitedTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .lastRequestTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubApiInsightsUserStatsFilter apiInsightsUserStatsFilter() {
        return GitHubApiInsightsUserStatsFilterBuilder.builder()
                .minTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .maxTimestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .direction(GitHubDirection.ASC)
                .sort(List.of(GitHubApiInsightsSort.LAST_RATE_LIMITED_TIMESTAMP))
                .actorNameSubstring("actor_name_substring")
                .build();
    }

    public static GitHubArtifactClusterDeploymentRecordsJob artifactClusterDeploymentRecordsJob() {
        return GitHubArtifactClusterDeploymentRecordsJobBuilder.builder()
                .jobId(3_000_000_000L)
                .errors(List.of(Map.of("key", "value")))
                .build();
    }

    public static GitHubArtifactClusterDeploymentRecordsJobStatus artifactClusterDeploymentRecordsJobStatus() {
        return GitHubArtifactClusterDeploymentRecordsJobStatusBuilder.builder()
                .jobId(3_000_000_000L)
                .status(GitHubArtifactClusterJobStatus.PENDING)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .totalCount(1)
                .errors(List.of(Map.of("key", "value")))
                .build();
    }

    public static GitHubArtifactCreatedDeploymentRecords artifactCreatedDeploymentRecords() {
        return GitHubArtifactCreatedDeploymentRecordsBuilder.builder()
                .totalCount(1)
                .deploymentRecords(List.of(artifactDeploymentRecord()))
                .build();
    }

    public static GitHubArtifactDeploymentError artifactDeploymentError() {
        return GitHubArtifactDeploymentErrorBuilder.builder()
                .cause(GitHubArtifactDeploymentErrorCause.UNAUTHORIZED)
                .deployment(artifactDeploymentErrorDeployment())
                .build();
    }

    public static GitHubArtifactDeploymentErrorDeployment artifactDeploymentErrorDeployment() {
        return GitHubArtifactDeploymentErrorDeploymentBuilder.builder()
                .name("name")
                .digest("digest")
                .deploymentName("deployment_name")
                .version("version")
                .status("status")
                .githubRepository("github_repository")
                .tags(Map.of("key", "value"))
                .runtimeRisks(List.of("runtime_risk"))
                .build();
    }

    public static GitHubArtifactDeploymentRecord artifactDeploymentRecord() {
        return GitHubArtifactDeploymentRecordBuilder.builder()
                .id(3_000_000_000L)
                .digest("digest")
                .logicalEnvironment("logical_environment")
                .physicalEnvironment("physical_environment")
                .cluster("cluster")
                .deploymentName("deployment_name")
                .tags(Map.of("key", "value"))
                .runtimeRisks(List.of(GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .attestationId(3_000_000_000L)
                .build();
    }

    public static GitHubArtifactDeploymentRecordsPage artifactDeploymentRecordsPage() {
        return GitHubArtifactDeploymentRecordsPageBuilder.builder()
                .totalCount(1)
                .deploymentRecords(List.of(artifactDeploymentRecord()))
                .errors(List.of(artifactDeploymentError()))
                .build();
    }

    public static GitHubArtifactListedDeploymentRecords artifactListedDeploymentRecords() {
        return GitHubArtifactListedDeploymentRecordsBuilder.builder()
                .totalCount(1)
                .deploymentRecords(List.of(artifactDeploymentRecord()))
                .build();
    }

    public static GitHubArtifactListedStorageRecords artifactListedStorageRecords() {
        return GitHubArtifactListedStorageRecordsBuilder.builder()
                .totalCount(1)
                .storageRecords(List.of(artifactListedStorageRecordsStorageRecord()))
                .build();
    }

    public static GitHubArtifactListedStorageRecordsStorageRecord artifactListedStorageRecordsStorageRecord() {
        return GitHubArtifactListedStorageRecordsStorageRecordBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .digest("digest")
                .artifactUrl("artifact_url")
                .registryUrl("registry_url")
                .repository("repository")
                .status("status")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubArtifactStorageRecord artifactStorageRecord() {
        return GitHubArtifactStorageRecordBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .digest("digest")
                .artifactUrl("artifact_url")
                .registryUrl("registry_url")
                .repository("repository")
                .status("status")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubArtifactStorageRecordsPage artifactStorageRecordsPage() {
        return GitHubArtifactStorageRecordsPageBuilder.builder()
                .totalCount(1)
                .storageRecords(List.of(artifactStorageRecord()))
                .build();
    }

    public static GitHubAttestationRepository attestationRepository() {
        return GitHubAttestationRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitHubClusterDeploymentRecordItem clusterDeploymentRecordItem() {
        return GitHubClusterDeploymentRecordItemBuilder.builder()
                .name("name")
                .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa")
                .version("1.2.3")
                .status(GitHubArtifactDeploymentStatus.DEPLOYED)
                .deploymentName("deployment_name")
                .githubRepository("my-github-repo")
                .tags(Map.of("key", "value"))
                .runtimeRisks(List.of(GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE))
                .build();
    }

    public static GitHubConvertMemberToOutsideCollaboratorPayload convertMemberToOutsideCollaboratorPayload() {
        return GitHubConvertMemberToOutsideCollaboratorPayloadBuilder.builder()
                .async(true)
                .build();
    }

    public static GitHubCreateArtifactDeploymentRecordPayload createArtifactDeploymentRecordPayload() {
        return GitHubCreateArtifactDeploymentRecordPayloadBuilder.builder()
                .name("libfoo")
                .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa")
                .version("1.2.3")
                .status(GitHubArtifactDeploymentStatus.DEPLOYED)
                .logicalEnvironment("logical_environment")
                .physicalEnvironment("physical_environment")
                .cluster("cluster")
                .deploymentName("deployment_name")
                .tags(Map.of("key", "value"))
                .runtimeRisks(List.of(GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE))
                .githubRepository("my-github-repo")
                .returnRecords(true)
                .build();
    }

    public static GitHubCreateArtifactStorageRecordPayload createArtifactStorageRecordPayload() {
        return GitHubCreateArtifactStorageRecordPayloadBuilder.builder()
                .name("libfoo")
                .digest("sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa")
                .version("1.2.3")
                .artifactUrl("https://reg.example.com/artifactory/bar/libfoo-1.2.3")
                .path("com/github/bar/libfoo-1.2.3")
                .registryUrl("https://reg.example.com/artifactory/")
                .repository("bar")
                .status(GitHubArtifactStorageStatus.ACTIVE)
                .githubRepository("my-github-repo")
                .returnRecords(true)
                .build();
    }

    public static GitHubCreateClusterDeploymentRecordsJobPayload createClusterDeploymentRecordsJobPayload() {
        return GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder()
                .logicalEnvironment("logical_environment")
                .physicalEnvironment("physical_environment")
                .deployments(List.of(clusterDeploymentRecordItem()))
                .build();
    }

    public static GitHubCreateCustomOrganizationRolePayload createCustomOrganizationRolePayload() {
        return GitHubCreateCustomOrganizationRolePayloadBuilder.builder()
                .name("name")
                .description("description")
                .permissions(List.of("permission"))
                .baseRole(GitHubCustomOrganizationRoleCreateBaseRole.READ)
                .build();
    }

    public static GitHubCreateCustomRepoRolePayload createCustomRepoRolePayload() {
        return GitHubCreateCustomRepoRolePayloadBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .baseRole(GitHubCustomRepositoryRoleCreateBaseRole.READ)
                .permissions(List.of("permission"))
                .build();
    }

    public static GitHubCreateCustomRolePayload createCustomRolePayload() {
        return GitHubCreateCustomRolePayloadBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .baseRole(GitHubCustomRepositoryRoleCreateBaseRole.READ)
                .permissions(List.of("permission"))
                .build();
    }

    public static GitHubCreateIssueFieldOption createIssueFieldOption() {
        return GitHubCreateIssueFieldOptionBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .color(GitHubIssueFieldOptionColor.GRAY)
                .priority(1)
                .build();
    }

    public static GitHubCreateIssueFieldPayload createIssueFieldPayload() {
        return GitHubCreateIssueFieldPayloadBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .dataType(GitHubIssueFieldDataType.TEXT)
                .visibility(GitHubIssueFieldVisibility.ORGANIZATION_MEMBERS_ONLY)
                .options(OptionalNull.of(List.of(createIssueFieldOption())))
                .build();
    }

    public static GitHubCreateNetworkConfigurationPayload createNetworkConfigurationPayload() {
        return GitHubCreateNetworkConfigurationPayloadBuilder.builder()
                .name("name")
                .computeService(GitHubCreateNetworkConfigurationComputeService.NONE)
                .networkSettingsIds(List.of("network_settings_id"))
                .failoverNetworkSettingsIds(List.of("failover_network_settings_id"))
                .failoverNetworkEnabled(true)
                .build();
    }

    public static GitHubCreateOrUpdateOrganizationDefinitionsPayload createOrUpdateOrganizationDefinitionsPayload() {
        return GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder.builder()
                .properties(List.of(CommonCatalogFixtures.customPropertyBatchItemPayload()))
                .build();
    }

    public static GitHubCreateOrUpdateOrganizationValuesPayload createOrUpdateOrganizationValuesPayload() {
        return GitHubCreateOrUpdateOrganizationValuesPayloadBuilder.builder()
                .repositoryNames(List.of("repository_name"))
                .properties(List.of(CommonCatalogFixtures.customPropertyValue()))
                .build();
    }

    public static GitHubCreateOrgRulesetPayload createOrgRulesetPayload() {
        return GitHubCreateOrgRulesetPayloadBuilder.builder()
                .name("name")
                .target(GitHubRepositoryRulesetTarget.BRANCH)
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .bypassActors(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()))
                .conditions(CommonCatalogFixtures.orgRulesetConditions())
                .rules(List.of(CommonCatalogFixtures.repositoryRuleCreation()))
                .sourceType(GitHubCreateOrgRulesetSourceType.REPOSITORY)
                .build();
    }

    public static GitHubCreateOrgWebhookConfig createOrgWebhookConfig() {
        return GitHubCreateOrgWebhookConfigBuilder.builder()
                .url("https://example.com/webhook")
                .contentType("\"json\"")
                .secret("\"********\"")
                .insecureSsl(GitHubWebhookConfigInsecureSsl.of("text"))
                .username("\"kdaigle\"")
                .password("\"password\"")
                .build();
    }

    public static GitHubCreateOrgWebhookPayload createOrgWebhookPayload() {
        return GitHubCreateOrgWebhookPayloadBuilder.builder()
                .name("name")
                .config(createOrgWebhookConfig())
                .events(List.of("event"))
                .active(true)
                .build();
    }

    public static GitHubCreateOrganizationInvitationPayload createOrganizationInvitationPayload() {
        return GitHubCreateOrganizationInvitationPayloadBuilder.builder()
                .inviteeId(3_000_000_000L)
                .role(GitHubOrganizationInvitationRole.ADMIN)
                .teamIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubCredentialAuthorization credentialAuthorization() {
        return GitHubCredentialAuthorizationBuilder.builder()
                .login("monalisa")
                .credentialId(3_000_000_000L)
                .credentialType(GitHubCredentialAuthorizationCredentialType.PERSONAL_ACCESS_TOKEN)
                .tokenLastEight("12345678")
                .credentialAuthorizedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .scopes(List.of("scope"))
                .fingerprint("jklmnop12345678")
                .credentialAccessedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .authorizedCredentialId(3_000_000_000L)
                .authorizedCredentialTitle("my ssh key")
                .authorizedCredentialNote("my token")
                .authorizedCredentialExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayload
            customPropertiesForOrgsCreateOrUpdateValuesPayload() {
        return GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder.builder()
                .properties(List.of(CommonCatalogFixtures.customPropertyValue()))
                .build();
    }

    public static GitHubEnableOrganizationSecurityProductPayload enableOrganizationSecurityProductPayload() {
        return GitHubEnableOrganizationSecurityProductPayloadBuilder.builder()
                .querySuite(GitHubOrganizationSecurityProductQuerySuite.DEFAULT)
                .build();
    }

    public static GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload
            externalPropertiesCreateOrUpdatePropertyValuesPayload() {
        return GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder.builder()
                .repositoryValues(List.of(repositoryExternalPropertyPayload()))
                .build();
    }

    public static GitHubExternalPropertiesCreateOrUpdateValuesPayload externalPropertiesCreateOrUpdateValuesPayload() {
        return GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder.builder()
                .repositoryNames(List.of("repository_name"))
                .properties(List.of(CommonCatalogFixtures.customPropertyValue()))
                .build();
    }

    public static GitHubExternalPropertiesRegisterInstallationPayload externalPropertiesRegisterInstallationPayload() {
        return GitHubExternalPropertiesRegisterInstallationPayloadBuilder.builder()
                .installationId(3_000_000_000L)
                .displayName("a")
                .build();
    }

    public static GitHubExternalProperty externalProperty() {
        return GitHubExternalPropertyBuilder.builder()
                .propertyName("property_name")
                .build();
    }

    public static GitHubGetAuditLogFilter getAuditLogFilter() {
        return GitHubGetAuditLogFilterBuilder.builder()
                .phrase("phrase")
                .include(GitHubAuditLogInclude.WEB)
                .order(GitHubAuditLogOrder.DESC)
                .build();
    }

    public static GitHubGetOrgRuleSuiteFilter getOrgRuleSuiteFilter() {
        return GitHubGetOrgRuleSuiteFilterBuilder.builder()
                .includeMetadata(true)
                .build();
    }

    public static GitHubImmutableReleasesOrganizationSettings immutableReleasesOrganizationSettings() {
        return GitHubImmutableReleasesOrganizationSettingsBuilder.builder()
                .enforcedRepositories(GitHubImmutableReleasesEnforcedRepositories.ALL)
                .selectedRepositoriesUrl("selected_repositories_url")
                .build();
    }

    public static GitHubImmutableReleasesSelectedRepositoriesPage immutableReleasesSelectedRepositoriesPage() {
        return GitHubImmutableReleasesSelectedRepositoriesPageBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.minimalRepository()))
                .build();
    }

    public static GitHubIssueField issueField() {
        return GitHubIssueFieldBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .description("description")
                .dataType(GitHubIssueFieldDataType.TEXT)
                .visibility(GitHubIssueFieldVisibility.ORGANIZATION_MEMBERS_ONLY)
                .options(List.of(issueFieldOption()))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubIssueFieldOption issueFieldOption() {
        return GitHubIssueFieldOptionBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description("description")
                .color(GitHubIssueFieldOptionColor.GRAY)
                .priority(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListCustomRepoRolesResponse listCustomRepoRolesResponse() {
        return GitHubListCustomRepoRolesResponseBuilder.builder()
                .totalCount(1)
                .customRoles(List.of(organizationCustomRepositoryRole()))
                .build();
    }

    public static GitHubListOrgRuleSuitesFilter listOrgRuleSuitesFilter() {
        return GitHubListOrgRuleSuitesFilterBuilder.builder()
                .ref("ref")
                .repositoryName("repository_name")
                .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                .actorName("actor_name")
                .ruleSuiteResult(GitHubRuleSuiteListResult.PASS)
                .evaluateStatus(GitHubRuleSuiteEvaluateStatus.ALL)
                .build();
    }

    public static GitHubListOrgRulesetsFilter listOrgRulesetsFilter() {
        return GitHubListOrgRulesetsFilterBuilder.builder()
                .targets("branch,tag,push")
                .build();
    }

    public static GitHubListPushBypassRequestsFilter listPushBypassRequestsFilter() {
        return GitHubListPushBypassRequestsFilterBuilder.builder()
                .repositoryName("repository_name")
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                .requestStatus(GitHubBypassRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListSamlSsoAuthorizationsFilter listSamlSsoAuthorizationsFilter() {
        return GitHubListSamlSsoAuthorizationsFilterBuilder.builder()
                .login("login")
                .build();
    }

    public static GitHubNetworkConfigurationsPage networkConfigurationsPage() {
        return GitHubNetworkConfigurationsPageBuilder.builder()
                .totalCount(1)
                .networkConfigurations(List.of(CommonCatalogFixtures.networkConfiguration()))
                .build();
    }

    public static GitHubOrgHook orgHook() {
        return GitHubOrgHookBuilder.builder()
                .id(3_000_000_000L)
                .url("https://api.github.com/orgs/octocat/hooks/1")
                .pingUrl("https://api.github.com/orgs/octocat/hooks/1/pings")
                .deliveriesUrl("https://api.github.com/orgs/octocat/hooks/1/deliveries")
                .name("web")
                .events(List.of("event"))
                .active(true)
                .config(orgHookConfig())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .type("type")
                .build();
    }

    public static GitHubOrgHookConfig orgHookConfig() {
        return GitHubOrgHookConfigBuilder.builder()
                .url("\"http://example.com/2\"")
                .insecureSsl("\"0\"")
                .contentType("\"form\"")
                .secret("\"********\"")
                .build();
    }

    public static GitHubOrgMembership orgMembership() {
        return GitHubOrgMembershipBuilder.builder()
                .url("https://api.github.com/orgs/octocat/memberships/defunkt")
                .state(GitHubOrgMembershipState.ACTIVE)
                .role(GitHubOrgMembershipRole.ADMIN)
                .directMembership(true)
                .enterpriseTeamsProvidingIndirectMembership(List.of("enterprise_teams_providing_indirect_membership"))
                .organizationUrl("https://api.github.com/orgs/octocat")
                .organization(CommonCatalogFixtures.organizationSimple())
                .user(CommonCatalogFixtures.simpleUser())
                .permissions(orgMembershipPermissions())
                .build();
    }

    public static GitHubOrgMembershipPermissions orgMembershipPermissions() {
        return GitHubOrgMembershipPermissionsBuilder.builder()
                .canCreateRepository(true)
                .build();
    }

    public static GitHubOrgRepoCustomPropertyValues orgRepoCustomPropertyValues() {
        return GitHubOrgRepoCustomPropertyValuesBuilder.builder()
                .repositoryId(3_000_000_000L)
                .repositoryName("Hello-World")
                .repositoryFullName("octocat/Hello-World")
                .properties(List.of(CommonCatalogFixtures.customPropertyValue()))
                .build();
    }

    public static GitHubOrganizationCustomRepositoryRole organizationCustomRepositoryRole() {
        return GitHubOrganizationCustomRepositoryRoleBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description("description")
                .baseRole(GitHubOrganizationCustomRepositoryRoleBaseRole.READ)
                .permissions(List.of("permission"))
                .organization(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubOrganizationExternalPropertyInstallation organizationExternalPropertyInstallation() {
        return GitHubOrganizationExternalPropertyInstallationBuilder.builder()
                .displayName("display_name")
                .installation(organizationExternalPropertyInstallationInstallation())
                .build();
    }

    public static GitHubOrganizationExternalPropertyInstallationInstallation
            organizationExternalPropertyInstallationInstallation() {
        return GitHubOrganizationExternalPropertyInstallationInstallationBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubOrganizationFineGrainedPermission organizationFineGrainedPermission() {
        return GitHubOrganizationFineGrainedPermissionBuilder.builder()
                .name("name")
                .description("description")
                .build();
    }

    public static GitHubOrganizationFull organizationFull() {
        return GitHubOrganizationFullBuilder.builder()
                .login("github")
                .id(3_000_000_000L)
                .nodeId("MDEyOk9yZ2FuaXphdGlvbjE=")
                .url("https://api.github.com/orgs/github")
                .reposUrl("https://api.github.com/orgs/github/repos")
                .eventsUrl("https://api.github.com/orgs/github/events")
                .hooksUrl("https://api.github.com/orgs/github/hooks")
                .issuesUrl("https://api.github.com/orgs/github/issues")
                .membersUrl("https://api.github.com/orgs/github/members{/member}")
                .publicMembersUrl("https://api.github.com/orgs/github/public_members{/member}")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .description("A great organization")
                .name("github")
                .company("GitHub")
                .blog("https://github.com/blog")
                .location("San Francisco")
                .email("octocat@github.com")
                .twitterUsername("github")
                .isVerified(true)
                .hasOrganizationProjects(true)
                .hasRepositoryProjects(true)
                .publicRepos(1)
                .publicGists(1)
                .followers(1)
                .following(1)
                .htmlUrl("https://github.com/octocat")
                .type("Organization")
                .totalPrivateRepos(1)
                .ownedPrivateRepos(1)
                .privateGists(1)
                .diskUsage(1)
                .collaborators(1)
                .billingEmail("org@example.com")
                .plan(CommonCatalogFixtures.teamOrganizationPlan())
                .defaultRepositoryPermission("default_repository_permission")
                .defaultRepositoryBranch("main")
                .membersCanCreateRepositories(true)
                .twoFactorRequirementEnabled(true)
                .membersAllowedRepositoryCreationType("all")
                .membersCanCreatePublicRepositories(true)
                .membersCanCreatePrivateRepositories(true)
                .membersCanCreateInternalRepositories(true)
                .membersCanCreatePages(true)
                .membersCanCreatePublicPages(true)
                .membersCanCreatePrivatePages(true)
                .membersCanDeleteRepositories(true)
                .membersCanChangeRepoVisibility(true)
                .membersCanInviteOutsideCollaborators(true)
                .membersCanDeleteIssues(true)
                .displayCommenterFullNameSettingEnabled(true)
                .readersCanCreateDiscussions(true)
                .membersCanCreateTeams(true)
                .membersCanViewDependencyInsights(true)
                .membersCanForkPrivateRepositories(true)
                .webCommitSignoffRequired(true)
                .advancedSecurityEnabledForNewRepositories(true)
                .dependabotAlertsEnabledForNewRepositories(true)
                .dependabotSecurityUpdatesEnabledForNewRepositories(true)
                .dependencyGraphEnabledForNewRepositories(true)
                .secretScanningEnabledForNewRepositories(true)
                .secretScanningPushProtectionEnabledForNewRepositories(true)
                .secretScanningPushProtectionCustomLink("https://github.com/test-org/test-repo/blob/main/README.md")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .deployKeysEnabledForRepositories(true)
                .secretScanningValidityChecksEnabled(true)
                .build();
    }

    public static GitHubOrganizationInstallationsPage organizationInstallationsPage() {
        return GitHubOrganizationInstallationsPageBuilder.builder()
                .totalCount(1)
                .installations(List.of(CommonCatalogFixtures.installation()))
                .build();
    }

    public static GitHubOrganizationPatGrant organizationPatGrant() {
        return GitHubOrganizationPatGrantBuilder.builder()
                .id(3_000_000_000L)
                .owner(CommonCatalogFixtures.simpleUser())
                .repositorySelection(GitHubOrganizationPatRepositorySelection.NONE)
                .repositoriesUrl("repositories_url")
                .permissions(organizationPatPermissions())
                .accessGrantedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tokenId(3_000_000_000L)
                .tokenName("token_name")
                .tokenExpired(true)
                .tokenExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tokenLastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubOrganizationPatGrantRequest organizationPatGrantRequest() {
        return GitHubOrganizationPatGrantRequestBuilder.builder()
                .id(3_000_000_000L)
                .reason("reason")
                .owner(CommonCatalogFixtures.simpleUser())
                .repositorySelection(GitHubOrganizationPatRepositorySelection.NONE)
                .repositoriesUrl("repositories_url")
                .permissions(organizationPatPermissions())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tokenId(3_000_000_000L)
                .tokenName("token_name")
                .tokenExpired(true)
                .tokenExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tokenLastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubOrganizationPatPermissions organizationPatPermissions() {
        return GitHubOrganizationPatPermissionsBuilder.builder()
                .organization(Map.of("key", "value"))
                .repository(Map.of("key", "value"))
                .other(Map.of("key", "value"))
                .build();
    }

    public static GitHubOrganizationRole organizationRole() {
        return GitHubOrganizationRoleBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description("description")
                .baseRole(GitHubOrganizationRoleBaseRole.READ)
                .source(GitHubOrganizationRoleSource.ORGANIZATION)
                .permissions(List.of("permission"))
                .organization(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubOrganizationRolesPage organizationRolesPage() {
        return GitHubOrganizationRolesPageBuilder.builder()
                .totalCount(1)
                .roles(List.of(organizationRole()))
                .build();
    }

    public static GitHubOrganizationsAuthenticatedMembershipsFilter organizationsAuthenticatedMembershipsFilter() {
        return GitHubOrganizationsAuthenticatedMembershipsFilterBuilder.builder()
                .state(GitHubOrgMembershipState.ACTIVE)
                .build();
    }

    public static GitHubOrganizationsCustomPropertyValuesFilter organizationsCustomPropertyValuesFilter() {
        return GitHubOrganizationsCustomPropertyValuesFilterBuilder.builder()
                .repositoryQuery("repository_query")
                .build();
    }

    public static GitHubOrganizationsMembersFilter organizationsMembersFilter() {
        return GitHubOrganizationsMembersFilterBuilder.builder()
                .filter(GitHubOrganizationMembersKind.TWO_FA_DISABLED)
                .role(GitHubOrganizationMembersListRole.ALL)
                .build();
    }

    public static GitHubOrganizationsOutsideCollaboratorsFilter organizationsOutsideCollaboratorsFilter() {
        return GitHubOrganizationsOutsideCollaboratorsFilterBuilder.builder()
                .filter(GitHubOrganizationOutsideCollaboratorsKind.TWO_FA_DISABLED)
                .build();
    }

    public static GitHubOrganizationsPendingInvitationsFilter organizationsPendingInvitationsFilter() {
        return GitHubOrganizationsPendingInvitationsFilterBuilder.builder()
                .role(GitHubOrganizationPendingInvitationRole.ALL)
                .invitationSource(GitHubOrganizationPendingInvitationSource.ALL)
                .build();
    }

    public static GitHubOrganizationsPersonalAccessTokensFilter organizationsPersonalAccessTokensFilter() {
        return GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder()
                .sort(GitHubOrganizationPersonalAccessTokenSort.CREATED_AT)
                .direction(GitHubDirection.ASC)
                .owner(List.of("owner"))
                .repository("Hello-World")
                .permission("issues_read")
                .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .tokenId(List.of("token_id"))
                .build();
    }

    public static GitHubPatchCustomOrganizationRolePayload patchCustomOrganizationRolePayload() {
        return GitHubPatchCustomOrganizationRolePayloadBuilder.builder()
                .name("name")
                .description("description")
                .permissions(List.of("permission"))
                .baseRole(GitHubCustomOrganizationRoleUpdateBaseRole.NONE)
                .build();
    }

    public static GitHubRepositoryExternalPropertyPayload repositoryExternalPropertyPayload() {
        return GitHubRepositoryExternalPropertyPayloadBuilder.builder()
                .repositoryName("repository_name")
                .value(OptionalNull.of("value"))
                .build();
    }

    public static GitHubRepositoryFineGrainedPermission repositoryFineGrainedPermission() {
        return GitHubRepositoryFineGrainedPermissionBuilder.builder()
                .name("name")
                .description("description")
                .build();
    }

    public static GitHubReviewPatGrantRequestPayload reviewPatGrantRequestPayload() {
        return GitHubReviewPatGrantRequestPayloadBuilder.builder()
                .action(GitHubOrganizationPatGrantReviewAction.APPROVE)
                .reason(OptionalNull.of("reason"))
                .build();
    }

    public static GitHubReviewPatGrantRequestsInBulkPayload reviewPatGrantRequestsInBulkPayload() {
        return GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder()
                .patRequestIds(List.of(3_000_000_000L))
                .action(GitHubOrganizationPatGrantReviewAction.APPROVE)
                .reason(OptionalNull.of("reason"))
                .build();
    }

    public static GitHubRevokeAllCredentialAuthorizationsResponse revokeAllCredentialAuthorizationsResponse() {
        return GitHubRevokeAllCredentialAuthorizationsResponseBuilder.builder()
                .message("message")
                .warning("warning")
                .build();
    }

    public static GitHubRevokeCredentialAuthorizationsForUserResponse revokeCredentialAuthorizationsForUserResponse() {
        return GitHubRevokeCredentialAuthorizationsForUserResponseBuilder.builder()
                .message("message")
                .warning("warning")
                .build();
    }

    public static GitHubRevokeCredentialTypeForUserPayload revokeCredentialTypeForUserPayload() {
        return GitHubRevokeCredentialTypeForUserPayloadBuilder.builder()
                .credentialType(GitHubRevokeCredentialTypeForUserCredentialType.CLASSIC_PAT)
                .build();
    }

    public static GitHubRevokeCredentialTypeForUserResponse revokeCredentialTypeForUserResponse() {
        return GitHubRevokeCredentialTypeForUserResponseBuilder.builder()
                .message("message")
                .warning("warning")
                .build();
    }

    public static GitHubRevokeCredentialTypePayload revokeCredentialTypePayload() {
        return GitHubRevokeCredentialTypePayloadBuilder.builder()
                .credentialType(GitHubRevokeCredentialType.CLASSIC_PAT)
                .build();
    }

    public static GitHubRevokeCredentialTypeResponse revokeCredentialTypeResponse() {
        return GitHubRevokeCredentialTypeResponseBuilder.builder()
                .message("message")
                .warning("warning")
                .build();
    }

    public static GitHubSetClusterDeploymentRecordsPayload setClusterDeploymentRecordsPayload() {
        return GitHubSetClusterDeploymentRecordsPayloadBuilder.builder()
                .logicalEnvironment("logical_environment")
                .physicalEnvironment("physical_environment")
                .deployments(List.of(clusterDeploymentRecordItem()))
                .partialSuccess(true)
                .returnRecords(true)
                .build();
    }

    public static GitHubSetImmutableReleasesSelectedRepositoriesPayload
            setImmutableReleasesSelectedRepositoriesPayload() {
        return GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetImmutableReleasesSettingsPayload setImmutableReleasesSettingsPayload() {
        return GitHubSetImmutableReleasesSettingsPayloadBuilder.builder()
                .enforcedRepositories(GitHubImmutableReleasesEnforcedRepositories.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetOrganizationMembershipPayload setOrganizationMembershipPayload() {
        return GitHubSetOrganizationMembershipPayloadBuilder.builder()
                .role(GitHubOrganizationMembershipRole.ADMIN)
                .build();
    }

    public static GitHubTeamRoleAssignment teamRoleAssignment() {
        return GitHubTeamRoleAssignmentBuilder.builder()
                .assignment(GitHubOrganizationRoleAssignment.DIRECT)
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .slug("slug")
                .description("description")
                .privacy("privacy")
                .notificationSetting("notification_setting")
                .permission("permission")
                .permissions(CommonCatalogFixtures.repositoryPermissions())
                .url("url")
                .htmlUrl("https://github.com/orgs/rails/teams/core")
                .membersUrl("members_url")
                .repositoriesUrl("repositories_url")
                .parent(CommonCatalogFixtures.teamSimple())
                .type(GitHubTeamOwnershipType.ENTERPRISE)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .build();
    }

    public static GitHubUpdateAuthenticatedOrganizationMembershipPayload
            updateAuthenticatedOrganizationMembershipPayload() {
        return GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder.builder()
                .state(GitHubOrganizationAuthenticatedMembershipState.ACTIVE)
                .build();
    }

    public static GitHubUpdateCustomRepoRolePayload updateCustomRepoRolePayload() {
        return GitHubUpdateCustomRepoRolePayloadBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .baseRole(GitHubCustomRepositoryRoleUpdateBaseRole.READ)
                .permissions(List.of("permission"))
                .build();
    }

    public static GitHubUpdateCustomRolePayload updateCustomRolePayload() {
        return GitHubUpdateCustomRolePayloadBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .baseRole(GitHubCustomRepositoryRoleUpdateBaseRole.READ)
                .permissions(List.of("permission"))
                .build();
    }

    public static GitHubUpdateIssueFieldOption updateIssueFieldOption() {
        return GitHubUpdateIssueFieldOptionBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description(OptionalNull.of("description"))
                .color(GitHubIssueFieldOptionColor.GRAY)
                .priority(1)
                .build();
    }

    public static GitHubUpdateIssueFieldPayload updateIssueFieldPayload() {
        return GitHubUpdateIssueFieldPayloadBuilder.builder()
                .name("name")
                .description(OptionalNull.of("description"))
                .visibility(GitHubIssueFieldVisibility.ORGANIZATION_MEMBERS_ONLY)
                .options(List.of(updateIssueFieldOption()))
                .build();
    }

    public static GitHubUpdateNetworkConfigurationPayload updateNetworkConfigurationPayload() {
        return GitHubUpdateNetworkConfigurationPayloadBuilder.builder()
                .name("name")
                .computeService(GitHubCreateNetworkConfigurationComputeService.NONE)
                .networkSettingsIds(List.of("network_settings_id"))
                .failoverNetworkSettingsIds(List.of("failover_network_settings_id"))
                .failoverNetworkEnabled(true)
                .build();
    }

    public static GitHubUpdateOrgRulesetPayload updateOrgRulesetPayload() {
        return GitHubUpdateOrgRulesetPayloadBuilder.builder()
                .name("name")
                .target(GitHubRepositoryRulesetTarget.BRANCH)
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .bypassActors(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()))
                .conditions(CommonCatalogFixtures.orgRulesetConditions())
                .rules(List.of(CommonCatalogFixtures.repositoryRuleCreation()))
                .build();
    }

    public static GitHubUpdateOrgWebhookConfig updateOrgWebhookConfig() {
        return GitHubUpdateOrgWebhookConfigBuilder.builder()
                .url("https://example.com/webhook")
                .contentType("\"json\"")
                .secret("\"********\"")
                .insecureSsl(GitHubWebhookConfigInsecureSsl.of("text"))
                .build();
    }

    public static GitHubUpdateOrgWebhookPayload updateOrgWebhookPayload() {
        return GitHubUpdateOrgWebhookPayloadBuilder.builder()
                .config(updateOrgWebhookConfig())
                .events(List.of("event"))
                .active(true)
                .name("\"web\"")
                .build();
    }

    public static GitHubUpdateOrganizationPayload updateOrganizationPayload() {
        return GitHubUpdateOrganizationPayloadBuilder.builder()
                .billingEmail("billing_email")
                .company("company")
                .email("email")
                .twitterUsername("twitter_username")
                .location("location")
                .name("name")
                .description("description")
                .hasOrganizationProjects(true)
                .hasRepositoryProjects(true)
                .defaultRepositoryPermission(GitHubOrganizationDefaultRepositoryPermission.READ)
                .membersCanCreateRepositories(true)
                .membersCanCreateInternalRepositories(true)
                .membersCanCreatePrivateRepositories(true)
                .membersCanCreatePublicRepositories(true)
                .membersAllowedRepositoryCreationType(GitHubOrganizationMembersAllowedRepositoryCreationType.ALL)
                .membersCanCreatePages(true)
                .membersCanCreatePublicPages(true)
                .membersCanCreatePrivatePages(true)
                .membersCanForkPrivateRepositories(true)
                .webCommitSignoffRequired(true)
                .blog("\"http://github.blog\"")
                .advancedSecurityEnabledForNewRepositories(true)
                .dependabotAlertsEnabledForNewRepositories(true)
                .dependabotSecurityUpdatesEnabledForNewRepositories(true)
                .dependencyGraphEnabledForNewRepositories(true)
                .secretScanningEnabledForNewRepositories(true)
                .secretScanningPushProtectionEnabledForNewRepositories(true)
                .secretScanningPushProtectionCustomLink("secret_scanning_push_protection_custom_link")
                .deployKeysEnabledForRepositories(true)
                .secretScanningValidityChecksEnabled(true)
                .build();
    }

    public static GitHubUpdatePatAccessPayload updatePatAccessPayload() {
        return GitHubUpdatePatAccessPayloadBuilder.builder()
                .action(GitHubOrganizationPatAccessUpdateAction.REVOKE)
                .build();
    }

    public static GitHubUpdatePatAccessesPayload updatePatAccessesPayload() {
        return GitHubUpdatePatAccessesPayloadBuilder.builder()
                .action(GitHubOrganizationPatAccessUpdateAction.REVOKE)
                .patIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubUserRoleAssignment userRoleAssignment() {
        return GitHubUserRoleAssignmentBuilder.builder()
                .assignment(GitHubOrganizationRoleAssignment.DIRECT)
                .inheritedFrom(List.of(CommonCatalogFixtures.teamSimple()))
                .name("name")
                .email("email")
                .login("octocat")
                .id(3_000_000_000L)
                .nodeId("MDQ6VXNlcjE=")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .gravatarId("41d064eb2195891e12d0413f63227ea7")
                .url("https://api.github.com/users/octocat")
                .htmlUrl("https://github.com/octocat")
                .followersUrl("https://api.github.com/users/octocat/followers")
                .followingUrl("https://api.github.com/users/octocat/following{/other_user}")
                .gistsUrl("https://api.github.com/users/octocat/gists{/gist_id}")
                .starredUrl("https://api.github.com/users/octocat/starred{/owner}{/repo}")
                .subscriptionsUrl("https://api.github.com/users/octocat/subscriptions")
                .organizationsUrl("https://api.github.com/users/octocat/orgs")
                .reposUrl("https://api.github.com/users/octocat/repos")
                .eventsUrl("https://api.github.com/users/octocat/events{/privacy}")
                .receivedEventsUrl("https://api.github.com/users/octocat/received_events")
                .type(GitHubUserType.USER)
                .siteAdmin(true)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .userViewType(GitHubUserViewType.PUBLIC)
                .build();
    }
}
