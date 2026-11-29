package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubIssueFieldOption(
        long id,
        String name,
        @Nullable String description,
        @Nullable GitHubIssueFieldOptionColor color,
        @Nullable Integer priority,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {
    public GitHubIssueFieldOption {
        requireNonNull(name, "name");
    }
}
