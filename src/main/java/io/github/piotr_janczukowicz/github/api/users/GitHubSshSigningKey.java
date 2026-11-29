package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSshSigningKey(String key, long id, String title, Instant createdAt) {
    public GitHubSshSigningKey {
        requireNonNull(key, "key");
        requireNonNull(title, "title");
        requireNonNull(createdAt, "createdAt");
    }
}
