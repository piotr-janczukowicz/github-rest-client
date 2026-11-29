package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubContentFile(
        GitHubContentFileType type,
        String encoding,
        long size,
        String name,
        String path,
        String content,
        String sha,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String gitUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String downloadUrl,
        @JsonProperty("_links") GitHubContentLinks links,
        @Nullable String target,
        @Nullable String submoduleGitUrl)
        implements GitHubContentResultDetails {
    public GitHubContentFile {
        requireNonNull(type, "type");
        requireNonNull(encoding, "encoding");
        requireNonNull(name, "name");
        requireNonNull(path, "path");
        requireNonNull(content, "content");
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
        requireNonNull(links, "links");
    }
}
