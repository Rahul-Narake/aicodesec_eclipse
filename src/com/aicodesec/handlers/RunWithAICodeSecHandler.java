package com.aicodesec.handlers;

import org.eclipse.jface.window.Window;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.eclipse.core.commands.AbstractHandler;
import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.commands.ExecutionException;

import org.eclipse.core.resources.IFile;
import org.eclipse.core.runtime.CoreException;

import org.eclipse.jface.dialogs.MessageDialog;

import org.eclipse.swt.widgets.Shell;

import org.eclipse.ui.IEditorPart;
import org.eclipse.ui.IFileEditorInput;
import org.eclipse.ui.PlatformUI;

import com.aicodesec.ai.AIClient;
import com.aicodesec.ai.AIClientFactory;
import com.aicodesec.core.AISettings;
import com.aicodesec.ui.AIConfigDialog;

public class RunWithAICodeSecHandler extends AbstractHandler {

    @Override
    public Object execute(ExecutionEvent event) throws ExecutionException {

        Shell shell = PlatformUI.getWorkbench().getActiveWorkbenchWindow().getShell();

        // Load previously saved values
        String provider = AISettings.getProvider();
        String apiKey   = AISettings.getApiKey();

        // If first time or missing key → show dialog
        if (provider == null || apiKey == null || apiKey.isEmpty()) {
            AIConfigDialog dialog = new AIConfigDialog(shell);

            if (dialog.open() != Window.OK) {
                return null; // User cancelled
            }

            provider = dialog.getProvider();
            apiKey   = dialog.getApiKey();

            AISettings.save(provider, apiKey);
        }

        // Create AI Client
        AIClient client = AIClientFactory.create(provider, apiKey);

        // Step 1 — Validate API key before scanning
        try {
            client.validate();
        } catch (Exception ex) {
            MessageDialog.openError(shell, 
                    "Invalid API Key",
                    "Your API key seems invalid or expired.\n" +
                    "Please enter a valid key.");

            // Reopen config dialog to update key
            AIConfigDialog dialog = new AIConfigDialog(shell);
            if (dialog.open() != Window.OK) {
                return null; // User cancelled
            }

            provider = dialog.getProvider();
            apiKey   = dialog.getApiKey();

            AISettings.save(provider, apiKey);

            // Re-create updated client
            client = AIClientFactory.create(provider, apiKey);
        }

        // Step 2 — Read the file content
        String code = "";
        try {
            IEditorPart editor = PlatformUI.getWorkbench()
                                           .getActiveWorkbenchWindow()
                                           .getActivePage()
                                           .getActiveEditor();

            IFile file = ((IFileEditorInput) editor.getEditorInput()).getFile();

            code = new String(file.getContents().readAllBytes(), StandardCharsets.UTF_8);

        } catch (IOException | CoreException e) {
            MessageDialog.openError(shell, "Read Error", "Failed to read file: " + e.getMessage());
            return null;
        }

        // Step 3 — Run AI security scan
        String result;
        try {
        	 System.out.println("checking velnurabilities in code"+code);
            result = client.analyze(code);
        } catch (Exception ex) {
            MessageDialog.openError(shell, "AI Error", 
                "Failed to analyze code with AI provider:\n" + ex.getMessage());
            return null;
        }

        // Step 4 — Show result to user
        MessageDialog.openInformation(shell, "AI CodeSec Result", result);

        return null;
    }
}
