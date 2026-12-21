package io.github.isamoye.copyreference;

import com.intellij.openapi.editor.impl.DocumentImpl;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CopySelectionReferenceActionTest {
    @Test
    public void copiesOneLineAsAReference() {
        var document = new DocumentImpl("first\n  code\n");
        assertEquals("@/repo/file name.ts#L2",
                CopySelectionReferenceAction.formatReference("/repo/file name.ts", null, document, 6, 12));
    }

    @Test
    public void excludesAnUnselectedLineAtTheEnd() {
        var document = new DocumentImpl("one\ntwo\nthree\nfour");
        assertEquals("@src/file.java#L2-3",
                CopySelectionReferenceAction.formatReference("/repo/src/file.java", "/repo", document, 4, 14));
    }

    @Test
    public void includesTheLastLineWhenTheSelectionEndsAtEof() {
        var document = new DocumentImpl("one\ntwo");
        assertEquals("@/repo/file.ts#L1-2",
                CopySelectionReferenceAction.formatReference("/repo/file.ts", null, document, 1, 7));
    }

    @Test
    public void keepsTheAbsolutePathForFilesOutsideTheProject() {
        var document = new DocumentImpl("code");
        assertEquals("@/repo-other/file.ts#L1",
                CopySelectionReferenceAction.formatReference("/repo-other/file.ts", "/repo", document, 0, 4));
    }
}
