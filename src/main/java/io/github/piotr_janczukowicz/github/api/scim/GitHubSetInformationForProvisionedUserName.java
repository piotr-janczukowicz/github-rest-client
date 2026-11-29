package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubSetInformationForProvisionedUserName(
        @JsonProperty("givenName") String givenName,
        @JsonProperty("familyName") String familyName,
        @Nullable String formatted) {
    public GitHubSetInformationForProvisionedUserName {
        requireNonNull(givenName, "givenName");
        requireNonNull(familyName, "familyName");
    }
}
