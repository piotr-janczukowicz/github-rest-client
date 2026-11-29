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
public record GitHubUpdateCheckRunOutput(
        @Nullable String title,
        String summary,
        @Nullable String text,
        @Nullable List<GitHubUpdateCheckRunAnnotation> annotations,
        @Nullable List<GitHubUpdateCheckRunImage> images) {
    public GitHubUpdateCheckRunOutput {
        requireNonNull(summary, "summary");
        requireMaxLength(summary, 65_535, "summary");
        requireMaxLength(text, 65_535, "text");
        annotations = ListUtils.copy(requireSizeAtMost(annotations, 50, "annotations"));
        images = ListUtils.copy(images);
    }
}
