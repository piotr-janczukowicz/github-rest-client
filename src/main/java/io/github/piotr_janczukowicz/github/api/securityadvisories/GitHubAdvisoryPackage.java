package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubAdvisoryPackage(
        GitHubSecurityAdvisoryEcosystem ecosystem,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String name) {
    public GitHubAdvisoryPackage {
        requireNonNull(ecosystem, "ecosystem");
    }
}
