package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.rejectEmpty;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubAddLabelsPayload(@Nullable List<GitHubAddLabelsLabel> labels) {
    public GitHubAddLabelsPayload {
        labels = ListUtils.copy(rejectEmpty(labels, "labels"));
    }
}
