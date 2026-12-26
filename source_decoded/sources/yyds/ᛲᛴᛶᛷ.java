package yyds;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᛴᛶᛷ {
    public static final ᛷᲀᛲᛶ ᛶᛴᛵᲁ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ(23));
    public static final int ᛸᛲᛵᲁ;
    public static final ᲁᛳᲀᛸ ᲇᛲᛲᛳ;
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ;

    static {
        ᛷᲀᛲᛶ r1 = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 24));
        ᲈᛵᲇᛶ = r1;
        ᲇᛲᛲᛳ = new ᲁᛳᲀᛸ((byte) 6);
        ᛸᛲᛵᲁ = 3;
        if (!((Boolean) r1.getValue()).booleanValue()) {
            System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "warn");
        }
        ᛸᛲᛵᲁ = 3;
    }

    public static void ᛶᛴᛵᲁ(String str, Throwable th) {
        if (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(ᛸᛲᛵᲁ) <= ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(3)) {
            ᲇᛲᛲᛳ.getClass();
            if (((Boolean) ᲈᛵᲇᛶ.getValue()).booleanValue()) {
                Log.w("KavaRef", String.valueOf(str), th);
            } else {
                ((ᲈᛲᛶᛱ) ᛶᛴᛵᲁ.getValue()).ᲇᛸᛵᛶ(String.valueOf(str), th);
            }
        }
    }
}
