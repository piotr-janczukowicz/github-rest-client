package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubFileCommitResult(
        @Nullable String sha,
        @Nullable String nodeId,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable GitHubFileCommitPerson author,
        @Nullable GitHubFileCommitPerson committer,
        @Nullable String message,
        @Nullable GitHubFileCommitTree tree,
        @Nullable List<GitHubFileCommitParent> parents,
        @Nullable GitHubFileCommitResultVerification verification) {}
