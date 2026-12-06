package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateRepositoryPayloadBuilder {

    private String name;
    private String description;
    private String homepage;
    private Boolean isPrivate;
    private GitHubRepositoryVisibility visibility;
    private OptionalNull<GitHubUpdateRepositorySecurityAndAnalysis> securityAndAnalysis;
    private Boolean hasIssues;
    private Boolean hasProjects;
    private Boolean hasWiki;
    private Boolean hasPullRequests;
    private GitHubPullRequestCreationPolicy pullRequestCreationPolicy;
    private Boolean isTemplate;
    private String defaultBranch;
    private Boolean allowSquashMerge;
    private Boolean allowMergeCommit;
    private Boolean allowRebaseMerge;
    private Boolean allowAutoMerge;
    private Boolean deleteBranchOnMerge;
    private Boolean allowUpdateBranch;
    private Boolean useSquashPrTitleAsDefault;
    private GitHubSquashMergeCommitTitle squashMergeCommitTitle;
    private GitHubSquashMergeCommitMessage squashMergeCommitMessage;
    private GitHubMergeCommitTitle mergeCommitTitle;
    private GitHubMergeCommitMessage mergeCommitMessage;
    private Boolean archived;
    private Boolean allowForking;
    private Boolean webCommitSignoffRequired;

    private GitHubUpdateRepositoryPayloadBuilder() {}

    public static GitHubUpdateRepositoryPayloadBuilder builder() {
        return new GitHubUpdateRepositoryPayloadBuilder();
    }

    public static GitHubUpdateRepositoryPayloadBuilder builder(final GitHubUpdateRepositoryPayload from) {
        return new GitHubUpdateRepositoryPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .homepage(from.homepage())
                .isPrivate(from.isPrivate())
                .visibility(from.visibility())
                .securityAndAnalysis(from.securityAndAnalysis())
                .hasIssues(from.hasIssues())
                .hasProjects(from.hasProjects())
                .hasWiki(from.hasWiki())
                .hasPullRequests(from.hasPullRequests())
                .pullRequestCreationPolicy(from.pullRequestCreationPolicy())
                .isTemplate(from.isTemplate())
                .defaultBranch(from.defaultBranch())
                .allowSquashMerge(from.allowSquashMerge())
                .allowMergeCommit(from.allowMergeCommit())
                .allowRebaseMerge(from.allowRebaseMerge())
                .allowAutoMerge(from.allowAutoMerge())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .allowUpdateBranch(from.allowUpdateBranch())
                .useSquashPrTitleAsDefault(from.useSquashPrTitleAsDefault())
                .squashMergeCommitTitle(from.squashMergeCommitTitle())
                .squashMergeCommitMessage(from.squashMergeCommitMessage())
                .mergeCommitTitle(from.mergeCommitTitle())
                .mergeCommitMessage(from.mergeCommitMessage())
                .archived(from.archived())
                .allowForking(from.allowForking())
                .webCommitSignoffRequired(from.webCommitSignoffRequired());
    }

    public GitHubUpdateRepositoryPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder securityAndAnalysis(final OptionalNull<GitHubUpdateRepositorySecurityAndAnalysis> securityAndAnalysis) {
        this.securityAndAnalysis = securityAndAnalysis;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder hasProjects(final Boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder pullRequestCreationPolicy(final GitHubPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder allowUpdateBranch(final Boolean allowUpdateBranch) {
        this.allowUpdateBranch = allowUpdateBranch;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder useSquashPrTitleAsDefault(final Boolean useSquashPrTitleAsDefault) {
        this.useSquashPrTitleAsDefault = useSquashPrTitleAsDefault;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder squashMergeCommitTitle(final GitHubSquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder squashMergeCommitMessage(final GitHubSquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder mergeCommitTitle(final GitHubMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder mergeCommitMessage(final GitHubMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubUpdateRepositoryPayloadBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubUpdateRepositoryPayload build() {
        return new GitHubUpdateRepositoryPayload(name, description, homepage, isPrivate, visibility, securityAndAnalysis, hasIssues, hasProjects, hasWiki, hasPullRequests, pullRequestCreationPolicy, isTemplate, defaultBranch, allowSquashMerge, allowMergeCommit, allowRebaseMerge, allowAutoMerge, deleteBranchOnMerge, allowUpdateBranch, useSquashPrTitleAsDefault, squashMergeCommitTitle, squashMergeCommitMessage, mergeCommitTitle, mergeCommitMessage, archived, allowForking, webCommitSignoffRequired);
    }
}
