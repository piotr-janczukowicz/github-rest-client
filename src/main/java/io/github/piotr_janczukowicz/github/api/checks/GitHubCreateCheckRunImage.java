package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateCheckRunImage(
        String alt, String imageUrl, @Nullable String caption) {
    public GitHubCreateCheckRunImage {
        requireNonNull(alt, "alt");
        requireNonNull(imageUrl, "imageUrl");
    }
}
