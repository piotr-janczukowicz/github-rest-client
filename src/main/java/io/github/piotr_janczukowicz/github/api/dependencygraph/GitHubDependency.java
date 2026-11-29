package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDependency(
        @Nullable String packageUrl,
        @Nullable Map<String, @Nullable String> metadata,
        @Nullable GitHubDependencyRelationship relationship,
        @Nullable GitHubDependencyScope scope,
        @Nullable List<String> dependencies) {
    public GitHubDependency {
        requireMatches(packageUrl, GitHubSchemaPatterns.PACKAGE_URL, "packageUrl");
        metadata = MapUtils.copyWithNullValues(requireSizeAtMost(metadata, 8, "metadata"));
        dependencies = ListUtils.copy(dependencies);
    }
}
