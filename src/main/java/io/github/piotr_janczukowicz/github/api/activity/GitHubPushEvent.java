package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubPushEvent(
        long repositoryId,
        long pushId,
        String ref,
        String head,
        String before,
        @Nullable Long size,
        @Nullable Long distinctSize,
        @Nullable List<GitHubPushEventCommit> commits)
        implements GitHubEventPayload {
    public GitHubPushEvent {
        requireNonNull(ref, "ref");
        requireNonNull(head, "head");
        requireNonNull(before, "before");
    }
}
