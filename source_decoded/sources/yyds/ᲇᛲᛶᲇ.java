package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᛲᛶᲇ {
    public static CharSequence ᛶᛴᛵᲁ(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static void ᛸᛲᛵᲁ(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static boolean ᲇᛲᛲᛳ(View view) {
        return view.isScreenReaderFocusable();
    }

    public static boolean ᲈᛵᲇᛶ(View view) {
        return view.isAccessibilityHeading();
    }
}
