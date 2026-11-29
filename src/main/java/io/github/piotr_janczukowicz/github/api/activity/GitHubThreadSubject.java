package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubThreadSubject(String title, String url, String latestCommentUrl, String type) {
    public GitHubThreadSubject {
        requireNonNull(title, "title");
        requireNonNull(url, "url");
        requireNonNull(latestCommentUrl, "latestCommentUrl");
        requireNonNull(type, "type");
    }
}
