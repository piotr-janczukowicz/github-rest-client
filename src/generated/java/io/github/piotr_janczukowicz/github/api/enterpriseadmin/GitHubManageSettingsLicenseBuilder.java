package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubManageSettingsLicenseBuilder {

    private Integer seats;
    private Boolean evaluation;
    private Boolean perpetual;
    private Boolean unlimitedSeating;
    private String supportKey;
    private Boolean sshAllowed;
    private Boolean clusterSupport;
    private Instant expireAt;

    private GitHubManageSettingsLicenseBuilder() {}

    public static GitHubManageSettingsLicenseBuilder builder() {
        return new GitHubManageSettingsLicenseBuilder();
    }

    public static GitHubManageSettingsLicenseBuilder builder(final GitHubManageSettingsLicense from) {
        return new GitHubManageSettingsLicenseBuilder()
                .seats(from.seats())
                .evaluation(from.evaluation())
                .perpetual(from.perpetual())
                .unlimitedSeating(from.unlimitedSeating())
                .supportKey(from.supportKey())
                .sshAllowed(from.sshAllowed())
                .clusterSupport(from.clusterSupport())
                .expireAt(from.expireAt());
    }

    public GitHubManageSettingsLicenseBuilder seats(final Integer seats) {
        this.seats = seats;
        return this;
    }

    public GitHubManageSettingsLicenseBuilder evaluation(final Boolean evaluation) {
        this.evaluation = evaluation;
        return this;
    }

    public GitHubManageSettingsLicenseBuilder perpetual(final Boolean perpetual) {
        this.perpetual = perpetual;
        return this;
    }

    public GitHubManageSettingsLicenseBuilder unlimitedSeating(final Boolean unlimitedSeating) {
        this.unlimitedSeating = unlimitedSeating;
        return this;
    }

    public GitHubManageSettingsLicenseBuilder supportKey(final String supportKey) {
        this.supportKey = supportKey;
        return this;
    }

    public GitHubManageSettingsLicenseBuilder sshAllowed(final Boolean sshAllowed) {
        this.sshAllowed = sshAllowed;
        return this;
    }

    public GitHubManageSettingsLicenseBuilder clusterSupport(final Boolean clusterSupport) {
        this.clusterSupport = clusterSupport;
        return this;
    }

    public GitHubManageSettingsLicenseBuilder expireAt(final Instant expireAt) {
        this.expireAt = expireAt;
        return this;
    }

    public GitHubManageSettingsLicense build() {
        return new GitHubManageSettingsLicense(seats, evaluation, perpetual, unlimitedSeating, supportKey, sshAllowed, clusterSupport, expireAt);
    }
}
