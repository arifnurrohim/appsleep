package app.arifnurrohim.appsleep.theme;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Locale;

public final class SearchManager {
    private static final String PREFS = "appsleep_search";
    private static final String KEY_QUERY = "query";

    private static volatile Context appContext;
    private static volatile WeakReference<Activity> activityRef;
    private static volatile String query = "";

    private SearchManager() {
    }

    public static void init(Context context) {
        if (context == null) {
            return;
        }
        appContext = context.getApplicationContext();
        SharedPreferences prefs = appContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        query = prefs.getString(KEY_QUERY, "");
    }

    public static void attach(Activity activity) {
        activityRef = new WeakReference<Activity>(activity);
        if (appContext == null && activity != null) {
            appContext = activity.getApplicationContext();
            init(activity);
        }
    }

    public static String getQuery() {
        return query;
    }

    public static void setQuery(String value) {
        query = value == null ? "" : value.trim();
        Context context = appContext;
        if (context != null) {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .edit().putString(KEY_QUERY, query).apply();
        }
    }

    public static String getLabel() {
        Context context = appContext;
        String label = "Search apps";
        if (context != null) {
            int id = context.getResources().getIdentifier("search_apps", "string", context.getPackageName());
            if (id != 0) {
                label = context.getString(id);
            }
        }
        if (query.length() == 0) {
            return label;
        }
        return label + ": " + query;
    }

    public static boolean matchesApp(Object app) {
        if (query.length() == 0) {
            return true;
        }
        if (app == null) {
            return false;
        }
        String label = field(app, "a");
        String pkg = field(app, "b");
        return matches(label) || matches(pkg);
    }

    public static boolean matches(String value) {
        if (query.length() == 0) {
            return true;
        }
        if (value == null) {
            return false;
        }
        return value.toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT));
    }

    private static Activity currentActivity() {
        WeakReference<Activity> ref = activityRef;
        return ref == null ? null : ref.get();
    }

    private static String field(Object app, String name) {
        try {
            Field field = app.getClass().getField(name);
            Object value = field.get(app);
            return value instanceof String ? (String) value : null;
        } catch (Throwable ignored) {
            return null;
        }
    }
}
