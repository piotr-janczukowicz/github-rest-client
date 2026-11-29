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
public record GitHubSetInformationForProvisionedUserPayload(
        @Nullable List<String> schemas,
        @JsonProperty("displayName") @Nullable String displayName,
        @JsonProperty("externalId") @Nullable String externalId,
        @Nullable List<String> groups,
        @Nullable Boolean active,
        @JsonProperty("userName") String userName,
        GitHubSetInformationForProvisionedUserName name,
        List<GitHubSetInformationForProvisionedUserEmail> emails) {
    public GitHubSetInformationForProvisionedUserPayload {
        schemas = ListUtils.copy(schemas);
        groups = ListUtils.copy(groups);
        requireNonNull(userName, "userName");
        requireNonNull(name, "name");
        emails = ListUtils.copyOf(requireNonEmpty(emails, "emails"), "emails");
    }
}
