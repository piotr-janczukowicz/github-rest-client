package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubVerification;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGitTag(
        String nodeId,
        String tag,
        String sha,
        String url,
        String message,
        GitHubGitTagTagger tagger,
        GitHubGitTagObject object,
        @Nullable GitHubVerification verification) {
    public GitHubGitTag {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(tag, "tag");
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
        requireNonNull(message, "message");
        requireNonNull(tagger, "tagger");
        requireNonNull(object, "object");
    }
}
