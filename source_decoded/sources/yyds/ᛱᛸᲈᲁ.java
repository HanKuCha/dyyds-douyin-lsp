package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᲈᲁ implements ᛱᛱᲇᛸ {
    public final ArrayList ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;

    public ᛱᛸᲈᲁ(int i, ArrayList arrayList) {
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = arrayList;
    }

    @Override // yyds.ᛱᛱᲇᛸ
    public final boolean ᲈᛶᛱᛳ() {
        return this.ᛲᛲᛸᲈ.contains(this);
    }
}
