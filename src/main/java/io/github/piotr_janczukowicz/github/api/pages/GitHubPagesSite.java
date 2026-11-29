package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPagesSite(
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubPagesSiteStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String cname,
        @Nullable GitHubPagesProtectedDomainState protectedDomainState,
        @Nullable Instant pendingDomainUnverifiedAt,
        @JsonProperty("custom_404") boolean custom404,
        @Nullable String htmlUrl,
        @Nullable GitHubPagesBuildType buildType,
        @Nullable GitHubPagesSource source,
        @JsonProperty("public") boolean sitePublic,
        @Nullable GitHubPagesHttpsCertificate httpsCertificate,
        @Nullable Boolean httpsEnforced) {
    public GitHubPagesSite {
        requireNonNull(url, "url");
    }
}
