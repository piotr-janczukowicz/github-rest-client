package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubBillingAiCreditUsageReportGheUsageItemTest {

    private static GitHubBillingAiCreditUsageReportGheUsageItemBuilder valid() {
        return GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem());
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
            final String component, final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenTokenInputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenInput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenInputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenInput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenOutputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenOutput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenOutputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenOutput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenImageInputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenImageInput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenImageInputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenImageInput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenImageOutputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenImageOutput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenImageOutputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenImageOutput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenCacheReadIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenCacheRead(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenCacheReadIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenCacheRead(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenCacheWriteIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenCacheWrite(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenCacheWriteIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportGheUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem())
                        .tokenCacheWrite(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
