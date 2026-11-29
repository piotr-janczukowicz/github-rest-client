package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubExternalGroupMemberTest {

    private static GitHubExternalGroupMemberBuilder valid() {
        return GitHubExternalGroupMemberBuilder.builder(TeamsCatalogFixtures.externalGroupMember());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("memberLogin", valid().memberLogin(null)),
                Arguments.of("memberName", valid().memberName(null)),
                Arguments.of("memberEmail", valid().memberEmail(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubExternalGroupMemberBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
