package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubProjectViewTest {

    private static GitHubProjectViewBuilder valid() {
        return GitHubProjectViewBuilder.builder(ProjectsCatalogFixtures.projectView());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("layout", valid().layout(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("projectUrl", valid().projectUrl(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("creator", valid().creator(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("visibleFields", valid().visibleFields(null)),
                Arguments.of("sortBy", valid().sortBy(null)),
                Arguments.of("groupBy", valid().groupBy(null)),
                Arguments.of("verticalGroupBy", valid().verticalGroupBy(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubProjectViewBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
