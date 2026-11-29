package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(string = GitHubUpdatePagesSiteSource.Text.class, object = GitHubPagesSourceBranchAndPath.class)
public sealed interface GitHubUpdatePagesSiteSource
        permits GitHubUpdatePagesSiteSource.Text, GitHubPagesSourceBranchAndPath {

    static GitHubUpdatePagesSiteSource of(final GitHubPagesSourcePreset value) {
        return new Text(value);
    }

    record Text(@JsonValue GitHubPagesSourcePreset value) implements GitHubUpdatePagesSiteSource {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
