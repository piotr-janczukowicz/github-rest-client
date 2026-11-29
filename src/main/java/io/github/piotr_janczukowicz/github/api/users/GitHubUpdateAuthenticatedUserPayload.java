package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateAuthenticatedUserPayload(
        @Nullable String name,
        @Nullable String email,
        @Nullable String blog,
        @Nullable OptionalNull<String> twitterUsername,
        @Nullable String company,
        @Nullable String location,
        @Nullable Boolean hireable,
        @Nullable String bio) {}
