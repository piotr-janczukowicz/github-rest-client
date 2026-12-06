package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubUploadSarifPayloadBuilder {

    private String commitSha;
    private String ref;
    private String sarif;
    private String checkoutUri;
    private Instant startedAt;
    private String toolName;
    private Boolean validate;

    private GitHubUploadSarifPayloadBuilder() {}

    public static GitHubUploadSarifPayloadBuilder builder() {
        return new GitHubUploadSarifPayloadBuilder();
    }

    public static GitHubUploadSarifPayloadBuilder builder(final GitHubUploadSarifPayload from) {
        return new GitHubUploadSarifPayloadBuilder()
                .commitSha(from.commitSha())
                .ref(from.ref())
                .sarif(from.sarif())
                .checkoutUri(from.checkoutUri())
                .startedAt(from.startedAt())
                .toolName(from.toolName())
                .validate(from.validate());
    }

    public GitHubUploadSarifPayloadBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubUploadSarifPayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubUploadSarifPayloadBuilder sarif(final String sarif) {
        this.sarif = sarif;
        return this;
    }

    public GitHubUploadSarifPayloadBuilder checkoutUri(final String checkoutUri) {
        this.checkoutUri = checkoutUri;
        return this;
    }

    public GitHubUploadSarifPayloadBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubUploadSarifPayloadBuilder toolName(final String toolName) {
        this.toolName = toolName;
        return this;
    }

    public GitHubUploadSarifPayloadBuilder validate(final Boolean validate) {
        this.validate = validate;
        return this;
    }

    public GitHubUploadSarifPayload build() {
        return new GitHubUploadSarifPayload(commitSha, ref, sarif, checkoutUri, startedAt, toolName, validate);
    }
}
