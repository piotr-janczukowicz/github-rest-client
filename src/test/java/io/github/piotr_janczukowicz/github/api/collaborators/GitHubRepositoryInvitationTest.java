package io.github.piotr_janczukowicz.github.api.collaborators;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubRepositoryInvitationTest {

    private static GitHubRepositoryInvitationBuilder valid() {
        return GitHubRepositoryInvitationBuilder.builder(CollaboratorsCatalogFixtures.repositoryInvitation());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("permissions", valid().permissions(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubRepositoryInvitationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
