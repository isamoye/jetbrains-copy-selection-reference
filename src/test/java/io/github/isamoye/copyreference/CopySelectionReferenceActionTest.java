package io.github.isamoye.copyreference;

import com.intellij.openapi.editor.impl.DocumentImpl;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CopySelectionReferenceActionTest {
    @Test
    public void copiesOneLineAsAReference() {
        var document = new DocumentImpl("first\n  code\n");
        assertEquals("@/repo/file name.ts#L2",
                CopySelectionReferenceAction.formatReference("/repo/file name.ts", document, 6, 12));
    }

    @Test
    public void excludesAnUnselectedLineAtTheEnd() {
        var document = new DocumentImpl("one\ntwo\nthree\nfour");
        assertEquals("@/repo/file.java#L2-3",
                CopySelectionReferenceAction.formatReference("/repo/file.java", document, 4, 14));
    }

    @Test
    public void includesTheLastLineWhenTheSelectionEndsAtEof() {
        var document = new DocumentImpl("one\ntwo");
        assertEquals("@/repo/file.ts#L1-2",
                CopySelectionReferenceAction.formatReference("/repo/file.ts", document, 1, 7));
    }
}
