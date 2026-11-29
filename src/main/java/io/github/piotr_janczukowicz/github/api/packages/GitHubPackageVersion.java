package io.github.piotr_janczukowicz.github.api.packages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPackageVersion(
        long id,
        String name,
        String url,
        String packageHtmlUrl,
        @Nullable String htmlUrl,
        @Nullable String license,
        @Nullable String description,
        Instant createdAt,
        Instant updatedAt,
        @Nullable Instant deletedAt,
        @Nullable GitHubPackageVersionMetadata metadata) {
    public GitHubPackageVersion {
        requireNonNull(name, "name");
        requireNonNull(url, "url");
        requireNonNull(packageHtmlUrl, "packageHtmlUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
