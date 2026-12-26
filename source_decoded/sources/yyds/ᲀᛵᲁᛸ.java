package yyds;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᲁᛸ {
    public final ᛸᛳᛷᲁ ᛶᛴᛵᲁ;
    public ᛸᛶᛷᲀ ᛸᛲᛵᲁ;
    public String ᲇᛲᛲᛳ;
    public WeakReference ᲈᛵᲇᛶ = new WeakReference(null);
    public boolean ᲇᛸᛵᛶ = true;

    public final void ᛶᛴᛵᲁ(boolean z) {
        this.ᛸᛲᛵᲁ = null;
        if (this.ᲇᛸᛵᛶ == z) {
            return;
        }
        this.ᲇᛸᛵᛶ = z;
        this.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(Boolean.valueOf(z));
    }

    public ᲀᛵᲁᛸ(ᛸᛳᛷᲁ r3) {
        this.ᛶᛴᛵᲁ = r3;
    }
}
