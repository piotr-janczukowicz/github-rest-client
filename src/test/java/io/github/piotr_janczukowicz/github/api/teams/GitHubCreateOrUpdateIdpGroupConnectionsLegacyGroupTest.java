package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupTest {

    private static GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder valid() {
        return GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder.builder(
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyGroup());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("groupId", valid().groupId(null)),
                Arguments.of("groupName", valid().groupName(null)),
                Arguments.of("groupDescription", valid().groupDescription(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
