package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubStarredRepository(Instant starredAt, GitHubRepository repo) {
    public GitHubStarredRepository {
        requireNonNull(starredAt, "starredAt");
        requireNonNull(repo, "repo");
    }
}
