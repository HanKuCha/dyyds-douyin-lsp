package yyds;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᛳ extends ᲇᛴᲈᲈ implements RandomAccess {
    public final int[] ᛲᛲᛸᲈ;
    public final ᲈᲇᛱᲈ[] ᛴᛱᛲᛵ;

    public ᛶᲈᛳ(ᲈᲇᛱᲈ[] r1, int[] iArr) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = iArr;
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ᲈᲇᛱᲈ) {
            return super.contains((ᲈᲇᛱᲈ) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.ᛴᛱᛲᛵ[i];
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ᲈᲇᛱᲈ) {
            return super.indexOf((ᲈᲇᛱᲈ) obj);
        }
        return -1;
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ᲈᲇᛱᲈ) {
            return super.lastIndexOf((ᲈᲇᛱᲈ) obj);
        }
        return -1;
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.length;
    }
}
