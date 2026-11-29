package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateEnterpriseFusionModelPoliciesResponseModelTest {

    private static GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder valid() {
        return GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder.builder(
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesResponseModel());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("modelName", valid().modelName(null)),
                Arguments.of("displayName", valid().displayName(null)),
                Arguments.of("policyState", valid().policyState(null)),
                Arguments.of("enterprisePolicyState", valid().enterprisePolicyState(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
