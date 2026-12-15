package dev.nonlog.colorosnative.panels;

import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings;
import java.util.Objects;
import java.util.function.IntFunction;

final class ImeMenuStyle {
    static final String KEY = "ime_switcher_menu_style";
    private static final String PREVIOUS = "ime_style_before_replacement";
    private final SharedPreferences prefs;
    private final ContentResolver resolver;
    private final IntFunction<String> strings;

    ImeMenuStyle(ContentResolver contentResolver, SharedPreferences sharedPreferences, IntFunction<String> intFunction) {
        this.resolver = contentResolver;
        this.strings = intFunction;
        this.prefs = sharedPreferences;
    }

    String read() {
        return Settings.Global.getString(this.resolver, KEY);
    }

    void setEnabled(boolean z) {
        String str = read();
        String string = "1";
        if (z == "1".equals(str)) {
            return;
        }
        if (z) {
            if (!this.prefs.edit().putString(PREVIOUS, str).commit()) {
                throw new IllegalStateException(this.strings.apply(PanelIds.string.ime_save_error));
            }
        } else {
            string = this.prefs.getString(PREVIOUS, null);
        }
        if (string == null) {
            this.resolver.call(Settings.Global.CONTENT_URI, "DELETE_global", KEY, Bundle.EMPTY);
        } else if (!Settings.Global.putString(this.resolver, KEY, string)) {
            throw new IllegalStateException(this.strings.apply(PanelIds.string.ime_write_error));
        }
        if (!Objects.equals(string, read())) {
            throw new IllegalStateException(this.strings.apply(PanelIds.string.ime_verify_error));
        }
        if (z) {
            return;
        }
        this.prefs.edit().remove(PREVIOUS).apply();
    }
}
