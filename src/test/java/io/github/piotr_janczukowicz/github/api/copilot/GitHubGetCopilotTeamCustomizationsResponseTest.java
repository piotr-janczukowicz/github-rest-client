package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetCopilotTeamCustomizationsResponseTest {

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final GitHubGetCopilotTeamCustomizationsResponse value =
                GitHubGetCopilotTeamCustomizationsResponseBuilder.builder(
                                CopilotCatalogFixtures.getCopilotTeamCustomizationsResponse())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
