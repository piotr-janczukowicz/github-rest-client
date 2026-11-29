package io.github.piotr_janczukowicz.github.api.copilot;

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
class GitHubUpdateOrganizationModelPoliciesPayloadTest {

    @Test
    void constructor_shouldRefuse_whenModelsHasTooFewItems() {
        final GitHubUpdateOrganizationModelPoliciesPayloadBuilder builder =
                GitHubUpdateOrganizationModelPoliciesPayloadBuilder.builder(
                                CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload())
                        .defaultAvailability(null)
                        .models(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveModelsNull_whenModelsIsNull() {
        final GitHubUpdateOrganizationModelPoliciesPayload value =
                GitHubUpdateOrganizationModelPoliciesPayloadBuilder.builder(
                                CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload())
                        .defaultAvailability(
                                CopilotCatalogFixtures.updateOrganizationModelPoliciesDefaultAvailability())
                        .models(null)
                        .build();

        assertThat(value.models()).isNull();
    }

    @Test
    void constructor_shouldCopyModels_whenSourceChanges() {
        final List<GitHubUpdateOrganizationModelPoliciesModel> source =
                new ArrayList<>(List.of(CopilotCatalogFixtures.updateOrganizationModelPoliciesModel()));
        final GitHubUpdateOrganizationModelPoliciesPayload value =
                GitHubUpdateOrganizationModelPoliciesPayloadBuilder.builder(
                                CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload())
                        .defaultAvailability(null)
                        .models(source)
                        .build();

        source.clear();

        assertThat(value.models()).isEqualTo(List.of(CopilotCatalogFixtures.updateOrganizationModelPoliciesModel()));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubUpdateOrganizationModelPoliciesPayloadBuilder builder =
                GitHubUpdateOrganizationModelPoliciesPayloadBuilder.builder(
                                CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload())
                        .defaultAvailability(null)
                        .models(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of defaultAvailability or models is required");
    }

    private static GitHubUpdateOrganizationModelPoliciesPayloadBuilder valid() {
        return GitHubUpdateOrganizationModelPoliciesPayloadBuilder.builder(
                CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only default availability is given",
                        valid().defaultAvailability(
                                        CopilotCatalogFixtures.updateOrganizationModelPoliciesDefaultAvailability())
                                .models(null)),
                Arguments.of(
                        "only models is given",
                        valid().defaultAvailability(null)
                                .models(List.of(CopilotCatalogFixtures.updateOrganizationModelPoliciesModel()))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdateOrganizationModelPoliciesPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
