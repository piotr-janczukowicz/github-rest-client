package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetConsumedLicensesBuilder {

    private Integer totalSeatsConsumed;
    private Integer totalSeatsPurchased;
    private List<GitHubGetConsumedLicensesUser> users;

    private GitHubGetConsumedLicensesBuilder() {}

    public static GitHubGetConsumedLicensesBuilder builder() {
        return new GitHubGetConsumedLicensesBuilder();
    }

    public static GitHubGetConsumedLicensesBuilder builder(final GitHubGetConsumedLicenses from) {
        return new GitHubGetConsumedLicensesBuilder()
                .totalSeatsConsumed(from.totalSeatsConsumed())
                .totalSeatsPurchased(from.totalSeatsPurchased())
                .users(from.users());
    }

    public GitHubGetConsumedLicensesBuilder totalSeatsConsumed(final Integer totalSeatsConsumed) {
        this.totalSeatsConsumed = totalSeatsConsumed;
        return this;
    }

    public GitHubGetConsumedLicensesBuilder totalSeatsPurchased(final Integer totalSeatsPurchased) {
        this.totalSeatsPurchased = totalSeatsPurchased;
        return this;
    }

    public GitHubGetConsumedLicensesBuilder users(final List<GitHubGetConsumedLicensesUser> users) {
        this.users = users;
        return this;
    }

    public GitHubGetConsumedLicenses build() {
        return new GitHubGetConsumedLicenses(totalSeatsConsumed, totalSeatsPurchased, users);
    }
}
