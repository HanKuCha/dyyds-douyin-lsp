package yyds;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᛵᲀ {
    public final int ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛸᛶᛵᲀ(ᲈᲀᛴᲁ r11) {
        Context context = r11.ᛶᛴᛵᲁ;
        float f = r11.ᛸᛲᛵᲁ;
        ActivityManager activityManager = r11.ᲈᛵᲇᛶ;
        int i = activityManager.isLowRamDevice() ? 2097152 : 4194304;
        this.ᲇᛲᛲᛳ = i;
        int iRound = Math.round((activityManager.getMemoryClass() << 20) * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = (DisplayMetrics) r11.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ;
        float f2 = (displayMetrics.widthPixels * displayMetrics.heightPixels) << 2;
        int iRound2 = Math.round(f2 * f);
        int iRound3 = Math.round(f2 * 2.0f);
        int i2 = iRound - i;
        int i3 = iRound3 + iRound2;
        if (i3 <= i2) {
            this.ᲈᛵᲇᛶ = iRound3;
            this.ᛶᛴᛵᲁ = iRound2;
        } else {
            float f3 = i2 / (f + 2.0f);
            int iRound4 = Math.round(2.0f * f3);
            this.ᲈᛵᲇᛶ = iRound4;
            int iRound5 = Math.round(f3 * f);
            this.ᛶᛴᛵᲁ = iRound5;
            iRound2 = iRound5;
            iRound3 = iRound4;
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb.append(Formatter.formatFileSize(context, iRound3));
            sb.append(", pool size: ");
            sb.append(Formatter.formatFileSize(context, iRound2));
            sb.append(", byte array size: ");
            sb.append(Formatter.formatFileSize(context, i));
            sb.append(", memory class limited? ");
            sb.append(i3 > iRound);
            sb.append(", max size: ");
            sb.append(Formatter.formatFileSize(context, iRound));
            sb.append(", memoryClass: ");
            sb.append(activityManager.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }
}
