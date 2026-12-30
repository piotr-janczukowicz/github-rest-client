package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyTest {

    @Test
    void constructor_shouldRefuseNull_whenPropertyNameIsNull() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .propertyName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("propertyName");
    }

    @Test
    void constructor_shouldRefuse_whenPropertyNameIsTooShort() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .propertyName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPropertyNameHasTheMinimumLength() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .propertyName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesIsNull() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenValuesHasTooFewItems() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenValuesHasTooManyItems() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(IntStream.rangeClosed(0, 200)
                                .mapToObj(i -> "item-" + i)
                                .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenValuesHasATooShortItem() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenValuesItemsFitTheirLimits() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder builder =
                GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyValues_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty value =
                GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(
                                CopilotCatalogFixtures
                                        .removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty())
                        .values(source)
                        .build();

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("item-0"));
    }
}
