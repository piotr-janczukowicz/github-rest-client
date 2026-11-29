package io.github.piotr_janczukowicz.github.api.licenses;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubLicense(
        String key,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String spdxId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String url,
        String nodeId,
        String htmlUrl,
        String description,
        String implementation,
        List<String> permissions,
        List<String> conditions,
        List<String> limitations,
        String body,
        boolean featured) {
    public GitHubLicense {
        requireNonNull(key, "key");
        requireNonNull(name, "name");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(description, "description");
        requireNonNull(implementation, "implementation");
        requireNonNull(permissions, "permissions");
        requireNonNull(conditions, "conditions");
        requireNonNull(limitations, "limitations");
        requireNonNull(body, "body");
    }
}
