package app.arifnurrohim.appsleep.theme;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;

public final class ThemeManager {
    private static final String PREFS = "appsleep_theme";
    private static final String KEY_FLAVOR = "catppuccin_flavor";
    private static final String KEY_ACCENT = "catppuccin_accent";
    private static final String KEY_CARD_UI = "card_ui";

    private static final int[][] ACCENTS = {
        {0xffdc8a78, 0xffdd7878, 0xffea76cb, 0xff8839ef, 0xffd20f39, 0xffe64553, 0xfffe640b, 0xffdf8e1d, 0xff40a02b, 0xff179299, 0xff04a5e5, 0xff209fb5, 0xff1e66f5, 0xff7287fd},
        {0xfff2d5cf, 0xffeebebe, 0xfff4b8e4, 0xffca9ee6, 0xffe78284, 0xffea999c, 0xffef9f76, 0xffe5c890, 0xffa6d189, 0xff81c8be, 0xff99d1db, 0xff85c1dc, 0xff8caaee, 0xffbabbf1},
        {0xfff4dbd6, 0xfff0c6c6, 0xfff5bde6, 0xffc6a0f6, 0xffed8796, 0xffee99a0, 0xfff5a97f, 0xffeed49f, 0xffa6da95, 0xff8bd5ca, 0xff91d7e3, 0xff7dc4e4, 0xff8aadf4, 0xffb7bdf8},
        {0xfff5e0dc, 0xfff2cdcd, 0xfff5c2e7, 0xffcba6f7, 0xfff38ba8, 0xffeba0ac, 0xfffab387, 0xfff9e2af, 0xffa6e3a1, 0xff94e2d5, 0xff89dceb, 0xff74c7ec, 0xff89b4fa, 0xffb4befe}
    };

    private static final int[][] BASES = {
        {0xffeff1f5, 0xffe6e9ef, 0xffdce0e8, 0xff4c4f69},
        {0xff303446, 0xff292c3c, 0xff232634, 0xffc6d0f5},
        {0xff24273a, 0xff1e2030, 0xff181926, 0xffcad3f5},
        {0xff1e1e2e, 0xff181825, 0xff11111b, 0xffcdd6f4}
    };

    private static volatile int flavor = 0;
    private static volatile int accent = 3;
    private static volatile boolean cardUi = false;
    private static volatile Context appContext;
    private static volatile WeakReference<Activity> activityRef;
    private static volatile Constructor<?> colorSchemeConstructor;

    private ThemeManager() {
    }

    public static void init(Context context) {
        if (context == null) {
            return;
        }
        appContext = context.getApplicationContext();
        SharedPreferences prefs = appContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        flavor = clamp(prefs.getInt(KEY_FLAVOR, 0), 0, 4);
        accent = clamp(prefs.getInt(KEY_ACCENT, 3), 0, 13);
        cardUi = prefs.getBoolean(KEY_CARD_UI, false);
        applyLegacyAccent();
    }

    public static void attach(Activity activity) {
        activityRef = new WeakReference<Activity>(activity);
        if (appContext == null && activity != null) {
            appContext = activity.getApplicationContext();
        }
    }

    public static int getFlavor() {
        return flavor;
    }

    public static int getAccent() {
        return accent;
    }

    public static boolean isCardUi() {
        return cardUi;
    }

    public static void setFlavor(int value) {
        flavor = clamp(value, 0, 4);
        saveInt(KEY_FLAVOR, flavor);
        applyLegacyAccent();
        recreate();
    }

    public static void setAccent(int value) {
        accent = clamp(value, 0, 13);
        saveInt(KEY_ACCENT, accent);
        applyLegacyAccent();
        recreate();
    }

    public static void setCardUi(boolean value) {
        cardUi = value;
        saveBoolean(KEY_CARD_UI, value);
        recreate();
    }

    public static void toggleCardUi() {
        setCardUi(!cardUi);
    }

    public static Object getColors(boolean dark) {
        int current = flavor;
        if (current <= 0) {
            return null;
        }
        return buildColors(current, accent);
    }

