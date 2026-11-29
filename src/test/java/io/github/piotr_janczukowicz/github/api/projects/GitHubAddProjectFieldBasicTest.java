package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddProjectFieldBasicTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubAddProjectFieldBasicBuilder builder = GitHubAddProjectFieldBasicBuilder.builder(
                        ProjectsCatalogFixtures.addProjectFieldBasic())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenDataTypeIsNull() {
        final GitHubAddProjectFieldBasicBuilder builder = GitHubAddProjectFieldBasicBuilder.builder(
                        ProjectsCatalogFixtures.addProjectFieldBasic())
                .dataType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("dataType");
    }
}
