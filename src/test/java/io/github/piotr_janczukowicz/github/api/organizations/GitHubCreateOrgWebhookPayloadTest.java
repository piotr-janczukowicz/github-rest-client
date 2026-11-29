package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrgWebhookPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateOrgWebhookPayloadBuilder builder = GitHubCreateOrgWebhookPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createOrgWebhookPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenConfigIsNull() {
        final GitHubCreateOrgWebhookPayloadBuilder builder = GitHubCreateOrgWebhookPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createOrgWebhookPayload())
                .config(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("config");
    }

    @Test
    void constructor_shouldCopyEvents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateOrgWebhookPayload value = GitHubCreateOrgWebhookPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createOrgWebhookPayload())
                .events(source)
                .build();

        source.clear();

        assertThat(value.events()).isEqualTo(List.of("item-0"));
    }
}
