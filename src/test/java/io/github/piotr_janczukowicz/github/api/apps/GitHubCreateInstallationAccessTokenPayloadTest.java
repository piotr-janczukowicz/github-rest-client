package io.github.piotr_janczukowicz.github.api.apps;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateInstallationAccessTokenPayloadTest {

    @Test
    void constructor_shouldCopyRepositories_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateInstallationAccessTokenPayload value =
                GitHubCreateInstallationAccessTokenPayloadBuilder.builder(
                                AppsCatalogFixtures.createInstallationAccessTokenPayload())
                        .repositories(source)
                        .build();

        source.clear();

        assertThat(value.repositories()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateInstallationAccessTokenPayload value =
                GitHubCreateInstallationAccessTokenPayloadBuilder.builder(
                                AppsCatalogFixtures.createInstallationAccessTokenPayload())
                        .repositoryIds(source)
                        .build();

        source.clear();

        assertThat(value.repositoryIds()).isEqualTo(List.of(1L));
    }
}
