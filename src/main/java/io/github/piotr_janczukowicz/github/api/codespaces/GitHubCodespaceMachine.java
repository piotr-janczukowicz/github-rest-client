package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodespaceMachine(
        String name,
        String displayName,
        String operatingSystem,
        long storageInBytes,
        long memoryInBytes,
        int cpus,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCodespaceMachinePrebuildAvailability prebuildAvailability) {
    public GitHubCodespaceMachine {
        requireNonNull(name, "name");
        requireNonNull(displayName, "displayName");
        requireNonNull(operatingSystem, "operatingSystem");
    }
}
