package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲇᛱᛷᲈ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲇᛱᛷᲈ(ᛱᛸᲇᛱ r2, ᲀᛸᲇ r3, ᲇᛷᛵᛴ r4, int i) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
        this.ᲀᛵᛵᲁ = r4;
        this.ᛲᛲᛸᲈ = i;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) throws Exception {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r5 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        int i = 0;
        Object obj2 = this.ᲀᛵᛵᲁ;
        int i2 = this.ᛲᛲᛸᲈ;
        Object obj3 = this.ᛸᛳᛱᛷ;
        Object obj4 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛱ[] r0 = (ᛳᛱ[]) obj4;
                ᛱ r9 = (ᛱ) obj3;
                int[] iArr = (int[]) obj2;
                ᛵᲈᛸᛶ r1 = (ᛵᲈᛸᛶ) obj;
                int length = r0.length;
                int i3 = 0;
                while (i < length) {
                    ᛳᛱ r11 = r0[i];
                    int i4 = i3 + 1;
                    r11.ᛲᛲᛸᲈ();
                    ᲀᲈᲈᲁ layoutDirection = r9.getLayoutDirection();
                    float f = (i2 - r11.ᛴᛱᛲᛵ) / 2.0f;
                    float f2 = -1.0f;
                    if (layoutDirection != ᲀᲈᲈᲁ.ᛴᛱᛲᛵ) {
                        f2 = (-1.0f) * (-1.0f);
                    }
                    ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r1, r11, Math.round((1.0f + f2) * f), iArr[i3]);
                    i++;
                    i3 = i4;
                }
                return r5;
            case 1:
                ᲀᛸᲇ r10 = (ᲀᛸᲇ) obj3;
                ᲇᛷᛵᛴ r7 = (ᲇᛷᛵᛴ) obj2;
                if (obj == ((ᛱᛸᲇᛱ) obj4)) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("A derived state calculation cannot read itself");
                    return null;
                }
                if (!(obj instanceof ᛵᛶᛷᲀ)) {
                    return r5;
                }
                int i5 = r10.ᛶᛴᛵᲁ - i2;
                int i6 = r7.ᲇᛲᛲᛳ(obj);
                r7.ᛴᛱᛲᛵ(Math.min(i5, i6 >= 0 ? r7.ᲇᛲᛲᛳ[i6] : Integer.MAX_VALUE), obj);
                return r5;
            case 2:
                ᛳᛱ[] r2 = (ᛳᛱ[]) obj4;
                ᲇᛶᛵᲁ r12 = (ᲇᛶᛵᲁ) obj3;
                int[] iArr2 = (int[]) obj2;
                ᛵᲈᛸᛶ r3 = (ᛵᲈᛸᛶ) obj;
                int length2 = r2.length;
                int i7 = 0;
                while (i < length2) {
                    ᛳᛱ r13 = r2[i];
                    r13.ᛲᛲᛸᲈ();
                    ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r3, r13, iArr2[i7], Math.round((r12.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ + 1.0f) * ((i2 - r13.ᛲᛲᛸᲈ) / 2.0f)));
                    i++;
                    i7++;
                }
                return r5;
            default:
                String str = (String) obj3;
                String str2 = (String) obj2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1382816805294080L);
                ᛷᛱᲁᛵ r4 = ((ᛶᲇᛳᲈ) obj).ᲈᛵᲇᛶ((String) obj4);
                try {
                    r4.ᲈᛵᲇᛶ(1, str);
                    r4.ᲈᛵᲇᛶ(2, str);
                    long j = i2;
                    r4.ᲁᛵᲀᛵ(3, j);
                    r4.ᲁᛵᲀᛵ(4, j);
                    r4.ᲁᛵᲀᛵ(5, j);
                    r4.ᲁᛵᲀᛵ(6, j);
                    r4.ᲈᛵᲇᛶ(7, str2);
                    r4.ᲈᛵᲇᛶ(8, str2);
                    r4.ᲈᛵᲇᛶ(9, str2);
                    r4.ᲈᛵᲇᛶ(10, str2);
                    r4.ᲈᛵᲇᛶ(11, str2);
                    return Integer.valueOf(r4.ᛴᛱᛲᛵ() ? (int) r4.getLong(0) : 0);
                } finally {
                    r4.close();
                }
        }
    }

    public /* synthetic */ ᲇᛱᛷᲈ(Serializable serializable, Object obj, int i, Serializable serializable2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = serializable;
        this.ᛸᛳᛱᛷ = obj;
        this.ᛲᛲᛸᲈ = i;
        this.ᲀᛵᛵᲁ = serializable2;
    }

    public /* synthetic */ ᲇᛱᛷᲈ(ᛳᛱ[] r1, ᛵᛲᛷ r2, int i, ᛱ r4, int[] iArr) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛲᛲᛸᲈ = i;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = iArr;
    }
}
