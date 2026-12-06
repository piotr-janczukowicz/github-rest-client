package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateVariantAnalysisPayloadBuilder {

    private GitHubCodeScanningVariantAnalysisLanguage language;
    private String queryPack;
    private List<String> repositories;
    private List<String> repositoryLists;
    private List<String> repositoryOwners;

    private GitHubCreateVariantAnalysisPayloadBuilder() {}

    public static GitHubCreateVariantAnalysisPayloadBuilder builder() {
        return new GitHubCreateVariantAnalysisPayloadBuilder();
    }

    public static GitHubCreateVariantAnalysisPayloadBuilder builder(final GitHubCreateVariantAnalysisPayload from) {
        return new GitHubCreateVariantAnalysisPayloadBuilder()
                .language(from.language())
                .queryPack(from.queryPack())
                .repositories(from.repositories())
                .repositoryLists(from.repositoryLists())
                .repositoryOwners(from.repositoryOwners());
    }

    public GitHubCreateVariantAnalysisPayloadBuilder language(final GitHubCodeScanningVariantAnalysisLanguage language) {
        this.language = language;
        return this;
    }

    public GitHubCreateVariantAnalysisPayloadBuilder queryPack(final String queryPack) {
        this.queryPack = queryPack;
        return this;
    }

    public GitHubCreateVariantAnalysisPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubCreateVariantAnalysisPayloadBuilder repositoryLists(final List<String> repositoryLists) {
        this.repositoryLists = repositoryLists;
        return this;
    }

    public GitHubCreateVariantAnalysisPayloadBuilder repositoryOwners(final List<String> repositoryOwners) {
        this.repositoryOwners = repositoryOwners;
        return this;
    }

    public GitHubCreateVariantAnalysisPayload build() {
        return new GitHubCreateVariantAnalysisPayload(language, queryPack, repositories, repositoryLists, repositoryOwners);
    }
}
