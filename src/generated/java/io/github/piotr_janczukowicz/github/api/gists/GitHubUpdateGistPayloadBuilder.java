package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubUpdateGistPayloadBuilder {

    private String description;
    private Map<String, @Nullable GitHubUpdateGistFile> files;

    private GitHubUpdateGistPayloadBuilder() {}

    public static GitHubUpdateGistPayloadBuilder builder() {
        return new GitHubUpdateGistPayloadBuilder();
    }

    public static GitHubUpdateGistPayloadBuilder builder(final GitHubUpdateGistPayload from) {
        return new GitHubUpdateGistPayloadBuilder()
                .description(from.description())
                .files(from.files());
    }

    public GitHubUpdateGistPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateGistPayloadBuilder files(final Map<String, @Nullable GitHubUpdateGistFile> files) {
        this.files = files;
        return this;
    }

    public GitHubUpdateGistPayload build() {
        return new GitHubUpdateGistPayload(description, files);
    }
}
