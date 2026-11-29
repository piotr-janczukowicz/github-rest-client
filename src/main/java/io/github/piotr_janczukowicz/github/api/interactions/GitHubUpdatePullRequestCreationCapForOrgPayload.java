package io.github.piotr_janczukowicz.github.api.interactions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubUpdatePullRequestCreationCapForOrgPayload(
        boolean enabled,
        @Nullable Integer maxOpenPullRequests,
        @Nullable Boolean includeDrafts) {
    public GitHubUpdatePullRequestCreationCapForOrgPayload {
        requireBetween(maxOpenPullRequests, 1, 1000, "maxOpenPullRequests");
    }
}
