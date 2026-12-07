package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;

@Generated
public final class GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder {

    private String name;
    private String description;
    private String homepage;
    private Boolean isPrivate;
    private Boolean hasIssues;
    private Boolean hasProjects;
    private Boolean hasWiki;
    private Boolean hasDiscussions;
    private Long teamId;
    private Boolean autoInit;
    private String gitignoreTemplate;
    private String licenseTemplate;
    private Boolean allowSquashMerge;
    private Boolean allowMergeCommit;
    private Boolean allowRebaseMerge;
    private Boolean allowAutoMerge;
    private Boolean deleteBranchOnMerge;
    private GitHubSquashMergeCommitTitle squashMergeCommitTitle;
    private GitHubSquashMergeCommitMessage squashMergeCommitMessage;
    private GitHubMergeCommitTitle mergeCommitTitle;
    private GitHubMergeCommitMessage mergeCommitMessage;
    private Boolean hasDownloads;
    private Boolean isTemplate;
    private GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm hashAlgorithm;

    private GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder() {}

    public static GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder builder() {
        return new GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder();
    }

    public static GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder builder(final GitHubCreateRepositoryForAuthenticatedUserPayload from) {
        return new GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .homepage(from.homepage())
                .isPrivate(from.isPrivate())
                .hasIssues(from.hasIssues())
                .hasProjects(from.hasProjects())
                .hasWiki(from.hasWiki())
                .hasDiscussions(from.hasDiscussions())
                .teamId(from.teamId())
                .autoInit(from.autoInit())
                .gitignoreTemplate(from.gitignoreTemplate())
                .licenseTemplate(from.licenseTemplate())
                .allowSquashMerge(from.allowSquashMerge())
                .allowMergeCommit(from.allowMergeCommit())
                .allowRebaseMerge(from.allowRebaseMerge())
                .allowAutoMerge(from.allowAutoMerge())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .squashMergeCommitTitle(from.squashMergeCommitTitle())
                .squashMergeCommitMessage(from.squashMergeCommitMessage())
                .mergeCommitTitle(from.mergeCommitTitle())
                .mergeCommitMessage(from.mergeCommitMessage())
                .hasDownloads(from.hasDownloads())
                .isTemplate(from.isTemplate())
                .hashAlgorithm(from.hashAlgorithm());
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder hasProjects(final Boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder hasDiscussions(final Boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder teamId(final Long teamId) {
        this.teamId = teamId;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder autoInit(final Boolean autoInit) {
        this.autoInit = autoInit;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder gitignoreTemplate(final String gitignoreTemplate) {
        this.gitignoreTemplate = gitignoreTemplate;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder licenseTemplate(final String licenseTemplate) {
        this.licenseTemplate = licenseTemplate;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder squashMergeCommitTitle(final GitHubSquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder squashMergeCommitMessage(final GitHubSquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder mergeCommitTitle(final GitHubMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder mergeCommitMessage(final GitHubMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder hasDownloads(final Boolean hasDownloads) {
        this.hasDownloads = hasDownloads;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder hashAlgorithm(final GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm hashAlgorithm) {
        this.hashAlgorithm = hashAlgorithm;
        return this;
    }

    public GitHubCreateRepositoryForAuthenticatedUserPayload build() {
        return new GitHubCreateRepositoryForAuthenticatedUserPayload(name, description, homepage, isPrivate, hasIssues, hasProjects, hasWiki, hasDiscussions, teamId, autoInit, gitignoreTemplate, licenseTemplate, allowSquashMerge, allowMergeCommit, allowRebaseMerge, allowAutoMerge, deleteBranchOnMerge, squashMergeCommitTitle, squashMergeCommitMessage, mergeCommitTitle, mergeCommitMessage, hasDownloads, isTemplate, hashAlgorithm);
    }
}
