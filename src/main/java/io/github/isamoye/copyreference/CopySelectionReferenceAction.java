package io.github.isamoye.copyreference;

import com.intellij.ide.util.PropertiesComponent;
import com.intellij.openapi.actionSystem.ActionUpdateThread;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.editor.Caret;
import com.intellij.openapi.editor.Document;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.fileEditor.FileDocumentManager;
import com.intellij.openapi.ide.CopyPasteManager;
import com.intellij.openapi.project.DumbAwareAction;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.util.io.FileUtil;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.datatransfer.StringSelection;

public final class CopySelectionReferenceAction extends DumbAwareAction {
    static final String USE_RELATIVE_PATH = "io.github.isamoye.copy-selection-reference.useRelativePath";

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

        Project project = event.getProject();
        String projectPath = null;
        if (project != null && file.isInLocalFileSystem()
                && PropertiesComponent.getInstance().getBoolean(USE_RELATIVE_PATH)) {
            projectPath = project.getBasePath();
        }

        String reference = formatReference(file.getPath(), projectPath, document, start, end);
        CopyPasteManager.getInstance().setContents(new StringSelection(reference));
    }

    static String formatReference(String path, @Nullable String projectPath, Document document, int start, int end) {
        if (projectPath != null && FileUtil.isAncestor(projectPath, path, true)) {
            String relativePath = FileUtil.getRelativePath(projectPath, path, '/');
            if (relativePath != null) {
                path = relativePath;
            }
        }

        int firstLine = document.getLineNumber(start) + 1;
        // The end offset is exclusive, including when it lands at the start of the next line.
        int lastLine = document.getLineNumber(end - 1) + 1;
        String lines = firstLine == lastLine ? Integer.toString(firstLine) : firstLine + "-" + lastLine;
        return "@" + path + "#L" + lines;
    }
}
