package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubAdvancedSecurityActiveCommittersUserBuilder {

    private String userLogin;
    private LocalDate lastPushedDate;
    private String lastPushedEmail;

    private GitHubAdvancedSecurityActiveCommittersUserBuilder() {}

    public static GitHubAdvancedSecurityActiveCommittersUserBuilder builder() {
        return new GitHubAdvancedSecurityActiveCommittersUserBuilder();
    }

    public static GitHubAdvancedSecurityActiveCommittersUserBuilder builder(final GitHubAdvancedSecurityActiveCommittersUser from) {
        return new GitHubAdvancedSecurityActiveCommittersUserBuilder()
                .userLogin(from.userLogin())
                .lastPushedDate(from.lastPushedDate())
                .lastPushedEmail(from.lastPushedEmail());
    }

    public GitHubAdvancedSecurityActiveCommittersUserBuilder userLogin(final String userLogin) {
        this.userLogin = userLogin;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersUserBuilder lastPushedDate(final LocalDate lastPushedDate) {
        this.lastPushedDate = lastPushedDate;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersUserBuilder lastPushedEmail(final String lastPushedEmail) {
        this.lastPushedEmail = lastPushedEmail;
        return this;
    }

    public GitHubAdvancedSecurityActiveCommittersUser build() {
        return new GitHubAdvancedSecurityActiveCommittersUser(userLogin, lastPushedDate, lastPushedEmail);
    }
}
