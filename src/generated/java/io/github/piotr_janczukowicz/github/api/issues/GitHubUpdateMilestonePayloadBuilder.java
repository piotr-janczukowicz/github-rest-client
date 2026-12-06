package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestoneState;
import java.time.Instant;

@Generated
public final class GitHubUpdateMilestonePayloadBuilder {

    private String title;
    private GitHubMilestoneState state;
    private String description;
    private Instant dueOn;

    private GitHubUpdateMilestonePayloadBuilder() {}

    public static GitHubUpdateMilestonePayloadBuilder builder() {
        return new GitHubUpdateMilestonePayloadBuilder();
    }

    public static GitHubUpdateMilestonePayloadBuilder builder(final GitHubUpdateMilestonePayload from) {
        return new GitHubUpdateMilestonePayloadBuilder()
                .title(from.title())
                .state(from.state())
                .description(from.description())
                .dueOn(from.dueOn());
    }

    public GitHubUpdateMilestonePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubUpdateMilestonePayloadBuilder state(final GitHubMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateMilestonePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateMilestonePayloadBuilder dueOn(final Instant dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubUpdateMilestonePayload build() {
        return new GitHubUpdateMilestonePayload(title, state, description, dueOn);
    }
}
