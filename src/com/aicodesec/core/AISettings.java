package com.aicodesec.core;

import org.eclipse.jface.preference.IPreferenceStore;
import com.aicodesec.Activator;

public class AISettings {

    private static final String PROVIDER_KEY = "provider";
    private static final String API_KEY = "apiKey";

    public static void save(String provider, String apiKey) {
        IPreferenceStore store = Activator.getDefault().getPreferenceStore();
        store.setValue(PROVIDER_KEY, provider);
        store.setValue(API_KEY, apiKey);
    }

    public static String getProvider() {
        return Activator.getDefault().getPreferenceStore().getString(PROVIDER_KEY);
    }

    public static String getApiKey() {
        return Activator.getDefault().getPreferenceStore().getString(API_KEY);
    }
}
