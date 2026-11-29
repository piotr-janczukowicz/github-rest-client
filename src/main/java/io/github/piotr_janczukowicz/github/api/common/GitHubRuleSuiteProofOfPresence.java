package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubRuleSuiteProofOfPresence(
        @Nullable String state,
        @Nullable String code,
        @Nullable String baseSha,
        @Nullable String headSha,
        @Nullable String requiredLevel,
        @Nullable String verifiedLevel,

        @Nullable Instant verifiedAt,

        @Nullable GitHubRuleSuiteProofOfPresenceVerifier verifier) {}
