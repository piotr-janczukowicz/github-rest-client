package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotSpacesPageTest {

    @Test
    void constructor_shouldRefuseNull_whenSpacesIsNull() {
        final GitHubCopilotSpacesPageBuilder builder = GitHubCopilotSpacesPageBuilder.builder(
                        CopilotSpacesCatalogFixtures.copilotSpacesPage())
                .spaces(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("spaces");
    }
}
