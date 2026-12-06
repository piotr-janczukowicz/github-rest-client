package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubAttestationsBulkBuilder {

    private Map<String, @Nullable List<GitHubAttestationDigestItem>> attestationsSubjectDigests;
    private GitHubAttestationsPageInfo pageInfo;

    private GitHubAttestationsBulkBuilder() {}

    public static GitHubAttestationsBulkBuilder builder() {
        return new GitHubAttestationsBulkBuilder();
    }

    public static GitHubAttestationsBulkBuilder builder(final GitHubAttestationsBulk from) {
        return new GitHubAttestationsBulkBuilder()
                .attestationsSubjectDigests(from.attestationsSubjectDigests())
                .pageInfo(from.pageInfo());
    }

    public GitHubAttestationsBulkBuilder attestationsSubjectDigests(final Map<String, @Nullable List<GitHubAttestationDigestItem>> attestationsSubjectDigests) {
        this.attestationsSubjectDigests = attestationsSubjectDigests;
        return this;
    }

    public GitHubAttestationsBulkBuilder pageInfo(final GitHubAttestationsPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public GitHubAttestationsBulk build() {
        return new GitHubAttestationsBulk(attestationsSubjectDigests, pageInfo);
    }
}
