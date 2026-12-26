package yyds;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᲁᛴ extends ᛷᛵᲈᛱ {
    public final ᲇᲀᲀᲇ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲈᲀᲁᛴ(ᲇᲀᲀᲇ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲀᲀᲇ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object obj2 = r1.get(entry.getKey());
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && r1.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return r1.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲀᲀᲇ r6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᲀᛳᲀ r7 = r6.ᛴᛱᛲᛵ;
                ᛲᲈᛵ[] r3 = new ᛲᲈᛵ[8];
                for (int i = 0; i < 8; i++) {
                    r3[i] = new ᲇᲈᛳᛴ((byte) 0);
                }
                return new ᛵᛱᛶᛱ(r7, r3);
            default:
                ᛳᲀᛳᲀ r8 = r6.ᛴᛱᛲᛵ;
                ᛲᲈᛵ[] r4 = new ᛲᲈᛵ[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    r4[i2] = new ᲇᲈᛳᛴ((byte) 1);
                }
                return new ᛵᛱᛶᛱ(r8, r4);
        }
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲀᲀᲇ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return r1.ᛲᛲᛸᲈ;
    }
}
