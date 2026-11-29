package io.github.piotr_janczukowicz.github.api.gists;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreatePayload(
        @Nullable String description,
        Map<String, GitHubCreateGistFile> files,
        @JsonProperty("public") @Nullable GitHubCreatePublic isPublic) {
    public GitHubCreatePayload {
        files = MapUtils.copyOf(files, "files");
    }
}
