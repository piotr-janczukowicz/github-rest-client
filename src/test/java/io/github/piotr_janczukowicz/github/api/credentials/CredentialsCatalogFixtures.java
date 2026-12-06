package io.github.piotr_janczukowicz.github.api.credentials;

import java.util.List;

public final class CredentialsCatalogFixtures {

    private CredentialsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubRevokeCredentialsPayload revokeCredentialsPayload() {
        return GitHubRevokeCredentialsPayloadBuilder.builder()
                .credentials(List.of("credential"))
                .build();
    }
}
