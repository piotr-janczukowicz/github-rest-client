package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSocialAccount(String provider, String url) {
    public GitHubSocialAccount {
        requireNonNull(provider, "provider");
        requireNonNull(url, "url");
    }
}
