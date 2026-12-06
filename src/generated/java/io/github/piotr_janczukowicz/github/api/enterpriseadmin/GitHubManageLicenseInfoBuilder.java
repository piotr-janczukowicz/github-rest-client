package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubManageLicenseInfoBuilder {

    private Boolean advancedSecurityEnabled;
    private Integer advancedSecuritySeats;
    private Boolean clusterSupport;
    private String company;
    private Boolean croquetSupport;
    private Boolean customTerms;
    private Boolean evaluation;
    private Instant expireAt;
    private Boolean insightsEnabled;
    private Instant insightsExpireAt;
    private Instant learningLabEvaluationExpires;
    private Integer learningLabSeats;
    private Boolean perpetual;
    private String referenceNumber;
    private Integer seats;
    private Boolean sshAllowed;
    private String supportKey;
    private Boolean unlimitedSeating;

    private GitHubManageLicenseInfoBuilder() {}

    public static GitHubManageLicenseInfoBuilder builder() {
        return new GitHubManageLicenseInfoBuilder();
    }

    public static GitHubManageLicenseInfoBuilder builder(final GitHubManageLicenseInfo from) {
        return new GitHubManageLicenseInfoBuilder()
                .advancedSecurityEnabled(from.advancedSecurityEnabled())
                .advancedSecuritySeats(from.advancedSecuritySeats())
                .clusterSupport(from.clusterSupport())
                .company(from.company())
                .croquetSupport(from.croquetSupport())
                .customTerms(from.customTerms())
                .evaluation(from.evaluation())
                .expireAt(from.expireAt())
                .insightsEnabled(from.insightsEnabled())
                .insightsExpireAt(from.insightsExpireAt())
                .learningLabEvaluationExpires(from.learningLabEvaluationExpires())
                .learningLabSeats(from.learningLabSeats())
                .perpetual(from.perpetual())
                .referenceNumber(from.referenceNumber())
                .seats(from.seats())
                .sshAllowed(from.sshAllowed())
                .supportKey(from.supportKey())
                .unlimitedSeating(from.unlimitedSeating());
    }

    public GitHubManageLicenseInfoBuilder advancedSecurityEnabled(final Boolean advancedSecurityEnabled) {
        this.advancedSecurityEnabled = advancedSecurityEnabled;
        return this;
    }

    public GitHubManageLicenseInfoBuilder advancedSecuritySeats(final Integer advancedSecuritySeats) {
        this.advancedSecuritySeats = advancedSecuritySeats;
        return this;
    }

    public GitHubManageLicenseInfoBuilder clusterSupport(final Boolean clusterSupport) {
        this.clusterSupport = clusterSupport;
        return this;
    }

    public GitHubManageLicenseInfoBuilder company(final String company) {
        this.company = company;
        return this;
    }

    public GitHubManageLicenseInfoBuilder croquetSupport(final Boolean croquetSupport) {
        this.croquetSupport = croquetSupport;
        return this;
    }

    public GitHubManageLicenseInfoBuilder customTerms(final Boolean customTerms) {
        this.customTerms = customTerms;
        return this;
    }

    public GitHubManageLicenseInfoBuilder evaluation(final Boolean evaluation) {
        this.evaluation = evaluation;
        return this;
    }

    public GitHubManageLicenseInfoBuilder expireAt(final Instant expireAt) {
        this.expireAt = expireAt;
        return this;
    }

    public GitHubManageLicenseInfoBuilder insightsEnabled(final Boolean insightsEnabled) {
        this.insightsEnabled = insightsEnabled;
        return this;
    }

    public GitHubManageLicenseInfoBuilder insightsExpireAt(final Instant insightsExpireAt) {
        this.insightsExpireAt = insightsExpireAt;
        return this;
    }

    public GitHubManageLicenseInfoBuilder learningLabEvaluationExpires(final Instant learningLabEvaluationExpires) {
        this.learningLabEvaluationExpires = learningLabEvaluationExpires;
        return this;
    }

    public GitHubManageLicenseInfoBuilder learningLabSeats(final Integer learningLabSeats) {
        this.learningLabSeats = learningLabSeats;
        return this;
    }

    public GitHubManageLicenseInfoBuilder perpetual(final Boolean perpetual) {
        this.perpetual = perpetual;
        return this;
    }

    public GitHubManageLicenseInfoBuilder referenceNumber(final String referenceNumber) {
        this.referenceNumber = referenceNumber;
        return this;
    }

    public GitHubManageLicenseInfoBuilder seats(final Integer seats) {
        this.seats = seats;
        return this;
    }

    public GitHubManageLicenseInfoBuilder sshAllowed(final Boolean sshAllowed) {
        this.sshAllowed = sshAllowed;
        return this;
    }

    public GitHubManageLicenseInfoBuilder supportKey(final String supportKey) {
        this.supportKey = supportKey;
        return this;
    }

    public GitHubManageLicenseInfoBuilder unlimitedSeating(final Boolean unlimitedSeating) {
        this.unlimitedSeating = unlimitedSeating;
        return this;
    }

    public GitHubManageLicenseInfo build() {
        return new GitHubManageLicenseInfo(advancedSecurityEnabled, advancedSecuritySeats, clusterSupport, company, croquetSupport, customTerms, evaluation, expireAt, insightsEnabled, insightsExpireAt, learningLabEvaluationExpires, learningLabSeats, perpetual, referenceNumber, seats, sshAllowed, supportKey, unlimitedSeating);
    }
}
