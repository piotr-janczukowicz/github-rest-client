package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupsIsNull() {
        final GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder builder =
                GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder.builder(
                                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload())
                        .groups(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groups");
    }

    @Test
    void constructor_shouldCopyGroups_whenSourceChanges() {
        final List<GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup> source =
                new ArrayList<>(List.of(TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyGroup()));
        final GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload value =
                GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder.builder(
                                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload())
                        .groups(source)
                        .build();

        source.clear();

        assertThat(value.groups())
                .isEqualTo(List.of(TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyGroup()));
    }
}
