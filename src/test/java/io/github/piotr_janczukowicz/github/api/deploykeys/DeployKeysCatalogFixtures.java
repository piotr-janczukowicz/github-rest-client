package io.github.piotr_janczukowicz.github.api.deploykeys;

import java.time.Instant;

public final class DeployKeysCatalogFixtures {

    private DeployKeysCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreateDeployKeyPayload createDeployKeyPayload() {
        return GitHubCreateDeployKeyPayloadBuilder.builder()
                .title("title")
                .key("key")
                .readOnly(true)
                .build();
    }

    public static GitHubDeployKey deployKey() {
        return GitHubDeployKeyBuilder.builder()
                .id(3_000_000_000L)
                .key("key")
                .url("url")
                .title("title")
                .verified(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .readOnly(true)
                .addedBy("added_by")
                .lastUsed(Instant.parse("2026-01-01T00:00:00Z"))
                .enabled(true)
                .build();
    }
}
