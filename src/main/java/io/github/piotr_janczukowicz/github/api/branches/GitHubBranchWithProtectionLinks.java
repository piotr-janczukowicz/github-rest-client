package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubBranchWithProtectionLinks(
        String html, @JsonProperty("self") String selfUrl) {
    public GitHubBranchWithProtectionLinks {
        requireNonNull(html, "html");
        requireNonNull(selfUrl, "selfUrl");
    }
}
