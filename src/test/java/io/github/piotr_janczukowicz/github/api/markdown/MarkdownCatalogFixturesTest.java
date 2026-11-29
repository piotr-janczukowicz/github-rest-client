package io.github.piotr_janczukowicz.github.api.markdown;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MarkdownCatalogFixturesTest {

    @Test
    void renderMarkdownPayload_shouldEqualItsBuilderCopy() {
        final GitHubRenderMarkdownPayload fixture = MarkdownCatalogFixtures.renderMarkdownPayload();

        assertThat(GitHubRenderMarkdownPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
