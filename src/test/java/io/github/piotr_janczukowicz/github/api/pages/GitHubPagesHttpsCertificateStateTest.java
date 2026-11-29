package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPagesHttpsCertificateStateTest extends AbstractOpenStringEnumTest<GitHubPagesHttpsCertificateState> {

    GitHubPagesHttpsCertificateStateTest() {
        super(
                GitHubPagesHttpsCertificateState.class,
                GitHubPagesHttpsCertificateState::of,
                GitHubPagesHttpsCertificateState::value,
                "unknown-value",
                GitHubPagesHttpsCertificateState.UNRECOGNIZED);
    }
}
