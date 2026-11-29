package io.github.piotr_janczukowicz.github.api.codequality;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeQualityFindingLocationTest {

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitHubCodeQualityFindingLocationBuilder builder = GitHubCodeQualityFindingLocationBuilder.builder(
                        CodeQualityCatalogFixtures.codeQualityFindingLocation())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }
}
