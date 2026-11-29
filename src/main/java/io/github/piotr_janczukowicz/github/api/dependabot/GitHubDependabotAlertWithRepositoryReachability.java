package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDependabotAlertWithRepositoryReachability(
        GitHubDependabotAlertWithRepositoryReachabilityVerdict verdict,
        @Nullable GitHubDependabotAlertWithRepositoryReachabilityReason reason) {
    public GitHubDependabotAlertWithRepositoryReachability {
        requireNonNull(verdict, "verdict");
    }
}
