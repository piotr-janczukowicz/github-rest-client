package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListGlobalAdvisoriesFilter(
        @Nullable String ghsaId,
        @Nullable GitHubGlobalAdvisoryType type,
        @Nullable String cveId,
        @Nullable GitHubSecurityAdvisoryEcosystem ecosystem,
        @Nullable GitHubListGlobalAdvisoriesSeverity severity,
        @Nullable List<String> cwes,
        @Nullable Boolean isWithdrawn,
        @Nullable List<String> affects,
        @Nullable String published,
        @Nullable String updated,
        @Nullable String modified,
        @Nullable String epssPercentage,
        @Nullable String epssPercentile,
        @Nullable GitHubDirection direction,
        @Nullable GitHubGlobalAdvisoriesSort sort) {
    public GitHubListGlobalAdvisoriesFilter {
        cwes = ListUtils.copy(cwes);
        affects = ListUtils.copy(requireSizeAtMost(affects, 1000, "affects"));
    }

    public static GitHubListGlobalAdvisoriesFilter empty() {
        return GitHubListGlobalAdvisoriesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ghsa_id", ghsaId)
                .value("type", type, GitHubGlobalAdvisoryType::value)
                .text("cve_id", cveId)
                .value("ecosystem", ecosystem, GitHubSecurityAdvisoryEcosystem::value)
                .value("severity", severity, GitHubListGlobalAdvisoriesSeverity::value)
                .list("cwes", cwes)
                .value("is_withdrawn", isWithdrawn)
                .list("affects", affects)
                .text("published", published)
                .text("updated", updated)
                .text("modified", modified)
                .text("epss_percentage", epssPercentage)
                .text("epss_percentile", epssPercentile)
                .value("direction", direction, GitHubDirection::value)
                .value("sort", sort, GitHubGlobalAdvisoriesSort::value)
                .build();
    }
}
