package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateCheckRunOutput(
        String title,
        String summary,
        @Nullable String text,
        @Nullable List<GitHubCreateCheckRunAnnotation> annotations,
        @Nullable List<GitHubCreateCheckRunImage> images) {
    public GitHubCreateCheckRunOutput {
        requireNonNull(title, "title");
        requireNonNull(summary, "summary");
        requireMaxLength(summary, 65_535, "summary");
        requireMaxLength(text, 65_535, "text");
        annotations = ListUtils.copy(requireSizeAtMost(annotations, 50, "annotations"));
        images = ListUtils.copy(images);
    }
}
