package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubScimEnterpriseGroupResponse(
        List<GitHubGroupResponseSchemaUrn> schemas,
        @JsonProperty("externalId") @Nullable String externalId,
        @JsonProperty("displayName") @Nullable String displayName,
        @Nullable List<GitHubGroupResponseMember> members,
        @Nullable String id,
        @Nullable GitHubMeta meta) {
    public GitHubScimEnterpriseGroupResponse {
        requireNonNull(schemas, "schemas");
    }
}
