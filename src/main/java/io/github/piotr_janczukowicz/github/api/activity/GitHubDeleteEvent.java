package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubDeleteEvent(
        String ref, String refType, @Nullable String fullRef, String pusherType) implements GitHubEventPayload {
    public GitHubDeleteEvent {
        requireNonNull(ref, "ref");
        requireNonNull(refType, "refType");
        requireNonNull(pusherType, "pusherType");
    }
}
