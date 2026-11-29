package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueFieldValue(
        long issueFieldId,
        @Nullable String issueFieldName,
        String nodeId,
        GitHubIssueFieldDataType dataType,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIssueFieldValueValue value,
        @Nullable GitHubIssueFieldValueSelectOption singleSelectOption,
        @Nullable List<GitHubIssueFieldValueSelectOption> multiSelectOptions) {
    public GitHubIssueFieldValue {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(dataType, "dataType");
    }
}
