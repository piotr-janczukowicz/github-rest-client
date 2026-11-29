package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSecretScanningPushProtectionBypass(
        @Nullable GitHubSecretScanningPushProtectionBypassReason reason,
        @Nullable Instant expireAt,
        @Nullable String tokenType) {}
