package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubAuthorizationApp(String clientId, String name, String url) {
    public GitHubAuthorizationApp {
        requireNonNull(clientId, "clientId");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
    }
}
