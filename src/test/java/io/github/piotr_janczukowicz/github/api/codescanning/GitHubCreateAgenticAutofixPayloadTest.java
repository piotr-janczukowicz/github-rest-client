package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateAgenticAutofixPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAlertNumbersIsNull() {
        final GitHubCreateAgenticAutofixPayloadBuilder builder = GitHubCreateAgenticAutofixPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createAgenticAutofixPayload())
                .alertNumbers(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("alertNumbers");
    }

    @Test
    void constructor_shouldRefuse_whenAlertNumbersHasTooFewItems() {
        final GitHubCreateAgenticAutofixPayloadBuilder builder = GitHubCreateAgenticAutofixPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createAgenticAutofixPayload())
                .alertNumbers(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAlertNumbersHasTooManyItems() {
        final GitHubCreateAgenticAutofixPayloadBuilder builder = GitHubCreateAgenticAutofixPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createAgenticAutofixPayload())
                .alertNumbers(List.of(
                        1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAlertNumbersHasAnItemBelowTheMinimum() {
        final GitHubCreateAgenticAutofixPayloadBuilder builder = GitHubCreateAgenticAutofixPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createAgenticAutofixPayload())
                .alertNumbers(List.of(0));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenAlertNumbersItemsFitTheirLimits() {
        final GitHubCreateAgenticAutofixPayloadBuilder builder = GitHubCreateAgenticAutofixPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createAgenticAutofixPayload())
                .alertNumbers(List.of(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyAlertNumbers_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitHubCreateAgenticAutofixPayload value = GitHubCreateAgenticAutofixPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createAgenticAutofixPayload())
                .alertNumbers(source)
                .build();

        source.clear();

        assertThat(value.alertNumbers()).isEqualTo(List.of(1));
    }
}
