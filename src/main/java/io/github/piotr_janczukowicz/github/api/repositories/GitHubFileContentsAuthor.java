package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubFileContentsAuthor(
        String name, String email, @Nullable Instant date) {

    public GitHubFileContentsAuthor {
        requireNonNull(name, "name");
        requireNonNull(email, "email");
    }
}
