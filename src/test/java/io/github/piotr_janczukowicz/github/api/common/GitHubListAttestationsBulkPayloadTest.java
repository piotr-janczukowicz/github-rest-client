package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListAttestationsBulkPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSubjectDigestsIsNull() {
        final GitHubListAttestationsBulkPayloadBuilder builder = GitHubListAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.listAttestationsBulkPayload())
                .subjectDigests(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subjectDigests");
    }

    @Test
    void constructor_shouldRefuse_whenSubjectDigestsHasTooFewItems() {
        final GitHubListAttestationsBulkPayloadBuilder builder = GitHubListAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.listAttestationsBulkPayload())
                .subjectDigests(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenSubjectDigestsHasTooManyItems() {
        final GitHubListAttestationsBulkPayloadBuilder builder = GitHubListAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.listAttestationsBulkPayload())
                .subjectDigests(IntStream.rangeClosed(0, 1024)
                        .mapToObj(i -> "item-" + i)
                        .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySubjectDigests_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubListAttestationsBulkPayload value = GitHubListAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.listAttestationsBulkPayload())
                .subjectDigests(source)
                .build();

        source.clear();

        assertThat(value.subjectDigests()).isEqualTo(List.of("item-0"));
    }
}
