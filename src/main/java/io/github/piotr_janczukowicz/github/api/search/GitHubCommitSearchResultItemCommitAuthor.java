package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitSearchResultItemCommitAuthor(String name, String email, Instant date) {
    public GitHubCommitSearchResultItemCommitAuthor {
        requireNonNull(name, "name");
        requireNonNull(email, "email");
        requireNonNull(date, "date");
    }
}
