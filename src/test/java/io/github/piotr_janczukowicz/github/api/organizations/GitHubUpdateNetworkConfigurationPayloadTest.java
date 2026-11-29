package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateNetworkConfigurationPayloadTest {

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubUpdateNetworkConfigurationPayloadBuilder builder =
                GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubUpdateNetworkConfigurationPayloadBuilder builder =
                GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubUpdateNetworkConfigurationPayloadBuilder builder =
                GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                        .name("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubUpdateNetworkConfigurationPayloadBuilder builder =
                GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                        .name("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNetworkSettingsIdsHasTooManyItems() {
        final GitHubUpdateNetworkConfigurationPayloadBuilder builder =
                GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                        .networkSettingsIds(List.of("item-0", "item-1"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveNetworkSettingsIdsNull_whenNetworkSettingsIdsIsNull() {
        final GitHubUpdateNetworkConfigurationPayload value = GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                .networkSettingsIds(null)
                .build();

        assertThat(value.networkSettingsIds()).isNull();
    }

    @Test
    void constructor_shouldCopyNetworkSettingsIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateNetworkConfigurationPayload value = GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                .networkSettingsIds(source)
                .build();

        source.clear();

        assertThat(value.networkSettingsIds()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenFailoverNetworkSettingsIdsHasTooManyItems() {
        final GitHubUpdateNetworkConfigurationPayloadBuilder builder =
                GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                        .failoverNetworkSettingsIds(List.of("item-0", "item-1"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveFailoverNetworkSettingsIdsNull_whenFailoverNetworkSettingsIdsIsNull() {
        final GitHubUpdateNetworkConfigurationPayload value = GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                .failoverNetworkSettingsIds(null)
                .build();

        assertThat(value.failoverNetworkSettingsIds()).isNull();
    }

    @Test
    void constructor_shouldCopyFailoverNetworkSettingsIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateNetworkConfigurationPayload value = GitHubUpdateNetworkConfigurationPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateNetworkConfigurationPayload())
                .failoverNetworkSettingsIds(source)
                .build();

        source.clear();

        assertThat(value.failoverNetworkSettingsIds()).isEqualTo(List.of("item-0"));
    }
}
