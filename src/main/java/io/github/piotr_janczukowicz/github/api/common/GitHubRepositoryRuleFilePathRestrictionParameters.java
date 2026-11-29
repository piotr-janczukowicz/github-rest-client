package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryRuleFilePathRestrictionParameters(
        @Nullable List<String> ignoredFilePaths, List<String> restrictedFilePaths) {
    public GitHubRepositoryRuleFilePathRestrictionParameters {
        ignoredFilePaths = ListUtils.copy(ignoredFilePaths);
        restrictedFilePaths = ListUtils.copyOf(restrictedFilePaths, "restrictedFilePaths");
    }
}
