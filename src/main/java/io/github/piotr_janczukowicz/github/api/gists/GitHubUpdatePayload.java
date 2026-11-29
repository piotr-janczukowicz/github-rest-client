package io.github.piotr_janczukowicz.github.api.gists;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdatePayload(
        @Nullable String description, @Nullable Map<String, @Nullable GitHubUpdateGistFile> files) {
    public GitHubUpdatePayload {
        files = MapUtils.copyWithNullValues(files);
    }
}
