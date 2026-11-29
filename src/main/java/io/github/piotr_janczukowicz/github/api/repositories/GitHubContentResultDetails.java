package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubContentFile.class, name = "file"),
    @JsonSubTypes.Type(value = GitHubContentSymlink.class, name = "symlink"),
    @JsonSubTypes.Type(value = GitHubContentSubmodule.class, name = "submodule")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = GitHubContentResultDetailsUnknown.class)
public sealed interface GitHubContentResultDetails extends GitHubContentResult
        permits GitHubContentFile, GitHubContentSymlink, GitHubContentSubmodule, GitHubContentResultDetailsUnknown {}
