package io.github.piotr_janczukowicz.github.api.announcementbanners;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubAnnouncementBanner(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String announcement,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant expiresAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Boolean userDismissible) {}
