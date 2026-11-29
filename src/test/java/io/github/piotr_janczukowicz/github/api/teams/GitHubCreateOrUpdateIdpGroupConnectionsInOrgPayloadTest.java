package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadTest {

    @Test
    void constructor_shouldCopyGroups_whenSourceChanges() {
        final List<GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup> source =
                new ArrayList<>(List.of(TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgGroup()));
        final GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload value =
                GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder.builder(
                                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload())
                        .groups(source)
                        .build();

        source.clear();

        assertThat(value.groups())
                .isEqualTo(List.of(TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgGroup()));
    }
}
