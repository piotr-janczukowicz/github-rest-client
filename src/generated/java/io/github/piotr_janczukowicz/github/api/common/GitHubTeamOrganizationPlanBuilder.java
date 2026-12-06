package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamOrganizationPlanBuilder {

    private String name;
    private int space;
    private int privateRepos;
    private Integer filledSeats;
    private Integer seats;

    private GitHubTeamOrganizationPlanBuilder() {}

    public static GitHubTeamOrganizationPlanBuilder builder() {
        return new GitHubTeamOrganizationPlanBuilder();
    }

    public static GitHubTeamOrganizationPlanBuilder builder(final GitHubTeamOrganizationPlan from) {
        return new GitHubTeamOrganizationPlanBuilder()
                .name(from.name())
                .space(from.space())
                .privateRepos(from.privateRepos())
                .filledSeats(from.filledSeats())
                .seats(from.seats());
    }

    public GitHubTeamOrganizationPlanBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTeamOrganizationPlanBuilder space(final int space) {
        this.space = space;
        return this;
    }

    public GitHubTeamOrganizationPlanBuilder privateRepos(final int privateRepos) {
        this.privateRepos = privateRepos;
        return this;
    }

    public GitHubTeamOrganizationPlanBuilder filledSeats(final Integer filledSeats) {
        this.filledSeats = filledSeats;
        return this;
    }

    public GitHubTeamOrganizationPlanBuilder seats(final Integer seats) {
        this.seats = seats;
        return this;
    }

    public GitHubTeamOrganizationPlan build() {
        return new GitHubTeamOrganizationPlan(name, space, privateRepos, filledSeats, seats);
    }
}
