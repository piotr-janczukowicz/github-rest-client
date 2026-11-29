package io.github.piotr_janczukowicz.github.api.packages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPackageVersionMetadata(
        GitHubPackageType packageType,
        @Nullable GitHubPackageContainerMetadata container,
        @Nullable GitHubPackageDockerMetadata docker) {
    public GitHubPackageVersionMetadata {
        requireNonNull(packageType, "packageType");
    }
}
