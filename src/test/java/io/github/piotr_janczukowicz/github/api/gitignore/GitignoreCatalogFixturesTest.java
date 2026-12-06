package io.github.piotr_janczukowicz.github.api.gitignore;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitignoreCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGitignoreTemplateIsCopied() {
        final GitHubGitignoreTemplate fixture = GitignoreCatalogFixtures.gitignoreTemplate();

        assertThat(GitHubGitignoreTemplateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
