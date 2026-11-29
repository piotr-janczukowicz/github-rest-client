package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPageBuildStatus(String url, String status) {
    public GitHubPageBuildStatus {
        requireNonNull(url, "url");
        requireNonNull(status, "status");
    }
}
