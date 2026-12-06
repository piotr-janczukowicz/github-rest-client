package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListTasksForRepoResponseBuilder {

    private List<GitHubListTasksForRepoTask> tasks;
    private Integer totalActiveCount;
    private Integer totalArchivedCount;

    private GitHubListTasksForRepoResponseBuilder() {}

    public static GitHubListTasksForRepoResponseBuilder builder() {
        return new GitHubListTasksForRepoResponseBuilder();
    }

    public static GitHubListTasksForRepoResponseBuilder builder(final GitHubListTasksForRepoResponse from) {
        return new GitHubListTasksForRepoResponseBuilder()
                .tasks(from.tasks())
                .totalActiveCount(from.totalActiveCount())
                .totalArchivedCount(from.totalArchivedCount());
    }

    public GitHubListTasksForRepoResponseBuilder tasks(final List<GitHubListTasksForRepoTask> tasks) {
        this.tasks = tasks;
        return this;
    }

    public GitHubListTasksForRepoResponseBuilder totalActiveCount(final Integer totalActiveCount) {
        this.totalActiveCount = totalActiveCount;
        return this;
    }

    public GitHubListTasksForRepoResponseBuilder totalArchivedCount(final Integer totalArchivedCount) {
        this.totalArchivedCount = totalArchivedCount;
        return this;
    }

    public GitHubListTasksForRepoResponse build() {
        return new GitHubListTasksForRepoResponse(tasks, totalActiveCount, totalArchivedCount);
    }
}
