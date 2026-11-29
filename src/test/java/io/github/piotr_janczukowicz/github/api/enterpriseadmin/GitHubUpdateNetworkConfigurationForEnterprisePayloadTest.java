package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateNetworkConfigurationForEnterprisePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder builder =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder builder =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder builder =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .name("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder builder =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .name("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNetworkSettingsIdsHasTooManyItems() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder builder =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .networkSettingsIds(List.of("item-0", "item-1"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveNetworkSettingsIdsNull_whenNetworkSettingsIdsIsNull() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayload value =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .networkSettingsIds(null)
                        .build();

        assertThat(value.networkSettingsIds()).isNull();
    }

    @Test
    void constructor_shouldCopyNetworkSettingsIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateNetworkConfigurationForEnterprisePayload value =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .networkSettingsIds(source)
                        .build();

        source.clear();

        assertThat(value.networkSettingsIds()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenFailoverNetworkSettingsIdsHasTooManyItems() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder builder =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .failoverNetworkSettingsIds(List.of("item-0", "item-1"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveFailoverNetworkSettingsIdsNull_whenFailoverNetworkSettingsIdsIsNull() {
        final GitHubUpdateNetworkConfigurationForEnterprisePayload value =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .failoverNetworkSettingsIds(null)
                        .build();

        assertThat(value.failoverNetworkSettingsIds()).isNull();
    }

    @Test
    void constructor_shouldCopyFailoverNetworkSettingsIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateNetworkConfigurationForEnterprisePayload value =
                GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload())
                        .failoverNetworkSettingsIds(source)
                        .build();

        source.clear();

        assertThat(value.failoverNetworkSettingsIds()).isEqualTo(List.of("item-0"));
    }
}
