package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubLinkWithType(String href, String type) {
    public GitHubLinkWithType {
        requireNonNull(href, "href");
        requireNonNull(type, "type");
    }
}
