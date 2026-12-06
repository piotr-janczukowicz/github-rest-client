package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestoneState;
import java.time.Instant;

@Generated
public final class GitHubCreateMilestonePayloadBuilder {

    private String title;
    private GitHubMilestoneState state;
    private String description;
    private Instant dueOn;

    private GitHubCreateMilestonePayloadBuilder() {}

    public static GitHubCreateMilestonePayloadBuilder builder() {
        return new GitHubCreateMilestonePayloadBuilder();
    }

    public static GitHubCreateMilestonePayloadBuilder builder(final GitHubCreateMilestonePayload from) {
        return new GitHubCreateMilestonePayloadBuilder()
                .title(from.title())
                .state(from.state())
                .description(from.description())
                .dueOn(from.dueOn());
    }

    public GitHubCreateMilestonePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreateMilestonePayloadBuilder state(final GitHubMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubCreateMilestonePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateMilestonePayloadBuilder dueOn(final Instant dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubCreateMilestonePayload build() {
        return new GitHubCreateMilestonePayload(title, state, description, dueOn);
    }
}
