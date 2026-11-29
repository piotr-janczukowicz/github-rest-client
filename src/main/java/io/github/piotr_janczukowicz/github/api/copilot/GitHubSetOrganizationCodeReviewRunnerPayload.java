package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubSetOrganizationCodeReviewRunnerPayload(
        GitHubSetOrganizationCodeReviewRunnerRunnerType runnerType,
        @Nullable OptionalNull<List<String>> runnerLabels,
        @Nullable OptionalNull<String> runnerGroupName,
        @Nullable Boolean allowRepositoryCustomization) {
    public GitHubSetOrganizationCodeReviewRunnerPayload {
        requireNonNull(runnerType, "runnerType");
        if (runnerLabels != null && runnerLabels.value() != null) {
            runnerLabels = OptionalNull.of(ListUtils.copyOf(runnerLabels.value(), "runnerLabels"));
        }
    }
}
