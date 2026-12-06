package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCodeScanningVariantAnalysisRepositoryBuilder {

    private long id;
    private String name;
    private String fullName;
    private boolean isPrivate;
    private int stargazersCount;
    private Instant updatedAt;

    private GitHubCodeScanningVariantAnalysisRepositoryBuilder() {}

    public static GitHubCodeScanningVariantAnalysisRepositoryBuilder builder() {
        return new GitHubCodeScanningVariantAnalysisRepositoryBuilder();
    }

    public static GitHubCodeScanningVariantAnalysisRepositoryBuilder builder(final GitHubCodeScanningVariantAnalysisRepository from) {
        return new GitHubCodeScanningVariantAnalysisRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .fullName(from.fullName())
                .isPrivate(from.isPrivate())
                .stargazersCount(from.stargazersCount())
                .updatedAt(from.updatedAt());
    }

    public GitHubCodeScanningVariantAnalysisRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepositoryBuilder stargazersCount(final int stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepositoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepository build() {
        return new GitHubCodeScanningVariantAnalysisRepository(id, name, fullName, isPrivate, stargazersCount, updatedAt);
    }
}
