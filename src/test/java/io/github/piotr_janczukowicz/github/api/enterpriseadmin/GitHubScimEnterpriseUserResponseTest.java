package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubScimEnterpriseUserResponseTest {

    private static GitHubScimEnterpriseUserResponseBuilder valid() {
        return GitHubScimEnterpriseUserResponseBuilder.builder(
                EnterpriseAdminCatalogFixtures.scimEnterpriseUserResponse());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("schemas", valid().schemas(null)),
                Arguments.of("emails", valid().emails(null)),
                Arguments.of("id", valid().id(null)),
                Arguments.of("meta", valid().meta(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubScimEnterpriseUserResponseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
