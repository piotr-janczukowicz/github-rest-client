package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrganizationRole(
        long id,
        String name,
        @Nullable String description,
        @Nullable GitHubOrganizationRoleBaseRole baseRole,
        @Nullable GitHubOrganizationRoleSource source,
        List<String> permissions,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser organization,
        Instant createdAt,
        Instant updatedAt) {
    public GitHubOrganizationRole {
        requireNonNull(name, "name");
        requireNonNull(permissions, "permissions");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
