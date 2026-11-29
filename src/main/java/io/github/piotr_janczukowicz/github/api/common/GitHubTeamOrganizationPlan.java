package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubTeamOrganizationPlan(
        String name,
        int space,
        int privateRepos,
        @Nullable Integer filledSeats,
        @Nullable Integer seats) {
    public GitHubTeamOrganizationPlan {
        requireNonNull(name, "name");
    }
}
