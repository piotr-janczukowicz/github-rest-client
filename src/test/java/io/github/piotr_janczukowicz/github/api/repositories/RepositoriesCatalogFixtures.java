package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleBranchNamePatternType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCodeCoverageType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCodeQualityType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCodeScanningType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCommitAuthorEmailPatternType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCommitMessagePatternType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCommitterEmailPatternType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCopilotCodeReviewType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCreationType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleDeletionType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleFileExtensionRestrictionType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleFilePathRestrictionType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleLicenseComplianceScanningType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleMaxFilePathLengthType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleMaxFileSizeType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleMergeQueueType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleNonFastForwardType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulePullRequestType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredDeploymentsType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredLinearHistoryType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredSignaturesType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredStatusChecksType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleTagNamePatternType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleUpdateType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleWorkflowsType;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteEvaluateStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteListResult;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class RepositoriesCatalogFixtures {

    private RepositoriesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAutolink autolink() {
        return GitHubAutolinkBuilder.builder()
                .id(3_000_000_000L)
                .keyPrefix("TICKET-")
                .urlTemplate("https://example.com/TICKET?query=<num>")
                .isAlphanumeric(true)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubAutomatedSecurityFixesStatus automatedSecurityFixesStatus() {
        return GitHubAutomatedSecurityFixesStatusBuilder.builder()
                .enabled(true)
                .paused(true)
                .build();
    }

    public static GitHubCodeownersError codeownersError() {
        return GitHubCodeownersErrorBuilder.builder()
                .line(1)
                .column(1)
                .source("* user")
                .kind("Invalid owner")
                .suggestion("The pattern `/` will never match anything, did you mean `*` instead?")
                .message("Invalid owner on line 7:\n\n  * user\n    ^")
                .path(".github/CODEOWNERS")
                .build();
    }

    public static GitHubCodeownersErrors codeownersErrors() {
        return GitHubCodeownersErrorsBuilder.builder()
                .errors(List.of(codeownersError()))
                .build();
    }

    public static GitHubCodeownersErrorsFilter codeownersErrorsFilter() {
        return GitHubCodeownersErrorsFilterBuilder.builder().ref("ref").build();
    }

    public static GitHubContentDirectoryEntry contentDirectoryEntry() {
        return GitHubContentDirectoryEntryBuilder.builder()
                .type(GitHubContentDirectoryEntryType.DIR)
                .size(3_000_000_000L)
                .name("name")
                .path("path")
                .content("content")
                .sha("sha")
                .url("url")
                .gitUrl("git_url")
                .htmlUrl("html_url")
                .downloadUrl("download_url")
                .links(contentLinks())
                .build();
    }

    public static GitHubContentFile contentFile() {
        return GitHubContentFileBuilder.builder()
                .type(GitHubContentFileType.FILE)
                .encoding("encoding")
                .size(3_000_000_000L)
                .name("name")
                .path("path")
                .content("content")
                .sha("sha")
                .url("url")
                .gitUrl("git_url")
                .htmlUrl("html_url")
                .downloadUrl("download_url")
                .links(contentLinks())
                .target("\"actual/actual.md\"")
                .submoduleGitUrl("\"git://example.com/defunkt/dotjs.git\"")
                .build();
    }

    public static GitHubContentLinks contentLinks() {
        return GitHubContentLinksBuilder.builder()
                .git("git")
                .html("html")
                .self("self")
                .build();
    }

    public static GitHubContentSubmodule contentSubmodule() {
        return GitHubContentSubmoduleBuilder.builder()
                .type(GitHubContentSubmoduleType.SUBMODULE)
                .submoduleGitUrl("submodule_git_url")
                .size(3_000_000_000L)
                .name("name")
                .path("path")
                .sha("sha")
                .url("url")
                .gitUrl("git_url")
                .htmlUrl("html_url")
                .downloadUrl("download_url")
                .links(contentLinks())
                .build();
    }

    public static GitHubContentSymlink contentSymlink() {
        return GitHubContentSymlinkBuilder.builder()
                .type(GitHubContentSymlinkType.SYMLINK)
                .target("target")
                .size(3_000_000_000L)
                .name("name")
                .path("path")
                .sha("sha")
                .url("url")
                .gitUrl("git_url")
                .htmlUrl("html_url")
                .downloadUrl("download_url")
                .links(contentLinks())
                .build();
    }

    public static GitHubContributor contributor() {
        return GitHubContributorBuilder.builder()
                .login("login")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .avatarUrl("avatar_url")
                .gravatarId("gravatar_id")
                .url("url")
                .htmlUrl("html_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .organizationsUrl("organizations_url")
                .reposUrl("repos_url")
                .eventsUrl("events_url")
                .receivedEventsUrl("received_events_url")
                .type("type")
                .siteAdmin(true)
                .contributions(1)
                .email("email")
                .name("name")
                .userViewType("user_view_type")
                .build();
    }

    public static GitHubCreateAttestationPayload createAttestationPayload() {
        return GitHubCreateAttestationPayloadBuilder.builder()
                .bundle(createAttestationPayloadCreateAttestationBundle())
                .build();
    }

    public static GitHubCreateAttestationPayloadCreateAttestationBundle
            createAttestationPayloadCreateAttestationBundle() {
        return GitHubCreateAttestationPayloadCreateAttestationBundleBuilder.builder()
                .mediaType("mediaType")
                .verificationMaterial(Map.of("key", "value"))
                .dsseEnvelope(Map.of("key", "value"))
                .build();
    }

    public static GitHubCreateAutolinkPayload createAutolinkPayload() {
        return GitHubCreateAutolinkPayloadBuilder.builder()
                .keyPrefix("key_prefix")
                .urlTemplate("url_template")
                .isAlphanumeric(true)
                .build();
    }

    public static GitHubCreateDispatchEventPayload createDispatchEventPayload() {
        return GitHubCreateDispatchEventPayloadBuilder.builder()
                .eventType("event_type")
                .clientPayload(Map.of("key", "value"))
                .build();
    }

    public static GitHubCreateForkPayload createForkPayload() {
        return GitHubCreateForkPayloadBuilder.builder()
                .organization("organization")
                .name("name")
                .defaultBranchOnly(true)
                .build();
    }

    public static GitHubCreateOrUpdateFileContentsPayload createOrUpdateFileContentsPayload() {
        return GitHubCreateOrUpdateFileContentsPayloadBuilder.builder()
                .message("message")
                .content("content")
                .sha("sha")
                .branch("branch")
                .committer(fileContentsAuthor())
                .author(fileContentsAuthor())
                .build();
    }

    public static GitHubCreateRepoRulesetPayload createRepoRulesetPayload() {
        return GitHubCreateRepoRulesetPayloadBuilder.builder()
                .name("name")
                .target(GitHubRepositoryRulesetPayloadTarget.BRANCH)
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .bypassActors(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()))
                .conditions(CommonCatalogFixtures.repositoryRulesetConditions())
                .rules(List.of(CommonCatalogFixtures.repositoryRuleCreation()))
                .build();
    }

    public static GitHubCreateRepositoryForAuthenticatedUserPayload createRepositoryForAuthenticatedUserPayload() {
        return GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder.builder()
                .name("Team Environment")
                .description("description")
                .homepage("homepage")
                .isPrivate(true)
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasDiscussions(true)
                .teamId(3_000_000_000L)
                .autoInit(true)
                .gitignoreTemplate("Haskell")
                .licenseTemplate("mit")
                .allowSquashMerge(true)
                .allowMergeCommit(true)
                .allowRebaseMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .squashMergeCommitTitle(GitHubSquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                .hasDownloads(true)
                .isTemplate(true)
                .hashAlgorithm(GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm.SHA1)
                .build();
    }

    public static GitHubCreateRepositoryInOrgPayload createRepositoryInOrgPayload() {
        return GitHubCreateRepositoryInOrgPayloadBuilder.builder()
                .name("name")
                .description("description")
                .homepage("homepage")
                .isPrivate(true)
                .visibility(GitHubRepositoryVisibility.PUBLIC)
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasDownloads(true)
                .isTemplate(true)
                .teamId(3_000_000_000L)
                .autoInit(true)
                .gitignoreTemplate("gitignore_template")
                .licenseTemplate("license_template")
                .allowSquashMerge(true)
                .allowMergeCommit(true)
                .allowRebaseMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .useSquashPrTitleAsDefault(true)
                .squashMergeCommitTitle(GitHubSquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                .hashAlgorithm(GitHubCreateRepositoryInOrgHashAlgorithm.SHA1)
                .customProperties(Map.of("key", "value"))
                .build();
    }

    public static GitHubCreateRepositoryUsingTemplatePayload createRepositoryUsingTemplatePayload() {
        return GitHubCreateRepositoryUsingTemplatePayloadBuilder.builder()
                .owner("owner")
                .name("name")
                .description("description")
                .includeAllBranches(true)
                .isPrivate(true)
                .customProperties(Map.of("key", "value"))
                .build();
    }

    public static GitHubCreateWebhookPayload createWebhookPayload() {
        return GitHubCreateWebhookPayloadBuilder.builder()
                .name("name")
                .config(CommonCatalogFixtures.webhookConfig())
                .events(List.of("event"))
                .active(true)
                .build();
    }

    public static GitHubCreatedAttestation createdAttestation() {
        return GitHubCreatedAttestationBuilder.builder().id(3_000_000_000L).build();
    }

    public static GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload
            customPropertiesForReposCreateOrUpdateRepositoryValuesPayload() {
        return GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder.builder()
                .properties(List.of(CommonCatalogFixtures.customPropertyValue()))
                .build();
    }

    public static GitHubDeleteFileAuthor deleteFileAuthor() {
        return GitHubDeleteFileAuthorBuilder.builder()
                .name("name")
                .email("email")
                .build();
    }

    public static GitHubDeleteFilePayload deleteFilePayload() {
        return GitHubDeleteFilePayloadBuilder.builder()
                .message("message")
                .sha("sha")
                .branch("branch")
                .committer(deleteFileAuthor())
                .author(deleteFileAuthor())
                .build();
    }

    public static GitHubFileCommit fileCommit() {
        return GitHubFileCommitBuilder.builder()
                .content(fileCommitContent())
                .commit(fileCommitResult())
                .build();
    }

    public static GitHubFileCommitContent fileCommitContent() {
        return GitHubFileCommitContentBuilder.builder()
                .name("name")
                .path("path")
                .sha("sha")
                .size(3_000_000_000L)
                .url("url")
                .htmlUrl("html_url")
                .gitUrl("git_url")
                .downloadUrl("download_url")
                .type("type")
                .links(fileCommitContentLinks())
                .build();
    }

    public static GitHubFileCommitContentLinks fileCommitContentLinks() {
        return GitHubFileCommitContentLinksBuilder.builder()
                .self("self")
                .git("git")
                .html("html")
                .build();
    }

    public static GitHubFileCommitParent fileCommitParent() {
        return GitHubFileCommitParentBuilder.builder()
                .url("url")
                .htmlUrl("html_url")
                .sha("sha")
                .build();
    }

    public static GitHubFileCommitPerson fileCommitPerson() {
        return GitHubFileCommitPersonBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .name("name")
                .email("email")
                .build();
    }

    public static GitHubFileCommitResult fileCommitResult() {
        return GitHubFileCommitResultBuilder.builder()
                .sha("sha")
                .nodeId("node_id")
                .url("url")
                .htmlUrl("html_url")
                .author(fileCommitPerson())
                .committer(fileCommitPerson())
                .message("message")
                .tree(fileCommitTree())
                .parents(List.of(fileCommitParent()))
                .verification(fileCommitResultVerification())
                .build();
    }

    public static GitHubFileCommitResultVerification fileCommitResultVerification() {
        return GitHubFileCommitResultVerificationBuilder.builder()
                .verified(true)
                .reason("reason")
                .signature("signature")
                .payload("payload")
                .verifiedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubFileCommitTree fileCommitTree() {
        return GitHubFileCommitTreeBuilder.builder().url("url").sha("sha").build();
    }

    public static GitHubFileContentsAuthor fileContentsAuthor() {
        return GitHubFileContentsAuthorBuilder.builder()
                .name("name")
                .email("email")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubGetContentFilter getContentFilter() {
        return GitHubGetContentFilterBuilder.builder().ref("ref").build();
    }

    public static GitHubGetRepoRuleSuiteFilter getRepoRuleSuiteFilter() {
        return GitHubGetRepoRuleSuiteFilterBuilder.builder()
                .includeMetadata(true)
                .build();
    }

    public static GitHubGetRepoRuleSuitesFilter getRepoRuleSuitesFilter() {
        return GitHubGetRepoRuleSuitesFilterBuilder.builder()
                .ref("ref")
                .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                .actorName("actor_name")
                .ruleSuiteResult(GitHubRuleSuiteListResult.PASS)
                .evaluateStatus(GitHubRuleSuiteEvaluateStatus.ALL)
                .build();
    }

    public static GitHubGetRepoRulesetFilter getRepoRulesetFilter() {
        return GitHubGetRepoRulesetFilterBuilder.builder().includesParents(true).build();
    }

    public static GitHubGetRepoRulesetsFilter getRepoRulesetsFilter() {
        return GitHubGetRepoRulesetsFilterBuilder.builder()
                .includesParents(true)
                .targets("branch,tag,push")
                .build();
    }

    public static GitHubHook hook() {
        return GitHubHookBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .name("web")
                .active(true)
                .events(List.of("event"))
                .config(CommonCatalogFixtures.webhookConfig())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("https://api.github.com/repos/octocat/Hello-World/hooks/1")
                .testUrl("https://api.github.com/repos/octocat/Hello-World/hooks/1/test")
                .pingUrl("https://api.github.com/repos/octocat/Hello-World/hooks/1/pings")
                .deliveriesUrl("https://api.github.com/repos/octocat/Hello-World/hooks/1/deliveries")
                .lastResponse(hookResponse())
                .build();
    }

    public static GitHubHookResponse hookResponse() {
        return GitHubHookResponseBuilder.builder()
                .code(1)
                .status("status")
                .message("message")
                .build();
    }

    public static GitHubImmutableReleasesStatus immutableReleasesStatus() {
        return GitHubImmutableReleasesStatusBuilder.builder()
                .enabled(true)
                .enforcedByOwner(true)
                .build();
    }

    public static GitHubListActivitiesFilter listActivitiesFilter() {
        return GitHubListActivitiesFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .ref("ref")
                .actor("actor")
                .timePeriod(GitHubRepositoryActivityTimePeriod.DAY)
                .activityType(GitHubRepositoryActivityType.PUSH)
                .build();
    }

    public static GitHubListAttestationsFilter listAttestationsFilter() {
        return GitHubListAttestationsFilterBuilder.builder()
                .predicateType("predicate_type")
                .build();
    }

    public static GitHubListCacheInfoItem listCacheInfoItem() {
        return GitHubListCacheInfoItemBuilder.builder()
                .host("host")
                .location("location")
                .git(listCacheInfoItemGit())
                .build();
    }

    public static GitHubListCacheInfoItemGit listCacheInfoItemGit() {
        return GitHubListCacheInfoItemGitBuilder.builder()
                .syncStatus(GitHubListCacheInfoItemGitSyncStatus.OFFLINE)
                .lastSync(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListContributorsFilter listContributorsFilter() {
        return GitHubListContributorsFilterBuilder.builder().anon("anon").build();
    }

    public static GitHubListForksFilter listForksFilter() {
        return GitHubListForksFilterBuilder.builder()
                .sort(GitHubRepoForksSort.NEWEST)
                .build();
    }

    public static GitHubListPublicRepositoriesFilter listPublicRepositoriesFilter() {
        return GitHubListPublicRepositoriesFilterBuilder.builder()
                .visibility(GitHubPublicReposVisibility.ALL)
                .build();
    }

    public static GitHubListRepoPushBypassRequestsFilter listRepoPushBypassRequestsFilter() {
        return GitHubListRepoPushBypassRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                .requestStatus(GitHubBypassRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListRepositoriesForAuthenticatedUserFilter listRepositoriesForAuthenticatedUserFilter() {
        return GitHubListRepositoriesForAuthenticatedUserFilterBuilder.builder()
                .visibility(GitHubAuthenticatedUserReposVisibility.ALL)
                .affiliation("affiliation")
                .type(GitHubAuthenticatedUserReposType.ALL)
                .sort(GitHubReposSort.CREATED)
                .direction(GitHubReposSortDirection.ASC)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .before(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListRepositoriesForOrgFilter listRepositoriesForOrgFilter() {
        return GitHubListRepositoriesForOrgFilterBuilder.builder()
                .type(GitHubOrgReposListType.ALL)
                .sort(GitHubReposSort.CREATED)
                .direction(GitHubReposSortDirection.ASC)
                .build();
    }

    public static GitHubListRepositoriesForUserFilter listRepositoriesForUserFilter() {
        return GitHubListRepositoriesForUserFilterBuilder.builder()
                .type(GitHubUserReposListType.ALL)
                .sort(GitHubReposSort.CREATED)
                .direction(GitHubReposSortDirection.ASC)
                .build();
    }

    public static GitHubPlanningStatus planningStatus() {
        return GitHubPlanningStatusBuilder.builder()
                .id(3_000_000_000L)
                .name("In progress")
                .category("started")
                .build();
    }

    public static GitHubPrivateVulnerabilityReportingStatus privateVulnerabilityReportingStatus() {
        return GitHubPrivateVulnerabilityReportingStatusBuilder.builder()
                .enabled(true)
                .build();
    }

    public static GitHubReplaceAllTopicsPayload replaceAllTopicsPayload() {
        return GitHubReplaceAllTopicsPayloadBuilder.builder()
                .names(List.of("name"))
                .build();
    }

    public static GitHubRepositoryActivity repositoryActivity() {
        return GitHubRepositoryActivityBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .before("6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .after("827efc6d56897b048c772eb4087f854f46256132")
                .ref("refs/heads/main")
                .timestamp(Instant.parse("2026-01-01T00:00:00Z"))
                .activityType(GitHubRepositoryActivityType.PUSH)
                .actor(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubRepositoryHashAlgorithmResponse repositoryHashAlgorithmResponse() {
        return GitHubRepositoryHashAlgorithmResponseBuilder.builder()
                .hashAlgorithm(GitHubRepositoryHashAlgorithm.SHA1)
                .build();
    }

    public static GitHubRepositoryRuleBranchNamePatternDetailed repositoryRuleBranchNamePatternDetailed() {
        return GitHubRepositoryRuleBranchNamePatternDetailedBuilder.builder()
                .type(GitHubRepositoryRuleBranchNamePatternType.BRANCH_NAME_PATTERN)
                .parameters(CommonCatalogFixtures.repositoryRuleBranchNamePatternParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleCodeCoverageDetailed repositoryRuleCodeCoverageDetailed() {
        return GitHubRepositoryRuleCodeCoverageDetailedBuilder.builder()
                .type(GitHubRepositoryRuleCodeCoverageType.CODE_COVERAGE)
                .parameters(CommonCatalogFixtures.repositoryRuleCodeCoverageParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleCodeQualityDetailed repositoryRuleCodeQualityDetailed() {
        return GitHubRepositoryRuleCodeQualityDetailedBuilder.builder()
                .type(GitHubRepositoryRuleCodeQualityType.CODE_QUALITY)
                .parameters(CommonCatalogFixtures.repositoryRuleCodeQualityParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleCodeScanningDetailed repositoryRuleCodeScanningDetailed() {
        return GitHubRepositoryRuleCodeScanningDetailedBuilder.builder()
                .type(GitHubRepositoryRuleCodeScanningType.CODE_SCANNING)
                .parameters(CommonCatalogFixtures.repositoryRuleCodeScanningParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleCommitAuthorEmailPatternDetailed
            repositoryRuleCommitAuthorEmailPatternDetailed() {
        return GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder.builder()
                .type(GitHubRepositoryRuleCommitAuthorEmailPatternType.COMMIT_AUTHOR_EMAIL_PATTERN)
                .parameters(CommonCatalogFixtures.repositoryRuleCommitAuthorEmailPatternParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleCommitMessagePatternDetailed repositoryRuleCommitMessagePatternDetailed() {
        return GitHubRepositoryRuleCommitMessagePatternDetailedBuilder.builder()
                .type(GitHubRepositoryRuleCommitMessagePatternType.COMMIT_MESSAGE_PATTERN)
                .parameters(CommonCatalogFixtures.repositoryRuleCommitMessagePatternParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleCommitterEmailPatternDetailed repositoryRuleCommitterEmailPatternDetailed() {
        return GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder.builder()
                .type(GitHubRepositoryRuleCommitterEmailPatternType.COMMITTER_EMAIL_PATTERN)
                .parameters(CommonCatalogFixtures.repositoryRuleCommitterEmailPatternParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleCopilotCodeReviewDetailed repositoryRuleCopilotCodeReviewDetailed() {
        return GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder.builder()
                .type(GitHubRepositoryRuleCopilotCodeReviewType.COPILOT_CODE_REVIEW)
                .parameters(CommonCatalogFixtures.repositoryRuleCopilotCodeReviewParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleCreationDetailed repositoryRuleCreationDetailed() {
        return GitHubRepositoryRuleCreationDetailedBuilder.builder()
                .type(GitHubRepositoryRuleCreationType.CREATION)
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleDeletionDetailed repositoryRuleDeletionDetailed() {
        return GitHubRepositoryRuleDeletionDetailedBuilder.builder()
                .type(GitHubRepositoryRuleDeletionType.DELETION)
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleFileExtensionRestrictionDetailed
            repositoryRuleFileExtensionRestrictionDetailed() {
        return GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder.builder()
                .type(GitHubRepositoryRuleFileExtensionRestrictionType.FILE_EXTENSION_RESTRICTION)
                .parameters(CommonCatalogFixtures.repositoryRuleFileExtensionRestrictionParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleFilePathRestrictionDetailed repositoryRuleFilePathRestrictionDetailed() {
        return GitHubRepositoryRuleFilePathRestrictionDetailedBuilder.builder()
                .type(GitHubRepositoryRuleFilePathRestrictionType.FILE_PATH_RESTRICTION)
                .parameters(CommonCatalogFixtures.repositoryRuleFilePathRestrictionParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleLicenseComplianceScanningDetailed
            repositoryRuleLicenseComplianceScanningDetailed() {
        return GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder.builder()
                .type(GitHubRepositoryRuleLicenseComplianceScanningType.LICENSE_COMPLIANCE_SCANNING)
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleMaxFilePathLengthDetailed repositoryRuleMaxFilePathLengthDetailed() {
        return GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder.builder()
                .type(GitHubRepositoryRuleMaxFilePathLengthType.MAX_FILE_PATH_LENGTH)
                .parameters(CommonCatalogFixtures.repositoryRuleMaxFilePathLengthParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleMaxFileSizeDetailed repositoryRuleMaxFileSizeDetailed() {
        return GitHubRepositoryRuleMaxFileSizeDetailedBuilder.builder()
                .type(GitHubRepositoryRuleMaxFileSizeType.MAX_FILE_SIZE)
                .parameters(CommonCatalogFixtures.repositoryRuleMaxFileSizeParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleMergeQueueDetailed repositoryRuleMergeQueueDetailed() {
        return GitHubRepositoryRuleMergeQueueDetailedBuilder.builder()
                .type(GitHubRepositoryRuleMergeQueueType.MERGE_QUEUE)
                .parameters(CommonCatalogFixtures.repositoryRuleMergeQueueParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleNonFastForwardDetailed repositoryRuleNonFastForwardDetailed() {
        return GitHubRepositoryRuleNonFastForwardDetailedBuilder.builder()
                .type(GitHubRepositoryRuleNonFastForwardType.NON_FAST_FORWARD)
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRulePullRequestDetailed repositoryRulePullRequestDetailed() {
        return GitHubRepositoryRulePullRequestDetailedBuilder.builder()
                .type(GitHubRepositoryRulePullRequestType.PULL_REQUEST)
                .parameters(CommonCatalogFixtures.repositoryRulePullRequestParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleRequiredDeploymentsDetailed repositoryRuleRequiredDeploymentsDetailed() {
        return GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder.builder()
                .type(GitHubRepositoryRuleRequiredDeploymentsType.REQUIRED_DEPLOYMENTS)
                .parameters(CommonCatalogFixtures.repositoryRuleRequiredDeploymentsParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleRequiredLinearHistoryDetailed repositoryRuleRequiredLinearHistoryDetailed() {
        return GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder.builder()
                .type(GitHubRepositoryRuleRequiredLinearHistoryType.REQUIRED_LINEAR_HISTORY)
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleRequiredSignaturesDetailed repositoryRuleRequiredSignaturesDetailed() {
        return GitHubRepositoryRuleRequiredSignaturesDetailedBuilder.builder()
                .type(GitHubRepositoryRuleRequiredSignaturesType.REQUIRED_SIGNATURES)
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleRequiredStatusChecksDetailed repositoryRuleRequiredStatusChecksDetailed() {
        return GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder.builder()
                .type(GitHubRepositoryRuleRequiredStatusChecksType.REQUIRED_STATUS_CHECKS)
                .parameters(CommonCatalogFixtures.repositoryRuleRequiredStatusChecksParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleRulesetInfo repositoryRuleRulesetInfo() {
        return GitHubRepositoryRuleRulesetInfoBuilder.builder()
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleTagNamePatternDetailed repositoryRuleTagNamePatternDetailed() {
        return GitHubRepositoryRuleTagNamePatternDetailedBuilder.builder()
                .type(GitHubRepositoryRuleTagNamePatternType.TAG_NAME_PATTERN)
                .parameters(CommonCatalogFixtures.repositoryRuleTagNamePatternParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleUpdateDetailed repositoryRuleUpdateDetailed() {
        return GitHubRepositoryRuleUpdateDetailedBuilder.builder()
                .type(GitHubRepositoryRuleUpdateType.UPDATE)
                .parameters(CommonCatalogFixtures.repositoryRuleUpdateParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryRuleWorkflowsDetailed repositoryRuleWorkflowsDetailed() {
        return GitHubRepositoryRuleWorkflowsDetailedBuilder.builder()
                .type(GitHubRepositoryRuleWorkflowsType.WORKFLOWS)
                .parameters(CommonCatalogFixtures.repositoryRuleWorkflowsParameters())
                .rulesetSourceType(GitHubRepositoryRuleRulesetInfoSourceType.REPOSITORY)
                .rulesetSource("ruleset_source")
                .rulesetId(3_000_000_000L)
                .build();
    }

    public static GitHubRepositoryTag repositoryTag() {
        return GitHubRepositoryTagBuilder.builder()
                .name("v0.1")
                .commit(repositoryTagCommit())
                .zipballUrl("https://github.com/octocat/Hello-World/zipball/v0.1")
                .tarballUrl("https://github.com/octocat/Hello-World/tarball/v0.1")
                .nodeId("node_id")
                .build();
    }

    public static GitHubRepositoryTagCommit repositoryTagCommit() {
        return GitHubRepositoryTagCommitBuilder.builder().sha("sha").url("url").build();
    }

    public static GitHubRepositoryTopics repositoryTopics() {
        return GitHubRepositoryTopicsBuilder.builder().names(List.of("name")).build();
    }

    public static GitHubTransferRepositoryPayload transferRepositoryPayload() {
        return GitHubTransferRepositoryPayloadBuilder.builder()
                .newOwner("new_owner")
                .newName("new_name")
                .customProperties(Map.of("key", "value"))
                .teamIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubUpdateRepoRulesetPayload updateRepoRulesetPayload() {
        return GitHubUpdateRepoRulesetPayloadBuilder.builder()
                .name("name")
                .target(GitHubRepositoryRulesetPayloadTarget.BRANCH)
                .enforcement(GitHubRepositoryRuleEnforcement.DISABLED)
                .bypassActors(List.of(CommonCatalogFixtures.repositoryRulesetBypassActor()))
                .conditions(CommonCatalogFixtures.repositoryRulesetConditions())
                .rules(List.of(CommonCatalogFixtures.repositoryRuleCreation()))
                .build();
    }

    public static GitHubUpdateRepositoryPayload updateRepositoryPayload() {
        return GitHubUpdateRepositoryPayloadBuilder.builder()
                .name("name")
                .description("description")
                .homepage("homepage")
                .isPrivate(true)
                .visibility(GitHubRepositoryVisibility.PUBLIC)
                .securityAndAnalysis(OptionalNull.of(updateRepositorySecurityAndAnalysis()))
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubPullRequestCreationPolicy.ALL)
                .isTemplate(true)
                .defaultBranch("default_branch")
                .allowSquashMerge(true)
                .allowMergeCommit(true)
                .allowRebaseMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowUpdateBranch(true)
                .useSquashPrTitleAsDefault(true)
                .squashMergeCommitTitle(GitHubSquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                .archived(true)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .build();
    }

    public static GitHubUpdateRepositorySecurityAndAnalysis updateRepositorySecurityAndAnalysis() {
        return GitHubUpdateRepositorySecurityAndAnalysisBuilder.builder()
                .advancedSecurity(CommonCatalogFixtures.securityAndAnalysisStatus())
                .codeSecurity(CommonCatalogFixtures.securityAndAnalysisStatus())
                .secretScanning(CommonCatalogFixtures.securityAndAnalysisStatus())
                .secretScanningPushProtection(CommonCatalogFixtures.securityAndAnalysisStatus())
                .secretScanningAiDetection(CommonCatalogFixtures.securityAndAnalysisStatus())
                .secretScanningNonProviderPatterns(CommonCatalogFixtures.securityAndAnalysisStatus())
                .secretScanningDelegatedAlertDismissal(CommonCatalogFixtures.securityAndAnalysisStatus())
                .secretScanningDelegatedBypass(CommonCatalogFixtures.securityAndAnalysisStatus())
                .secretScanningDelegatedBypassOptions(CommonCatalogFixtures.secretScanningDelegatedBypassOptions())
                .secretScanningValidityChecks(CommonCatalogFixtures.securityAndAnalysisStatus())
                .build();
    }

    public static GitHubUpdateWebhookPayload updateWebhookPayload() {
        return GitHubUpdateWebhookPayloadBuilder.builder()
                .config(CommonCatalogFixtures.webhookConfig())
                .events(List.of("event"))
                .addEvents(List.of("add_event"))
                .removeEvents(List.of("remove_event"))
                .active(true)
                .build();
    }
}
