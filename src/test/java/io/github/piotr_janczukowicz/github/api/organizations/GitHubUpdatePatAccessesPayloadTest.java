package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdatePatAccessesPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitHubUpdatePatAccessesPayloadBuilder builder = GitHubUpdatePatAccessesPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updatePatAccessesPayload())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenPatIdsIsNull() {
        final GitHubUpdatePatAccessesPayloadBuilder builder = GitHubUpdatePatAccessesPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updatePatAccessesPayload())
                .patIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("patIds");
    }

    @Test
    void constructor_shouldRefuse_whenPatIdsHasTooFewItems() {
        final GitHubUpdatePatAccessesPayloadBuilder builder = GitHubUpdatePatAccessesPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updatePatAccessesPayload())
                .patIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPatIdsHasTooManyItems() {
        final GitHubUpdatePatAccessesPayloadBuilder builder = GitHubUpdatePatAccessesPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updatePatAccessesPayload())
                .patIds(IntStream.rangeClosed(0, 100).mapToObj(i -> i + 1L).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyPatIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubUpdatePatAccessesPayload value = GitHubUpdatePatAccessesPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updatePatAccessesPayload())
                .patIds(source)
                .build();

        source.clear();

        assertThat(value.patIds()).isEqualTo(List.of(1L));
    }
}
