package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsCacheUsagesBuilder {

    private int totalCount;
    private List<GitHubActionsCacheUsageByRepository> repositoryCacheUsages;

    private GitHubActionsCacheUsagesBuilder() {}

    public static GitHubActionsCacheUsagesBuilder builder() {
        return new GitHubActionsCacheUsagesBuilder();
    }

    public static GitHubActionsCacheUsagesBuilder builder(final GitHubActionsCacheUsages from) {
        return new GitHubActionsCacheUsagesBuilder()
                .totalCount(from.totalCount())
                .repositoryCacheUsages(from.repositoryCacheUsages());
    }

    public GitHubActionsCacheUsagesBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsCacheUsagesBuilder repositoryCacheUsages(final List<GitHubActionsCacheUsageByRepository> repositoryCacheUsages) {
        this.repositoryCacheUsages = repositoryCacheUsages;
        return this;
    }

    public GitHubActionsCacheUsages build() {
        return new GitHubActionsCacheUsages(totalCount, repositoryCacheUsages);
    }
}
