package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryRuleFileExtensionRestrictionParameters(List<String> restrictedFileExtensions) {
    public GitHubRepositoryRuleFileExtensionRestrictionParameters {
        restrictedFileExtensions = ListUtils.copyOf(restrictedFileExtensions, "restrictedFileExtensions");
    }
}
