package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUpdateAttributeForUserPayload(
        @Nullable List<String> schemas,
        @JsonProperty("Operations") List<GitHubUpdateAttributeForUserOperation> operations) {
    public GitHubUpdateAttributeForUserPayload {
        schemas = ListUtils.copy(schemas);
        operations = ListUtils.copyOf(requireNonEmpty(operations, "operations"), "operations");
    }
}
