package io.github.piotr_janczukowicz.github.api.search;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubTopicRelation(
        @Nullable Long id,
        @Nullable String name,
        @Nullable Long topicId,
        @Nullable String relationType) {}
