package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.util.ValidationUtils.rejectEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubScimUser(
        List<String> schemas,
        String id,
        @JsonProperty("externalId") @Nullable String externalId,
        @JsonProperty("userName") @Nullable String userName,
        @JsonProperty("profileUrl") @Nullable String profileUrl,
        @JsonProperty("displayName") @Nullable String displayName,
        @Nullable GitHubScimUserName name,
        List<GitHubScimUserEmail> emails,
        boolean active,
        GitHubScimUserMeta meta,
        @Nullable Long organizationId,
        @Nullable List<GitHubScimUserOperation> operations,
        @Nullable List<GitHubScimUserGroup> groups,
        @Nullable List<GitHubScimUserRole> roles) {
    public GitHubScimUser {
        requireNonEmpty(schemas, "schemas");
        requireNonNull(id, "id");
        requireNonNull(emails, "emails");
        requireNonNull(meta, "meta");
        rejectEmpty(operations, "operations");
    }
}
