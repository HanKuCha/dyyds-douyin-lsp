package yyds;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛵᛱ implements ᲇᲇᛲᛸ, ᛳᲇᛶᛳ {
    public final ᛵᛳᛶᲀ ᛲᛲᛸᲈ;
    public final ᲀᲇᛷᛶ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲇᛸᛲᛷ ᛸᛳᛱᛷ;
    public ᲈᛲᲈᲁ ᲁᲈᲁᛶ;

    public ᛱᛸᛵᛱ(ᲇᛸᛲᛷ r1, ᲀᲇᛷᛶ r2, ᛵᛳᛶᲀ r3) {
        this.ᛸᛳᛱᛷ = r1;
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = r3;
        r2.ᛶᛴᛵᲁ(this);
    }

    @Override // yyds.ᛳᲇᛶᛳ
    public final void cancel() {
        this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(this);
        this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.remove(this);
        ᲈᛲᲈᲁ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            r0.cancel();
        }
        this.ᲁᲈᲁᛶ = null;
    }

    @Override // yyds.ᲇᲇᛲᛸ
    public final void ᲇᛸᛵᛶ(ᛴᛶᛲᛲ r4, ᛶᛴᛳᛲ r5) {
        if (r5 != ᛶᛴᛳᛲ.ON_START) {
            if (r5 != ᛶᛴᛳᛲ.ON_STOP) {
                if (r5 == ᛶᛴᛳᛲ.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                ᲈᛲᲈᲁ r3 = this.ᲁᲈᲁᛶ;
                if (r3 != null) {
                    r3.cancel();
                    return;
                }
                return;
            }
        }
        ᲇᛸᛲᛷ r6 = this.ᛸᛳᛱᛷ;
        ᛴᛳᛸᛶ r7 = r6.ᲈᛵᲇᛶ;
        ᛵᛳᛶᲀ r0 = this.ᛲᛲᛸᲈ;
        r7.addLast(r0);
        ᲈᛲᲈᲁ r8 = new ᲈᛲᲈᲁ(r6, r0);
        r0.ᲈᛵᲇᛶ.add(r8);
        if (Build.VERSION.SDK_INT >= 33) {
            r6.ᲇᛲᛲᛳ();
            r0.ᲇᛲᛲᛳ = r6.ᲇᛲᛲᛳ;
        }
        this.ᲁᲈᲁᛶ = r8;
    }
}
