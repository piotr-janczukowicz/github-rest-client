package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubDiscussionCategory(
        Instant createdAt,
        String description,
        String emoji,
        long id,
        boolean isAnswerable,
        String name,
        @Nullable String nodeId,
        long repositoryId,
        String slug,

        Instant updatedAt) {
    public GitHubDiscussionCategory {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(description, "description");
        requireNonNull(emoji, "emoji");
        requireNonNull(name, "name");
        requireNonNull(slug, "slug");
        requireNonNull(updatedAt, "updatedAt");
    }
}
