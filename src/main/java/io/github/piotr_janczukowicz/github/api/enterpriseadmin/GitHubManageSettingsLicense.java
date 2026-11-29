package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubManageSettingsLicense(
        @Nullable Integer seats,
        @Nullable Boolean evaluation,
        @Nullable Boolean perpetual,
        @Nullable Boolean unlimitedSeating,
        @Nullable String supportKey,
        @Nullable Boolean sshAllowed,
        @Nullable Boolean clusterSupport,

        @Nullable Instant expireAt) {}
