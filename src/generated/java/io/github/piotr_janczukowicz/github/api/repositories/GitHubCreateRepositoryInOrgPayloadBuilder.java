package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import java.util.Map;

@Generated
public final class GitHubCreateRepositoryInOrgPayloadBuilder {

    private String name;
    private String description;
    private String homepage;
    private Boolean isPrivate;
    private GitHubRepositoryVisibility visibility;
    private Boolean hasIssues;
    private Boolean hasProjects;
    private Boolean hasWiki;
    private Boolean hasDownloads;
    private Boolean isTemplate;
    private Long teamId;
    private Boolean autoInit;
    private String gitignoreTemplate;
    private String licenseTemplate;
    private Boolean allowSquashMerge;
    private Boolean allowMergeCommit;
    private Boolean allowRebaseMerge;
    private Boolean allowAutoMerge;
    private Boolean deleteBranchOnMerge;
    private Boolean useSquashPrTitleAsDefault;
    private GitHubSquashMergeCommitTitle squashMergeCommitTitle;
    private GitHubSquashMergeCommitMessage squashMergeCommitMessage;
    private GitHubMergeCommitTitle mergeCommitTitle;
    private GitHubMergeCommitMessage mergeCommitMessage;
    private GitHubCreateRepositoryInOrgHashAlgorithm hashAlgorithm;
    private Map<String, Object> customProperties;

    private GitHubCreateRepositoryInOrgPayloadBuilder() {}

    public static GitHubCreateRepositoryInOrgPayloadBuilder builder() {
        return new GitHubCreateRepositoryInOrgPayloadBuilder();
    }

    public static GitHubCreateRepositoryInOrgPayloadBuilder builder(final GitHubCreateRepositoryInOrgPayload from) {
        return new GitHubCreateRepositoryInOrgPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .homepage(from.homepage())
                .isPrivate(from.isPrivate())
                .visibility(from.visibility())
                .hasIssues(from.hasIssues())
                .hasProjects(from.hasProjects())
                .hasWiki(from.hasWiki())
                .hasDownloads(from.hasDownloads())
                .isTemplate(from.isTemplate())
                .teamId(from.teamId())
                .autoInit(from.autoInit())
                .gitignoreTemplate(from.gitignoreTemplate())
                .licenseTemplate(from.licenseTemplate())
                .allowSquashMerge(from.allowSquashMerge())
                .allowMergeCommit(from.allowMergeCommit())
                .allowRebaseMerge(from.allowRebaseMerge())
                .allowAutoMerge(from.allowAutoMerge())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .useSquashPrTitleAsDefault(from.useSquashPrTitleAsDefault())
                .squashMergeCommitTitle(from.squashMergeCommitTitle())
                .squashMergeCommitMessage(from.squashMergeCommitMessage())
                .mergeCommitTitle(from.mergeCommitTitle())
                .mergeCommitMessage(from.mergeCommitMessage())
                .hashAlgorithm(from.hashAlgorithm())
                .customProperties(from.customProperties());
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder hasProjects(final Boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder hasDownloads(final Boolean hasDownloads) {
        this.hasDownloads = hasDownloads;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder teamId(final Long teamId) {
        this.teamId = teamId;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder autoInit(final Boolean autoInit) {
        this.autoInit = autoInit;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder gitignoreTemplate(final String gitignoreTemplate) {
        this.gitignoreTemplate = gitignoreTemplate;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder licenseTemplate(final String licenseTemplate) {
        this.licenseTemplate = licenseTemplate;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder useSquashPrTitleAsDefault(final Boolean useSquashPrTitleAsDefault) {
        this.useSquashPrTitleAsDefault = useSquashPrTitleAsDefault;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder squashMergeCommitTitle(final GitHubSquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder squashMergeCommitMessage(final GitHubSquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder mergeCommitTitle(final GitHubMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder mergeCommitMessage(final GitHubMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder hashAlgorithm(final GitHubCreateRepositoryInOrgHashAlgorithm hashAlgorithm) {
        this.hashAlgorithm = hashAlgorithm;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayloadBuilder customProperties(final Map<String, Object> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubCreateRepositoryInOrgPayload build() {
        return new GitHubCreateRepositoryInOrgPayload(name, description, homepage, isPrivate, visibility, hasIssues, hasProjects, hasWiki, hasDownloads, isTemplate, teamId, autoInit, gitignoreTemplate, licenseTemplate, allowSquashMerge, allowMergeCommit, allowRebaseMerge, allowAutoMerge, deleteBranchOnMerge, useSquashPrTitleAsDefault, squashMergeCommitTitle, squashMergeCommitMessage, mergeCommitTitle, mergeCommitMessage, hashAlgorithm, customProperties);
    }
}
