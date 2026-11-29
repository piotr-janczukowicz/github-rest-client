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
public record GitHubScimEnterpriseUser(
        List<GitHubScimEnterpriseUserSchemaUrn> schemas,
        @JsonProperty("externalId") String externalId,
        boolean active,
        @JsonProperty("userName") String userName,
        @Nullable GitHubUserName name,
        @JsonProperty("displayName") String displayName,
        List<GitHubUserEmail> emails,
        @Nullable List<GitHubUserRole> roles) {
    public GitHubScimEnterpriseUser {
        schemas = ListUtils.copyOf(schemas, "schemas");
        requireNonNull(externalId, "externalId");
        requireNonNull(userName, "userName");
        requireNonNull(displayName, "displayName");
        emails = ListUtils.copyOf(emails, "emails");
        roles = ListUtils.copy(roles);
    }
}
