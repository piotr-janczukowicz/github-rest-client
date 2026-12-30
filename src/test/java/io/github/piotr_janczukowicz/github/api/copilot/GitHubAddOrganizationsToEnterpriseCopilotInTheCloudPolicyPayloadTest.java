package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadTest {

    @Test
    void constructor_shouldRefuse_whenOrganizationsHasTooFewItems() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .customProperties(null)
                        .organizations(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenOrganizationsHasATooShortItem() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .customProperties(null)
                        .organizations(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenOrganizationsItemsFitTheirLimits() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .customProperties(null)
                        .organizations(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveOrganizationsNull_whenOrganizationsIsNull() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload value =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .customProperties(List.of(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty()))
                        .organizations(null)
                        .build();

        assertThat(value.organizations()).isNull();
    }

    @Test
    void constructor_shouldCopyOrganizations_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload value =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .customProperties(null)
                        .organizations(source)
                        .build();

        source.clear();

        assertThat(value.organizations()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenCustomPropertiesHasTooFewItems() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .organizations(null)
                        .customProperties(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCustomPropertiesHasTooManyItems() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .organizations(null)
                        .customProperties(Collections.nCopies(
                                101,
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCustomPropertiesNull_whenCustomPropertiesIsNull() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload value =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .organizations(List.of("item-0"))
                        .customProperties(null)
                        .build();

        assertThat(value.customProperties()).isNull();
    }

    @Test
    void constructor_shouldCopyCustomProperties_whenSourceChanges() {
        final List<GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty> source = new ArrayList<>(
                List.of(CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty()));
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload value =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .organizations(null)
                        .customProperties(source)
                        .build();

        source.clear();

        assertThat(value.customProperties())
                .isEqualTo(List.of(
                        CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty()));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload())
                        .organizations(null)
                        .customProperties(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of organizations or customProperties is required");
    }

    private static GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder valid() {
        return GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(
                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only organizations is given",
                        valid().organizations(List.of("item-0")).customProperties(null)),
                Arguments.of(
                        "only custom properties is given",
                        valid().organizations(null)
                                .customProperties(
                                        List.of(
                                                CopilotCatalogFixtures
                                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty()))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
