package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListAttestationsBulkPayloadBuilder {

    private List<String> subjectDigests;
    private String predicateType;

    private GitHubListAttestationsBulkPayloadBuilder() {}

    public static GitHubListAttestationsBulkPayloadBuilder builder() {
        return new GitHubListAttestationsBulkPayloadBuilder();
    }

    public static GitHubListAttestationsBulkPayloadBuilder builder(final GitHubListAttestationsBulkPayload from) {
        return new GitHubListAttestationsBulkPayloadBuilder()
                .subjectDigests(from.subjectDigests())
                .predicateType(from.predicateType());
    }

    public GitHubListAttestationsBulkPayloadBuilder subjectDigests(final List<String> subjectDigests) {
        this.subjectDigests = subjectDigests;
        return this;
    }

    public GitHubListAttestationsBulkPayloadBuilder predicateType(final String predicateType) {
        this.predicateType = predicateType;
        return this;
    }

    public GitHubListAttestationsBulkPayload build() {
        return new GitHubListAttestationsBulkPayload(subjectDigests, predicateType);
    }
}
