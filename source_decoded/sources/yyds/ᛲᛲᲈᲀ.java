package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛲᲈᲀ {
    public ᲈᲈᛸᛳ ᛴᛱᛲᛵ;
    public ᲈᛴᲀᛲ ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public List ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public List ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ() {
        ᲈᲈᛸᛳ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null || !r0.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(this)) {
            return;
        }
        ᛷᛸᛶᛳ r1 = r0.ᲈᛵᲇᛶ;
        r1.getClass();
        r1.ᲈᛵᲇᛶ.remove(this);
        r1.ᲇᛲᛲᛳ.remove(this);
        this.ᛴᛱᛲᛵ = null;
        r1.ᛶᛴᛵᲁ();
    }
}
