package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetCopilotTeamCustomizationsResponseTest {

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final GitHubSetCopilotTeamCustomizationsResponse value =
                GitHubSetCopilotTeamCustomizationsResponseBuilder.builder(
                                CopilotCatalogFixtures.setCopilotTeamCustomizationsResponse())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
