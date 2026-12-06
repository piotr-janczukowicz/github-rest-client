package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;

@Generated
public final class GitHubMemberEventBuilder {

    private String action;
    private GitHubSimpleUser member;

    private GitHubMemberEventBuilder() {}

    public static GitHubMemberEventBuilder builder() {
        return new GitHubMemberEventBuilder();
    }

    public static GitHubMemberEventBuilder builder(final GitHubMemberEvent from) {
        return new GitHubMemberEventBuilder()
                .action(from.action())
                .member(from.member());
    }

    public GitHubMemberEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubMemberEventBuilder member(final GitHubSimpleUser member) {
        this.member = member;
        return this;
    }

    public GitHubMemberEvent build() {
        return new GitHubMemberEvent(action, member);
    }
}
