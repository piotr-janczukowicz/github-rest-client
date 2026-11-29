package io.github.piotr_janczukowicz.github.api.credentials;

import java.util.List;

public final class CredentialsCatalogFixtures {

    private CredentialsCatalogFixtures() {}

    public static GitHubRevokePayload revokePayload() {
        return GitHubRevokePayloadBuilder.builder()
                .credentials(List.of("credential"))
                .build();
    }
}
