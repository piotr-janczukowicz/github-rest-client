package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetSuitesPreferencesPayloadTest {

    @Test
    void constructor_shouldCopyAutoTriggerChecks_whenSourceChanges() {
        final List<GitHubSetSuitesPreferencesAutoTriggerCheck> source =
                new ArrayList<>(List.of(ChecksCatalogFixtures.setSuitesPreferencesAutoTriggerCheck()));
        final GitHubSetSuitesPreferencesPayload value = GitHubSetSuitesPreferencesPayloadBuilder.builder(
                        ChecksCatalogFixtures.setSuitesPreferencesPayload())
                .autoTriggerChecks(source)
                .build();

        source.clear();

        assertThat(value.autoTriggerChecks())
                .isEqualTo(List.of(ChecksCatalogFixtures.setSuitesPreferencesAutoTriggerCheck()));
    }
}
