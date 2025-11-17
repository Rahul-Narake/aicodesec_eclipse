package com.aicodesec.core;

import org.eclipse.jface.preference.IPreferenceStore;
import com.aicodesec.Activator;

public class AISettings {

    private static final String PROVIDER_KEY = "provider";
    private static final String API_KEY = "apiKey";

    private static IPreferenceStore getStore() {
        Activator act = Activator.getDefault();

        // Prevent NullPointerException on early startup
        if (act == null) {
            System.out.println("[AISettings] Activator not initialized yet.");
            return null;
        }

        return act.getPreferenceStore();
    }

    /** Save provider + apiKey into Eclipse preferences */
    public static void save(String provider, String apiKey) {
        IPreferenceStore store = getStore();
        if (store == null) return;

        store.setValue(PROVIDER_KEY, provider != null ? provider : "");
        store.setValue(API_KEY, apiKey != null ? apiKey : "");
    }

    /** Retrieve provider safely */
    public static String getProvider() {
        IPreferenceStore store = getStore();
        if (store == null) return "";
        return store.getString(PROVIDER_KEY);
    }

    /** Retrieve API key safely */
    public static String getApiKey() {
        IPreferenceStore store = getStore();
        if (store == null) return "";
        return store.getString(API_KEY);
    }

    /** Check if user has already configured an AI provider + key */
    public static boolean isConfigured() {
        return !getProvider().isEmpty() && !getApiKey().isEmpty();
    }

    /** Reset settings (if user wants to reconfigure) */
    public static void clear() {
        IPreferenceStore store = getStore();
        if (store == null) return;

        store.setValue(PROVIDER_KEY, "");
        store.setValue(API_KEY, "");
    }
}
