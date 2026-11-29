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
public record GitHubScimEnterpriseUserResponse(
        List<GitHubUserResponseSchemaUrn> schemas,
        @JsonProperty("externalId") @Nullable String externalId,
        boolean active,
        @JsonProperty("userName") @Nullable String userName,
        @Nullable GitHubUserNameResponse name,
        @JsonProperty("displayName") @Nullable String displayName,
        List<GitHubUserEmailResponse> emails,
        @Nullable List<GitHubUserRole> roles,
        String id,
        @Nullable List<GitHubScimEnterpriseUserGroup> groups,
        GitHubMeta meta) {
    public GitHubScimEnterpriseUserResponse {
        requireNonNull(schemas, "schemas");
        requireNonNull(emails, "emails");
        requireNonNull(id, "id");
        requireNonNull(meta, "meta");
    }
}
