package io.github.piotr_janczukowicz.github.api.packages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPackageDockerMetadataTest {

    @Test
    void constructor_shouldRefuseNull_whenTagsIsNull() {
        final GitHubPackageDockerMetadataBuilder builder = GitHubPackageDockerMetadataBuilder.builder(
                        PackagesCatalogFixtures.packageDockerMetadata())
                .tags(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tags");
    }
}
