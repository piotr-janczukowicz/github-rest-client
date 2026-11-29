package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubAddCollaboratorForUserPayloadTest {

    private static GitHubAddCollaboratorForUserPayloadBuilder valid() {
        return GitHubAddCollaboratorForUserPayloadBuilder.builder(
                CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("actorType", valid().actorType(null)),
                Arguments.of("actorIdentifier", valid().actorIdentifier(null)),
                Arguments.of("role", valid().role(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubAddCollaboratorForUserPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
