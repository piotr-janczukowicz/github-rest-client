package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListRepoAutomationTasksResponseBuilder {

    private List<GitHubListRepoAutomationTasksTask> tasks;

    private GitHubListRepoAutomationTasksResponseBuilder() {}

    public static GitHubListRepoAutomationTasksResponseBuilder builder() {
        return new GitHubListRepoAutomationTasksResponseBuilder();
    }

    public static GitHubListRepoAutomationTasksResponseBuilder builder(final GitHubListRepoAutomationTasksResponse from) {
        return new GitHubListRepoAutomationTasksResponseBuilder()
                .tasks(from.tasks());
    }

    public GitHubListRepoAutomationTasksResponseBuilder tasks(final List<GitHubListRepoAutomationTasksTask> tasks) {
        this.tasks = tasks;
        return this;
    }

    public GitHubListRepoAutomationTasksResponse build() {
        return new GitHubListRepoAutomationTasksResponse(tasks);
    }
}