    public static void showFlavorDialog() {
        final Activity activity = currentActivity();
        if (activity == null) {
            return;
        }
        String[] names = stringArray(activity, "catppuccin_flavors");
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(label(activity, "settings_catppuccin", "Catppuccin flavor"));
        builder.setSingleChoiceItems(names, flavor, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                setFlavor(which);
            }
        });
        builder.setNegativeButton(android.R.string.cancel, null);
        builder.show();
    }

    public static void showAccentDialog() {
        final Activity activity = currentActivity();
        if (activity == null) {
            return;
        }
        String[] names = stringArray(activity, "catppuccin_accents");
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(label(activity, "settings_accent", "Accent color"));
        builder.setSingleChoiceItems(names, accent, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                setAccent(which);
            }
        });
        builder.setNegativeButton(android.R.string.cancel, null);
        builder.show();
    }

    private static Object buildColors(int selectedFlavor, int selectedAccent) {
        try {
            Constructor<?> constructor = colorSchemeConstructor;
            if (constructor == null) {
                Class<?> type = Class.forName("w.s");
                constructor = type.getDeclaredConstructor(
                        long.class, long.class, long.class, long.class,
                        long.class, long.class, long.class, long.class,
                        long.class, long.class, long.class, long.class,
                        boolean.class);
                constructor.setAccessible(true);
                colorSchemeConstructor = constructor;
            }
            int index = clamp(selectedFlavor - 1, 0, 3);
            int accentIndex = clamp(selectedAccent, 0, 13);
            int[] base = BASES[index];
            int primaryArgb = ACCENTS[index][accentIndex];
            int secondaryArgb = ACCENTS[index][3];
            int onAccent = index == 0 ? base[3] : base[2];
            int onError = index == 0 ? base[0] : base[2];
            Object[] args = new Object[] {
                    Long.valueOf(pack(base[0])),
                    Long.valueOf(pack(ACCENTS[index][4])),
                    Long.valueOf(pack(base[3])),
                    Long.valueOf(pack(onError)),
                    Long.valueOf(pack(onAccent)),
                    Long.valueOf(pack(onAccent)),
                    Long.valueOf(pack(base[3])),
                    Long.valueOf(pack(primaryArgb)),
                    Long.valueOf(pack(primaryArgb)),
                    Long.valueOf(pack(secondaryArgb)),
                    Long.valueOf(pack(secondaryArgb)),
                    Long.valueOf(pack(base[1])),
                    Boolean.valueOf(index == 0)
            };
            return constructor.newInstance(args);
        } catch (Throwable ignored) {
            return null;
        }
    }


    private static void applyLegacyAccent() {
        try {
            int primary = flavor <= 0 ? 0xff09ba68 : ACCENTS[clamp(flavor - 1, 0, 3)][clamp(accent, 0, 13)];
            int soft = flavor <= 0 ? 0xb309ba68 : ((0xb3 << 24) | (primary & 0x00ffffff));
            Class<?> colors = Class.forName("i4.a");
            colors.getField("a").setLong(null, pack(primary));
            colors.getField("e").setLong(null, pack(soft));
        } catch (Throwable ignored) {
        }
    }

    private static long pack(int argb) {
        return (argb & 0xffffffffL) << 32;
    }

    private static int clamp(int value, int min, int max) {
        return value < min ? min : (value > max ? max : value);
    }

    private static void saveInt(String key, int value) {
        Context context = appContext;
        if (context != null) {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putInt(key, value).apply();
        }
    }

    private static void saveBoolean(String key, boolean value) {
        Context context = appContext;
        if (context != null) {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putBoolean(key, value).apply();
        }
    }

    private static Activity currentActivity() {
        WeakReference<Activity> reference = activityRef;
        Activity activity = reference == null ? null : reference.get();
        if (activity == null || activity.isFinishing()) {
            Context context = appContext;
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
        }
        return activity;
    }

    private static void recreate() {
        final Activity activity = currentActivity();
        if (activity == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                activity.recreate();
            }
        });
    }

    private static String[] stringArray(Context context, String name) {
        int id = context.getResources().getIdentifier(name, "array", context.getPackageName());
        return id == 0 ? new String[0] : context.getResources().getStringArray(id);
    }

    private static String label(Context context, String name, String fallback) {
        int id = context.getResources().getIdentifier(name, "string", context.getPackageName());
        return id == 0 ? fallback : context.getString(id);
    }
}
