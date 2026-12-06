package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterprise;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubEnterpriseRoleBuilder {

    private long id;
    private String name;
    private String description;
    private GitHubEnterpriseRoleSource source;
    private List<String> permissions;
    private GitHubEnterprise enterprise;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubEnterpriseRoleBuilder() {}

    public static GitHubEnterpriseRoleBuilder builder() {
        return new GitHubEnterpriseRoleBuilder();
    }

    public static GitHubEnterpriseRoleBuilder builder(final GitHubEnterpriseRole from) {
        return new GitHubEnterpriseRoleBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .source(from.source())
                .permissions(from.permissions())
                .enterprise(from.enterprise())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubEnterpriseRoleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubEnterpriseRoleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnterpriseRoleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubEnterpriseRoleBuilder source(final GitHubEnterpriseRoleSource source) {
        this.source = source;
        return this;
    }

    public GitHubEnterpriseRoleBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubEnterpriseRoleBuilder enterprise(final GitHubEnterprise enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitHubEnterpriseRoleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEnterpriseRoleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubEnterpriseRole build() {
        return new GitHubEnterpriseRole(id, name, description, source, permissions, enterprise, createdAt, updatedAt);
    }
}
