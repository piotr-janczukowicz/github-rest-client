package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSnapshotDetector(String name, String version, String url) {
    public GitHubSnapshotDetector {
        requireNonNull(name, "name");
        requireNonNull(version, "version");
        requireNonNull(url, "url");
    }
}
