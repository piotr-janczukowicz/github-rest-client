package io.github.piotr_janczukowicz.github.api.licenses;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubLicenseContent(
        String name,
        String path,
        String sha,
        long size,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String gitUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String downloadUrl,
        String type,
        String content,
        String encoding,
        @JsonProperty("_links") GitHubLicenseContentLinks links,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLicenseSimple license) {
    public GitHubLicenseContent {
        requireNonNull(name, "name");
        requireNonNull(path, "path");
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
        requireNonNull(type, "type");
        requireNonNull(content, "content");
        requireNonNull(encoding, "encoding");
        requireNonNull(links, "links");
    }
}
