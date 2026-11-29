package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubContributorActivity(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser author,
        int total,
        List<GitHubContributorActivityWeek> weeks) {
    public GitHubContributorActivity {
        requireNonNull(weeks, "weeks");
    }
}
