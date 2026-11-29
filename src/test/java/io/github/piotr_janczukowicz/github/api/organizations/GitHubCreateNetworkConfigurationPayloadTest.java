package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateNetworkConfigurationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateNetworkConfigurationPayloadBuilder builder =
                GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubCreateNetworkConfigurationPayloadBuilder builder =
                GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubCreateNetworkConfigurationPayloadBuilder builder =
                GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubCreateNetworkConfigurationPayloadBuilder builder =
                GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                        .name("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubCreateNetworkConfigurationPayloadBuilder builder =
                GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                        .name("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenNetworkSettingsIdsIsNull() {
        final GitHubCreateNetworkConfigurationPayloadBuilder builder =
                GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                        .networkSettingsIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("networkSettingsIds");
    }

    @Test
    void constructor_shouldRefuse_whenNetworkSettingsIdsHasTooFewItems() {
        final GitHubCreateNetworkConfigurationPayloadBuilder builder =
                GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                        .networkSettingsIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenNetworkSettingsIdsHasTooManyItems() {
        final GitHubCreateNetworkConfigurationPayloadBuilder builder =
                GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                        .networkSettingsIds(List.of("item-0", "item-1"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyNetworkSettingsIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateNetworkConfigurationPayload value = GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                .networkSettingsIds(source)
                .build();

        source.clear();

        assertThat(value.networkSettingsIds()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenFailoverNetworkSettingsIdsHasTooManyItems() {
        final GitHubCreateNetworkConfigurationPayloadBuilder builder =
                GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                        .failoverNetworkSettingsIds(List.of("item-0", "item-1"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveFailoverNetworkSettingsIdsNull_whenFailoverNetworkSettingsIdsIsNull() {
        final GitHubCreateNetworkConfigurationPayload value = GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                .failoverNetworkSettingsIds(null)
                .build();

        assertThat(value.failoverNetworkSettingsIds()).isNull();
    }

    @Test
    void constructor_shouldCopyFailoverNetworkSettingsIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateNetworkConfigurationPayload value = GitHubCreateNetworkConfigurationPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createNetworkConfigurationPayload())
                .failoverNetworkSettingsIds(source)
                .build();

        source.clear();

        assertThat(value.failoverNetworkSettingsIds()).isEqualTo(List.of("item-0"));
    }
}
