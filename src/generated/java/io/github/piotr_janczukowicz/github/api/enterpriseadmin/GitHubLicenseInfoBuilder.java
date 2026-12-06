package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLicenseInfoBuilder {

    private GitHubLicenseInfoSeats seats;
    private Integer seatsUsed;
    private GitHubLicenseInfoSeatsAvailable seatsAvailable;
    private String kind;
    private Integer daysUntilExpiration;
    private String expireAt;

    private GitHubLicenseInfoBuilder() {}

    public static GitHubLicenseInfoBuilder builder() {
        return new GitHubLicenseInfoBuilder();
    }

    public static GitHubLicenseInfoBuilder builder(final GitHubLicenseInfo from) {
        return new GitHubLicenseInfoBuilder()
                .seats(from.seats())
                .seatsUsed(from.seatsUsed())
                .seatsAvailable(from.seatsAvailable())
                .kind(from.kind())
                .daysUntilExpiration(from.daysUntilExpiration())
                .expireAt(from.expireAt());
    }

    public GitHubLicenseInfoBuilder seats(final GitHubLicenseInfoSeats seats) {
        this.seats = seats;
        return this;
    }

    public GitHubLicenseInfoBuilder seatsUsed(final Integer seatsUsed) {
        this.seatsUsed = seatsUsed;
        return this;
    }

    public GitHubLicenseInfoBuilder seatsAvailable(final GitHubLicenseInfoSeatsAvailable seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
        return this;
    }

    public GitHubLicenseInfoBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public GitHubLicenseInfoBuilder daysUntilExpiration(final Integer daysUntilExpiration) {
        this.daysUntilExpiration = daysUntilExpiration;
        return this;
    }

    public GitHubLicenseInfoBuilder expireAt(final String expireAt) {
        this.expireAt = expireAt;
        return this;
    }

    public GitHubLicenseInfo build() {
        return new GitHubLicenseInfo(seats, seatsUsed, seatsAvailable, kind, daysUntilExpiration, expireAt);
    }
}
