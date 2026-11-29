package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCopilotSpaceTeamCollaboratorTest {

    private static GitHubCopilotSpaceTeamCollaboratorBuilder valid() {
        return GitHubCopilotSpaceTeamCollaboratorBuilder.builder(
                CopilotSpacesCatalogFixtures.copilotSpaceTeamCollaborator());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("actorType", valid().actorType(null)),
                Arguments.of("role", valid().role(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("slug", valid().slug(null)),
                Arguments.of("type", valid().type(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCopilotSpaceTeamCollaboratorBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
