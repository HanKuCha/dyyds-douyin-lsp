package yyds;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛴᲇᲇ {
    public static int ᛶᛴᛵᲁ(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    public static boolean ᛸᛲᛵᲁ(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }

    public static void ᲇᛲᛲᛳ(TextView textView, int[] iArr, int i) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    public static void ᲈᛵᲇᛶ(TextView textView, int i, int i2, int i3, int i4) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }
}
