package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyDefaultValue;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class EnterpriseAdminCatalogFixtures {

    private EnterpriseAdminCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAccessibleRepository accessibleRepository() {
        return GitHubAccessibleRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("Team Environment")
                .fullName("octocat/Hello-World")
                .build();
    }

    public static GitHubAmazonS3AccessKeysConfig amazonS3AccessKeysConfig() {
        return GitHubAmazonS3AccessKeysConfigBuilder.builder()
                .bucket("bucket")
                .region("region")
                .keyId("key_id")
                .authenticationType(GitHubAmazonS3AccessKeysConfigAuthenticationType.ACCESS_KEYS)
                .encryptedSecretKey("encrypted_secret_key")
                .encryptedAccessKeyId("encrypted_access_key_id")
                .build();
    }

    public static GitHubAmazonS3OidcConfig amazonS3OidcConfig() {
        return GitHubAmazonS3OidcConfigBuilder.builder()
                .bucket("bucket")
                .region("region")
                .keyId("key_id")
                .authenticationType(GitHubAmazonS3OidcConfigAuthenticationType.OIDC)
                .arnRole("arn_role")
                .build();
    }

    public static GitHubAuditLogStreamKey auditLogStreamKey() {
        return GitHubAuditLogStreamKeyBuilder.builder()
                .keyId("key_id")
                .key("key")
                .build();
    }

    public static GitHubAzureBlobConfig azureBlobConfig() {
        return GitHubAzureBlobConfigBuilder.builder()
                .keyId("key_id")
                .encryptedSasUrl("encrypted_sas_url")
                .container("container")
                .build();
    }

    public static GitHubAzureHubConfig azureHubConfig() {
        return GitHubAzureHubConfigBuilder.builder()
                .name("name")
                .encryptedConnstring("encrypted_connstring")
                .keyId("key_id")
                .build();
    }

    public static GitHubChangeRepositoryAccessSelectionPayload changeRepositoryAccessSelectionPayload() {
        return GitHubChangeRepositoryAccessSelectionPayloadBuilder.builder()
                .repositorySelection(GitHubChangeRepositoryAccessSelection.ALL)
                .repositories(List.of("repository"))
                .build();
    }

    public static GitHubCreateAuditLogStreamPayload createAuditLogStreamPayload() {
        return GitHubCreateAuditLogStreamPayloadBuilder.builder()
                .enabled(true)
                .streamType(GitHubCreateAuditLogStreamType.AZURE_BLOB_STORAGE)
                .vendorSpecific(azureBlobConfig())
                .build();
    }

    public static GitHubCreateEnterpriseRulesetPayload createEnterpriseRulesetPayload() {
        return GitHubCreateEnterpriseRulesetPayloadBuilder.builder()
                .name("name")
                .target(GitHubCreateEnterpriseRulesetTarget.BRANCH)
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .bypassActors(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()))
                .conditions(enterpriseRulesetConditions())
                .rules(List.of(CommonCatalogFixtures.repositoryRuleCreation()))
                .build();
    }

    public static GitHubCreateEnterpriseTokenInventoryExportPayload createEnterpriseTokenInventoryExportPayload() {
        return GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder.builder()
                .tokenTypes(List.of("token_type"))
                .authorizationState(GitHubCreateEnterpriseTokenInventoryExportAuthorizationState.CURRENTLY_AUTHORIZED)
                .owner("owner")
                .organization("organization")
                .application("application")
                .build();
    }

    public static GitHubCreateGlobalWebhookPayload createGlobalWebhookPayload() {
        return GitHubCreateGlobalWebhookPayloadBuilder.builder()
                .name("name")
                .config(createGlobalWebhookPayloadConfig())
                .events(List.of("event"))
                .active(true)
                .build();
    }

    public static GitHubCreateGlobalWebhookPayloadConfig createGlobalWebhookPayloadConfig() {
        return GitHubCreateGlobalWebhookPayloadConfigBuilder.builder()
                .url("url")
                .contentType("content_type")
                .secret("secret")
                .insecureSsl("insecure_ssl")
                .build();
    }

    public static GitHubCreateImpersonationOAuthTokenPayload createImpersonationOAuthTokenPayload() {
        return GitHubCreateImpersonationOAuthTokenPayloadBuilder.builder()
                .scopes(List.of("scope"))
                .build();
    }

    public static GitHubCreateInstallationPayload createInstallationPayload() {
        return GitHubCreateInstallationPayloadBuilder.builder()
                .clientId("client_id")
                .repositorySelection(GitHubCreateInstallationRepositorySelection.ALL)
                .repositories(List.of("repository"))
                .build();
    }

    public static GitHubCreateNetworkConfigurationForEnterprisePayload
            createNetworkConfigurationForEnterprisePayload() {
        return GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder.builder()
                .name("name")
                .computeService(GitHubCreateNetworkConfigurationForEnterpriseComputeService.NONE)
                .networkSettingsIds(List.of("network_settings_id"))
                .failoverNetworkSettingsIds(List.of("failover_network_settings_id"))
                .failoverNetworkEnabled(true)
                .build();
    }

    public static GitHubCreateOrUpdateEnterpriseDefinitionsPayload createOrUpdateEnterpriseDefinitionsPayload() {
        return GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder()
                .properties(List.of(organizationCustomProperty()))
                .build();
    }

    public static GitHubCreateOrUpdateEnterpriseValuesPayload createOrUpdateEnterpriseValuesPayload() {
        return GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder.builder()
                .organizationLogins(List.of("organization_login"))
                .properties(List.of(CommonCatalogFixtures.customPropertyValue()))
                .build();
    }

    public static GitHubCreateOrgPayload createOrgPayload() {
        return GitHubCreateOrgPayloadBuilder.builder()
                .login("login")
                .admin("admin")
                .profileName("profile_name")
                .build();
    }

    public static GitHubCreatePreReceiveEnvironmentPayload createPreReceiveEnvironmentPayload() {
        return GitHubCreatePreReceiveEnvironmentPayloadBuilder.builder()
                .name("name")
                .imageUrl("image_url")
                .build();
    }

    public static GitHubCreatePreReceiveHookPayload createPreReceiveHookPayload() {
        return GitHubCreatePreReceiveHookPayloadBuilder.builder()
                .name("name")
                .script("script")
                .scriptRepository(Map.of("key", "value"))
                .environment(Map.of("key", "value"))
                .enforcement("enforcement")
                .allowDownstreamConfiguration(true)
                .build();
    }

    public static GitHubCreateUserPayload createUserPayload() {
        return GitHubCreateUserPayloadBuilder.builder()
                .login("login")
                .email("email")
                .suspended(true)
                .build();
    }

    public static GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload
            customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload() {
        return GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder()
                .properties(List.of(CommonCatalogFixtures.customPropertyBatchItemPayload()))
                .build();
    }

    public static GitHubCustomPropertyBase customPropertyBase() {
        return GitHubCustomPropertyBaseBuilder.builder()
                .propertyName("property_name")
                .url("url")
                .sourceType(GitHubCustomPropertyBaseSourceType.ORGANIZATION)
                .valueType(GitHubCustomPropertyBaseValueType.STRING)
                .required(true)
                .defaultValue(GitHubCustomPropertyBaseDefaultValue.of("text"))
                .description("description")
                .allowedValues(List.of("allowed_value"))
                .build();
    }

    public static GitHubDatadogConfig datadogConfig() {
        return GitHubDatadogConfigBuilder.builder()
                .encryptedToken("encrypted_token")
                .site(GitHubDatadogConfigSite.US)
                .keyId("key_id")
                .build();
    }

    public static GitHubEnterpriseAccessRestrictions enterpriseAccessRestrictions() {
        return GitHubEnterpriseAccessRestrictionsBuilder.builder()
                .message("message")
                .headerName("sec-GitHub-allowed-enterprise")
                .headerValue("header_value")
                .build();
    }

    public static GitHubEnterpriseCommentOverview enterpriseCommentOverview() {
        return GitHubEnterpriseCommentOverviewBuilder.builder()
                .totalCommitComments(1)
                .totalGistComments(1)
                .totalIssueComments(1)
                .totalPullRequestComments(1)
                .build();
    }

    public static GitHubEnterpriseGistOverview enterpriseGistOverview() {
        return GitHubEnterpriseGistOverviewBuilder.builder()
                .totalGists(1)
                .privateGists(1)
                .publicGists(1)
                .build();
    }

    public static GitHubEnterpriseHookOverview enterpriseHookOverview() {
        return GitHubEnterpriseHookOverviewBuilder.builder()
                .totalHooks(1)
                .activeHooks(1)
                .inactiveHooks(1)
                .build();
    }

    public static GitHubEnterpriseIssueOverview enterpriseIssueOverview() {
        return GitHubEnterpriseIssueOverviewBuilder.builder()
                .totalIssues(1)
                .openIssues(1)
                .closedIssues(1)
                .build();
    }

    public static GitHubEnterpriseMilestoneOverview enterpriseMilestoneOverview() {
        return GitHubEnterpriseMilestoneOverviewBuilder.builder()
                .totalMilestones(1)
                .openMilestones(1)
                .closedMilestones(1)
                .build();
    }

    public static GitHubEnterpriseNetworkConfigurationsPage enterpriseNetworkConfigurationsPage() {
        return GitHubEnterpriseNetworkConfigurationsPageBuilder.builder()
                .totalCount(1)
                .networkConfigurations(List.of(CommonCatalogFixtures.networkConfiguration()))
                .build();
    }

    public static GitHubEnterpriseOrgPropertyValues enterpriseOrgPropertyValues() {
        return GitHubEnterpriseOrgPropertyValuesBuilder.builder()
                .organizationId(3_000_000_000L)
                .organizationLogin("Hello-World")
                .properties(List.of(CommonCatalogFixtures.customPropertyValue()))
                .build();
    }

    public static GitHubEnterpriseOrganizationInstallation enterpriseOrganizationInstallation() {
        return GitHubEnterpriseOrganizationInstallationBuilder.builder()
                .id(3_000_000_000L)
                .appSlug("github/github-actions")
                .clientId("Iv1.ab1112223334445c")
                .repositorySelection(GitHubEnterpriseOrganizationInstallationRepositorySelection.ALL)
                .repositoriesUrl(
                        "https://api.github.com/enterprises/acme-corp/apps/organizations/some-org/installations/1/repositories")
                .permissions(CommonCatalogFixtures.appPermissions())
                .events(List.of("event"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubEnterpriseOrganizationOverview enterpriseOrganizationOverview() {
        return GitHubEnterpriseOrganizationOverviewBuilder.builder()
                .totalOrgs(1)
                .disabledOrgs(1)
                .totalTeams(1)
                .totalTeamMembers(1)
                .build();
    }

    public static GitHubEnterpriseOverview enterpriseOverview() {
        return GitHubEnterpriseOverviewBuilder.builder()
                .repos(enterpriseRepositoryOverview())
                .hooks(enterpriseHookOverview())
                .pages(enterpriseOverviewPages())
                .orgs(enterpriseOrganizationOverview())
                .users(enterpriseUserOverview())
                .pulls(enterprisePullRequestOverview())
                .issues(enterpriseIssueOverview())
                .milestones(enterpriseMilestoneOverview())
                .gists(enterpriseGistOverview())
                .comments(enterpriseCommentOverview())
                .build();
    }

    public static GitHubEnterpriseOverviewPages enterpriseOverviewPages() {
        return GitHubEnterpriseOverviewPagesBuilder.builder().totalPages(1).build();
    }

    public static GitHubEnterprisePageOverview enterprisePageOverview() {
        return GitHubEnterprisePageOverviewBuilder.builder().totalPages(1).build();
    }

    public static GitHubEnterprisePullRequestOverview enterprisePullRequestOverview() {
        return GitHubEnterprisePullRequestOverviewBuilder.builder()
                .totalPulls(1)
                .mergedPulls(1)
                .mergeablePulls(1)
                .unmergeablePulls(1)
                .build();
    }

    public static GitHubEnterpriseRepositoryOverview enterpriseRepositoryOverview() {
        return GitHubEnterpriseRepositoryOverviewBuilder.builder()
                .totalRepos(1)
                .rootRepos(1)
                .forkRepos(1)
                .orgRepos(1)
                .totalPushes(1)
                .totalWikis(1)
                .build();
    }

    public static GitHubEnterpriseRole enterpriseRole() {
        return GitHubEnterpriseRoleBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .description("description")
                .source(GitHubEnterpriseRoleSource.ENTERPRISE)
                .permissions(List.of("permission"))
                .enterprise(CommonCatalogFixtures.enterprise())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubEnterpriseRoleList enterpriseRoleList() {
        return GitHubEnterpriseRoleListBuilder.builder()
                .totalCount(1)
                .roles(List.of(enterpriseRole()))
                .build();
    }

    public static GitHubEnterpriseRulesetConditions enterpriseRulesetConditions() {
        return GitHubEnterpriseRulesetConditionsBuilder.builder()
                .organizationName(
                        CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationNameTargetOrganizationName())
                .repositoryName(CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTargetRepositoryName())
                .refName(CommonCatalogFixtures.repositoryRulesetConditionsRefName())
                .build();
    }

    public static GitHubEnterpriseSecurityAnalysisSettings enterpriseSecurityAnalysisSettings() {
        return GitHubEnterpriseSecurityAnalysisSettingsBuilder.builder()
                .advancedSecurityEnabledForNewRepositories(true)
                .advancedSecurityEnabledForNewUserNamespaceRepositories(true)
                .dependabotAlertsEnabledForNewRepositories(true)
                .secretScanningEnabledForNewRepositories(true)
                .secretScanningPushProtectionEnabledForNewRepositories(true)
                .secretScanningPushProtectionCustomLink("https://github.com/test-org/test-repo/blob/main/README.md")
                .secretScanningNonProviderPatternsEnabledForNewRepositories(true)
                .secretScanningValidityChecksEnabled(true)
                .build();
    }

    public static GitHubEnterpriseSecurityProductsOverview enterpriseSecurityProductsOverview() {
        return GitHubEnterpriseSecurityProductsOverviewBuilder.builder()
                .totalRepos(1)
                .nonarchivedRepos(1)
                .secretScanningEnabledRepos(1)
                .secretScanningPushProtectionEnabledRepos(1)
                .codeScanningEnabledRepos(1)
                .codeScanningPrReviewsEnabledRepos(1)
                .codeScanningDefaultSetupEnabledRepos(1)
                .codeScanningDefaultSetupEligibleRepos(1)
                .dependabotAlertsEnabledRepos(1)
                .dependabotSecurityUpdatesEnabledRepos(1)
                .dependabotVersionUpdatesEnabledRepos(1)
                .advancedSecurityEnabledRepos(1)
                .activeCommitters(1)
                .purchasedCommitters(1)
                .maximumCommitters(1)
                .secretProtectionLicenses(1)
                .secretProtectionActiveCommitters(1)
                .codeSecurityLicenses(1)
                .codeSecurityActiveCommitters(1)
                .build();
    }

    public static GitHubEnterpriseTokenInventoryExport enterpriseTokenInventoryExport() {
        return GitHubEnterpriseTokenInventoryExportBuilder.builder()
                .exportId("export_id")
                .status(GitHubEnterpriseTokenInventoryExportStatus.PENDING)
                .asOf("as_of")
                .build();
    }

    public static GitHubEnterpriseTokenInventoryItem enterpriseTokenInventoryItem() {
        return GitHubEnterpriseTokenInventoryItemBuilder.builder()
                .inventoryId("inventory_id")
                .credentialId(3_000_000_000L)
                .hashedToken("hashed_token")
                .fingerprint("fingerprint")
                .itemType(GitHubEnterpriseTokenInventoryItemType.CREDENTIAL)
                .credentialType(GitHubEnterpriseTokenInventoryItemCredentialType.CLASSIC_PAT)
                .displayName("display_name")
                .owner(enterpriseTokenInventoryItemOwner())
                .ownerType(GitHubEnterpriseTokenInventoryItemOwnerType.USER)
                .application(enterpriseTokenInventoryItemApplication())
                .credentialState(GitHubEnterpriseTokenInventoryItemCredentialState.ACTIVE)
                .authorizationState(GitHubEnterpriseTokenInventoryItemAuthorizationState.CURRENTLY_AUTHORIZED)
                .effectiveAccessState(GitHubEnterpriseTokenInventoryItemEffectiveAccessState.EFFECTIVE)
                .stateReason("state_reason")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .firstCreatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .nextExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .credentialInstanceCount(1)
                .enterpriseAuthorized(true)
                .authorizationCount(1)
                .authorizedOrganizations(List.of(enterpriseTokenInventoryItemAuthorizedOrganization()))
                .ageDays(1)
                .neverExpires(true)
                .pastExpirationPolicy(true)
                .pastExpirationPolicyBasis(GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasis.ENFORCED_LIMIT)
                .expiryUnknown(true)
                .scopes(List.of("scope"))
                .permissions(Map.of("key", "value"))
                .repositorySelection(GitHubEnterpriseTokenInventoryItemRepositorySelection.ALL)
                .build();
    }

    public static GitHubEnterpriseTokenInventoryItemApplication enterpriseTokenInventoryItemApplication() {
        return GitHubEnterpriseTokenInventoryItemApplicationBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitHubEnterpriseTokenInventoryItemAuthorizedOrganization
            enterpriseTokenInventoryItemAuthorizedOrganization() {
        return GitHubEnterpriseTokenInventoryItemAuthorizedOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .build();
    }

    public static GitHubEnterpriseTokenInventoryItemOwner enterpriseTokenInventoryItemOwner() {
        return GitHubEnterpriseTokenInventoryItemOwnerBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .name("name")
                .build();
    }

    public static GitHubEnterpriseUserOverview enterpriseUserOverview() {
        return GitHubEnterpriseUserOverviewBuilder.builder()
                .totalUsers(1)
                .adminUsers(1)
                .suspendedUsers(1)
                .build();
    }

    public static GitHubEnterpriseUserRoleAssignment enterpriseUserRoleAssignment() {
        return GitHubEnterpriseUserRoleAssignmentBuilder.builder()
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
                .type("User")
                .siteAdmin(true)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .userViewType(GitHubUserViewType.PUBLIC)
                .assignment(GitHubEnterpriseRoleAssignment.DIRECT)
                .inheritedFrom(List.of(CommonCatalogFixtures.enterpriseTeam()))
                .build();
    }

    public static GitHubExternalVulnerabilitySyncAccepted externalVulnerabilitySyncAccepted() {
        return GitHubExternalVulnerabilitySyncAcceptedBuilder.builder()
                .id("external-vulnerability-sync-a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                .url(
                        "https://api.github.com/enterprises/my-enterprise/external-vulnerabilities/sync/status/external-vulnerability-sync-a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                .status(GitHubExternalVulnerabilitySyncAcceptedStatus.QUEUED)
                .build();
    }

    public static GitHubExternalVulnerabilitySyncResult externalVulnerabilitySyncResult() {
        return GitHubExternalVulnerabilitySyncResultBuilder.builder()
                .processed(1)
                .created(1)
                .updated(1)
                .withdrawn(1)
                .errors(1)
                .results(List.of(externalVulnerabilitySyncResultItem()))
                .build();
    }

    public static GitHubExternalVulnerabilitySyncResultItem externalVulnerabilitySyncResultItem() {
        return GitHubExternalVulnerabilitySyncResultItemBuilder.builder()
                .externalId("MVS-2026-001")
                .status(GitHubExternalVulnerabilitySyncResultItemStatus.CREATED)
                .ghsaId("GHIS-xxxx-xxxx-xxxx")
                .error("error")
                .build();
    }

    public static GitHubExternalVulnerabilitySyncStatus externalVulnerabilitySyncStatus() {
        return GitHubExternalVulnerabilitySyncStatusBuilder.builder()
                .id("external-vulnerability-sync-a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                .status(GitHubExternalVulnerabilitySyncStatusStatus.PROCESSING)
                .build();
    }

    public static GitHubGetAuditLogFilter getAuditLogFilter() {
        return GitHubGetAuditLogFilterBuilder.builder()
                .phrase("phrase")
                .include(GitHubGetAuditLogInclude.WEB)
                .order(GitHubGetAuditLogOrder.DESC)
                .build();
    }

    public static GitHubGetAuditLogStreamConfig getAuditLogStreamConfig() {
        return GitHubGetAuditLogStreamConfigBuilder.builder()
                .id(3_000_000_000L)
                .streamType("stream_type")
                .streamDetails("stream_details")
                .enabled(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pausedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubGetAuditLogStreamConfigsItem getAuditLogStreamConfigsItem() {
        return GitHubGetAuditLogStreamConfigsItemBuilder.builder()
                .id(3_000_000_000L)
                .streamType("stream_type")
                .streamDetails("stream_details")
                .enabled(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pausedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubGetConfigNodesFilter getConfigNodesFilter() {
        return GitHubGetConfigNodesFilterBuilder.builder()
                .uuid("uuid")
                .clusterRoles("cluster_roles")
                .build();
    }

    public static GitHubGetConsumedLicenses getConsumedLicenses() {
        return GitHubGetConsumedLicensesBuilder.builder()
                .totalSeatsConsumed(1)
                .totalSeatsPurchased(1)
                .users(List.of(getConsumedLicensesUser()))
                .build();
    }

    public static GitHubGetConsumedLicensesUser getConsumedLicensesUser() {
        return GitHubGetConsumedLicensesUserBuilder.builder()
                .githubComLogin("github_com_login")
                .githubComName("github_com_name")
                .enterpriseServerUserIds(List.of("enterprise_server_user_id"))
                .githubComUser(true)
                .enterpriseServerUser(true)
                .visualStudioSubscriptionUser(true)
                .licenseType("license_type")
                .githubComProfile("github_com_profile")
                .githubComMemberRoles(List.of("github_com_member_role"))
                .githubComEnterpriseRoles(List.of("github_com_enterprise_role"))
                .githubComVerifiedDomainEmails(List.of("github_com_verified_domain_email"))
                .githubComSamlNameId("github_com_saml_name_id")
                .githubComOrgsWithPendingInvites(List.of("github_com_orgs_with_pending_invite"))
                .githubComTwoFactorAuth(true)
                .enterpriseServerEmails(List.of("enterprise_server_email"))
                .visualStudioLicenseStatus("visual_studio_license_status")
                .visualStudioSubscriptionEmail("visual_studio_subscription_email")
                .totalUserAccounts(1)
                .build();
    }

    public static GitHubGetEnterpriseAppsModelPoliciesResponse getEnterpriseAppsModelPoliciesResponse() {
        return GitHubGetEnterpriseAppsModelPoliciesResponseBuilder.builder()
                .models(List.of(getEnterpriseAppsModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubGetEnterpriseAppsModelPoliciesResponseModel getEnterpriseAppsModelPoliciesResponseModel() {
        return GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubGetEnterpriseAppsModelPoliciesResponsePolicyState.ENABLED)
                .enterprisePolicyState(GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyState.ENABLED)
                .editable(true)
                .build();
    }

    public static GitHubGetEnterpriseFeaturePoliciesResponse getEnterpriseFeaturePoliciesResponse() {
        return GitHubGetEnterpriseFeaturePoliciesResponseBuilder.builder()
                .defaultAvailability(getEnterpriseFeaturePoliciesResponseDefaultAvailability())
                .build();
    }

    public static GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailability
            getEnterpriseFeaturePoliciesResponseDefaultAvailability() {
        return GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder.builder()
                .policyState(GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState.ENABLED)
                .build();
    }

    public static GitHubGetEnterpriseFusionModelPoliciesResponse getEnterpriseFusionModelPoliciesResponse() {
        return GitHubGetEnterpriseFusionModelPoliciesResponseBuilder.builder()
                .models(List.of(getEnterpriseFusionModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubGetEnterpriseFusionModelPoliciesResponseModel getEnterpriseFusionModelPoliciesResponseModel() {
        return GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyState.ENABLED)
                .enterprisePolicyState(GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState.ENABLED)
                .editable(true)
                .requiredForCopilotFusionMax(true)
                .build();
    }

    public static GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponseError
            getEnterpriseInnersourceVulnerabilitySyncStatusResponseError() {
        return GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponseErrorBuilder.builder()
                .status(GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponseErrorStatus.ERROR)
                .error("error")
                .build();
    }

    public static GitHubGetEnterpriseModelPoliciesResponse getEnterpriseModelPoliciesResponse() {
        return GitHubGetEnterpriseModelPoliciesResponseBuilder.builder()
                .defaultAvailability(getEnterpriseModelPoliciesResponseDefaultAvailability())
                .models(List.of(getEnterpriseModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubGetEnterpriseModelPoliciesResponseDefaultAvailability
            getEnterpriseModelPoliciesResponseDefaultAvailability() {
        return GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder.builder()
                .policyState(GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState.ENABLED)
                .build();
    }

    public static GitHubGetEnterpriseModelPoliciesResponseModel getEnterpriseModelPoliciesResponseModel() {
        return GitHubGetEnterpriseModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubGetEnterpriseModelPoliciesResponsePolicyState.ENABLED)
                .build();
    }

    public static GitHubGetEnterpriseTeamModelPoliciesResponse getEnterpriseTeamModelPoliciesResponse() {
        return GitHubGetEnterpriseTeamModelPoliciesResponseBuilder.builder()
                .models(List.of(getEnterpriseTeamModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubGetEnterpriseTeamModelPoliciesResponseModel getEnterpriseTeamModelPoliciesResponseModel() {
        return GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubGetEnterpriseTeamModelPoliciesResponsePolicyState.ENABLED)
                .enterprisePolicyState(GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyState.ENABLED)
                .editable(true)
                .build();
    }

    public static GitHubGetGithubAdvancedSecurityBillingGheFilter getGithubAdvancedSecurityBillingGheFilter() {
        return GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder.builder()
                .advancedSecurityProduct(GitHubAdvancedSecurityProduct.CODE_SECURITY)
                .build();
    }

    public static GitHubGetLicenseSyncStatus getLicenseSyncStatus() {
        return GitHubGetLicenseSyncStatusBuilder.builder()
                .serverInstances(List.of(getLicenseSyncStatusServerInstance()))
                .build();
    }

    public static GitHubGetLicenseSyncStatusLastSync getLicenseSyncStatusLastSync() {
        return GitHubGetLicenseSyncStatusLastSyncBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .status("status")
                .error("error")
                .build();
    }

    public static GitHubGetLicenseSyncStatusServerInstance getLicenseSyncStatusServerInstance() {
        return GitHubGetLicenseSyncStatusServerInstanceBuilder.builder()
                .serverId("server_id")
                .hostname("hostname")
                .lastSync(getLicenseSyncStatusLastSync())
                .build();
    }

    public static GitHubGetManageConfigApplyEventsFilter getManageConfigApplyEventsFilter() {
        return GitHubGetManageConfigApplyEventsFilterBuilder.builder()
                .lastRequestId("last_request_id")
                .build();
    }

    public static GitHubGetManageConfigApplyStatusFilter getManageConfigApplyStatusFilter() {
        return GitHubGetManageConfigApplyStatusFilterBuilder.builder()
                .runId("run_id")
                .build();
    }

    public static GitHubGetManageMaintenanceFilter getManageMaintenanceFilter() {
        return GitHubGetManageMaintenanceFilterBuilder.builder()
                .uuid("uuid")
                .clusterRoles("cluster_roles")
                .build();
    }

    public static GitHubGetManageUpgradeDownloadStatusFilter getManageUpgradeDownloadStatusFilter() {
        return GitHubGetManageUpgradeDownloadStatusFilterBuilder.builder()
                .uuid("uuid")
                .build();
    }

    public static GitHubGetManageUpgradeStatusFilter getManageUpgradeStatusFilter() {
        return GitHubGetManageUpgradeStatusFilterBuilder.builder()
                .uuid("uuid")
                .isVerbose(true)
                .build();
    }

    public static GitHubGetProvisioningInformationForEnterpriseGroupFilter
            getProvisioningInformationForEnterpriseGroupFilter() {
        return GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder.builder()
                .excludedAttributes("members")
                .build();
    }

    public static GitHubGetReplicationStatusFilter getReplicationStatusFilter() {
        return GitHubGetReplicationStatusFilterBuilder.builder()
                .uuid("uuid")
                .clusterRoles("cluster_roles")
                .build();
    }

    public static GitHubGetServerStatisticsFilter getServerStatisticsFilter() {
        return GitHubGetServerStatisticsFilterBuilder.builder()
                .dateStart("date_start")
                .dateEnd("date_end")
                .build();
    }

    public static GitHubGetVersionFilter getVersionFilter() {
        return GitHubGetVersionFilterBuilder.builder()
                .uuid("uuid")
                .clusterRoles("cluster_roles")
                .build();
    }

    public static GitHubGlobalHook globalHook() {
        return GitHubGlobalHookBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .name("name")
                .active(true)
                .events(List.of("event"))
                .config(globalHookConfig())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .pingUrl("ping_url")
                .build();
    }

    public static GitHubGlobalHookConfig globalHookConfig() {
        return GitHubGlobalHookConfigBuilder.builder()
                .url("url")
                .contentType("content_type")
                .insecureSsl("insecure_ssl")
                .secret("secret")
                .build();
    }

    public static GitHubGlobalHookWithoutSecret globalHookWithoutSecret() {
        return GitHubGlobalHookWithoutSecretBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .name("name")
                .active(true)
                .events(List.of("event"))
                .config(globalHookWithoutSecretConfig())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .pingUrl("ping_url")
                .build();
    }

    public static GitHubGlobalHookWithoutSecretConfig globalHookWithoutSecretConfig() {
        return GitHubGlobalHookWithoutSecretConfigBuilder.builder()
                .url("url")
                .contentType("content_type")
                .insecureSsl("insecure_ssl")
                .build();
    }

    public static GitHubGoogleCloudConfig googleCloudConfig() {
        return GitHubGoogleCloudConfigBuilder.builder()
                .bucket("bucket")
                .keyId("key_id")
                .encryptedJsonCredentials("encrypted_json_credentials")
                .build();
    }

    public static GitHubGrantCredentialAuthorizationsPayload grantCredentialAuthorizationsPayload() {
        return GitHubGrantCredentialAuthorizationsPayloadBuilder.builder()
                .credentialId(GitHubGrantCredentialAuthorizationsCredentialId.of(2L))
                .credentialType(GitHubGrantCredentialAuthorizationsCredentialType.CLASSIC_PAT)
                .organizations(List.of("organization"))
                .build();
    }

    public static GitHubGrantCredentialAuthorizationsResponseClassicPat
            grantCredentialAuthorizationsResponseClassicPat() {
        return GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder.builder()
                .credentialId(3_000_000_000L)
                .credentialType(GitHubGrantCredentialAuthorizationsCredentialType.CLASSIC_PAT)
                .organizations(List.of("organization"))
                .build();
    }

    public static GitHubGrantCredentialAuthorizationsResponseSshKey grantCredentialAuthorizationsResponseSshKey() {
        return GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder.builder()
                .credentialId(3_000_000_000L)
                .credentialType(GitHubGrantCredentialAuthorizationsCredentialType.SSH_KEY)
                .fingerprint("fingerprint")
                .organizations(List.of("organization"))
                .build();
    }

    public static GitHubGrantRepositoryAccessPayload grantRepositoryAccessPayload() {
        return GitHubGrantRepositoryAccessPayloadBuilder.builder()
                .repositories(List.of("repository"))
                .build();
    }

    public static GitHubGroupResponse groupResponse() {
        return GitHubGroupResponseBuilder.builder()
                .schemas(List.of(GitHubGroupResponseSchemaUrn.GROUP))
                .externalId("8aa1a0c0-c4c3-4bc0-b4a5-2ef676900159")
                .displayName("Engineering")
                .members(List.of(groupResponseMember()))
                .build();
    }

    public static GitHubGroupResponseMember groupResponseMember() {
        return GitHubGroupResponseMemberBuilder.builder()
                .value("23a35c27-23d3-4c03-b4c5-6443c09e7173")
                .ref("$ref")
                .display("Monalisa Octocat")
                .build();
    }

    public static GitHubHecConfig hecConfig() {
        return GitHubHecConfigBuilder.builder()
                .domain("domain")
                .port(1)
                .keyId("key_id")
                .encryptedToken("encrypted_token")
                .path("path")
                .sslVerify(true)
                .build();
    }

    public static GitHubInstallableOrganization installableOrganization() {
        return GitHubInstallableOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .login("github")
                .accessibleRepositoriesUrl(
                        "https://api.github.com/enterprises/biz-name/apps/organizations/org-login/accessible_repositories")
                .build();
    }

    public static GitHubLdapMappingTeam ldapMappingTeam() {
        return GitHubLdapMappingTeamBuilder.builder()
                .ldapDn("ldap_dn")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .htmlUrl("html_url")
                .name("name")
                .slug("slug")
                .description("description")
                .privacy("privacy")
                .notificationSetting("notification_setting")
                .permission("permission")
                .membersUrl("members_url")
                .repositoriesUrl("repositories_url")
                .type("type")
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .build();
    }

    public static GitHubLdapMappingUser ldapMappingUser() {
        return GitHubLdapMappingUserBuilder.builder()
                .ldapDn("ldap_dn")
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
                .type("User")
                .siteAdmin(true)
                .name("monalisa octocat")
                .company("GitHub")
                .blog("https://github.com/blog")
                .location("San Francisco")
                .email("octocat@github.com")
                .hireable(true)
                .bio("There once was...")
                .twitterUsername("monalisa")
                .publicRepos(1)
                .publicGists(1)
                .followers(1)
                .following(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .privateGists(1)
                .totalPrivateRepos(1)
                .ownedPrivateRepos(1)
                .diskUsage(1)
                .collaborators(1)
                .twoFactorAuthentication(true)
                .plan(ldapMappingUserPlan())
                .suspendedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .businessPlus(true)
                .userViewType("public")
                .build();
    }

    public static GitHubLdapMappingUserPlan ldapMappingUserPlan() {
        return GitHubLdapMappingUserPlanBuilder.builder()
                .collaborators(1)
                .name("name")
                .space(1)
                .privateRepos(1)
                .build();
    }

    public static GitHubLicenseInfo licenseInfo() {
        return GitHubLicenseInfoBuilder.builder()
                .seats(GitHubLicenseInfoSeats.of("text"))
                .seatsUsed(1)
                .seatsAvailable(GitHubLicenseInfoSeatsAvailable.of("text"))
                .kind("kind")
                .daysUntilExpiration(1)
                .expireAt("expire_at")
                .build();
    }

    public static GitHubLicenseUploadFilter licenseUploadFilter() {
        return GitHubLicenseUploadFilterBuilder.builder().apply(true).build();
    }

    public static GitHubListEnterpriseTokenInventoryFilter listEnterpriseTokenInventoryFilter() {
        return GitHubListEnterpriseTokenInventoryFilterBuilder.builder()
                .tokenTypes("token_types")
                .authorizationState(GitHubListEnterpriseTokenInventoryAuthorizationState.CURRENTLY_AUTHORIZED)
                .owner("owner")
                .organization("organization")
                .application("application")
                .build();
    }

    public static GitHubListPreReceiveEnvironmentsFilter listPreReceiveEnvironmentsFilter() {
        return GitHubListPreReceiveEnvironmentsFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .sort(GitHubListPreReceiveEnvironmentsSort.CREATED)
                .build();
    }

    public static GitHubListPreReceiveHooksFilter listPreReceiveHooksFilter() {
        return GitHubListPreReceiveHooksFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .sort(GitHubListPreReceiveHooksSort.CREATED)
                .build();
    }

    public static GitHubListPreReceiveHooksForOrgFilter listPreReceiveHooksForOrgFilter() {
        return GitHubListPreReceiveHooksForOrgFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .sort(GitHubListPreReceiveHooksForOrgSort.CREATED)
                .build();
    }

    public static GitHubListPreReceiveHooksForRepoFilter listPreReceiveHooksForRepoFilter() {
        return GitHubListPreReceiveHooksForRepoFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .sort(GitHubListPreReceiveHooksForRepoSort.CREATED)
                .build();
    }

    public static GitHubListProvisionedGroupsEnterpriseFilter listProvisionedGroupsEnterpriseFilter() {
        return GitHubListProvisionedGroupsEnterpriseFilterBuilder.builder()
                .filter("filter")
                .excludedAttributes("members")
                .build();
    }

    public static GitHubListProvisionedIdentitiesEnterpriseFilter listProvisionedIdentitiesEnterpriseFilter() {
        return GitHubListProvisionedIdentitiesEnterpriseFilterBuilder.builder()
                .filter("filter")
                .build();
    }

    public static GitHubListPublicKeysFilter listPublicKeysFilter() {
        return GitHubListPublicKeysFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .sort(GitHubListPublicKeysSort.CREATED)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListPushBypassRequestsFilter listPushBypassRequestsFilter() {
        return GitHubListPushBypassRequestsFilterBuilder.builder()
                .organizationName("organization_name")
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                .requestStatus(GitHubBypassRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListVssFilter listVssFilter() {
        return GitHubListVssFilterBuilder.builder().isUnmatchedOnly(true).build();
    }

    public static GitHubLiveMigrationCreatePayload liveMigrationCreatePayload() {
        return GitHubLiveMigrationCreatePayloadBuilder.builder()
                .sourceOrganizationLogin("source_organization_login")
                .sourceRepositoryName("source_repository_name")
                .targetOrganizationLogin("target_organization_login")
                .targetRepositoryName("target_repository_name")
                .targetApiEndpoint("target_api_endpoint")
                .patName("pat_name")
                .targetVisibility(GitHubLiveMigrationCreatePayloadTargetVisibility.PRIVATE)
                .build();
    }

    public static GitHubLiveMigrationCreateResponse liveMigrationCreateResponse() {
        return GitHubLiveMigrationCreateResponseBuilder.builder()
                .migrationId("migration_id")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubLiveMigrationCutoverPayload liveMigrationCutoverPayload() {
        return GitHubLiveMigrationCutoverPayloadBuilder.builder().force(true).build();
    }

    public static GitHubLiveMigrationDetails liveMigrationDetails() {
        return GitHubLiveMigrationDetailsBuilder.builder()
                .migration(liveMigrationDetailsMigration())
                .targetState(liveMigrationDetailsTargetState())
                .combinedState(liveMigrationDetailsCombinedState())
                .messages(List.of(liveMigrationDetailsMessage()))
                .build();
    }

    public static GitHubLiveMigrationDetailsCombinedState liveMigrationDetailsCombinedState() {
        return GitHubLiveMigrationDetailsCombinedStateBuilder.builder()
                .status("status")
                .displayMessage("display_message")
                .readyForCutover(true)
                .cutoverBlockers(List.of("cutover_blocker"))
                .repositories(List.of(liveMigrationDetailsCombinedStateRepository()))
                .terminalFailure(liveMigrationDetailsCombinedStateTerminalFailure())
                .build();
    }

    public static GitHubLiveMigrationDetailsCombinedStateRepository liveMigrationDetailsCombinedStateRepository() {
        return GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder.builder()
                .repositoryNwo("repository_nwo")
                .phase("phase")
                .displayStatus("display_status")
                .build();
    }

    public static GitHubLiveMigrationDetailsCombinedStateTerminalFailure
            liveMigrationDetailsCombinedStateTerminalFailure() {
        return GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder.builder()
                .code("code")
                .summary("summary")
                .occurredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubLiveMigrationDetailsMessage liveMigrationDetailsMessage() {
        return GitHubLiveMigrationDetailsMessageBuilder.builder()
                .messageType("message_type")
                .message("message")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubLiveMigrationDetailsMigration liveMigrationDetailsMigration() {
        return GitHubLiveMigrationDetailsMigrationBuilder.builder()
                .migrationId("migration_id")
                .status("status")
                .sourceOrganizationLogin("source_organization_login")
                .targetOrganizationLogin("target_organization_login")
                .sourceRepositoryName("source_repository_name")
                .sourceRepositoryArchived(true)
                .targetRepositoryName("target_repository_name")
                .targetVisibility("target_visibility")
                .targetApiEndpoint("target_api_endpoint")
                .targetMigrationId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .repositories(List.of(liveMigrationDetailsMigrationRepository()))
                .build();
    }

    public static GitHubLiveMigrationDetailsMigrationRepository liveMigrationDetailsMigrationRepository() {
        return GitHubLiveMigrationDetailsMigrationRepositoryBuilder.builder()
                .sourceRepositoryUrl("source_repository_url")
                .targetRepositoryUrl("target_repository_url")
                .status("status")
                .build();
    }

    public static GitHubLiveMigrationDetailsTargetState liveMigrationDetailsTargetState() {
        return GitHubLiveMigrationDetailsTargetStateBuilder.builder()
                .status("status")
                .lastUpdated(Instant.parse("2026-01-01T00:00:00Z"))
                .targetUnavailable(true)
                .repositorySummaries(List.of(liveMigrationDetailsTargetStateRepositorySummary()))
                .repositoryProgress(List.of(liveMigrationDetailsTargetStateRepositoryProgress()))
                .terminalFailure(liveMigrationDetailsTargetStateTerminalFailure())
                .build();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositoryProgress
            liveMigrationDetailsTargetStateRepositoryProgress() {
        return GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder.builder()
                .repositoryNwo("repository_nwo")
                .backfillResourcesAdded(3_000_000_000L)
                .backfillResourcesProcessed(3_000_000_000L)
                .backfillResourcesFailed(3_000_000_000L)
                .backfillResourcesEligible(3_000_000_000L)
                .backfillResourcesAcknowledged(3_000_000_000L)
                .liveUpdateResourcesAdded(3_000_000_000L)
                .liveUpdateResourcesProcessed(3_000_000_000L)
                .liveUpdateResourcesEligible(3_000_000_000L)
                .liveUpdateResourcesAcknowledged(3_000_000_000L)
                .liveUpdateResourcesFailed(3_000_000_000L)
                .allResourcesSent(true)
                .initialGitPushComplete(true)
                .repositoryLocked(true)
                .build();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummary
            liveMigrationDetailsTargetStateRepositorySummary() {
        return GitHubLiveMigrationDetailsTargetStateRepositorySummaryBuilder.builder()
                .namespace("namespace")
                .repository("repository")
                .total(3_000_000_000L)
                .totalBackfill(3_000_000_000L)
                .totalLiveUpdate(3_000_000_000L)
                .totalProcessed(3_000_000_000L)
                .totalFailed(3_000_000_000L)
                .totalPending(3_000_000_000L)
                .totalEligible(3_000_000_000L)
                .totalAcknowledged(3_000_000_000L)
                .initialGitPushComplete(true)
                .backfill(liveMigrationDetailsTargetStateRepositorySummaryBackfill())
                .liveUpdate(liveMigrationDetailsTargetStateRepositorySummaryLiveUpdate())
                .build();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfill
            liveMigrationDetailsTargetStateRepositorySummaryBackfill() {
        return GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBuilder.builder()
                .total(3_000_000_000L)
                .totalPending(3_000_000_000L)
                .totalProcessed(3_000_000_000L)
                .totalFailed(3_000_000_000L)
                .totalEligible(3_000_000_000L)
                .totalAcknowledged(3_000_000_000L)
                .breakdown(List.of(liveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown()))
                .build();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown
            liveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdown() {
        return GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfillBreakdownBuilder.builder()
                .state("state")
                .kind("kind")
                .type("type")
                .count(3_000_000_000L)
                .build();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate
            liveMigrationDetailsTargetStateRepositorySummaryLiveUpdate() {
        return GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBuilder.builder()
                .total(3_000_000_000L)
                .totalPending(3_000_000_000L)
                .totalProcessed(3_000_000_000L)
                .totalFailed(3_000_000_000L)
                .totalEligible(3_000_000_000L)
                .totalAcknowledged(3_000_000_000L)
                .breakdown(List.of(liveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown()))
                .build();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown
            liveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown() {
        return GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdownBuilder.builder()
                .state("state")
                .kind("kind")
                .type("type")
                .count(3_000_000_000L)
                .build();
    }

    public static GitHubLiveMigrationDetailsTargetStateTerminalFailure
            liveMigrationDetailsTargetStateTerminalFailure() {
        return GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder.builder()
                .code("code")
                .summary("summary")
                .occurredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubLiveMigrationList liveMigrationList() {
        return GitHubLiveMigrationListBuilder.builder()
                .migrations(List.of(liveMigrationListMigration()))
                .totalCount(1)
                .nextCursor("next_cursor")
                .build();
    }

    public static GitHubLiveMigrationListFilter liveMigrationListFilter() {
        return GitHubLiveMigrationListFilterBuilder.builder()
                .pageSize(1)
                .status(GitHubLiveMigrationListStatus.CREATED)
                .build();
    }

    public static GitHubLiveMigrationListMigration liveMigrationListMigration() {
        return GitHubLiveMigrationListMigrationBuilder.builder()
                .migrationId("migration_id")
                .status("status")
                .sourceOrganizationLogin("source_organization_login")
                .targetOrganizationLogin("target_organization_login")
                .sourceRepositoryName("source_repository_name")
                .targetRepositoryName("target_repository_name")
                .targetVisibility("target_visibility")
                .targetApiEndpoint("target_api_endpoint")
                .targetMigrationId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .repositories(List.of(liveMigrationListMigrationRepository()))
                .build();
    }

    public static GitHubLiveMigrationListMigrationRepository liveMigrationListMigrationRepository() {
        return GitHubLiveMigrationListMigrationRepositoryBuilder.builder()
                .sourceRepositoryUrl("source_repository_url")
                .targetRepositoryUrl("target_repository_url")
                .status("status")
                .build();
    }

    public static GitHubLiveMigrationRevertCutoverResult liveMigrationRevertCutoverResult() {
        return GitHubLiveMigrationRevertCutoverResultBuilder.builder()
                .success(true)
                .unarchivedSourceRepository(true)
                .inProgressCutoverTerminated(true)
                .inProgressMigrationTerminated(true)
                .build();
    }

    public static GitHubManageApplyUpgradePayload manageApplyUpgradePayload() {
        return GitHubManageApplyUpgradePayloadBuilder.builder()
                .upgradePackageFile("upgrade_package_file")
                .version("version")
                .targetPartition("target_partition")
                .phase(GitHubManageApplyUpgradePayloadPhase.PRE_UPGRADE)
                .skipReboot(true)
                .uuid("uuid")
                .build();
    }

    public static GitHubManageApplyUpgradeResult manageApplyUpgradeResult() {
        return GitHubManageApplyUpgradeResultBuilder.builder()
                .hostname("hostname")
                .uuid("uuid")
                .message("message")
                .error("error")
                .build();
    }

    public static GitHubManageClusterStatus manageClusterStatus() {
        return GitHubManageClusterStatusBuilder.builder()
                .status(GitHubManageClusterStatusIndicator.UNKNOWN)
                .nodes(List.of(manageClusterStatusNode()))
                .build();
    }

    public static GitHubManageClusterStatusNode manageClusterStatusNode() {
        return GitHubManageClusterStatusNodeBuilder.builder()
                .hostname("hostname")
                .status(GitHubManageClusterStatusIndicator.UNKNOWN)
                .services(List.of(manageClusterStatusNodeService()))
                .build();
    }

    public static GitHubManageClusterStatusNodeService manageClusterStatusNodeService() {
        return GitHubManageClusterStatusNodeServiceBuilder.builder()
                .status(GitHubManageClusterStatusIndicator.UNKNOWN)
                .name("name")
                .details("details")
                .build();
    }

    public static GitHubManageConfigApplyEvents manageConfigApplyEvents() {
        return GitHubManageConfigApplyEventsBuilder.builder()
                .nodes(List.of(manageConfigApplyEventsNode()))
                .build();
    }

    public static GitHubManageConfigApplyEventsNode manageConfigApplyEventsNode() {
        return GitHubManageConfigApplyEventsNodeBuilder.builder()
                .node("node")
                .lastRequestId("last_request_id")
                .events(List.of(manageConfigApplyEventsNodeEvent()))
                .build();
    }

    public static GitHubManageConfigApplyEventsNodeEvent manageConfigApplyEventsNodeEvent() {
        return GitHubManageConfigApplyEventsNodeEventBuilder.builder()
                .timestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .severityText("severity_text")
                .body("body")
                .eventName("event_name")
                .topology("topology")
                .hostname("hostname")
                .configRunId("config_run_id")
                .traceId("trace_id")
                .spanId("span_id")
                .spanParentId("span_parent_id")
                .spanDepth(1)
                .build();
    }

    public static GitHubManageConfigApplyStatus manageConfigApplyStatus() {
        return GitHubManageConfigApplyStatusBuilder.builder()
                .running(true)
                .successful(true)
                .nodes(List.of(manageConfigApplyStatusNode()))
                .build();
    }

    public static GitHubManageConfigApplyStatusNode manageConfigApplyStatusNode() {
        return GitHubManageConfigApplyStatusNodeBuilder.builder()
                .runId("run_id")
                .hostname("hostname")
                .running(true)
                .successful(true)
                .build();
    }

    public static GitHubManageConfigNodes manageConfigNodes() {
        return GitHubManageConfigNodesBuilder.builder()
                .topology(GitHubManageClusterTopology.SINGLE_NODE)
                .nodes(List.of(manageConfigNodesNode()))
                .build();
    }

    public static GitHubManageConfigNodesNode manageConfigNodesNode() {
        return GitHubManageConfigNodesNodeBuilder.builder()
                .hostname("hostname")
                .uuid("uuid")
                .replica(true)
                .clusterRoles(List.of(GitHubManageClusterRole.BLANK))
                .build();
    }

    public static GitHubManageDeleteSshPayload manageDeleteSshPayload() {
        return GitHubManageDeleteSshPayloadBuilder.builder().key("key").build();
    }

    public static GitHubManageDeleteSshResult manageDeleteSshResult() {
        return GitHubManageDeleteSshResultBuilder.builder()
                .hostname("hostname")
                .uuid("uuid")
                .message("message")
                .error("error")
                .build();
    }

    public static GitHubManageDownloadUpgradeNodeResult manageDownloadUpgradeNodeResult() {
        return GitHubManageDownloadUpgradeNodeResultBuilder.builder()
                .hostname("hostname")
                .uuid("uuid")
                .downloadId("download_id")
                .message("message")
                .error("error")
                .build();
    }

    public static GitHubManageDownloadUpgradeOrchestration manageDownloadUpgradeOrchestration() {
        return GitHubManageDownloadUpgradeOrchestrationBuilder.builder()
                .message("download orchestration started")
                .downloadId("7bba0103-31f4-48ea-9d4d-d7a2a700fe9f")
                .maxParallel(1)
                .totalNodes(1)
                .build();
    }

    public static GitHubManageDownloadUpgradePayload manageDownloadUpgradePayload() {
        return GitHubManageDownloadUpgradePayloadBuilder.builder()
                .version("3.22.1")
                .force(true)
                .uuids(List.of("uuid"))
                .maxParallel(1)
                .nodeTimeout("1h")
                .maxAttempts(1)
                .build();
    }

    public static GitHubManageLicenseCheck manageLicenseCheck() {
        return GitHubManageLicenseCheckBuilder.builder()
                .status(GitHubManageLicenseCheckStatus.VALID)
                .build();
    }

    public static GitHubManageLicenseInfo manageLicenseInfo() {
        return GitHubManageLicenseInfoBuilder.builder()
                .advancedSecurityEnabled(true)
                .advancedSecuritySeats(1)
                .clusterSupport(true)
                .company("company")
                .croquetSupport(true)
                .customTerms(true)
                .evaluation(true)
                .expireAt(Instant.parse("2026-01-01T00:00:00Z"))
                .insightsEnabled(true)
                .insightsExpireAt(Instant.parse("2026-01-01T00:00:00Z"))
                .learningLabEvaluationExpires(Instant.parse("2026-01-01T00:00:00Z"))
                .learningLabSeats(1)
                .perpetual(true)
                .referenceNumber("referenceNumber")
                .seats(1)
                .sshAllowed(true)
                .supportKey("supportKey")
                .unlimitedSeating(true)
                .build();
    }

    public static GitHubManageMaintenanceStatus manageMaintenanceStatus() {
        return GitHubManageMaintenanceStatusBuilder.builder()
                .hostname("hostname")
                .uuid("uuid")
                .status(GitHubManageMaintenanceStatusStatus.ON)
                .scheduledTime(Instant.parse("2026-01-01T00:00:00Z"))
                .connectionServices(List.of(manageMaintenanceStatusConnectionService()))
                .canUnsetMaintenance(true)
                .ipExceptionList(List.of("ip_exception_list"))
                .maintenanceModeMessage("maintenance_mode_message")
                .build();
    }

    public static GitHubManageMaintenanceStatusConnectionService manageMaintenanceStatusConnectionService() {
        return GitHubManageMaintenanceStatusConnectionServiceBuilder.builder()
                .name("name")
                .number(1)
                .build();
    }

    public static GitHubManageReplicationStatus manageReplicationStatus() {
        return GitHubManageReplicationStatusBuilder.builder()
                .status(GitHubManageReplicationStatusIndicator.UNKNOWN)
                .nodes(List.of(manageReplicationStatusNode()))
                .build();
    }

    public static GitHubManageReplicationStatusNode manageReplicationStatusNode() {
        return GitHubManageReplicationStatusNodeBuilder.builder()
                .hostname("hostname")
                .status(GitHubManageReplicationStatusIndicator.UNKNOWN)
                .services(List.of(manageReplicationStatusNodeService()))
                .build();
    }

    public static GitHubManageReplicationStatusNodeService manageReplicationStatusNodeService() {
        return GitHubManageReplicationStatusNodeServiceBuilder.builder()
                .status(GitHubManageReplicationStatusIndicator.UNKNOWN)
                .name("name")
                .details("details")
                .build();
    }

    public static GitHubManageRunConfigApplyPayload manageRunConfigApplyPayload() {
        return GitHubManageRunConfigApplyPayloadBuilder.builder()
                .runId("run_id")
                .build();
    }

    public static GitHubManageRunConfigApplyResult manageRunConfigApplyResult() {
        return GitHubManageRunConfigApplyResultBuilder.builder().runId("run_id").build();
    }

    public static GitHubManageSetMaintenancePayload manageSetMaintenancePayload() {
        return GitHubManageSetMaintenancePayloadBuilder.builder()
                .enabled(true)
                .uuid("uuid")
                .when(Instant.parse("2026-01-01T00:00:00Z"))
                .ipExceptionList(List.of("ip_exception_list"))
                .maintenanceModeMessage("maintenance_mode_message")
                .build();
    }

    public static GitHubManageSetMaintenanceResult manageSetMaintenanceResult() {
        return GitHubManageSetMaintenanceResultBuilder.builder()
                .hostname("hostname")
                .uuid("uuid")
                .message("message")
                .error("error")
                .build();
    }

    public static GitHubManageSetSshPayload manageSetSshPayload() {
        return GitHubManageSetSshPayloadBuilder.builder().key("key").build();
    }

    public static GitHubManageSetSshResult manageSetSshResult() {
        return GitHubManageSetSshResultBuilder.builder()
                .hostname("hostname")
                .uuid("uuid")
                .message("message")
                .error("error")
                .modified(true)
                .build();
    }

    public static GitHubManageSettings manageSettings() {
        return GitHubManageSettingsBuilder.builder()
                .privateMode(true)
                .publicPages(true)
                .subdomainIsolation(true)
                .signupEnabled(true)
                .githubHostname("github_hostname")
                .identiconsHost("identicons_host")
                .httpProxy("http_proxy")
                .authMode("auth_mode")
                .expireSessions(true)
                .adminPassword("admin_password")
                .configurationId(3_000_000_000L)
                .configurationRunCount(1)
                .avatar(manageSettingsAvatar())
                .customer(manageSettingsCustomer())
                .license(manageSettingsLicense())
                .githubSsl(manageSettingsGithubSsl())
                .ldap(manageSettingsLdap())
                .cas(manageSettingsCas())
                .saml(manageSettingsSaml())
                .githubOauth(manageSettingsGithubOauth())
                .smtp(manageSettingsSmtp())
                .ntp(manageSettingsNtp())
                .timezone("timezone")
                .snmp(manageSettingsSnmp())
                .syslog(manageSettingsSyslog())
                .assets("assets")
                .pages(manageSettingsPages())
                .collectd(manageSettingsCollectd())
                .mapping(manageSettingsMapping())
                .loadBalancer("load_balancer")
                .prometheus(manageSettingsPrometheus())
                .build();
    }

    public static GitHubManageSettingsAvatar manageSettingsAvatar() {
        return GitHubManageSettingsAvatarBuilder.builder()
                .enabled(true)
                .uri("uri")
                .build();
    }

    public static GitHubManageSettingsCas manageSettingsCas() {
        return GitHubManageSettingsCasBuilder.builder().url("url").build();
    }

    public static GitHubManageSettingsCollectd manageSettingsCollectd() {
        return GitHubManageSettingsCollectdBuilder.builder()
                .enabled(true)
                .server("server")
                .port(1)
                .encryption("encryption")
                .username("username")
                .password("password")
                .build();
    }

    public static GitHubManageSettingsCustomer manageSettingsCustomer() {
        return GitHubManageSettingsCustomerBuilder.builder()
                .name("name")
                .email("email")
                .uuid("uuid")
                .secretKeyData("secret_key_data")
                .publicKeyData("public_key_data")
                .build();
    }

    public static GitHubManageSettingsGithubOauth manageSettingsGithubOauth() {
        return GitHubManageSettingsGithubOauthBuilder.builder()
                .clientId("client_id")
                .clientSecret("client_secret")
                .organizationName("organization_name")
                .organizationTeam("organization_team")
                .build();
    }

    public static GitHubManageSettingsGithubSsl manageSettingsGithubSsl() {
        return GitHubManageSettingsGithubSslBuilder.builder()
                .enabled(true)
                .cert("cert")
                .key("key")
                .build();
    }

    public static GitHubManageSettingsLdap manageSettingsLdap() {
        return GitHubManageSettingsLdapBuilder.builder()
                .host("host")
                .port(1)
                .base(List.of("base"))
                .uid("uid")
                .bindDn("bind_dn")
                .password("password")
                .method("method")
                .searchStrategy("search_strategy")
                .userGroups(List.of("user_group"))
                .adminGroup("admin_group")
                .virtualAttributeEnabled(true)
                .recursiveGroupSearch(true)
                .posixSupport(true)
                .userSyncEmails(true)
                .userSyncKeys(true)
                .userSyncInterval(1)
                .teamSyncInterval(1)
                .syncEnabled(true)
                .reconciliation(manageSettingsLdapReconciliation())
                .profile(manageSettingsLdapProfile())
                .build();
    }

    public static GitHubManageSettingsLdapProfile manageSettingsLdapProfile() {
        return GitHubManageSettingsLdapProfileBuilder.builder()
                .uid("uid")
                .name("name")
                .mail("mail")
                .key("key")
                .build();
    }

    public static GitHubManageSettingsLdapReconciliation manageSettingsLdapReconciliation() {
        return GitHubManageSettingsLdapReconciliationBuilder.builder()
                .user("user")
                .org("org")
                .build();
    }

    public static GitHubManageSettingsLicense manageSettingsLicense() {
        return GitHubManageSettingsLicenseBuilder.builder()
                .seats(1)
                .evaluation(true)
                .perpetual(true)
                .unlimitedSeating(true)
                .supportKey("support_key")
                .sshAllowed(true)
                .clusterSupport(true)
                .expireAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubManageSettingsMapping manageSettingsMapping() {
        return GitHubManageSettingsMappingBuilder.builder()
                .enabled(true)
                .tileserver("tileserver")
                .basemap("basemap")
                .token("token")
                .build();
    }

    public static GitHubManageSettingsNtp manageSettingsNtp() {
        return GitHubManageSettingsNtpBuilder.builder()
                .primaryServer("primary_server")
                .secondaryServer("secondary_server")
                .build();
    }

    public static GitHubManageSettingsPages manageSettingsPages() {
        return GitHubManageSettingsPagesBuilder.builder().enabled(true).build();
    }

    public static GitHubManageSettingsPrometheus manageSettingsPrometheus() {
        return GitHubManageSettingsPrometheusBuilder.builder()
                .enabled(true)
                .trustedIps("trusted_ips")
                .build();
    }

    public static GitHubManageSettingsSaml manageSettingsSaml() {
        return GitHubManageSettingsSamlBuilder.builder()
                .ssoUrl("sso_url")
                .certificate("certificate")
                .certificatePath("certificate_path")
                .issuer("issuer")
                .idpInitiatedSso(true)
                .disableAdminDemote(true)
                .build();
    }

    public static GitHubManageSettingsSmtp manageSettingsSmtp() {
        return GitHubManageSettingsSmtpBuilder.builder()
                .enabled(true)
                .address("address")
                .authentication("authentication")
                .port("port")
                .domain("domain")
                .username("username")
                .userName("user_name")
                .enableStarttlsAuto(true)
                .password("password")
                .discardToNoreplyAddress(true)
                .supportAddress("support_address")
                .supportAddressType("support_address_type")
                .noreplyAddress("noreply_address")
                .build();
    }

    public static GitHubManageSettingsSnmp manageSettingsSnmp() {
        return GitHubManageSettingsSnmpBuilder.builder()
                .enabled(true)
                .community("community")
                .build();
    }

    public static GitHubManageSettingsSyslog manageSettingsSyslog() {
        return GitHubManageSettingsSyslogBuilder.builder()
                .enabled(true)
                .server("server")
                .protocolName("protocol_name")
                .build();
    }

    public static GitHubManageSshKey manageSshKey() {
        return GitHubManageSshKeyBuilder.builder()
                .key("key")
                .fingerprint("fingerprint")
                .build();
    }

    public static GitHubManageSystemRequirements manageSystemRequirements() {
        return GitHubManageSystemRequirementsBuilder.builder()
                .status(GitHubManageChecksResultIndicator.OK)
                .nodes(List.of(manageSystemRequirementsNode()))
                .build();
    }

    public static GitHubManageSystemRequirementsNode manageSystemRequirementsNode() {
        return GitHubManageSystemRequirementsNodeBuilder.builder()
                .hostname("hostname")
                .status(GitHubManageChecksResultIndicator.OK)
                .rolesStatus(List.of(manageSystemRequirementsNodeRolesStatus()))
                .build();
    }

    public static GitHubManageSystemRequirementsNodeRolesStatus manageSystemRequirementsNodeRolesStatus() {
        return GitHubManageSystemRequirementsNodeRolesStatusBuilder.builder()
                .status(GitHubManageChecksResultIndicator.OK)
                .role("role")
                .build();
    }

    public static GitHubManageUpgradeDownloadStatus manageUpgradeDownloadStatus() {
        return GitHubManageUpgradeDownloadStatusBuilder.builder()
                .downloadId("download_id")
                .packageName("package_name")
                .status(GitHubManageUpgradeDownloadStatusStatus.NOT_STARTED)
                .errorMessage("error_message")
                .nodes(List.of(manageUpgradeDownloadStatusNode()))
                .orchestration(manageUpgradeDownloadStatusOrchestration())
                .build();
    }

    public static GitHubManageUpgradeDownloadStatusNode manageUpgradeDownloadStatusNode() {
        return GitHubManageUpgradeDownloadStatusNodeBuilder.builder()
                .hostname("hostname")
                .uuid("uuid")
                .downloadId("download_id")
                .packageName("package_name")
                .status(GitHubManageUpgradeDownloadStatusNodeStatus.NOT_STARTED)
                .progress("progress")
                .error("error")
                .build();
    }

    public static GitHubManageUpgradeDownloadStatusOrchestration manageUpgradeDownloadStatusOrchestration() {
        return GitHubManageUpgradeDownloadStatusOrchestrationBuilder.builder()
                .phase(GitHubManageUpgradeDownloadStatusOrchestrationPhase.RUNNING)
                .errorMessage("error_message")
                .maxParallel(1)
                .queued(1)
                .inFlight(1)
                .completed(1)
                .failed(1)
                .total(1)
                .build();
    }

    public static GitHubManageUpgradeStatus manageUpgradeStatus() {
        return GitHubManageUpgradeStatusBuilder.builder()
                .hostname("hostname")
                .uuid("uuid")
                .releaseVersion("release_version")
                .releaseSha("release_sha")
                .status(GitHubManageUpgradeStatusStatus.NOT_STARTED)
                .preUpgradeStatus(GitHubManageUpgradeStatusPreUpgradeStatus.NOT_STARTED)
                .upgradeLastCompletedStep("upgrade_last_completed_step")
                .isRunning(true)
                .failed(true)
                .steps(List.of(manageUpgradeStatusStep()))
                .messages(List.of("message"))
                .error("error")
                .build();
    }

    public static GitHubManageUpgradeStatusStep manageUpgradeStatusStep() {
        return GitHubManageUpgradeStatusStepBuilder.builder()
                .phase("phase")
                .step("step")
                .status("status")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .endedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .error("error")
                .build();
    }

    public static GitHubManageVersion manageVersion() {
        return GitHubManageVersionBuilder.builder()
                .hostname("hostname")
                .version(manageVersionVersion())
                .build();
    }

    public static GitHubManageVersionVersion manageVersionVersion() {
        return GitHubManageVersionVersionBuilder.builder()
                .version("0.00.0")
                .platform(GitHubManageVersionVersionPlatform.AMI)
                .buildId("00000000")
                .buildDate(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubMeta meta() {
        return GitHubMetaBuilder.builder()
                .resourceType(GitHubMetaResourceType.USER)
                .created(Instant.parse("2026-01-01T00:00:00Z"))
                .lastModified(Instant.parse("2026-01-01T00:00:00Z"))
                .location("location")
                .build();
    }

    public static GitHubOrgPreReceiveHook orgPreReceiveHook() {
        return GitHubOrgPreReceiveHookBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .enforcement("enforcement")
                .configurationUrl("configuration_url")
                .allowDownstreamConfiguration(true)
                .build();
    }

    public static GitHubOrganizationCustomProperty organizationCustomProperty() {
        return GitHubOrganizationCustomPropertyBuilder.builder()
                .propertyName("property_name")
                .url("url")
                .sourceType(GitHubCustomPropertyBaseSourceType.ORGANIZATION)
                .valueType(GitHubCustomPropertyBaseValueType.STRING)
                .required(true)
                .defaultValue(OptionalNull.of(GitHubCustomPropertyDefaultValue.of("text")))
                .description(OptionalNull.of("description"))
                .allowedValues(OptionalNull.of(List.of("allowed_value")))
                .valuesEditableBy(OptionalNull.of(GitHubOrganizationCustomPropertyValuesEditableBy.ENTERPRISE_ACTORS))
                .build();
    }

    public static GitHubOrganizationCustomPropertyPayload organizationCustomPropertyPayload() {
        return GitHubOrganizationCustomPropertyPayloadBuilder.builder()
                .valueType(GitHubOrganizationCustomPropertyPayloadValueType.STRING)
                .required(true)
                .defaultValue(OptionalNull.of(GitHubCustomPropertyDefaultValue.of("text")))
                .description(OptionalNull.of("description"))
                .allowedValues(OptionalNull.of(List.of("allowed_value")))
                .valuesEditableBy(
                        OptionalNull.of(GitHubOrganizationCustomPropertyPayloadValuesEditableBy.ENTERPRISE_ACTORS))
                .build();
    }

    public static GitHubOsvVulnerability osvVulnerability() {
        return GitHubOsvVulnerabilityBuilder.builder()
                .id("MVS-2026-001")
                .schemaVersion("1.4.0")
                .summary("Example vulnerability summary")
                .details("details")
                .aliases(List.of("alias"))
                .severity(List.of(osvVulnerabilitySeverity()))
                .affected(List.of(osvVulnerabilityAffected()))
                .references(List.of(osvVulnerabilityReference()))
                .published(Instant.parse("2026-01-01T00:00:00Z"))
                .modified(Instant.parse("2026-01-01T00:00:00Z"))
                .withdrawn(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubOsvVulnerabilityAffected osvVulnerabilityAffected() {
        return GitHubOsvVulnerabilityAffectedBuilder.builder()
                .packageValue(osvVulnerabilityAffectedPackage())
                .ranges(List.of(osvVulnerabilityAffectedRange()))
                .build();
    }

    public static GitHubOsvVulnerabilityAffectedPackage osvVulnerabilityAffectedPackage() {
        return GitHubOsvVulnerabilityAffectedPackageBuilder.builder()
                .ecosystem("ecosystem")
                .name("name")
                .build();
    }

    public static GitHubOsvVulnerabilityAffectedRange osvVulnerabilityAffectedRange() {
        return GitHubOsvVulnerabilityAffectedRangeBuilder.builder()
                .type("type")
                .events(List.of(osvVulnerabilityAffectedRangeEvent()))
                .build();
    }

    public static GitHubOsvVulnerabilityAffectedRangeEvent osvVulnerabilityAffectedRangeEvent() {
        return GitHubOsvVulnerabilityAffectedRangeEventBuilder.builder()
                .introduced("introduced")
                .fixed("fixed")
                .lastAffected("last_affected")
                .limit("limit")
                .build();
    }

    public static GitHubOsvVulnerabilityReference osvVulnerabilityReference() {
        return GitHubOsvVulnerabilityReferenceBuilder.builder()
                .type("type")
                .url("url")
                .build();
    }

    public static GitHubOsvVulnerabilitySeverity osvVulnerabilitySeverity() {
        return GitHubOsvVulnerabilitySeverityBuilder.builder()
                .type("type")
                .score("score")
                .build();
    }

    public static GitHubPatchSchema patchSchema() {
        return GitHubPatchSchemaBuilder.builder()
                .operations(List.of(patchSchemaOperation()))
                .schemas(List.of(GitHubPatchOpSchemaUrn.PATCH_OP))
                .build();
    }

    public static GitHubPatchSchemaOperation patchSchemaOperation() {
        return GitHubPatchSchemaOperationBuilder.builder()
                .op(GitHubPatchSchemaOperationOp.ADD)
                .path("path")
                .value("value")
                .build();
    }

    public static GitHubPatchSecurityAnalysisSettingsForEnterprisePayload
            patchSecurityAnalysisSettingsForEnterprisePayload() {
        return GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder.builder()
                .advancedSecurityEnabledForNewRepositories(true)
                .advancedSecurityEnabledNewUserNamespaceRepos(true)
                .dependabotAlertsEnabledForNewRepositories(true)
                .secretScanningEnabledForNewRepositories(true)
                .secretScanningPushProtectionEnabledForNewRepositories(true)
                .secretScanningPushProtectionCustomLink(OptionalNull.of("secret_scanning_push_protection_custom_link"))
                .secretScanningNonProviderPatternsEnabledForNewRepositories(OptionalNull.of(true))
                .build();
    }

    public static GitHubPreReceiveEnvironment preReceiveEnvironment() {
        return GitHubPreReceiveEnvironmentBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .imageUrl("image_url")
                .url("url")
                .htmlUrl("html_url")
                .defaultEnvironment(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .hooksCount(1)
                .download(preReceiveEnvironmentDownload())
                .build();
    }

    public static GitHubPreReceiveEnvironmentDownload preReceiveEnvironmentDownload() {
        return GitHubPreReceiveEnvironmentDownloadBuilder.builder()
                .url("url")
                .state("state")
                .downloadedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .message("message")
                .build();
    }

    public static GitHubPreReceiveEnvironmentDownloadStatus preReceiveEnvironmentDownloadStatus() {
        return GitHubPreReceiveEnvironmentDownloadStatusBuilder.builder()
                .url("url")
                .state("state")
                .downloadedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .message("message")
                .build();
    }

    public static GitHubPreReceiveHook preReceiveHook() {
        return GitHubPreReceiveHookBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .enforcement("enforcement")
                .script("script")
                .scriptRepository(preReceiveHookScriptRepository())
                .environment(preReceiveHookEnvironment())
                .allowDownstreamConfiguration(true)
                .build();
    }

    public static GitHubPreReceiveHookEnvironment preReceiveHookEnvironment() {
        return GitHubPreReceiveHookEnvironmentBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .imageUrl("image_url")
                .url("url")
                .htmlUrl("html_url")
                .defaultEnvironment(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .hooksCount(1)
                .download(preReceiveHookEnvironmentDownload())
                .build();
    }

    public static GitHubPreReceiveHookEnvironmentDownload preReceiveHookEnvironmentDownload() {
        return GitHubPreReceiveHookEnvironmentDownloadBuilder.builder()
                .url("url")
                .state("state")
                .downloadedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .message("message")
                .build();
    }

    public static GitHubPreReceiveHookScriptRepository preReceiveHookScriptRepository() {
        return GitHubPreReceiveHookScriptRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .fullName("full_name")
                .url("url")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubPublicKeyFull publicKeyFull() {
        return GitHubPublicKeyFullBuilder.builder()
                .id(3_000_000_000L)
                .key("key")
                .userId(3_000_000_000L)
                .repositoryId(3_000_000_000L)
                .url("url")
                .title("title")
                .readOnly(true)
                .verified(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .addedBy("added_by")
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .enabled(true)
                .build();
    }

    public static GitHubRemoveRepositoryAccessPayload removeRepositoryAccessPayload() {
        return GitHubRemoveRepositoryAccessPayloadBuilder.builder()
                .repositories(List.of("repository"))
                .build();
    }

    public static GitHubRepositoryPreReceiveHook repositoryPreReceiveHook() {
        return GitHubRepositoryPreReceiveHookBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .enforcement("enforcement")
                .configurationUrl("configuration_url")
                .build();
    }

    public static GitHubRevokeAllCredentialAuthorizationsPayload revokeAllCredentialAuthorizationsPayload() {
        return GitHubRevokeAllCredentialAuthorizationsPayloadBuilder.builder()
                .revokeCredentials(true)
                .build();
    }

    public static GitHubRevokeAllCredentialAuthorizationsResponse revokeAllCredentialAuthorizationsResponse() {
        return GitHubRevokeAllCredentialAuthorizationsResponseBuilder.builder()
                .message("message")
                .warning("warning")
                .build();
    }

    public static GitHubRevokeCredentialAuthorizationsForUserPayload revokeCredentialAuthorizationsForUserPayload() {
        return GitHubRevokeCredentialAuthorizationsForUserPayloadBuilder.builder()
                .revokeCredentials(true)
                .build();
    }

    public static GitHubRevokeCredentialAuthorizationsForUserResponse revokeCredentialAuthorizationsForUserResponse() {
        return GitHubRevokeCredentialAuthorizationsForUserResponseBuilder.builder()
                .message("message")
                .warning("warning")
                .build();
    }

    public static GitHubRevokeCredentialTypeForEnterprisePayload revokeCredentialTypeForEnterprisePayload() {
        return GitHubRevokeCredentialTypeForEnterprisePayloadBuilder.builder()
                .credentialType(GitHubRevokeCredentialTypeForEnterpriseCredentialType.CLASSIC_PAT)
                .revokeCredentials(true)
                .build();
    }

    public static GitHubRevokeCredentialTypeForEnterpriseResponse revokeCredentialTypeForEnterpriseResponse() {
        return GitHubRevokeCredentialTypeForEnterpriseResponseBuilder.builder()
                .message("message")
                .warning("warning")
                .build();
    }

    public static GitHubRevokeCredentialTypeForUserPayload revokeCredentialTypeForUserPayload() {
        return GitHubRevokeCredentialTypeForUserPayloadBuilder.builder()
                .credentialType(GitHubRevokeCredentialTypeForUserCredentialType.CLASSIC_PAT)
                .revokeCredentials(true)
                .build();
    }

    public static GitHubRevokeCredentialTypeForUserResponse revokeCredentialTypeForUserResponse() {
        return GitHubRevokeCredentialTypeForUserResponseBuilder.builder()
                .message("message")
                .warning("warning")
                .build();
    }

    public static GitHubRevokeDelegatedCredentialAuthorizationsFilter revokeDelegatedCredentialAuthorizationsFilter() {
        return GitHubRevokeDelegatedCredentialAuthorizationsFilterBuilder.builder()
                .integrationId(3_000_000_000L)
                .build();
    }

    public static GitHubRevokeDelegatedCredentialAuthorizationsResponse
            revokeDelegatedCredentialAuthorizationsResponse() {
        return GitHubRevokeDelegatedCredentialAuthorizationsResponseBuilder.builder()
                .message("message")
                .build();
    }

    public static GitHubScimEnterpriseGroup scimEnterpriseGroup() {
        return GitHubScimEnterpriseGroupBuilder.builder()
                .schemas(List.of(GitHubScimEnterpriseGroupSchemaUrn.GROUP))
                .externalId("8aa1a0c0-c4c3-4bc0-b4a5-2ef676900159")
                .displayName("Engineering")
                .members(List.of(scimEnterpriseGroupMember()))
                .build();
    }

    public static GitHubScimEnterpriseGroupList scimEnterpriseGroupList() {
        return GitHubScimEnterpriseGroupListBuilder.builder()
                .schemas(List.of(GitHubScimEnterpriseGroupListSchemaUrn.LIST_RESPONSE))
                .totalResults(1)
                .resources(List.of(scimEnterpriseGroupResponse()))
                .startIndex(1)
                .itemsPerPage(1)
                .build();
    }

    public static GitHubScimEnterpriseGroupMember scimEnterpriseGroupMember() {
        return GitHubScimEnterpriseGroupMemberBuilder.builder()
                .value("23a35c27-23d3-4c03-b4c5-6443c09e7173")
                .displayName("Monalisa Octocat")
                .build();
    }

    public static GitHubScimEnterpriseGroupResponse scimEnterpriseGroupResponse() {
        return GitHubScimEnterpriseGroupResponseBuilder.builder()
                .schemas(List.of(GitHubGroupResponseSchemaUrn.GROUP))
                .externalId("8aa1a0c0-c4c3-4bc0-b4a5-2ef676900159")
                .displayName("Engineering")
                .members(List.of(groupResponseMember()))
                .id("7fce0092-d52e-4f76-b727-3955bd72c939")
                .meta(meta())
                .build();
    }

    public static GitHubScimEnterpriseUser scimEnterpriseUser() {
        return GitHubScimEnterpriseUserBuilder.builder()
                .schemas(List.of(GitHubScimEnterpriseUserSchemaUrn.USER))
                .externalId("E012345")
                .active(true)
                .userName("E012345")
                .name(userName())
                .displayName("Mona Lisa")
                .emails(List.of(userEmail()))
                .roles(List.of(userRole()))
                .build();
    }

    public static GitHubScimEnterpriseUserGroup scimEnterpriseUserGroup() {
        return GitHubScimEnterpriseUserGroupBuilder.builder()
                .value("value")
                .ref("$ref")
                .display("display")
                .build();
    }

    public static GitHubScimEnterpriseUserList scimEnterpriseUserList() {
        return GitHubScimEnterpriseUserListBuilder.builder()
                .schemas(List.of(GitHubScimEnterpriseUserListSchemaUrn.LIST_RESPONSE))
                .totalResults(1)
                .resources(List.of(scimEnterpriseUserResponse()))
                .startIndex(1)
                .itemsPerPage(1)
                .build();
    }

    public static GitHubScimEnterpriseUserResponse scimEnterpriseUserResponse() {
        return GitHubScimEnterpriseUserResponseBuilder.builder()
                .schemas(List.of(GitHubUserResponseSchemaUrn.USER))
                .externalId("E012345")
                .active(true)
                .userName("E012345")
                .name(userNameResponse())
                .displayName("Mona Lisa")
                .emails(List.of(userEmailResponse()))
                .roles(List.of(userRole()))
                .id("7fce0092-d52e-4f76-b727-3955bd72c939")
                .groups(List.of(scimEnterpriseUserGroup()))
                .meta(meta())
                .build();
    }

    public static GitHubServerStatistics serverStatistics() {
        return GitHubServerStatisticsBuilder.builder()
                .serverId("server_id")
                .collectionDate(Instant.parse("2026-01-01T00:00:00Z"))
                .schemaVersion("schema_version")
                .ghesVersion("ghes_version")
                .hostName("host_name")
                .githubConnect(serverStatisticsGithubConnect())
                .gheStats(serverStatisticsGheStats())
                .dormantUsers(serverStatisticsDormantUsers())
                .actionsStats(serverStatisticsActions())
                .packagesStats(serverStatisticsPackages())
                .build();
    }

    public static GitHubServerStatisticsActions serverStatisticsActions() {
        return GitHubServerStatisticsActionsBuilder.builder()
                .numberOfReposUsingActions(1)
                .percentageOfReposUsingActions("percentage_of_repos_using_actions")
                .build();
    }

    public static GitHubServerStatisticsDormantUsers serverStatisticsDormantUsers() {
        return GitHubServerStatisticsDormantUsersBuilder.builder()
                .totalDormantUsers(1)
                .dormancyThreshold("dormancy_threshold")
                .build();
    }

    public static GitHubServerStatisticsGheStats serverStatisticsGheStats() {
        return GitHubServerStatisticsGheStatsBuilder.builder()
                .comments(serverStatisticsGheStatsComments())
                .gists(serverStatisticsGheStatsGists())
                .hooks(serverStatisticsGheStatsHooks())
                .issues(serverStatisticsGheStatsIssues())
                .milestones(serverStatisticsGheStatsMilestones())
                .orgs(serverStatisticsGheStatsOrgs())
                .pages(serverStatisticsGheStatsPages())
                .pulls(serverStatisticsGheStatsPulls())
                .repos(serverStatisticsGheStatsRepos())
                .users(serverStatisticsGheStatsUsers())
                .build();
    }

    public static GitHubServerStatisticsGheStatsComments serverStatisticsGheStatsComments() {
        return GitHubServerStatisticsGheStatsCommentsBuilder.builder()
                .totalCommitComments(1)
                .totalGistComments(1)
                .totalIssueComments(1)
                .totalPullRequestComments(1)
                .build();
    }

    public static GitHubServerStatisticsGheStatsGists serverStatisticsGheStatsGists() {
        return GitHubServerStatisticsGheStatsGistsBuilder.builder()
                .totalGists(1)
                .privateGists(1)
                .publicGists(1)
                .build();
    }

    public static GitHubServerStatisticsGheStatsHooks serverStatisticsGheStatsHooks() {
        return GitHubServerStatisticsGheStatsHooksBuilder.builder()
                .totalHooks(1)
                .activeHooks(1)
                .inactiveHooks(1)
                .build();
    }

    public static GitHubServerStatisticsGheStatsIssues serverStatisticsGheStatsIssues() {
        return GitHubServerStatisticsGheStatsIssuesBuilder.builder()
                .totalIssues(1)
                .openIssues(1)
                .closedIssues(1)
                .build();
    }

    public static GitHubServerStatisticsGheStatsMilestones serverStatisticsGheStatsMilestones() {
        return GitHubServerStatisticsGheStatsMilestonesBuilder.builder()
                .totalMilestones(1)
                .openMilestones(1)
                .closedMilestones(1)
                .build();
    }

    public static GitHubServerStatisticsGheStatsOrgs serverStatisticsGheStatsOrgs() {
        return GitHubServerStatisticsGheStatsOrgsBuilder.builder()
                .totalOrgs(1)
                .disabledOrgs(1)
                .totalTeams(1)
                .totalTeamMembers(1)
                .build();
    }

    public static GitHubServerStatisticsGheStatsPages serverStatisticsGheStatsPages() {
        return GitHubServerStatisticsGheStatsPagesBuilder.builder()
                .totalPages(1)
                .build();
    }

    public static GitHubServerStatisticsGheStatsPulls serverStatisticsGheStatsPulls() {
        return GitHubServerStatisticsGheStatsPullsBuilder.builder()
                .totalPulls(1)
                .mergedPulls(1)
                .mergeablePulls(1)
                .unmergeablePulls(1)
                .build();
    }

    public static GitHubServerStatisticsGheStatsRepos serverStatisticsGheStatsRepos() {
        return GitHubServerStatisticsGheStatsReposBuilder.builder()
                .totalRepos(1)
                .rootRepos(1)
                .forkRepos(1)
                .orgRepos(1)
                .totalPushes(1)
                .totalWikis(1)
                .build();
    }

    public static GitHubServerStatisticsGheStatsUsers serverStatisticsGheStatsUsers() {
        return GitHubServerStatisticsGheStatsUsersBuilder.builder()
                .totalUsers(1)
                .adminUsers(1)
                .suspendedUsers(1)
                .build();
    }

    public static GitHubServerStatisticsGithubConnect serverStatisticsGithubConnect() {
        return GitHubServerStatisticsGithubConnectBuilder.builder()
                .featuresEnabled(List.of("features_enabled"))
                .build();
    }

    public static GitHubServerStatisticsPackages serverStatisticsPackages() {
        return GitHubServerStatisticsPackagesBuilder.builder()
                .registryEnabled(true)
                .registryV2Enabled(true)
                .ecosystems(List.of(serverStatisticsPackagesEcosystem()))
                .build();
    }

    public static GitHubServerStatisticsPackagesEcosystem serverStatisticsPackagesEcosystem() {
        return GitHubServerStatisticsPackagesEcosystemBuilder.builder()
                .name(GitHubServerStatisticsPackagesEcosystemName.NPM)
                .enabled(GitHubServerStatisticsPackagesEcosystemEnabled.TRUE)
                .publishedPackagesCount(1)
                .privatePackagesCount(1)
                .publicPackagesCount(1)
                .internalPackagesCount(1)
                .userPackagesCount(1)
                .organizationPackagesCount(1)
                .dailyDownloadCount(1)
                .dailyUpdateCount(1)
                .dailyDeleteCount(1)
                .dailyCreateCount(1)
                .build();
    }

    public static GitHubSplunkConfig splunkConfig() {
        return GitHubSplunkConfigBuilder.builder()
                .domain("domain")
                .port(1)
                .keyId("key_id")
                .encryptedToken("encrypted_token")
                .sslVerify(true)
                .build();
    }

    public static GitHubSuspendUserPayload suspendUserPayload() {
        return GitHubSuspendUserPayloadBuilder.builder().reason("reason").build();
    }

    public static GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload
            syncEnterpriseInnersourceVulnerabilitiesPayload() {
        return GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder.builder()
                .vulnerabilities(List.of(osvVulnerability()))
                .build();
    }

    public static GitHubSyncLdapMappingForTeam syncLdapMappingForTeam() {
        return GitHubSyncLdapMappingForTeamBuilder.builder().status("status").build();
    }

    public static GitHubSyncLdapMappingForUser syncLdapMappingForUser() {
        return GitHubSyncLdapMappingForUserBuilder.builder().status("status").build();
    }

    public static GitHubUnsuspendUserPayload unsuspendUserPayload() {
        return GitHubUnsuspendUserPayloadBuilder.builder().reason("reason").build();
    }

    public static GitHubUpdateAuditLogStreamEmptyVendorSpecific updateAuditLogStreamEmptyVendorSpecific() {
        return GitHubUpdateAuditLogStreamEmptyVendorSpecificBuilder.builder().build();
    }

    public static GitHubUpdateAuditLogStreamPayload updateAuditLogStreamPayload() {
        return GitHubUpdateAuditLogStreamPayloadBuilder.builder()
                .enabled(true)
                .streamType(GitHubUpdateAuditLogStreamType.AZURE_BLOB_STORAGE)
                .vendorSpecific(azureBlobConfig())
                .build();
    }

    public static GitHubUpdateEnterpriseAppsModelPoliciesModel updateEnterpriseAppsModelPoliciesModel() {
        return GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder.builder()
                .modelName("model_name")
                .policyState(GitHubUpdateEnterpriseAppsModelPoliciesPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseAppsModelPoliciesPayload updateEnterpriseAppsModelPoliciesPayload() {
        return GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder.builder()
                .models(List.of(updateEnterpriseAppsModelPoliciesModel()))
                .build();
    }

    public static GitHubUpdateEnterpriseAppsModelPoliciesResponse updateEnterpriseAppsModelPoliciesResponse() {
        return GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder.builder()
                .models(List.of(updateEnterpriseAppsModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubUpdateEnterpriseAppsModelPoliciesResponseModel
            updateEnterpriseAppsModelPoliciesResponseModel() {
        return GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyState.ENABLED)
                .enterprisePolicyState(GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyState.ENABLED)
                .editable(true)
                .build();
    }

    public static GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailability
            updateEnterpriseFeaturePoliciesDefaultAvailability() {
        return GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder.builder()
                .policyState(GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseFeaturePoliciesPayload updateEnterpriseFeaturePoliciesPayload() {
        return GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder.builder()
                .defaultAvailability(updateEnterpriseFeaturePoliciesDefaultAvailability())
                .build();
    }

    public static GitHubUpdateEnterpriseFeaturePoliciesResponse updateEnterpriseFeaturePoliciesResponse() {
        return GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder.builder()
                .defaultAvailability(updateEnterpriseFeaturePoliciesResponseDefaultAvailability())
                .build();
    }

    public static GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailability
            updateEnterpriseFeaturePoliciesResponseDefaultAvailability() {
        return GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder.builder()
                .policyState(GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseFusionModelPoliciesModel updateEnterpriseFusionModelPoliciesModel() {
        return GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder.builder()
                .modelName("model_name")
                .policyState(GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseFusionModelPoliciesPayload updateEnterpriseFusionModelPoliciesPayload() {
        return GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder.builder()
                .models(List.of(updateEnterpriseFusionModelPoliciesModel()))
                .build();
    }

    public static GitHubUpdateEnterpriseFusionModelPoliciesResponse updateEnterpriseFusionModelPoliciesResponse() {
        return GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder.builder()
                .models(List.of(updateEnterpriseFusionModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubUpdateEnterpriseFusionModelPoliciesResponseModel
            updateEnterpriseFusionModelPoliciesResponseModel() {
        return GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyState.ENABLED)
                .enterprisePolicyState(
                        GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState.ENABLED)
                .editable(true)
                .requiredForCopilotFusionMax(true)
                .build();
    }

    public static GitHubUpdateEnterpriseModelPoliciesPayload updateEnterpriseModelPoliciesPayload() {
        return GitHubUpdateEnterpriseModelPoliciesPayloadBuilder.builder()
                .defaultAvailability(updateEnterpriseModelPoliciesPayloadDefaultAvailability())
                .build();
    }

    public static GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailability
            updateEnterpriseModelPoliciesPayloadDefaultAvailability() {
        return GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder.builder()
                .policyState(GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseModelPoliciesPayloadModel updateEnterpriseModelPoliciesPayloadModel() {
        return GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder.builder()
                .modelName("model_name")
                .policyState(GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseModelPoliciesResponse updateEnterpriseModelPoliciesResponse() {
        return GitHubUpdateEnterpriseModelPoliciesResponseBuilder.builder()
                .defaultAvailability(updateEnterpriseModelPoliciesResponseDefaultAvailability())
                .models(List.of(updateEnterpriseModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailability
            updateEnterpriseModelPoliciesResponseDefaultAvailability() {
        return GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder.builder()
                .policyState(GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseModelPoliciesResponseModel updateEnterpriseModelPoliciesResponseModel() {
        return GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubUpdateEnterpriseModelPoliciesResponsePolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseRulesetPayload updateEnterpriseRulesetPayload() {
        return GitHubUpdateEnterpriseRulesetPayloadBuilder.builder()
                .name("name")
                .target(GitHubUpdateEnterpriseRulesetTarget.BRANCH)
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .bypassActors(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()))
                .conditions(enterpriseRulesetConditions())
                .rules(List.of(CommonCatalogFixtures.repositoryRuleCreation()))
                .build();
    }

    public static GitHubUpdateEnterpriseTeamModelPoliciesModel updateEnterpriseTeamModelPoliciesModel() {
        return GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder.builder()
                .modelName("model_name")
                .policyState(GitHubUpdateEnterpriseTeamModelPoliciesPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateEnterpriseTeamModelPoliciesPayload updateEnterpriseTeamModelPoliciesPayload() {
        return GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder.builder()
                .models(List.of(updateEnterpriseTeamModelPoliciesModel()))
                .build();
    }

    public static GitHubUpdateEnterpriseTeamModelPoliciesResponse updateEnterpriseTeamModelPoliciesResponse() {
        return GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder.builder()
                .models(List.of(updateEnterpriseTeamModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubUpdateEnterpriseTeamModelPoliciesResponseModel
            updateEnterpriseTeamModelPoliciesResponseModel() {
        return GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyState.ENABLED)
                .enterprisePolicyState(GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyState.ENABLED)
                .editable(true)
                .build();
    }

    public static GitHubUpdateGlobalWebhookPayload updateGlobalWebhookPayload() {
        return GitHubUpdateGlobalWebhookPayloadBuilder.builder()
                .config(updateGlobalWebhookPayloadConfig())
                .events(List.of("event"))
                .active(true)
                .build();
    }

    public static GitHubUpdateGlobalWebhookPayloadConfig updateGlobalWebhookPayloadConfig() {
        return GitHubUpdateGlobalWebhookPayloadConfigBuilder.builder()
                .url("url")
                .contentType("content_type")
                .secret("secret")
                .insecureSsl("insecure_ssl")
                .build();
    }

    public static GitHubUpdateLdapMappingForTeamPayload updateLdapMappingForTeamPayload() {
        return GitHubUpdateLdapMappingForTeamPayloadBuilder.builder()
                .ldapDn("cn=Enterprise Ops,ou=teams,dc=github,dc=com")
                .build();
    }

    public static GitHubUpdateLdapMappingForUserPayload updateLdapMappingForUserPayload() {
        return GitHubUpdateLdapMappingForUserPayloadBuilder.builder()
                .ldapDn("ldap_dn")
                .build();
    }

    public static GitHubUpdateNetworkConfigurationForEnterprisePayload
            updateNetworkConfigurationForEnterprisePayload() {
        return GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder()
                .name("name")
                .computeService(GitHubUpdateNetworkConfigurationForEnterpriseComputeService.NONE)
                .networkSettingsIds(List.of("network_settings_id"))
                .failoverNetworkSettingsIds(List.of("failover_network_settings_id"))
                .failoverNetworkEnabled(true)
                .build();
    }

    public static GitHubUpdateOrgName updateOrgName() {
        return GitHubUpdateOrgNameBuilder.builder()
                .message("message")
                .url("url")
                .build();
    }

    public static GitHubUpdateOrgNamePayload updateOrgNamePayload() {
        return GitHubUpdateOrgNamePayloadBuilder.builder().login("login").build();
    }

    public static GitHubUpdatePreReceiveEnvironmentPayload updatePreReceiveEnvironmentPayload() {
        return GitHubUpdatePreReceiveEnvironmentPayloadBuilder.builder()
                .name("name")
                .imageUrl("image_url")
                .build();
    }

    public static GitHubUpdatePreReceiveHookEnforcementForOrgPayload updatePreReceiveHookEnforcementForOrgPayload() {
        return GitHubUpdatePreReceiveHookEnforcementForOrgPayloadBuilder.builder()
                .enforcement("enforcement")
                .allowDownstreamConfiguration(true)
                .build();
    }

    public static GitHubUpdatePreReceiveHookEnforcementForRepoPayload updatePreReceiveHookEnforcementForRepoPayload() {
        return GitHubUpdatePreReceiveHookEnforcementForRepoPayloadBuilder.builder()
                .enforcement(GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement.ENABLED)
                .build();
    }

    public static GitHubUpdatePreReceiveHookPayload updatePreReceiveHookPayload() {
        return GitHubUpdatePreReceiveHookPayloadBuilder.builder()
                .name("name")
                .script("script")
                .scriptRepository(Map.of("key", "value"))
                .environment(Map.of("key", "value"))
                .enforcement("enforcement")
                .allowDownstreamConfiguration(true)
                .build();
    }

    public static GitHubUpdateUsernameForUserPayload updateUsernameForUserPayload() {
        return GitHubUpdateUsernameForUserPayloadBuilder.builder()
                .login("login")
                .build();
    }

    public static GitHubUpdateUsernameForUserResponse updateUsernameForUserResponse() {
        return GitHubUpdateUsernameForUserResponseBuilder.builder()
                .message("message")
                .url("url")
                .build();
    }

    public static GitHubUpdateVssManualMatchPayload updateVssManualMatchPayload() {
        return GitHubUpdateVssManualMatchPayloadBuilder.builder()
                .userIdentifier("user_identifier")
                .build();
    }

    public static GitHubUserEmail userEmail() {
        return GitHubUserEmailBuilder.builder()
                .value("mlisa@example.com")
                .type("work")
                .primary(true)
                .build();
    }

    public static GitHubUserEmailResponse userEmailResponse() {
        return GitHubUserEmailResponseBuilder.builder()
                .value("mlisa@example.com")
                .type("work")
                .primary(true)
                .build();
    }

    public static GitHubUserName userName() {
        return GitHubUserNameBuilder.builder()
                .formatted("Ms. Mona Lisa Octocat")
                .familyName("Octocat")
                .givenName("Mona")
                .middleName("Lisa")
                .build();
    }

    public static GitHubUserNameResponse userNameResponse() {
        return GitHubUserNameResponseBuilder.builder()
                .formatted("Ms. Mona Lisa Octocat")
                .familyName("Octocat")
                .givenName("Mona")
                .middleName("Lisa")
                .build();
    }

    public static GitHubUserResponse userResponse() {
        return GitHubUserResponseBuilder.builder()
                .schemas(List.of(GitHubUserResponseSchemaUrn.USER))
                .externalId("E012345")
                .active(true)
                .userName("E012345")
                .name(userNameResponse())
                .displayName("Mona Lisa")
                .emails(List.of(userEmailResponse()))
                .roles(List.of(userRole()))
                .build();
    }

    public static GitHubUserRole userRole() {
        return GitHubUserRoleBuilder.builder()
                .display("display")
                .type("type")
                .value(GitHubUserRoleValue.USER)
                .primary(true)
                .build();
    }

    public static GitHubVisualStudioSubscriptionAssignment visualStudioSubscriptionAssignment() {
        return GitHubVisualStudioSubscriptionAssignmentBuilder.builder()
                .visualStudioSubscriptionEmail("vs-subscriber@example.com")
                .subscriptionId("00000000-0000-0000-0000-000000000000")
                .username("gh-user")
                .manualMatch(true)
                .build();
    }

    public static GitHubVisualStudioSubscriptionsPage visualStudioSubscriptionsPage() {
        return GitHubVisualStudioSubscriptionsPageBuilder.builder()
                .totalCount(1)
                .visualStudioSubscriptions(List.of(visualStudioSubscriptionAssignment()))
                .build();
    }
}
