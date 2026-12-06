package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubExternalPropertiesRegisterInstallationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenDisplayNameIsNull() {
        final GitHubExternalPropertiesRegisterInstallationPayloadBuilder builder =
                GitHubExternalPropertiesRegisterInstallationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload())
                        .displayName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("displayName");
    }

    @Test
    void constructor_shouldRefuse_whenDisplayNameIsTooShort() {
        final GitHubExternalPropertiesRegisterInstallationPayloadBuilder builder =
                GitHubExternalPropertiesRegisterInstallationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload())
                        .displayName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDisplayNameHasTheMinimumLength() {
        final GitHubExternalPropertiesRegisterInstallationPayloadBuilder builder =
                GitHubExternalPropertiesRegisterInstallationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload())
                        .displayName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDisplayNameIsTooLong() {
        final GitHubExternalPropertiesRegisterInstallationPayloadBuilder builder =
                GitHubExternalPropertiesRegisterInstallationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload())
                        .displayName("x".repeat(16));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDisplayNameHasTheMaximumLength() {
        final GitHubExternalPropertiesRegisterInstallationPayloadBuilder builder =
                GitHubExternalPropertiesRegisterInstallationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload())
                        .displayName("x".repeat(15));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDisplayNameDoesNotMatchThePattern() {
        final GitHubExternalPropertiesRegisterInstallationPayloadBuilder builder =
                GitHubExternalPropertiesRegisterInstallationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload())
                        .displayName("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("displayName");
    }
}
