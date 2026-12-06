package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPublicMonitoringRepositoryBuilder {

    private String name;
    private String fullName;
    private boolean isPrivate;
    private String htmlUrl;

    private GitHubPublicMonitoringRepositoryBuilder() {}

    public static GitHubPublicMonitoringRepositoryBuilder builder() {
        return new GitHubPublicMonitoringRepositoryBuilder();
    }

    public static GitHubPublicMonitoringRepositoryBuilder builder(final GitHubPublicMonitoringRepository from) {
        return new GitHubPublicMonitoringRepositoryBuilder()
                .name(from.name())
                .fullName(from.fullName())
                .isPrivate(from.isPrivate())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubPublicMonitoringRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPublicMonitoringRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubPublicMonitoringRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubPublicMonitoringRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPublicMonitoringRepository build() {
        return new GitHubPublicMonitoringRepository(name, fullName, isPrivate, htmlUrl);
    }
}
