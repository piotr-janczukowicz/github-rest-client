package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryValuesIsNull() {
        final GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder builder =
                GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload())
                        .repositoryValues(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryValues");
    }

    @Test
    void constructor_shouldRefuse_whenRepositoryValuesHasTooFewItems() {
        final GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder builder =
                GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload())
                        .repositoryValues(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenRepositoryValuesHasTooManyItems() {
        final GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder builder =
                GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload())
                        .repositoryValues(Collections.nCopies(
                                101, OrganizationsCatalogFixtures.repositoryExternalPropertyPayload()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyRepositoryValues_whenSourceChanges() {
        final List<GitHubRepositoryExternalPropertyPayload> source =
                new ArrayList<>(List.of(OrganizationsCatalogFixtures.repositoryExternalPropertyPayload()));
        final GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload value =
                GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload())
                        .repositoryValues(source)
                        .build();

        source.clear();

        assertThat(value.repositoryValues())
                .isEqualTo(List.of(OrganizationsCatalogFixtures.repositoryExternalPropertyPayload()));
    }
}
