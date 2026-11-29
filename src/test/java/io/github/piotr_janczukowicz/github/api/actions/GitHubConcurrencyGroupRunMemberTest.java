package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubConcurrencyGroupRunMemberTest {

    private static GitHubConcurrencyGroupRunMemberBuilder valid() {
        return GitHubConcurrencyGroupRunMemberBuilder.builder(ActionsCatalogFixtures.concurrencyGroupRunMember());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("runName", valid().runName(null)),
                Arguments.of("positionUrl", valid().positionUrl(null)),
                Arguments.of("status", valid().status(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubConcurrencyGroupRunMemberBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
