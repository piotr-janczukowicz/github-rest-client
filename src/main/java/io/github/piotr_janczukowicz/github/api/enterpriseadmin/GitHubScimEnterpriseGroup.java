package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubScimEnterpriseGroup(
        List<GitHubScimEnterpriseGroupSchemaUrn> schemas,
        @JsonProperty("externalId") String externalId,
        @JsonProperty("displayName") String displayName,
        @Nullable List<GitHubScimEnterpriseGroupMember> members) {
    public GitHubScimEnterpriseGroup {
        schemas = ListUtils.copyOf(schemas, "schemas");
        requireNonNull(externalId, "externalId");
        requireNonNull(displayName, "displayName");
        members = ListUtils.copy(members);
    }
}
