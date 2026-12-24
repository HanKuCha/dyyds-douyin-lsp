package yyds;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛶᛱᲇ {
    public static final ᛷᲀᛲᛶ ᛶᛴᛵᲁ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 27));

    public static void ᛶᛴᛵᲁ(Context context, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-913527203696640L);
        if (context == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            return;
        }
        ((Handler) ᛶᛴᛵᲁ.getValue()).post(new ᲈᲈᲁᲀ(context, str, (byte) 20));
    }
}
