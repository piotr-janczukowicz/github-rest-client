package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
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
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubProvisionAndInviteUserPayload(
        @JsonProperty("userName") String userName,
        @JsonProperty("displayName") @Nullable String displayName,
        GitHubProvisionAndInviteUserName name,
        List<GitHubProvisionAndInviteUserEmail> emails,
        @Nullable List<String> schemas,
        @JsonProperty("externalId") @Nullable String externalId,
        @Nullable List<String> groups,
        @Nullable Boolean active) {
    public GitHubProvisionAndInviteUserPayload {
        requireNonNull(userName, "userName");
        requireNonNull(name, "name");
        emails = ListUtils.copyOf(requireNonEmpty(emails, "emails"), "emails");
        schemas = ListUtils.copy(schemas);
        groups = ListUtils.copy(groups);
    }
}
