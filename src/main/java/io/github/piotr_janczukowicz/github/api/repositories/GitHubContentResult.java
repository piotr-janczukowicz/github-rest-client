package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        array = GitHubContentResult.Items.class,
        object = GitHubContentResultDetails.class,
        unknown = GitHubContentResultUnknown.class)
public sealed interface GitHubContentResult
        permits GitHubContentResult.Items, GitHubContentResultDetails, GitHubContentResultUnknown {

    static GitHubContentResult of(final List<GitHubContentDirectoryEntry> items) {
        return new Items(items);
    }

    record Items(@JsonValue List<GitHubContentDirectoryEntry> items) implements GitHubContentResult {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Items {
            items = ListUtils.copyOf(items, "items");
        }
    }
}
