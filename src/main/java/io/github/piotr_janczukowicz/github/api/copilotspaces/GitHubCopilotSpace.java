package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCopilotSpaceOwner;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCopilotSpace(
        long id,
        int number,
        String name,
        @Nullable String description,
        @Nullable String generalInstructions,
        GitHubCopilotSpaceBaseRole baseRole,
        GitHubCopilotSpaceOwner owner,
        GitHubSimpleUser creator,
        Instant createdAt,
        Instant updatedAt,
        String htmlUrl,
        String apiUrl,
        @Nullable List<GitHubCopilotSpaceResourceAttribute> resourcesAttributes) {
    public GitHubCopilotSpace {
        requireNonNull(name, "name");
        requireMaxLength(generalInstructions, 4000, "generalInstructions");
        requireNonNull(baseRole, "baseRole");
        requireNonNull(owner, "owner");
        requireNonNull(creator, "creator");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(apiUrl, "apiUrl");
    }
}
