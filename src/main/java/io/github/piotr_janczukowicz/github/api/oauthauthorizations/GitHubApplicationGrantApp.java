package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
@Deprecated
public record GitHubApplicationGrantApp(String clientId, String name, String url) {
    public GitHubApplicationGrantApp {
        requireNonNull(clientId, "clientId");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
    }
}
