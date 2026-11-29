package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDependencyGraphSpdxSbomTest {

    @Test
    void constructor_shouldRefuseNull_whenSbomIsNull() {
        final GitHubDependencyGraphSpdxSbomBuilder builder = GitHubDependencyGraphSpdxSbomBuilder.builder(
                        DependencyGraphCatalogFixtures.dependencyGraphSpdxSbom())
                .sbom(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sbom");
    }
}
