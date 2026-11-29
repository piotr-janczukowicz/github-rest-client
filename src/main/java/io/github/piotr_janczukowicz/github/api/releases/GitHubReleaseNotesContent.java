package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubReleaseNotesContent(String name, String body) {
    public GitHubReleaseNotesContent {
        requireNonNull(name, "name");
        requireNonNull(body, "body");
    }
}
