package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeOfConductSimple(
        String url,
        String key,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl) {
    public GitHubCodeOfConductSimple {
        requireNonNull(url, "url");
        requireNonNull(key, "key");
        requireNonNull(name, "name");
    }
}
