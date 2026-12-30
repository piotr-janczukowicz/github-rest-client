package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyTest {

    @Test
    void constructor_shouldRefuseNull_whenPropertyNameIsNull() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .propertyName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("propertyName");
    }

    @Test
    void constructor_shouldRefuse_whenPropertyNameIsTooShort() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .propertyName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPropertyNameHasTheMinimumLength() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .propertyName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesIsNull() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenValuesHasTooFewItems() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenValuesHasTooManyItems() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(IntStream.rangeClosed(0, 200)
                                .mapToObj(i -> "item-" + i)
                                .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenValuesHasATooShortItem() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenValuesItemsFitTheirLimits() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyValues_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty value =
                GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(source)
                        .build();

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("item-0"));
    }
}
