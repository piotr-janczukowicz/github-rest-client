package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryRuleMaxFileSizeParameters(
        @Nullable List<String> ignoredFilePaths, long maxFileSize) {
    public GitHubRepositoryRuleMaxFileSizeParameters {
        ignoredFilePaths = ListUtils.copy(ignoredFilePaths);
        requireBetween(maxFileSize, 1L, 100L, "maxFileSize");
    }
}
