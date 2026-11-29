package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubProjectItemContent;
import io.github.piotr_janczukowicz.github.api.common.GitHubProjectItemContentUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProjectItemSimple(
        long id,
        @Nullable String nodeId,

        @JsonTypeInfo(
                use = JsonTypeInfo.Id.NAME,
                include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
                property = "content_type",
                defaultImpl = GitHubProjectItemContentUnknown.class)
        @Nullable GitHubProjectItemContent content,

        GitHubProjectItemContentType contentType,
        @Nullable GitHubSimpleUser creator,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant archivedAt,
        @Nullable String projectUrl,
        @Nullable String itemUrl) {
    public GitHubProjectItemSimple {
        requireNonNull(contentType, "contentType");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
