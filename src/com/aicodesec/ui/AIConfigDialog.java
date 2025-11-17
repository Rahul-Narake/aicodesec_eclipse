package com.aicodesec.ui;

import org.eclipse.jface.dialogs.Dialog;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.*;
import org.eclipse.swt.layout.*;

public class AIConfigDialog extends Dialog {

    private Combo providerDropdown;
    private Text apiKeyInput;

    private String provider;
    private String apiKey;

    public AIConfigDialog(Shell parentShell) {
        super(parentShell);
    }

    @Override
    protected Control createDialogArea(Composite parent) {
        Composite container = (Composite) super.createDialogArea(parent);
        container.setLayout(new GridLayout(2, false));

        Label providerLabel = new Label(container, SWT.NONE);
        providerLabel.setText("AI Provider:");

        providerDropdown = new Combo(container, SWT.DROP_DOWN | SWT.READ_ONLY);
        providerDropdown.setItems(new String[] { "OpenAI", "Gemini", "Local-Ollama" });
        providerDropdown.select(0);

        Label apiKeyLabel = new Label(container, SWT.NONE);
        apiKeyLabel.setText("API Key:");

        apiKeyInput = new Text(container, SWT.BORDER | SWT.PASSWORD);
        apiKeyInput.setLayoutData(new GridData(GridData.FILL_HORIZONTAL));

        return container;
    }

    @Override
    protected void okPressed() {
        provider = providerDropdown.getText();
        apiKey = apiKeyInput.getText();
        super.okPressed();
    }

    public String getProvider() {
        return provider;
    }

    public String getApiKey() {
        return apiKey;
    }
}
