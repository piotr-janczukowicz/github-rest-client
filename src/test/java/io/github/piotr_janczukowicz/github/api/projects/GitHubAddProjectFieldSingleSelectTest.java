package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubAddProjectFieldSingleSelectTest {

    private static GitHubAddProjectFieldSingleSelectBuilder valid() {
        return GitHubAddProjectFieldSingleSelectBuilder.builder(ProjectsCatalogFixtures.addProjectFieldSingleSelect());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("dataType", valid().dataType(null)),
                Arguments.of("singleSelectOptions", valid().singleSelectOptions(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubAddProjectFieldSingleSelectBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldCopySingleSelectOptions_whenSourceChanges() {
        final List<GitHubProjectFieldSingleSelectOption> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectFieldSingleSelectOption()));
        final GitHubAddProjectFieldSingleSelect value = GitHubAddProjectFieldSingleSelectBuilder.builder(
                        ProjectsCatalogFixtures.addProjectFieldSingleSelect())
                .singleSelectOptions(source)
                .build();

        source.clear();

        assertThat(value.singleSelectOptions())
                .isEqualTo(List.of(ProjectsCatalogFixtures.projectFieldSingleSelectOption()));
    }
}
