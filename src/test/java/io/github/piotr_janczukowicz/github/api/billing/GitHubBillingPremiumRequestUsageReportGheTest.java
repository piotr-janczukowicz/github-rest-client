package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubBillingPremiumRequestUsageReportGheTest {

    private static GitHubBillingPremiumRequestUsageReportGheBuilder valid() {
        return GitHubBillingPremiumRequestUsageReportGheBuilder.builder(
                BillingCatalogFixtures.billingPremiumRequestUsageReportGhe());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("timePeriod", valid().timePeriod(null)),
                Arguments.of("enterprise", valid().enterprise(null)),
                Arguments.of("usageItems", valid().usageItems(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubBillingPremiumRequestUsageReportGheBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
