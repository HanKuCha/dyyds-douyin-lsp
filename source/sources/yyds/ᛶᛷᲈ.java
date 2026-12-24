package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛶᛷᲈ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ ᛶᛴᛶᛵ ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᲀᛸᲁᛱ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛶᛷᲈ(ᛷᛲᲁᛶ r2, ᲀᛸᲁᛱ r3, ᛶᛴᛶᛵ r4, ᛶᛴᛶᛵ r5, ᛶᛴᛶᛵ r6, ᛶᛴᛶᛵ r7) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = r7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛶᛴᛶᛵ r3;
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛴᛶᛲᲀ r4 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        Object[] objArr = 0;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲁᲀᲁ r1 = (ᛶᲁᲀᲁ) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-169389759926272L);
                if (!r1.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r1.ᛶᛱᛸᛲ();
                } else {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-170145674170368L);
                    Object obj3 = r1.ᛶᛲᲈᲈ();
                    ᛶᛴᛶᛵ r10 = this.ᛸᛳᛱᛷ;
                    if (obj3 == r4) {
                        obj3 = new ᛷᛶᛴᛶ(r10, (byte) 2);
                        r1.ᲇᛴᲈᲈ(obj3);
                    }
                    ᛷᛵᛷᛳ.ᛸᛲᛵᲁ((ᛷᛲᲁᛶ) obj3, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(1815804891, new ᛶᛷᲈ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, r10, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ), r1), r1, 54);
                }
                break;
            default:
                ᛶᲁᲀᲁ r5 = (ᛶᲁᲀᲁ) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-168114154639360L);
                if (!r5.ᛶᛵ(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    r5.ᛶᛱᛸᛲ();
                } else {
                    ᛶᛴᛶᛵ r6 = this.ᛸᛳᛱᛷ;
                    boolean zBooleanValue = ((Boolean) r6.getValue()).booleanValue();
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-168973148098560L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-168994622935040L);
                    Object obj4 = r5.ᛶᛲᲈᲈ();
                    if (obj4 == r4) {
                        obj4 = new ᛷᛶᛴᛶ(r6, (byte) 3);
                        r5.ᲇᛴᲈᲈ(obj4);
                    }
                    ᛷᛲᲁᛶ r17 = (ᛷᛲᲁᛶ) obj4;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-169192191430656L);
                    ᛷᛲᲁᛶ r7 = this.ᛲᛲᛸᲈ;
                    boolean z = r5.ᛴᛱᛲᛵ(r7);
                    ᲀᛸᲁᛱ r11 = this.ᲁᲈᲁᛶ;
                    boolean z2 = z | r5.ᛴᛱᛲᛵ(r11);
                    Object obj5 = r5.ᛶᛲᲈᲈ();
                    ᛶᛴᛶᛵ r12 = this.ᛷᲈᛸᲀ;
                    if (z2 || obj5 == r4) {
                        obj5 = new ᲁᛵᛶᛲ(r7, r11, this.ᲀᛵᛵᲁ, r12, (byte) 1);
                        r3 = r12;
                        r5.ᲇᛴᲈᲈ(obj5);
                    } else {
                        r3 = r12;
                    }
                    ᛳᲁᛲᲁ.ᲈᛵᲇᛶ(zBooleanValue, null, str, 0L, 0L, 0L, false, r17, (ᛷᛲᲁᛶ) obj5, 0L, 0L, false, false, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-807030839, new ᛶᛱᲇᲇ(this.ᲁᲈᛳᛸ, r6, r3, objArr == true ? 1 : 0), r5), r5, 100663680);
                }
                break;
        }
        return r2;
    }

    public /* synthetic */ ᛶᛷᲈ(ᛶᛴᛶᛵ r2, ᛷᛲᲁᛶ r3, ᲀᛸᲁᛱ r4, ᛶᛴᛶᛵ r5, ᛶᛴᛶᛵ r6, ᛶᛴᛶᛵ r7) {
        this.ᛸᛳᛱᛷ = r2;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = r7;
    }
}
