package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
@Deprecated
public record GitHubApplicationGrant(
        long id,
        String url,
        GitHubApplicationGrantApp app,
        Instant createdAt,
        Instant updatedAt,
        List<String> scopes,
        @Nullable GitHubSimpleUser user) {
    public GitHubApplicationGrant {
        requireNonNull(url, "url");
        requireNonNull(app, "app");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(scopes, "scopes");
    }
}
