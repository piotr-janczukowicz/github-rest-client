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
class GitHubBillingAiCreditUsageReportUserUsageItemTest {

    private static GitHubBillingAiCreditUsageReportUserUsageItemBuilder valid() {
        return GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem());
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
            final String component, final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenTokenInputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenInput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenInputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenInput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenOutputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenOutput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenOutputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenOutput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenImageInputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenImageInput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenImageInputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenImageInput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenImageOutputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenImageOutput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenImageOutputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenImageOutput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenCacheReadIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenCacheRead(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenCacheReadIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenCacheRead(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenCacheWriteIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenCacheWrite(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenCacheWriteIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportUserUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem())
                        .tokenCacheWrite(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
