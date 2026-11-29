package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUploadReleaseAssetFilter(
        String name, @Nullable String label) {
    public GitHubUploadReleaseAssetFilter {
        requireNotBlank(name, "name");
    }

    public static GitHubUploadReleaseAssetFilter of(final String name) {
        return GitHubUploadReleaseAssetFilterBuilder.builder().name(name).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("name", name).text("label", label).build();
    }
}
