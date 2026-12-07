package app.arifnurrohim.appsleep.theme;

public final class ThemeActions {
    private ThemeActions() {
    }

    public static void flavor() {
        ThemeManager.showFlavorDialog();
    }

    public static void accent() {
        ThemeManager.showAccentDialog();
    }

    public static void cardUi() {
        ThemeManager.toggleCardUi();
    }
}
