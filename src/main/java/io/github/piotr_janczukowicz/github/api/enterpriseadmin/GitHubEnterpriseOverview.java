package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubEnterpriseOverview(
        @Nullable GitHubEnterpriseRepositoryOverview repos,
        @Nullable GitHubEnterpriseHookOverview hooks,
        @Nullable GitHubEnterpriseOverviewPages pages,
        @Nullable GitHubEnterpriseOrganizationOverview orgs,
        @Nullable GitHubEnterpriseUserOverview users,
        @Nullable GitHubEnterprisePullRequestOverview pulls,
        @Nullable GitHubEnterpriseIssueOverview issues,
        @Nullable GitHubEnterpriseMilestoneOverview milestones,
        @Nullable GitHubEnterpriseGistOverview gists,
        @Nullable GitHubEnterpriseCommentOverview comments) {}
