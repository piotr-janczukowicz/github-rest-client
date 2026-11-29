package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateEnterpriseModelPoliciesPayloadTest {

    @Test
    void constructor_shouldCopyModels_whenSourceChanges() {
        final List<GitHubUpdateEnterpriseModelPoliciesPayloadModel> source =
                new ArrayList<>(List.of(EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayloadModel()));
        final GitHubUpdateEnterpriseModelPoliciesPayload value =
                GitHubUpdateEnterpriseModelPoliciesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload())
                        .defaultAvailability(null)
                        .models(source)
                        .build();

        source.clear();

        assertThat(value.models())
                .isEqualTo(List.of(EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayloadModel()));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubUpdateEnterpriseModelPoliciesPayloadBuilder builder =
                GitHubUpdateEnterpriseModelPoliciesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload())
                        .defaultAvailability(null)
                        .models(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of defaultAvailability or models is required");
    }

    private static GitHubUpdateEnterpriseModelPoliciesPayloadBuilder valid() {
        return GitHubUpdateEnterpriseModelPoliciesPayloadBuilder.builder(
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only default availability is given",
                        valid().defaultAvailability(
                                        EnterpriseAdminCatalogFixtures
                                                .updateEnterpriseModelPoliciesPayloadDefaultAvailability())
                                .models(null)),
                Arguments.of(
                        "only models is given",
                        valid().defaultAvailability(null)
                                .models(List.of(
                                        EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayloadModel()))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdateEnterpriseModelPoliciesPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
