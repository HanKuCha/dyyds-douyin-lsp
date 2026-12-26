package yyds;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᲈᲁ implements ᛳᲇᛶᛳ {
    public final /* synthetic */ ᲇᛸᛲᛷ ᛲᛲᛸᲈ;
    public final ᛵᛳᛶᲀ ᛴᛱᛲᛵ;

    public ᲈᛲᲈᲁ(ᲇᛸᛲᛷ r1, ᛵᛳᛶᲀ r2) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᛴᛱᛲᛵ = r2;
    }

    @Override // yyds.ᛳᲇᛶᛳ
    public final void cancel() {
        ᲇᛸᛲᛷ r0 = this.ᛲᛲᛸᲈ;
        ᛴᛳᛸᛶ r1 = r0.ᲈᛵᲇᛶ;
        ᛵᛳᛶᲀ r2 = this.ᛴᛱᛲᛵ;
        r1.remove(r2);
        r2.ᲈᛵᲇᛶ.remove(this);
        if (Build.VERSION.SDK_INT >= 33) {
            r2.ᲇᛲᛲᛳ = null;
            r0.ᲇᛲᛲᛳ();
        }
    }
}
