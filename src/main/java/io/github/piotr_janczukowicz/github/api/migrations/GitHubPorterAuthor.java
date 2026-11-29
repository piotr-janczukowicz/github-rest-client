package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
@Deprecated
public record GitHubPorterAuthor(
        long id, String remoteId, String remoteName, String email, String name, String url, String importUrl) {
    public GitHubPorterAuthor {
        requireNonNull(remoteId, "remoteId");
        requireNonNull(remoteName, "remoteName");
        requireNonNull(email, "email");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
        requireNonNull(importUrl, "importUrl");
    }
}
