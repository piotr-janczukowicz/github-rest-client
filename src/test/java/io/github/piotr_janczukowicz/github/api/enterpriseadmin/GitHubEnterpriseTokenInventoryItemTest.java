package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubEnterpriseTokenInventoryItemTest {

    private static GitHubEnterpriseTokenInventoryItemBuilder valid() {
        return GitHubEnterpriseTokenInventoryItemBuilder.builder(
                EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("inventoryId", valid().inventoryId(null)),
                Arguments.of("itemType", valid().itemType(null)),
                Arguments.of("credentialType", valid().credentialType(null)),
                Arguments.of("credentialState", valid().credentialState(null)),
                Arguments.of("authorizationState", valid().authorizationState(null)),
                Arguments.of("effectiveAccessState", valid().effectiveAccessState(null)),
                Arguments.of("authorizedOrganizations", valid().authorizedOrganizations(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubEnterpriseTokenInventoryItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
