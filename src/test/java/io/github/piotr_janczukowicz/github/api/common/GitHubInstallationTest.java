package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubInstallationTest {

    private static GitHubInstallationBuilder valid() {
        return GitHubInstallationBuilder.builder(CommonCatalogFixtures.installation());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("repositorySelection", valid().repositorySelection(null)),
                Arguments.of("accessTokensUrl", valid().accessTokensUrl(null)),
                Arguments.of("repositoriesUrl", valid().repositoriesUrl(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("targetType", valid().targetType(null)),
                Arguments.of("permissions", valid().permissions(null)),
                Arguments.of("events", valid().events(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("appSlug", valid().appSlug(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubInstallationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
