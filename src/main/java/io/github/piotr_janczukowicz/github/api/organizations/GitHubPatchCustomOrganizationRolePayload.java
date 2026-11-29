package io.github.piotr_janczukowicz.github.api.organizations;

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
public record GitHubPatchCustomOrganizationRolePayload(
        @Nullable String name,
        @Nullable String description,
        @Nullable List<String> permissions,
        @Nullable GitHubCustomOrganizationRoleUpdateBaseRole baseRole) {
    public GitHubPatchCustomOrganizationRolePayload {
        permissions = ListUtils.copy(permissions);
    }
}
