package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDeleteCostCenterTest {

    private static GitHubDeleteCostCenterBuilder valid() {
        return GitHubDeleteCostCenterBuilder.builder(BillingCatalogFixtures.deleteCostCenter());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("message", valid().message(null)),
                Arguments.of("id", valid().id(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("costCenterState", valid().costCenterState(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDeleteCostCenterBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
