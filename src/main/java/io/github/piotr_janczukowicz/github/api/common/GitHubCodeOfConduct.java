package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCodeOfConduct(
        String key,
        String name,
        String url,
        @Nullable String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl) {
    public GitHubCodeOfConduct {
        requireNonNull(key, "key");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
    }
}
