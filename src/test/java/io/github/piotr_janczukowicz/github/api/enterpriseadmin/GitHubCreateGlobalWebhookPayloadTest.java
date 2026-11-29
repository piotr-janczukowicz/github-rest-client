package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateGlobalWebhookPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateGlobalWebhookPayloadBuilder builder = GitHubCreateGlobalWebhookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenConfigIsNull() {
        final GitHubCreateGlobalWebhookPayloadBuilder builder = GitHubCreateGlobalWebhookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload())
                .config(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("config");
    }

    @Test
    void constructor_shouldCopyEvents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateGlobalWebhookPayload value = GitHubCreateGlobalWebhookPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createGlobalWebhookPayload())
                .events(source)
                .build();

        source.clear();

        assertThat(value.events()).isEqualTo(List.of("item-0"));
    }
}
