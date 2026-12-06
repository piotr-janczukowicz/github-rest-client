package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubDependabotRepositoryAccessDetailsBuilder {

    private GitHubDependabotRepositoryAccessDefaultLevel defaultLevel;
    private List<@Nullable GitHubSimpleRepository> accessibleRepositories;

    private GitHubDependabotRepositoryAccessDetailsBuilder() {}

    public static GitHubDependabotRepositoryAccessDetailsBuilder builder() {
        return new GitHubDependabotRepositoryAccessDetailsBuilder();
    }

    public static GitHubDependabotRepositoryAccessDetailsBuilder builder(final GitHubDependabotRepositoryAccessDetails from) {
        return new GitHubDependabotRepositoryAccessDetailsBuilder()
                .defaultLevel(from.defaultLevel())
                .accessibleRepositories(from.accessibleRepositories());
    }

    public GitHubDependabotRepositoryAccessDetailsBuilder defaultLevel(final GitHubDependabotRepositoryAccessDefaultLevel defaultLevel) {
        this.defaultLevel = defaultLevel;
        return this;
    }

    public GitHubDependabotRepositoryAccessDetailsBuilder accessibleRepositories(final List<@Nullable GitHubSimpleRepository> accessibleRepositories) {
        this.accessibleRepositories = accessibleRepositories;
        return this;
    }

    public GitHubDependabotRepositoryAccessDetails build() {
        return new GitHubDependabotRepositoryAccessDetails(defaultLevel, accessibleRepositories);
    }
}
