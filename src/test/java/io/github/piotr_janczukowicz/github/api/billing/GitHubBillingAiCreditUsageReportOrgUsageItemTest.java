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
class GitHubBillingAiCreditUsageReportOrgUsageItemTest {

    private static GitHubBillingAiCreditUsageReportOrgUsageItemBuilder valid() {
        return GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem());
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
            final String component, final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenTokenInputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenInput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenInputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenInput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenOutputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenOutput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenOutputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenOutput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenImageInputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenImageInput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenImageInputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenImageInput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenImageOutputIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenImageOutput(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenImageOutputIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenImageOutput(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenCacheReadIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenCacheRead(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenCacheReadIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenCacheRead(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTokenCacheWriteIsBelowTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenCacheWrite(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenCacheWriteIsTheMinimum() {
        final GitHubBillingAiCreditUsageReportOrgUsageItemBuilder builder =
                GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem())
                        .tokenCacheWrite(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
