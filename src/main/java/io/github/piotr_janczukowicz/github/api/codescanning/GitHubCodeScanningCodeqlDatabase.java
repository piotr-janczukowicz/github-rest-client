package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodeScanningCodeqlDatabase(
        long id,
        String name,
        String language,
        GitHubSimpleUser uploader,
        String contentType,
        long size,
        Instant createdAt,
        Instant updatedAt,
        String url,
        @Nullable String commitOid) {
    public GitHubCodeScanningCodeqlDatabase {
        requireNonNull(name, "name");
        requireNonNull(language, "language");
        requireNonNull(uploader, "uploader");
        requireNonNull(contentType, "contentType");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
    }
}
