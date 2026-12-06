package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGroupResponseMemberBuilder {

    private String value;
    private String ref;
    private String display;

    private GitHubGroupResponseMemberBuilder() {}

    public static GitHubGroupResponseMemberBuilder builder() {
        return new GitHubGroupResponseMemberBuilder();
    }

    public static GitHubGroupResponseMemberBuilder builder(final GitHubGroupResponseMember from) {
        return new GitHubGroupResponseMemberBuilder()
                .value(from.value())
                .ref(from.ref())
                .display(from.display());
    }

    public GitHubGroupResponseMemberBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubGroupResponseMemberBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubGroupResponseMemberBuilder display(final String display) {
        this.display = display;
        return this;
    }

    public GitHubGroupResponseMember build() {
        return new GitHubGroupResponseMember(value, ref, display);
    }
}
