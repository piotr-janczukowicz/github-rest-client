package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageMaintenanceStatusConnectionServiceBuilder {

    private String name;
    private Integer number;

    private GitHubManageMaintenanceStatusConnectionServiceBuilder() {}

    public static GitHubManageMaintenanceStatusConnectionServiceBuilder builder() {
        return new GitHubManageMaintenanceStatusConnectionServiceBuilder();
    }

    public static GitHubManageMaintenanceStatusConnectionServiceBuilder builder(final GitHubManageMaintenanceStatusConnectionService from) {
        return new GitHubManageMaintenanceStatusConnectionServiceBuilder()
                .name(from.name())
                .number(from.number());
    }

    public GitHubManageMaintenanceStatusConnectionServiceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubManageMaintenanceStatusConnectionServiceBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubManageMaintenanceStatusConnectionService build() {
        return new GitHubManageMaintenanceStatusConnectionService(name, number);
    }
}
