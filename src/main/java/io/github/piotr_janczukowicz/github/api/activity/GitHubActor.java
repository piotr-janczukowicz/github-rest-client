package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubActor(
        long id,
        String login,
        @Nullable String displayLogin,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String gravatarId,
        String url,
        String avatarUrl) {
    public GitHubActor {
        requireNonNull(login, "login");
        requireNonNull(url, "url");
        requireNonNull(avatarUrl, "avatarUrl");
    }
}
