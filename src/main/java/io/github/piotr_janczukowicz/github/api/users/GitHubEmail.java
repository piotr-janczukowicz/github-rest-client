package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubEmail(
        String email,
        boolean primary,
        boolean verified,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String visibility) {
    public GitHubEmail {
        requireNonNull(email, "email");
    }
}
