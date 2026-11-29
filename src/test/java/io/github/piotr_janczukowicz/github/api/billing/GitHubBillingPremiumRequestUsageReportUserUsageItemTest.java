package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubBillingPremiumRequestUsageReportUserUsageItemTest {

    private static GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder valid() {
        return GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder.builder(
                BillingCatalogFixtures.billingPremiumRequestUsageReportUserUsageItem());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("product", valid().product(null)),
                Arguments.of("sku", valid().sku(null)),
                Arguments.of("model", valid().model(null)),
                Arguments.of("unitType", valid().unitType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
