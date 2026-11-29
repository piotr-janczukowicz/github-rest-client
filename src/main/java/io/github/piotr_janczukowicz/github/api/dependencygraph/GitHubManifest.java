package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubManifest(
        String name,
        @Nullable GitHubManifestFile file,
        @Nullable Map<String, @Nullable String> metadata,
        @Nullable Map<String, GitHubDependency> resolved) {
    public GitHubManifest {
        requireNonNull(name, "name");
        metadata = MapUtils.copyWithNullValues(requireSizeAtMost(metadata, 8, "metadata"));
        resolved = MapUtils.copy(resolved);
    }
}
