package com.aicodesec.handlers;

import org.eclipse.jface.window.Window;

import java.io.IOException;
import java.io.InputStream;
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

    // 1. Show config dialog
    AIConfigDialog dialog = new AIConfigDialog(shell);

    if (dialog.open() == Window.OK) {
        String provider = dialog.getProvider();
        String apiKey  = dialog.getApiKey();

        // Save in preferences
        AISettings.save(provider, apiKey);

        // Create correct client
        AIClient client = AIClientFactory.create(provider, apiKey);

        // Read file
        IEditorPart editor = PlatformUI.getWorkbench().getActiveWorkbenchWindow()
                .getActivePage().getActiveEditor();

        IFile file = ((IFileEditorInput) editor.getEditorInput()).getFile();

        String code ="";
		try {
			code = new String(file.getContents().readAllBytes(), StandardCharsets.UTF_8);
		} catch (IOException | CoreException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        // 2. Run model
        String result="";
		try {
			result = client.analyze(code);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        // 3. Show result to user
        MessageDialog.openInformation(shell, "AI CodeSec Result", result);
    }

    return null;
}


    private void runScan(String content) {
        System.out.println("Running AI scan... File length = " + content.length());
    }
}
