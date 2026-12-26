package yyds;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᲀᛲᲈ {
    public static Drawable[] ᛶᛴᛵᲁ(TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    public static void ᲇᛲᛲᛳ(TextView textView, Locale locale) {
        textView.setTextLocale(locale);
    }

    public static void ᲈᛵᲇᛶ(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }
}
