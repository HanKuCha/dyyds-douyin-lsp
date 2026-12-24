package yyds;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲀᛲᛶ {
    public static final ᛵᲀᛲᛶ ᛶᛴᛵᲁ;
    public static final Object ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369152983830528L);
        ᛶᛴᛵᲁ = new ᛵᲀᛲᛶ();
        ᲈᛵᲇᛶ = new Object();
    }

    public static float ᛶᛴᛵᲁ(int i) {
        float fRed = Color.red(i) / 255.0f;
        return ((Color.blue(i) / 255.0f) * 0.114f) + ((Color.green(i) / 255.0f) * 0.587f) + (fRed * 0.299f);
    }

    public static int ᲇᛲᛲᛳ(Context context, int i, int i2) {
        Object objValueOf;
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                try {
                    objValueOf = Integer.valueOf(context.getColor(i3));
                } catch (Throwable th) {
                    objValueOf = new ᛴᲇᛴᛶ(th);
                }
                Object objValueOf2 = Integer.valueOf(i2);
                if (objValueOf instanceof ᛴᲇᛴᛶ) {
                    objValueOf = objValueOf2;
                }
                return ((Number) objValueOf).intValue();
            }
            int i4 = typedValue.data;
            Integer numValueOf = Integer.valueOf(i4);
            if (i4 == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return i2;
    }

    public static int ᲈᛵᲇᛶ(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
