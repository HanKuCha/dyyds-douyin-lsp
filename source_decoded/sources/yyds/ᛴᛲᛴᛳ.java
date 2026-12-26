package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᛴᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛴᛲᛴᛳ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [yyds.ᛸᛱᛴᛸ] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, yyds.ᛴᲀᲈᛲ] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v3, types: [yyds.ᛸᛱᛴᛸ] */
    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ArrayList arrayList = ((ᛲᲁᲇᲈ) obj).ᛶᛴᛵᲁ;
                ᛴᲀᛶᛷ r2 = new ᛴᲀᛶᛷ(arrayList.size());
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ?? r5 = (ᛴᲀᲈᛲ) arrayList.get(i);
                    Object obj2 = r5.ᲈᛵᲇᛶ;
                    int i2 = r5.ᛶᛴᛵᲁ;
                    Object obj3 = obj2 != null ? new ᛱᛱᛶ(Integer.valueOf(i2), r5.ᲈᛵᲇᛶ) : Integer.valueOf(i2);
                    int i3 = r2.ᛴᛱᛲᛵ(obj3);
                    boolean z = i3 < 0;
                    Object obj4 = z ? null : r2.ᲇᛲᛲᛳ[i3];
                    if (obj4 != null) {
                        if (obj4 instanceof ᛸᛱᛴᛸ) {
                            ?? r9 = (ᛸᛱᛴᛸ) obj4;
                            r9.ᛶᛴᛵᲁ(r5);
                            r5 = r9;
                        } else {
                            Object[] objArr = ᛵᛱᲁᛲ.ᛶᛴᛵᲁ;
                            ?? r10 = new ᛸᛱᛴᛸ(2);
                            r10.ᛶᛴᛵᲁ(obj4);
                            r10.ᛶᛴᛵᲁ(r5);
                            r5 = r10;
                        }
                    }
                    if (z) {
                        int i4 = ~i3;
                        r2.ᲈᛵᲇᛶ[i4] = obj3;
                        r2.ᲇᛲᛲᛳ[i4] = r5;
                    } else {
                        r2.ᲇᛲᛲᛳ[i3] = r5;
                    }
                }
                return new ᲇᲈᛵᛴ(r2);
            default:
                ᛶᛴᛲᛵ r12 = (ᛶᛴᛲᛵ) obj;
                if (r12.ᛸᛴᲈᛳ() instanceof ᛶᛸᛶᛴ) {
                    r12.ᛷᲈᛸᲀ(null);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}
