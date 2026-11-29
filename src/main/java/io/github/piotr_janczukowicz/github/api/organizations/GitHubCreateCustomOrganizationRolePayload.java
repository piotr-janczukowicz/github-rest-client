package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubCreateCustomOrganizationRolePayload(
        String name,
        @Nullable String description,
        List<String> permissions,
        @Nullable GitHubCustomOrganizationRoleCreateBaseRole baseRole) {
    public GitHubCreateCustomOrganizationRolePayload {
        requireNonNull(name, "name");
        permissions = ListUtils.copyOf(permissions, "permissions");
    }
}
