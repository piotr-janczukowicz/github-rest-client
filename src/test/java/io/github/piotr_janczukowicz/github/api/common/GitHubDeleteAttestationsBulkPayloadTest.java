package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDeleteAttestationsBulkPayloadTest {

    @Test
    void constructor_shouldRefuse_whenSubjectDigestsHasTooFewItems() {
        final GitHubDeleteAttestationsBulkPayloadBuilder builder = GitHubDeleteAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.deleteAttestationsBulkPayload())
                .attestationIds(null)
                .subjectDigests(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenSubjectDigestsHasTooManyItems() {
        final GitHubDeleteAttestationsBulkPayloadBuilder builder = GitHubDeleteAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.deleteAttestationsBulkPayload())
                .attestationIds(null)
                .subjectDigests(IntStream.rangeClosed(0, 1024)
                        .mapToObj(i -> "item-" + i)
                        .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveSubjectDigestsNull_whenSubjectDigestsIsNull() {
        final GitHubDeleteAttestationsBulkPayload value = GitHubDeleteAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.deleteAttestationsBulkPayload())
                .attestationIds(List.of(1L))
                .subjectDigests(null)
                .build();

        assertThat(value.subjectDigests()).isNull();
    }

    @Test
    void constructor_shouldCopySubjectDigests_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubDeleteAttestationsBulkPayload value = GitHubDeleteAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.deleteAttestationsBulkPayload())
                .attestationIds(null)
                .subjectDigests(source)
                .build();

        source.clear();

        assertThat(value.subjectDigests()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenAttestationIdsHasTooFewItems() {
        final GitHubDeleteAttestationsBulkPayloadBuilder builder = GitHubDeleteAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.deleteAttestationsBulkPayload())
                .subjectDigests(null)
                .attestationIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAttestationIdsHasTooManyItems() {
        final GitHubDeleteAttestationsBulkPayloadBuilder builder = GitHubDeleteAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.deleteAttestationsBulkPayload())
                .subjectDigests(null)
                .attestationIds(
                        IntStream.rangeClosed(0, 1024).mapToObj(i -> i + 1L).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveAttestationIdsNull_whenAttestationIdsIsNull() {
        final GitHubDeleteAttestationsBulkPayload value = GitHubDeleteAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.deleteAttestationsBulkPayload())
                .subjectDigests(List.of("item-0"))
                .attestationIds(null)
                .build();

        assertThat(value.attestationIds()).isNull();
    }

    @Test
    void constructor_shouldCopyAttestationIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubDeleteAttestationsBulkPayload value = GitHubDeleteAttestationsBulkPayloadBuilder.builder(
                        CommonCatalogFixtures.deleteAttestationsBulkPayload())
                .subjectDigests(null)
                .attestationIds(source)
                .build();

        source.clear();

        assertThat(value.attestationIds()).isEqualTo(List.of(1L));
    }

    private static GitHubDeleteAttestationsBulkPayloadBuilder valid() {
        return GitHubDeleteAttestationsBulkPayloadBuilder.builder(
                CommonCatalogFixtures.deleteAttestationsBulkPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().subjectDigests(null).attestationIds(null),
                        "exactly one of subjectDigests or attestationIds is required"),
                Arguments.of(
                        "subject digests and attestation ids are given",
                        valid().subjectDigests(List.of("item-0")).attestationIds(List.of(1L)),
                        "exactly one of subjectDigests or attestationIds is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubDeleteAttestationsBulkPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only subject digests is given",
                        valid().subjectDigests(List.of("item-0")).attestationIds(null)),
                Arguments.of(
                        "only attestation ids is given",
                        valid().subjectDigests(null).attestationIds(List.of(1L))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubDeleteAttestationsBulkPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
