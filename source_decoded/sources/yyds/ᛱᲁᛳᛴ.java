package yyds;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛳᛴ extends ᛳᛲᛴᲀ {
    public static final ᛱᲁᛳᛴ ᛲᛲᛸᲈ = new ᛱᲁᛳᛴ();

    @Override // yyds.ᛳᛲᛴᲀ
    public final void ᛴᛱᛲᛵ() throws ClassNotFoundException {
        ᛲᲁᛵᛶ r0 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
        if (ᛲᲁᛵᛶ.ᛴᛱᛲᛵ()) {
            ᛸᛳᛱ r1 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
            ᛴᲈᛵᛷ r2 = ᛴᲈᛵᛷ.ᛷᲀᛴᛱ;
            ᲁᛷᲁᛳ r3 = ᛸᛳᛱ.ᛲᛲᛸᲈ(r2);
            if (r3 != null) {
                ᲁᛱᲇᛳ(r3, r2, new ᛳᛴᲁ((byte) 12));
                ᛱᛳᛳᛵ r4 = (ᛱᛳᛳᛵ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ("getMainActivityClass", "主页", true);
                if (r4 != null) {
                    Class<?> clsLoadClass = ᛶᛴᛵᲁ().loadClass(r4.ᛶᛴᛵᲁ);
                    if (clsLoadClass != null) {
                        ᛵᲈᛸᛲ.ᛲᛲᛸᲈ.ᲀᲈᛳᲁ(clsLoadClass);
                        ᛵᲇᛴᲇ(clsLoadClass.getDeclaredMethod("attachBaseContext", Context.class), null, new ᛳᛴᲁ((byte) 13));
                    }
                }
            }
        }
    }
}
