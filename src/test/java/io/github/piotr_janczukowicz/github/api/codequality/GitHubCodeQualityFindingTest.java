package io.github.piotr_janczukowicz.github.api.codequality;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodeQualityFindingTest {

    private static GitHubCodeQualityFindingBuilder valid() {
        return GitHubCodeQualityFindingBuilder.builder(CodeQualityCatalogFixtures.codeQualityFinding());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("state", valid().state(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("rule", valid().rule(null)),
                Arguments.of("location", valid().location(null)),
                Arguments.of("message", valid().message(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodeQualityFindingBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
