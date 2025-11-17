package com.aicodesec;

import org.eclipse.ui.plugin.AbstractUIPlugin;
import org.osgi.framework.BundleContext;

public class Activator extends AbstractUIPlugin {

    // Plugin ID (must match MANIFEST.MF)
    public static final String PLUGIN_ID = "com.aicodesec";

    // Shared instance
    private static Activator plugin;
    
    public Activator() {
        System.out.println("Activator Constructor CALLED");
    }

  
    @Override
    public void start(BundleContext context) throws Exception {
    	 System.out.println("Activator STARTED");
        super.start(context);
        plugin = this;
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        plugin = null;
        super.stop(context);
    }

    public static Activator getDefault() {
        return plugin;
    }
}
