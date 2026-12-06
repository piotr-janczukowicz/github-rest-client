package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDeleteAttestationsBulkPayloadBuilder {

    private List<String> subjectDigests;
    private List<Long> attestationIds;

    private GitHubDeleteAttestationsBulkPayloadBuilder() {}

    public static GitHubDeleteAttestationsBulkPayloadBuilder builder() {
        return new GitHubDeleteAttestationsBulkPayloadBuilder();
    }

    public static GitHubDeleteAttestationsBulkPayloadBuilder builder(final GitHubDeleteAttestationsBulkPayload from) {
        return new GitHubDeleteAttestationsBulkPayloadBuilder()
                .subjectDigests(from.subjectDigests())
                .attestationIds(from.attestationIds());
    }

    public GitHubDeleteAttestationsBulkPayloadBuilder subjectDigests(final List<String> subjectDigests) {
        this.subjectDigests = subjectDigests;
        return this;
    }

    public GitHubDeleteAttestationsBulkPayloadBuilder attestationIds(final List<Long> attestationIds) {
        this.attestationIds = attestationIds;
        return this;
    }

    public GitHubDeleteAttestationsBulkPayload build() {
        return new GitHubDeleteAttestationsBulkPayload(subjectDigests, attestationIds);
    }
}
