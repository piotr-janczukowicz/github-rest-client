package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubSshSigningKeyTest {

    private static GitHubSshSigningKeyBuilder valid() {
        return GitHubSshSigningKeyBuilder.builder(UsersCatalogFixtures.sshSigningKey());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("key", valid().key(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("createdAt", valid().createdAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubSshSigningKeyBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
