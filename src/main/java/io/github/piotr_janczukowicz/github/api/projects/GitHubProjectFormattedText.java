package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProjectFormattedText(String raw, String html) {
    public GitHubProjectFormattedText {
        requireNonNull(raw, "raw");
        requireNonNull(html, "html");
    }
}
