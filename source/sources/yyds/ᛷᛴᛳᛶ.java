package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛷᛴᛳᛶ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛷᛴᛳᛶ(byte b, int i, Object obj, Object obj2) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = i;
        this.ᛸᛳᛱᛷ = obj2;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) throws Exception {
        ᲇᛷᛲᛴ r20;
        int i;
        ᲇᛷᛲᛴ r21;
        int i2;
        byte b = this.ᛴᛱᛲᛵ;
        int i3 = 0;
        int i4 = 8;
        char c = 7;
        boolean z = true;
        Object obj2 = this.ᛸᛳᛱᛷ;
        int i5 = this.ᛲᛲᛸᲈ;
        Object obj3 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᛳᲇᲇ r0 = (ᛸᛳᲇᲇ) obj3;
                ᲇᛷᛵᛴ r7 = (ᲇᛷᛵᛴ) obj2;
                ᲇᛷᛲᛴ r1 = (ᲇᛷᛲᛴ) obj;
                if (r0.ᲇᛸᛵᛶ == i5 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7, r0.ᛴᛱᛲᛵ) && (r1 instanceof ᲇᛸᲇᛶ)) {
                    long[] jArr = r7.ᛶᛴᛵᲁ;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr[i6];
                            if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8 - ((~(i6 - length)) >>> 31);
                                int i8 = i3;
                                while (i8 < i7) {
                                    if ((255 & j) < 128) {
                                        int i9 = (i6 << 3) + i8;
                                        Object obj4 = r7.ᲈᛵᲇᛶ[i9];
                                        boolean z2 = r7.ᲇᛲᛲᛳ[i9] != i5 ? z : false;
                                        if (z2) {
                                            ᲇᛸᲇᛶ r6 = (ᲇᛸᲇᛶ) r1;
                                            i2 = i4;
                                            ᛴᲀᛶᛷ r3 = r6.ᲁᲈᛳᛸ;
                                            ᛱᛵᲀᛸ.ᛳᲈᲁᛲ(r3, obj4, r0);
                                            r21 = r1;
                                            if (obj4 instanceof ᛱᛸᲇᛱ) {
                                                ᛱᛸᲇᛱ r2 = (ᛱᛸᲇᛱ) obj4;
                                                if (!r3.ᲇᛲᛲᛳ(r2)) {
                                                    ᛱᛵᲀᛸ.ᛲᲀᛳᛶ(r6.ᛲᛴᲁᛷ, r2);
                                                }
                                                ᛴᲀᛶᛷ r4 = r0.ᛲᛲᛸᲈ;
                                                if (r4 != null) {
                                                    r4.ᲀᛵᛵᲁ(obj4);
                                                }
                                            }
                                        } else {
                                            r21 = r1;
                                            i2 = i4;
                                        }
                                        if (z2) {
                                            r7.ᲇᛸᛵᛶ(i9);
                                        }
                                    } else {
                                        r21 = r1;
                                        i2 = i4;
                                    }
                                    j >>= i2;
                                    i8++;
                                    r1 = r21;
                                    i4 = i2;
                                    z = true;
                                }
                                r20 = r1;
                                i = i4;
                                if (i7 == i) {
                                }
                            } else {
                                r20 = r1;
                                i = i4;
                            }
                            if (i6 != length) {
                                i6++;
                                i4 = i;
                                i3 = 0;
                                c = 7;
                                z = true;
                                r1 = r20;
                            }
                        }
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                String str = (String) obj2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1383529769865216L);
                ᛷᛱᲁᛵ r5 = ((ᛶᲇᛳᲈ) obj).ᲈᛵᲇᛶ((String) obj3);
                long j2 = i5;
                try {
                    r5.ᲁᛵᲀᛵ(1, j2);
                    r5.ᲁᛵᲀᛵ(2, j2);
                    r5.ᲁᛵᲀᛵ(3, j2);
                    r5.ᲁᛵᲀᛵ(4, j2);
                    r5.ᲈᛵᲇᛶ(5, str);
                    r5.ᲈᛵᲇᛶ(6, str);
                    r5.ᲈᛵᲇᛶ(7, str);
                    r5.ᲈᛵᲇᛶ(8, str);
                    r5.ᲈᛵᲇᛶ(9, str);
                    ArrayList arrayList = new ArrayList();
                    while (r5.ᛴᛱᛲᛵ()) {
                        arrayList.add(new ᛴᛶᛲᲇ(r5.ᛸᛲᛵᲁ(0), (int) r5.getLong(1)));
                    }
                    r5.close();
                    return arrayList;
                } catch (Throwable th) {
                    r5.close();
                    throw th;
                }
        }
    }
}
