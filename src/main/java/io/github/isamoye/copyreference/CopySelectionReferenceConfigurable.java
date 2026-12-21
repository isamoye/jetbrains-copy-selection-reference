package io.github.isamoye.copyreference;

import com.intellij.ide.util.PropertiesComponent;
import com.intellij.openapi.options.Configurable;
import com.intellij.ui.components.JBCheckBox;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.NotNull;

import javax.swing.JComponent;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public final class CopySelectionReferenceConfigurable implements Configurable {
    private final JBCheckBox relativePath = new JBCheckBox("Use paths relative to the project root");

    @Override
    public @Nls @NotNull String getDisplayName() {
        return "Copy Selection Reference";
    }

    @Override
    public @NotNull JComponent createComponent() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(relativePath, BorderLayout.NORTH);
        return panel;
    }

    @Override
    public boolean isModified() {
        return relativePath.isSelected() != PropertiesComponent.getInstance()
                .getBoolean(CopySelectionReferenceAction.USE_RELATIVE_PATH);
    }

    @Override
    public void apply() {
        PropertiesComponent.getInstance()
                .setValue(CopySelectionReferenceAction.USE_RELATIVE_PATH, relativePath.isSelected());
    }

    @Override
    public void reset() {
        relativePath.setSelected(PropertiesComponent.getInstance()
                .getBoolean(CopySelectionReferenceAction.USE_RELATIVE_PATH));
    }
}
