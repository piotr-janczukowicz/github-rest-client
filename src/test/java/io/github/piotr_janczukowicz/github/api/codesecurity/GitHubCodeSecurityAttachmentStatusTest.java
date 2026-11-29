package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeSecurityAttachmentStatusTest extends AbstractOpenStringEnumTest<GitHubCodeSecurityAttachmentStatus> {

    GitHubCodeSecurityAttachmentStatusTest() {
        super(
                GitHubCodeSecurityAttachmentStatus.class,
                GitHubCodeSecurityAttachmentStatus::of,
                GitHubCodeSecurityAttachmentStatus::value,
                "unknown-value",
                GitHubCodeSecurityAttachmentStatus.UNRECOGNIZED);
    }
}
