package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGitTagTagger(Instant date, String email, String name) {

    public GitHubGitTagTagger {
        requireNonNull(date, "date");
        requireNonNull(email, "email");
        requireNonNull(name, "name");
    }
}
