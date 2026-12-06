package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCommitActivity(List<Integer> days, int total, long week) {
    public GitHubCommitActivity {
        requireNonNull(days, "days");
    }
}
