package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGrantCredentialAuthorizationsResponseSshKeyTest {

    private static GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder valid() {
        return GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder.builder(
                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsResponseSshKey());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("credentialType", valid().credentialType(null)),
                Arguments.of("fingerprint", valid().fingerprint(null)),
                Arguments.of("organizations", valid().organizations(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
