package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubCreateCustomRepoRolePayload(
        String name,
        @Nullable OptionalNull<String> description,
        GitHubCustomRepositoryRoleCreateBaseRole baseRole,
        List<String> permissions) {
    public GitHubCreateCustomRepoRolePayload {
        requireNonNull(name, "name");
        requireNonNull(baseRole, "baseRole");
        permissions = ListUtils.copyOf(permissions, "permissions");
    }
}
