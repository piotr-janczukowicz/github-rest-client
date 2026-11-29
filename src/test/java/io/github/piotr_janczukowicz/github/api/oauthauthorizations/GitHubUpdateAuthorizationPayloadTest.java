package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateAuthorizationPayloadTest {

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateAuthorizationPayload value = GitHubUpdateAuthorizationPayloadBuilder.builder(
                        OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload())
                .scopes(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.scopes()).isEqualTo(OptionalNull.of(List.of("item-0")));
    }

    @Test
    void constructor_shouldKeepScopesCleared_whenScopesIsOfNull() {
        final GitHubUpdateAuthorizationPayload value = GitHubUpdateAuthorizationPayloadBuilder.builder(
                        OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload())
                .scopes(OptionalNull.ofNull())
                .build();

        assertThat(value.scopes()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveScopesNull_whenScopesIsNull() {
        final GitHubUpdateAuthorizationPayload value = GitHubUpdateAuthorizationPayloadBuilder.builder(
                        OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload())
                .scopes(null)
                .build();

        assertThat(value.scopes()).isNull();
    }

    @Test
    void constructor_shouldCopyAddScopes_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateAuthorizationPayload value = GitHubUpdateAuthorizationPayloadBuilder.builder(
                        OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload())
                .addScopes(source)
                .build();

        source.clear();

        assertThat(value.addScopes()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRemoveScopes_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateAuthorizationPayload value = GitHubUpdateAuthorizationPayloadBuilder.builder(
                        OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload())
                .removeScopes(source)
                .build();

        source.clear();

        assertThat(value.removeScopes()).isEqualTo(List.of("item-0"));
    }
}
