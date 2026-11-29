package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubTimelineVerification(
        boolean verified,
        String reason,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String signature,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String payload,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant verifiedAt) {
    public GitHubTimelineVerification {
        requireNonNull(reason, "reason");
    }
}
