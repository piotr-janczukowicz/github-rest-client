package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubCreateAttestationPayloadCreateAttestationBundleBuilder {

    private String mediaType;
    private Map<String, Object> verificationMaterial;
    private Map<String, Object> dsseEnvelope;

    private GitHubCreateAttestationPayloadCreateAttestationBundleBuilder() {}

    public static GitHubCreateAttestationPayloadCreateAttestationBundleBuilder builder() {
        return new GitHubCreateAttestationPayloadCreateAttestationBundleBuilder();
    }

    public static GitHubCreateAttestationPayloadCreateAttestationBundleBuilder builder(final GitHubCreateAttestationPayloadCreateAttestationBundle from) {
        return new GitHubCreateAttestationPayloadCreateAttestationBundleBuilder()
                .mediaType(from.mediaType())
                .verificationMaterial(from.verificationMaterial())
                .dsseEnvelope(from.dsseEnvelope());
    }

    public GitHubCreateAttestationPayloadCreateAttestationBundleBuilder mediaType(final String mediaType) {
        this.mediaType = mediaType;
        return this;
    }

    public GitHubCreateAttestationPayloadCreateAttestationBundleBuilder verificationMaterial(final Map<String, Object> verificationMaterial) {
        this.verificationMaterial = verificationMaterial;
        return this;
    }

    public GitHubCreateAttestationPayloadCreateAttestationBundleBuilder dsseEnvelope(final Map<String, Object> dsseEnvelope) {
        this.dsseEnvelope = dsseEnvelope;
        return this;
    }

    public GitHubCreateAttestationPayloadCreateAttestationBundle build() {
        return new GitHubCreateAttestationPayloadCreateAttestationBundle(mediaType, verificationMaterial, dsseEnvelope);
    }
}
