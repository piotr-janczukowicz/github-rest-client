package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubOrganizationCustomRepositoryRole(
        long id,
        String name,
        @Nullable String description,
        GitHubOrganizationCustomRepositoryRoleBaseRole baseRole,
        List<String> permissions,
        GitHubSimpleUser organization,
        Instant createdAt,
        Instant updatedAt) {
    public GitHubOrganizationCustomRepositoryRole {
        requireNonNull(name, "name");
        requireNonNull(baseRole, "baseRole");
        requireNonNull(permissions, "permissions");
        requireNonNull(organization, "organization");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
