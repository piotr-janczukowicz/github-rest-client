package io.github.piotr_janczukowicz.github.api.gitdatabase;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGetTreeFilter(@Nullable String recursive) {
    public static GitHubGetTreeFilter empty() {
        return GitHubGetTreeFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("recursive", recursive).build();
    }

    /**
     * Filter that returns the objects and subtrees below the tree. GitHub enables recursion for any value of
     * {@code recursive}, so {@code new GitHubGetTreeFilter("false")} and {@code ("0")} recurse too; to turn recursion
     * off, use {@link #empty()}.
     *
     * @return filter that sends {@code recursive=1}
     */
    public static GitHubGetTreeFilter recursively() {
        return GitHubGetTreeFilterBuilder.builder().recursive("1").build();
    }
}
