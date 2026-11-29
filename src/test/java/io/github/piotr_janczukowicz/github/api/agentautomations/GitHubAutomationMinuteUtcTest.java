package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationMinuteUtcTest extends AbstractOpenEnumTest<GitHubAutomationMinuteUtc, Integer> {

    GitHubAutomationMinuteUtcTest() {
        super(
                GitHubAutomationMinuteUtc.class,
                GitHubAutomationMinuteUtc::of,
                GitHubAutomationMinuteUtc::value,
                -12_345,
                GitHubAutomationMinuteUtc.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubAutomationMinuteUtc.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalStateException.class).hasMessage("UNRECOGNIZED has no value");
    }
}
