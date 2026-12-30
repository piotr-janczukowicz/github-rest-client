package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfigInsecureSsl;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookDeliveryStatus;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class AppsCatalogFixtures {

    private AppsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCheckTokenPayload checkTokenPayload() {
        return GitHubCheckTokenPayloadBuilder.builder()
                .accessToken("access_token")
                .build();
    }

    public static GitHubCreateFromManifestResponse createFromManifestResponse() {
        return GitHubCreateFromManifestResponseBuilder.builder()
                .id(3_000_000_000L)
                .slug("probot-owners")
                .nodeId("MDExOkludGVncmF0aW9uMQ==")
                .clientId("client_id")
                .owner(CommonCatalogFixtures.simpleUser())
                .name("Probot Owners")
                .description("The description of the app.")
                .externalUrl("https://example.com")
                .htmlUrl("https://github.com/apps/super-ci")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(CommonCatalogFixtures.integrationPermissions())
                .events(List.of("event"))
                .installationsCount(1)
                .clientSecret("client_secret")
                .webhookSecret("webhook_secret")
                .pem("pem")
                .additionalProperties(Map.of())
                .build();
    }

    public static GitHubCreateInstallationAccessTokenFilter createInstallationAccessTokenFilter() {
        return GitHubCreateInstallationAccessTokenFilterBuilder.builder()
                .clientId("client_id")
                .build();
    }

    public static GitHubCreateInstallationAccessTokenPayload createInstallationAccessTokenPayload() {
        return GitHubCreateInstallationAccessTokenPayloadBuilder.builder()
                .repositories(List.of("rails"))
                .repositoryIds(List.of(3_000_000_000L))
                .permissions(CommonCatalogFixtures.appPermissions())
                .build();
    }

    public static GitHubDeleteAuthorizationPayload deleteAuthorizationPayload() {
        return GitHubDeleteAuthorizationPayloadBuilder.builder()
                .accessToken("access_token")
                .build();
    }

    public static GitHubDeleteTokenPayload deleteTokenPayload() {
        return GitHubDeleteTokenPayloadBuilder.builder()
                .accessToken("access_token")
                .build();
    }

    public static GitHubGetAuthenticatedFilter getAuthenticatedFilter() {
        return GitHubGetAuthenticatedFilterBuilder.builder()
                .clientId("client_id")
                .build();
    }

    public static GitHubGetOrgInstallationFilter getOrgInstallationFilter() {
        return GitHubGetOrgInstallationFilterBuilder.builder()
                .clientId("client_id")
                .build();
    }

    public static GitHubGetRepoInstallationFilter getRepoInstallationFilter() {
        return GitHubGetRepoInstallationFilterBuilder.builder()
                .clientId("client_id")
                .build();
    }

    public static GitHubGetUserInstallationFilter getUserInstallationFilter() {
        return GitHubGetUserInstallationFilterBuilder.builder()
                .clientId("client_id")
                .build();
    }

    public static GitHubInstallationToken installationToken() {
        return GitHubInstallationTokenBuilder.builder()
                .token("token")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .permissions(CommonCatalogFixtures.appPermissions())
                .repositorySelection(GitHubInstallationTokenRepositorySelection.ALL)
                .repositories(List.of(CommonCatalogFixtures.repository()))
                .singleFile("README.md")
                .hasMultipleSingleFiles(true)
                .singleFilePaths(List.of("single_file_path"))
                .build();
    }

    public static GitHubIntegrationInstallationRequest integrationInstallationRequest() {
        return GitHubIntegrationInstallationRequestBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDExOkludGVncmF0aW9uMQ==")
                .account(CommonCatalogFixtures.simpleUser())
                .requester(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListAccountsForPlanFilter listAccountsForPlanFilter() {
        return GitHubListAccountsForPlanFilterBuilder.builder()
                .sort(GitHubSort.CREATED)
                .direction(GitHubListAccountsForPlanDirection.ASC)
                .build();
    }

    public static GitHubListAccountsForPlanStubbedFilter listAccountsForPlanStubbedFilter() {
        return GitHubListAccountsForPlanStubbedFilterBuilder.builder()
                .sort(GitHubSort.CREATED)
                .direction(GitHubListAccountsForPlanDirection.ASC)
                .build();
    }

    public static GitHubListInstallationReposForAuthenticatedUserPage listInstallationReposForAuthenticatedUserPage() {
        return GitHubListInstallationReposForAuthenticatedUserPageBuilder.builder()
                .totalCount(1)
                .repositorySelection("repository_selection")
                .repositories(List.of(listInstallationReposForAuthenticatedUserRepository()))
                .build();
    }

    public static GitHubListInstallationReposForAuthenticatedUserRepository
            listInstallationReposForAuthenticatedUserRepository() {
        return GitHubListInstallationReposForAuthenticatedUserRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Team Environment")
                .fullName("octocat/Hello-World")
                .license(CommonCatalogFixtures.licenseSimple())
                .forks(1)
                .permissions(CommonCatalogFixtures.repositoryPermissions())
                .owner(CommonCatalogFixtures.simpleUser())
                .isPrivate(true)
                .htmlUrl("https://github.com/octocat/Hello-World")
                .description("This your first repo!")
                .fork(true)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .archiveUrl("http://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("http://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("http://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("http://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("http://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("http://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("http://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("http://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("http://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("http://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("http://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("http://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("http://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("http://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("http://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("http://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("http://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .gitUrl("git:github.com/octocat/Hello-World.git")
                .issueCommentUrl("http://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("http://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("http://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("http://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("http://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("http://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("http://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("http://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "http://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("http://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("http://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .sshUrl("git@github.com:octocat/Hello-World.git")
                .stargazersUrl("http://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("http://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("http://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("http://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("http://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("http://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("http://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .cloneUrl("https://github.com/octocat/Hello-World.git")
                .mirrorUrl("git:git.example.com/octocat/Hello-World")
                .hooksUrl("http://api.github.com/repos/octocat/Hello-World/hooks")
                .svnUrl("https://svn.github.com/octocat/Hello-World")
                .homepage("https://github.com")
                .language("language")
                .forksCount(1)
                .stargazersCount(1)
                .watchersCount(1)
                .size(3_000_000_000L)
                .defaultBranch("master")
                .openIssuesCount(1)
                .isTemplate(true)
                .topics(List.of("topic"))
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasPages(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubPullRequestCreationPolicy.ALL)
                .archived(true)
                .disabled(true)
                .visibility(GitHubRepositoryVisibility.PUBLIC)
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowRebaseMerge(true)
                .tempCloneToken("temp_clone_token")
                .allowSquashMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowUpdateBranch(true)
                .squashMergeCommitTitle(GitHubSquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                .allowMergeCommit(true)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .openIssues(1)
                .watchers(1)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .anonymousAccessEnabled(true)
                .codeSearchIndexStatus(CommonCatalogFixtures.codeSearchIndexStatus())
                .customProperties(Map.of("key", "value"))
                .build();
    }

    public static GitHubListInstallationsFilter listInstallationsFilter() {
        return GitHubListInstallationsFilterBuilder.builder()
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .outdated("outdated")
                .build();
    }

    public static GitHubListInstallationsForAuthenticatedUserPage listInstallationsForAuthenticatedUserPage() {
        return GitHubListInstallationsForAuthenticatedUserPageBuilder.builder()
                .totalCount(1)
                .installations(List.of(CommonCatalogFixtures.installation()))
                .build();
    }

    public static GitHubListReposAccessibleToInstallationPage listReposAccessibleToInstallationPage() {
        return GitHubListReposAccessibleToInstallationPageBuilder.builder()
                .totalCount(1)
                .repositories(List.of(listReposAccessibleToInstallationRepository()))
                .repositorySelection("selected")
                .build();
    }

    public static GitHubListReposAccessibleToInstallationRepository listReposAccessibleToInstallationRepository() {
        return GitHubListReposAccessibleToInstallationRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Team Environment")
                .fullName("octocat/Hello-World")
                .license(CommonCatalogFixtures.licenseSimple())
                .forks(1)
                .permissions(CommonCatalogFixtures.repositoryPermissions())
                .owner(CommonCatalogFixtures.simpleUser())
                .isPrivate(true)
                .htmlUrl("https://github.com/octocat/Hello-World")
                .description("This your first repo!")
                .fork(true)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .archiveUrl("http://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("http://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("http://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("http://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("http://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("http://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("http://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("http://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("http://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("http://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("http://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("http://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("http://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("http://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("http://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("http://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("http://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .gitUrl("git:github.com/octocat/Hello-World.git")
                .issueCommentUrl("http://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("http://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("http://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("http://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("http://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("http://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("http://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("http://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "http://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("http://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("http://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .sshUrl("git@github.com:octocat/Hello-World.git")
                .stargazersUrl("http://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("http://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("http://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("http://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("http://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("http://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("http://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .cloneUrl("https://github.com/octocat/Hello-World.git")
                .mirrorUrl("git:git.example.com/octocat/Hello-World")
                .hooksUrl("http://api.github.com/repos/octocat/Hello-World/hooks")
                .svnUrl("https://svn.github.com/octocat/Hello-World")
                .homepage("https://github.com")
                .language("language")
                .forksCount(1)
                .stargazersCount(1)
                .watchersCount(1)
                .size(3_000_000_000L)
                .defaultBranch("master")
                .openIssuesCount(1)
                .isTemplate(true)
                .topics(List.of("topic"))
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasPages(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubPullRequestCreationPolicy.ALL)
                .archived(true)
                .disabled(true)
                .visibility(GitHubRepositoryVisibility.PUBLIC)
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowRebaseMerge(true)
                .tempCloneToken("temp_clone_token")
                .allowSquashMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowUpdateBranch(true)
                .squashMergeCommitTitle(GitHubSquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                .allowMergeCommit(true)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .openIssues(1)
                .watchers(1)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .anonymousAccessEnabled(true)
                .codeSearchIndexStatus(CommonCatalogFixtures.codeSearchIndexStatus())
                .customProperties(Map.of("key", "value"))
                .build();
    }

    public static GitHubListWebhookDeliveriesFilter listWebhookDeliveriesFilter() {
        return GitHubListWebhookDeliveriesFilterBuilder.builder()
                .status(GitHubWebhookDeliveryStatus.SUCCESS)
                .build();
    }

    public static GitHubMarketplaceAccount marketplaceAccount() {
        return GitHubMarketplaceAccountBuilder.builder()
                .url("url")
                .id(3_000_000_000L)
                .type("type")
                .nodeId("node_id")
                .login("login")
                .email("email")
                .organizationBillingEmail("organization_billing_email")
                .build();
    }

    public static GitHubMarketplaceListingPlan marketplaceListingPlan() {
        return GitHubMarketplaceListingPlanBuilder.builder()
                .url("https://api.github.com/marketplace_listing/plans/1313")
                .accountsUrl("https://api.github.com/marketplace_listing/plans/1313/accounts")
                .id(3_000_000_000L)
                .number(1)
                .name("Pro")
                .description("A professional-grade CI solution")
                .monthlyPriceInCents(1)
                .yearlyPriceInCents(1)
                .priceModel(GitHubMarketplaceListingPlanPriceModel.FREE)
                .hasFreeTrial(true)
                .unitName("unit_name")
                .state("published")
                .bullets(List.of("bullet"))
                .build();
    }

    public static GitHubMarketplacePurchase marketplacePurchase() {
        return GitHubMarketplacePurchaseBuilder.builder()
                .url("url")
                .type("type")
                .id(3_000_000_000L)
                .login("login")
                .organizationBillingEmail("organization_billing_email")
                .email("email")
                .marketplacePendingChange(marketplacePurchaseMarketplacePendingChange())
                .marketplacePurchase(marketplacePurchaseMarketplacePurchase())
                .build();
    }

    public static GitHubMarketplacePurchaseMarketplacePendingChange marketplacePurchaseMarketplacePendingChange() {
        return GitHubMarketplacePurchaseMarketplacePendingChangeBuilder.builder()
                .isInstalled(true)
                .effectiveDate(Instant.parse("2026-01-01T00:00:00Z"))
                .unitCount(1)
                .id(3_000_000_000L)
                .plan(marketplaceListingPlan())
                .build();
    }

    public static GitHubMarketplacePurchaseMarketplacePurchase marketplacePurchaseMarketplacePurchase() {
        return GitHubMarketplacePurchaseMarketplacePurchaseBuilder.builder()
                .billingCycle("billing_cycle")
                .nextBillingDate(Instant.parse("2026-01-01T00:00:00Z"))
                .isInstalled(true)
                .unitCount(1)
                .onFreeTrial(true)
                .freeTrialEndsOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .plan(marketplaceListingPlan())
                .build();
    }

    public static GitHubResetTokenPayload resetTokenPayload() {
        return GitHubResetTokenPayloadBuilder.builder()
                .accessToken("access_token")
                .build();
    }

    public static GitHubScopeTokenPayload scopeTokenPayload() {
        return GitHubScopeTokenPayloadBuilder.builder()
                .accessToken("e72e16c7e42f292c6912e7710c838347ae178b4a")
                .target("octocat")
                .repositories(List.of("rails"))
                .repositoryIds(List.of(3_000_000_000L))
                .permissions(CommonCatalogFixtures.appPermissions())
                .build();
    }

    public static GitHubUpdateWebhookConfigForAppPayload updateWebhookConfigForAppPayload() {
        return GitHubUpdateWebhookConfigForAppPayloadBuilder.builder()
                .url("https://example.com/webhook")
                .contentType("\"json\"")
                .secret("\"********\"")
                .insecureSsl(GitHubWebhookConfigInsecureSsl.of("text"))
                .build();
    }

    public static GitHubUserMarketplacePurchase userMarketplacePurchase() {
        return GitHubUserMarketplacePurchaseBuilder.builder()
                .billingCycle("monthly")
                .nextBillingDate(Instant.parse("2026-01-01T00:00:00Z"))
                .unitCount(1)
                .onFreeTrial(true)
                .freeTrialEndsOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .account(marketplaceAccount())
                .plan(marketplaceListingPlan())
                .build();
    }
}
