package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateProjectItemPayload(List<GitHubUpdateProjectItemFieldPayload> fields) {
    public GitHubUpdateProjectItemPayload {
        fields = ListUtils.copyOf(fields, "fields");
    }
}
