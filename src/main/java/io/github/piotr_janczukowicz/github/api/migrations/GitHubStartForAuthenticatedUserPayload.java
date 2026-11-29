package io.github.piotr_janczukowicz.github.api.migrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubStartForAuthenticatedUserPayload(
        @Nullable Boolean lockRepositories,
        @Nullable Boolean excludeMetadata,
        @Nullable Boolean excludeGitData,
        @Nullable Boolean excludeAttachments,
        @Nullable Boolean excludeReleases,
        @Nullable Boolean excludeOwnerProjects,
        @Nullable Boolean orgMetadataOnly,
        @Nullable List<GitHubMigrationExclude> exclude,
        List<String> repositories) {
    public GitHubStartForAuthenticatedUserPayload {
        exclude = ListUtils.copy(exclude);
        repositories = ListUtils.copyOf(repositories, "repositories");
    }
}
