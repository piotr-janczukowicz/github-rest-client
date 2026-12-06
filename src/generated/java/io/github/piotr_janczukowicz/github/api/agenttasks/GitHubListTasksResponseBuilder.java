package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListTasksResponseBuilder {

    private List<GitHubListTasksTask> tasks;
    private Integer totalActiveCount;
    private Integer totalArchivedCount;

    private GitHubListTasksResponseBuilder() {}

    public static GitHubListTasksResponseBuilder builder() {
        return new GitHubListTasksResponseBuilder();
    }

    public static GitHubListTasksResponseBuilder builder(final GitHubListTasksResponse from) {
        return new GitHubListTasksResponseBuilder()
                .tasks(from.tasks())
                .totalActiveCount(from.totalActiveCount())
                .totalArchivedCount(from.totalArchivedCount());
    }

    public GitHubListTasksResponseBuilder tasks(final List<GitHubListTasksTask> tasks) {
        this.tasks = tasks;
        return this;
    }

    public GitHubListTasksResponseBuilder totalActiveCount(final Integer totalActiveCount) {
        this.totalActiveCount = totalActiveCount;
        return this;
    }

    public GitHubListTasksResponseBuilder totalArchivedCount(final Integer totalArchivedCount) {
        this.totalArchivedCount = totalArchivedCount;
        return this;
    }

    public GitHubListTasksResponse build() {
        return new GitHubListTasksResponse(tasks, totalActiveCount, totalArchivedCount);
    }
}
