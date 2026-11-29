package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateWebhookPayloadTest {

    @Test
    void constructor_shouldCopyEvents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateWebhookPayload value = GitHubUpdateWebhookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.updateWebhookPayload())
                .events(source)
                .build();

        source.clear();

        assertThat(value.events()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyAddEvents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateWebhookPayload value = GitHubUpdateWebhookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.updateWebhookPayload())
                .addEvents(source)
                .build();

        source.clear();

        assertThat(value.addEvents()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRemoveEvents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateWebhookPayload value = GitHubUpdateWebhookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.updateWebhookPayload())
                .removeEvents(source)
                .build();

        source.clear();

        assertThat(value.removeEvents()).isEqualTo(List.of("item-0"));
    }
}
