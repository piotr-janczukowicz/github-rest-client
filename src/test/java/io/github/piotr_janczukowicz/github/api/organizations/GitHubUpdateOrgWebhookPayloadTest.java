package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrgWebhookPayloadTest {

    @Test
    void constructor_shouldCopyEvents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateOrgWebhookPayload value = GitHubUpdateOrgWebhookPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateOrgWebhookPayload())
                .events(source)
                .build();

        source.clear();

        assertThat(value.events()).isEqualTo(List.of("item-0"));
    }
}
