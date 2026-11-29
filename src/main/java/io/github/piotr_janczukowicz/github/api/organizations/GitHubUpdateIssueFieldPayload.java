package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubUpdateIssueFieldPayload(
        @Nullable String name,
        @Nullable OptionalNull<String> description,
        @Nullable GitHubIssueFieldVisibility visibility,
        @Nullable List<GitHubUpdateIssueFieldOption> options) {
    public GitHubUpdateIssueFieldPayload {
        options = ListUtils.copy(options);
    }
}
