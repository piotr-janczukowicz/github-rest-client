package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSelectedActionsBuilder {

    private Boolean githubOwnedAllowed;
    private Boolean verifiedAllowed;
    private List<String> patternsAllowed;

    private GitHubSelectedActionsBuilder() {}

    public static GitHubSelectedActionsBuilder builder() {
        return new GitHubSelectedActionsBuilder();
    }

    public static GitHubSelectedActionsBuilder builder(final GitHubSelectedActions from) {
        return new GitHubSelectedActionsBuilder()
                .githubOwnedAllowed(from.githubOwnedAllowed())
                .verifiedAllowed(from.verifiedAllowed())
                .patternsAllowed(from.patternsAllowed());
    }

    public GitHubSelectedActionsBuilder githubOwnedAllowed(final Boolean githubOwnedAllowed) {
        this.githubOwnedAllowed = githubOwnedAllowed;
        return this;
    }

    public GitHubSelectedActionsBuilder verifiedAllowed(final Boolean verifiedAllowed) {
        this.verifiedAllowed = verifiedAllowed;
        return this;
    }

    public GitHubSelectedActionsBuilder patternsAllowed(final List<String> patternsAllowed) {
        this.patternsAllowed = patternsAllowed;
        return this;
    }

    public GitHubSelectedActions build() {
        return new GitHubSelectedActions(githubOwnedAllowed, verifiedAllowed, patternsAllowed);
    }
}
