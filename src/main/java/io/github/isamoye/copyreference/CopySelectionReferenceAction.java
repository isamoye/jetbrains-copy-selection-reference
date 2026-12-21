package io.github.isamoye.copyreference;

import com.intellij.openapi.actionSystem.ActionUpdateThread;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.editor.Caret;
import com.intellij.openapi.editor.Document;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.fileEditor.FileDocumentManager;
import com.intellij.openapi.ide.CopyPasteManager;
import com.intellij.openapi.project.DumbAwareAction;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

import java.awt.datatransfer.StringSelection;

public final class CopySelectionReferenceAction extends DumbAwareAction {
    @Override
    public @NotNull ActionUpdateThread getActionUpdateThread() {
        return ActionUpdateThread.BGT;
    }

    @Override
    public void update(@NotNull AnActionEvent event) {
        Editor editor = event.getData(CommonDataKeys.EDITOR);
        event.getPresentation().setEnabledAndVisible(
                editor != null
                        && editor.getCaretModel().getPrimaryCaret().hasSelection()
                        && FileDocumentManager.getInstance().getFile(editor.getDocument()) != null);
    }

    @Override
    public void actionPerformed(@NotNull AnActionEvent event) {
        Editor editor = event.getData(CommonDataKeys.EDITOR);
        if (editor == null) {
            return;
        }

        Document document = editor.getDocument();
        VirtualFile file = FileDocumentManager.getInstance().getFile(document);
        Caret caret = editor.getCaretModel().getPrimaryCaret();
        int start = caret.getSelectionStart();
        int end = caret.getSelectionEnd();
        if (file == null || start >= end) {
            return;
        }

        String reference = formatReference(file.getPath(), document, start, end);
        CopyPasteManager.getInstance().setContents(new StringSelection(reference));
    }

    static String formatReference(String path, Document document, int start, int end) {
        int firstLine = document.getLineNumber(start) + 1;
        // The end offset is exclusive, including when it lands at the start of the next line.
        int lastLine = document.getLineNumber(end - 1) + 1;
        String lines = firstLine == lastLine ? Integer.toString(firstLine) : firstLine + "-" + lastLine;
        return "@" + path + "#L" + lines;
    }
}
