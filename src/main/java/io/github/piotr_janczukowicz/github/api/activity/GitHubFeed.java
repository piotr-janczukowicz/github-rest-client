package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubFeed(
        String timelineUrl,
        String userUrl,
        @Nullable String currentUserPublicUrl,
        @Nullable String currentUserUrl,
        @Nullable String currentUserActorUrl,
        @Nullable String currentUserOrganizationUrl,
        @Nullable List<String> currentUserOrganizationUrls,
        @Nullable String securityAdvisoriesUrl,
        @Nullable String repositoryDiscussionsUrl,
        @Nullable String repositoryDiscussionsCategoryUrl,
        @JsonProperty("_links") GitHubFeedLinks links) {
    public GitHubFeed {
        requireNonNull(timelineUrl, "timelineUrl");
        requireNonNull(userUrl, "userUrl");
        requireNonNull(links, "links");
    }
}
