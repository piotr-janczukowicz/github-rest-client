package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodingAgentCustomPropertyTest {

    @Test
    void constructor_shouldRefuseNull_whenPropertyNameIsNull() {
        final GitHubCodingAgentCustomPropertyBuilder builder = GitHubCodingAgentCustomPropertyBuilder.builder(
                        CopilotCatalogFixtures.codingAgentCustomProperty())
                .propertyName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("propertyName");
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesIsNull() {
        final GitHubCodingAgentCustomPropertyBuilder builder = GitHubCodingAgentCustomPropertyBuilder.builder(
                        CopilotCatalogFixtures.codingAgentCustomProperty())
                .values(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldCopyValues_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCodingAgentCustomProperty value = GitHubCodingAgentCustomPropertyBuilder.builder(
                        CopilotCatalogFixtures.codingAgentCustomProperty())
                .values(source)
                .build();

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("item-0"));
    }
}
