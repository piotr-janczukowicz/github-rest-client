package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubCreateRepositorySnapshotPayloadBuilder {

    private int version;
    private GitHubSnapshotJob job;
    private String sha;
    private String ref;
    private GitHubSnapshotDetector detector;
    private Map<String, @Nullable String> metadata;
    private Map<String, GitHubManifest> manifests;
    private Instant scanned;

    private GitHubCreateRepositorySnapshotPayloadBuilder() {}

    public static GitHubCreateRepositorySnapshotPayloadBuilder builder() {
        return new GitHubCreateRepositorySnapshotPayloadBuilder();
    }

    public static GitHubCreateRepositorySnapshotPayloadBuilder builder(final GitHubCreateRepositorySnapshotPayload from) {
        return new GitHubCreateRepositorySnapshotPayloadBuilder()
                .version(from.version())
                .job(from.job())
                .sha(from.sha())
                .ref(from.ref())
                .detector(from.detector())
                .metadata(from.metadata())
                .manifests(from.manifests())
                .scanned(from.scanned());
    }

    public GitHubCreateRepositorySnapshotPayloadBuilder version(final int version) {
        this.version = version;
        return this;
    }

    public GitHubCreateRepositorySnapshotPayloadBuilder job(final GitHubSnapshotJob job) {
        this.job = job;
        return this;
    }

    public GitHubCreateRepositorySnapshotPayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCreateRepositorySnapshotPayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCreateRepositorySnapshotPayloadBuilder detector(final GitHubSnapshotDetector detector) {
        this.detector = detector;
        return this;
    }

    public GitHubCreateRepositorySnapshotPayloadBuilder metadata(final Map<String, @Nullable String> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubCreateRepositorySnapshotPayloadBuilder manifests(final Map<String, GitHubManifest> manifests) {
        this.manifests = manifests;
        return this;
    }

    public GitHubCreateRepositorySnapshotPayloadBuilder scanned(final Instant scanned) {
        this.scanned = scanned;
        return this;
    }

    public GitHubCreateRepositorySnapshotPayload build() {
        return new GitHubCreateRepositorySnapshotPayload(version, job, sha, ref, detector, metadata, manifests, scanned);
    }
}
