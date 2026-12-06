package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubExternalGroupMemberBuilder {

    private long memberId;
    private String memberLogin;
    private String memberName;
    private String memberEmail;

    private GitHubExternalGroupMemberBuilder() {}

    public static GitHubExternalGroupMemberBuilder builder() {
        return new GitHubExternalGroupMemberBuilder();
    }

    public static GitHubExternalGroupMemberBuilder builder(final GitHubExternalGroupMember from) {
        return new GitHubExternalGroupMemberBuilder()
                .memberId(from.memberId())
                .memberLogin(from.memberLogin())
                .memberName(from.memberName())
                .memberEmail(from.memberEmail());
    }

    public GitHubExternalGroupMemberBuilder memberId(final long memberId) {
        this.memberId = memberId;
        return this;
    }

    public GitHubExternalGroupMemberBuilder memberLogin(final String memberLogin) {
        this.memberLogin = memberLogin;
        return this;
    }

    public GitHubExternalGroupMemberBuilder memberName(final String memberName) {
        this.memberName = memberName;
        return this;
    }

    public GitHubExternalGroupMemberBuilder memberEmail(final String memberEmail) {
        this.memberEmail = memberEmail;
        return this;
    }

    public GitHubExternalGroupMember build() {
        return new GitHubExternalGroupMember(memberId, memberLogin, memberName, memberEmail);
    }
}
