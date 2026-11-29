package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDependencyGraphDiffEntry(
        GitHubDependencyGraphDiffChangeType changeType,
        String manifest,
        String ecosystem,
        String name,
        String version,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String packageUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String license,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String sourceRepositoryUrl,
        List<GitHubDependencyGraphDiffVulnerability> vulnerabilities,
        GitHubDependencyGraphDiffScope scope) {
    public GitHubDependencyGraphDiffEntry {
        requireNonNull(changeType, "changeType");
        requireNonNull(manifest, "manifest");
        requireNonNull(ecosystem, "ecosystem");
        requireNonNull(name, "name");
        requireNonNull(version, "version");
        requireNonNull(vulnerabilities, "vulnerabilities");
        requireNonNull(scope, "scope");
    }
}
