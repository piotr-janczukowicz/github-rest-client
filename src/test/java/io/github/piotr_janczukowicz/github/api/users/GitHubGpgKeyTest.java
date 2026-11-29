package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGpgKeyTest {

    private static GitHubGpgKeyBuilder valid() {
        return GitHubGpgKeyBuilder.builder(UsersCatalogFixtures.gpgKey());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("keyId", valid().keyId(null)),
                Arguments.of("publicKey", valid().publicKey(null)),
                Arguments.of("emails", valid().emails(null)),
                Arguments.of("subkeys", valid().subkeys(null)),
                Arguments.of("createdAt", valid().createdAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGpgKeyBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
