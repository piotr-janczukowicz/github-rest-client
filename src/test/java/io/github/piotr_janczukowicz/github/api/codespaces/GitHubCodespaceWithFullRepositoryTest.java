package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodespaceWithFullRepositoryTest {

    private static GitHubCodespaceWithFullRepositoryBuilder valid() {
        return GitHubCodespaceWithFullRepositoryBuilder.builder(
                CodespacesCatalogFixtures.codespaceWithFullRepository());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("owner", valid().owner(null)),
                Arguments.of("billableOwner", valid().billableOwner(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("lastUsedAt", valid().lastUsedAt(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("gitStatus", valid().gitStatus(null)),
                Arguments.of("location", valid().location(null)),
                Arguments.of("webUrl", valid().webUrl(null)),
                Arguments.of("machinesUrl", valid().machinesUrl(null)),
                Arguments.of("startUrl", valid().startUrl(null)),
                Arguments.of("stopUrl", valid().stopUrl(null)),
                Arguments.of("recentFolders", valid().recentFolders(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodespaceWithFullRepositoryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
