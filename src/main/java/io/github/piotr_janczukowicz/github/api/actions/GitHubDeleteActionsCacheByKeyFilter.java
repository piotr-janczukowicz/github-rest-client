package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDeleteActionsCacheByKeyFilter(
        String key, @Nullable String ref) {
    public GitHubDeleteActionsCacheByKeyFilter {
        requireNotBlank(key, "key");
    }

    public static GitHubDeleteActionsCacheByKeyFilter of(final String key) {
        return GitHubDeleteActionsCacheByKeyFilterBuilder.builder().key(key).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("key", key).text("ref", ref).build();
    }
}
