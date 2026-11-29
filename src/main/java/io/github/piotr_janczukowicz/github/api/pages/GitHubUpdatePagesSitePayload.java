package io.github.piotr_janczukowicz.github.api.pages;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdatePagesSitePayload(
        @Nullable OptionalNull<String> cname,
        @Nullable Boolean httpsEnforced,
        @Nullable GitHubPagesBuildType buildType,
        @Nullable GitHubUpdatePagesSiteSource source,
        @JsonProperty("public") @Nullable Boolean sitePublic) {
    public GitHubUpdatePagesSitePayload {
        if (buildType == null && source == null && cname == null && sitePublic == null && httpsEnforced == null) {
            throw new IllegalArgumentException(
                    "at least one of buildType, source, cname, sitePublic or httpsEnforced is required");
        }
    }
}
