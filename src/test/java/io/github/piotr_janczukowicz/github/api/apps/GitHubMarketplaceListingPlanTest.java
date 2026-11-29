package io.github.piotr_janczukowicz.github.api.apps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubMarketplaceListingPlanTest {

    private static GitHubMarketplaceListingPlanBuilder valid() {
        return GitHubMarketplaceListingPlanBuilder.builder(AppsCatalogFixtures.marketplaceListingPlan());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("accountsUrl", valid().accountsUrl(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("priceModel", valid().priceModel(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("bullets", valid().bullets(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubMarketplaceListingPlanBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
