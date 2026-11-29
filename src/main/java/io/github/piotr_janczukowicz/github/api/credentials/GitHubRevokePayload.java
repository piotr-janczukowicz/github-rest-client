package io.github.piotr_janczukowicz.github.api.credentials;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubRevokePayload(List<String> credentials) {
    public GitHubRevokePayload {
        credentials = ListUtils.copyOf(requireSizeBetween(credentials, 1, 1000, "credentials"), "credentials");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code credentials} redacted
     */
    @Override
    public String toString() {
        return "GitHubRevokePayload[credentials=<redacted>]";
    }
}
