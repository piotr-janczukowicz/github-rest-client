package io.github.piotr_janczukowicz.github.api.packages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPackage(
        long id,
        String name,
        GitHubPackageType packageType,
        String url,
        String htmlUrl,
        int versionCount,
        GitHubPackageVisibility visibility,
        @Nullable GitHubSimpleUser owner,
        @Nullable GitHubMinimalRepository repository,
        Instant createdAt,
        Instant updatedAt) {
    public GitHubPackage {
        requireNonNull(name, "name");
        requireNonNull(packageType, "packageType");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(visibility, "visibility");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
