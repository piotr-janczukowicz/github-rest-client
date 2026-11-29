package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubManageLicenseInfo(
        @JsonProperty("advancedSecurityEnabled") @Nullable Boolean advancedSecurityEnabled,
        @JsonProperty("advancedSecuritySeats") @Nullable Integer advancedSecuritySeats,
        @JsonProperty("clusterSupport") @Nullable Boolean clusterSupport,
        @Nullable String company,
        @JsonProperty("croquetSupport") @Nullable Boolean croquetSupport,
        @JsonProperty("customTerms") @Nullable Boolean customTerms,
        @Nullable Boolean evaluation,
        @JsonProperty("expireAt") @Nullable Instant expireAt,
        @JsonProperty("insightsEnabled") @Nullable Boolean insightsEnabled,
        @JsonProperty("insightsExpireAt") @Nullable Instant insightsExpireAt,

        @JsonProperty("learningLabEvaluationExpires") @Nullable Instant learningLabEvaluationExpires,

        @JsonProperty("learningLabSeats") @Nullable Integer learningLabSeats,
        @Nullable Boolean perpetual,
        @JsonProperty("referenceNumber") @Nullable String referenceNumber,
        @Nullable Integer seats,
        @JsonProperty("sshAllowed") @Nullable Boolean sshAllowed,
        @JsonProperty("supportKey") @Nullable String supportKey,
        @JsonProperty("unlimitedSeating") @Nullable Boolean unlimitedSeating) {}
