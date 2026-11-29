package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateIssueFieldPayload(
        String name,
        @Nullable OptionalNull<String> description,
        GitHubIssueFieldDataType dataType,
        @Nullable GitHubIssueFieldVisibility visibility,
        @Nullable OptionalNull<List<GitHubCreateIssueFieldOption>> options) {
    public GitHubCreateIssueFieldPayload {
        requireNonNull(name, "name");
        requireNonNull(dataType, "dataType");
        if (options != null && options.value() != null) {
            options = OptionalNull.of(ListUtils.copyOf(options.value(), "options"));
        }
        if ((dataType == GitHubIssueFieldDataType.SINGLE_SELECT || dataType == GitHubIssueFieldDataType.MULTI_SELECT)
                && (options == null || options.value() == null)) {
            throw new IllegalArgumentException("options is required when dataType is single_select or multi_select");
        }
    }
}
