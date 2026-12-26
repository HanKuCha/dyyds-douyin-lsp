package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛳᛴᛱ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲈᲈᛱᛵ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲀᛳᛴᛱ(ᲈᲈᛱᛵ r1, byte b) {
        super(0);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲈᲈᛱᛵ r10 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᛷᲀᛳ r0 = r10.ᛷᲈᛸᲀ;
                r0.ᛸᛳᛱᛷ = 0;
                ᛵᲈᛴᛳ r3 = r0.ᛶᛴᛵᲁ.ᲈᛴᛱᲇ();
                Object[] objArr = r3.ᛴᛱᛲᛵ;
                int i = r3.ᲁᲈᲁᛶ;
                for (int i2 = 0; i2 < i; i2++) {
                    ᲈᲈᛱᛵ r7 = ((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᲇᲈᛱᛵ;
                    r7.ᛶᛲᲁᲀ = r7.ᲁᛱᲇᛳ;
                    r7.ᲁᛱᲇᛳ = Integer.MAX_VALUE;
                    r7.ᲈᛴᛱᲇ = false;
                    if (r7.ᛶᛵ == 2) {
                        r7.ᛶᛵ = 3;
                    }
                }
                ᲀᛷᲈᲁ r4 = r0.ᛶᛴᛵᲁ;
                ᲀᛷᲈᲁ r2 = r0.ᛶᛴᛵᲁ;
                ᛵᲈᛴᛳ r5 = r4.ᲈᛴᛱᲇ();
                Object[] objArr2 = r5.ᛴᛱᛲᛵ;
                int i3 = r5.ᲁᲈᲁᛶ;
                for (int i4 = 0; i4 < i3; i4++) {
                    ((ᲀᛷᲈᲁ) objArr2[i4]).ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᲀᛳᛶ.getClass();
                }
                if (r10.ᛶᛲᲁᲀ().ᛲᛴᲁᛷ) {
                    ᛳᛶᛸᲀ r6 = (ᛳᛶᛸᲀ) r2.ᲁᲈᛳᛸ();
                    int i5 = r6.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
                    for (int i6 = 0; i6 < i5; i6++) {
                        ((ᛴᛶᛴᲀ) ((ᲀᛷᲈᲁ) r6.get(i6)).ᛶᲈᛸ.ᛸᛳᛱᛷ).ᛲᛴᲁᛷ = true;
                    }
                }
                r10.ᛶᛲᲁᲀ().ᛵᛵᛴ().ᲈᛵᲇᛶ();
                if (r10.ᛶᛲᲁᲀ().ᛲᛴᲁᛷ) {
                    ᛳᛶᛸᲀ r11 = (ᛳᛶᛸᲀ) r2.ᲁᲈᛳᛸ();
                    int i7 = r11.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
                    for (int i8 = 0; i8 < i7; i8++) {
                        ((ᛴᛶᛴᲀ) ((ᲀᛷᲈᲁ) r11.get(i8)).ᛶᲈᛸ.ᛸᛳᛱᛷ).ᛲᛴᲁᛷ = false;
                    }
                }
                ᛵᲈᛴᛳ r12 = r2.ᲈᛴᛱᲇ();
                Object[] objArr3 = r12.ᛴᛱᛲᛵ;
                int i9 = r12.ᲁᲈᲁᛶ;
                for (int i10 = 0; i10 < i9; i10++) {
                    ᲀᛷᲈᲁ r8 = (ᲀᛷᲈᲁ) objArr3[i10];
                    ᲈᛷᲀᛳ r9 = r8.ᛵᛸᛵᛴ;
                    if (r9.ᲇᲈᛱᛵ.ᛶᛲᲁᲀ != r8.ᲁᛵᲀᛵ()) {
                        r2.ᛵᛱᛲᛴ();
                        r2.ᛳᲈᲁᛲ();
                        if (r8.ᲁᛵᲀᛵ() == Integer.MAX_VALUE) {
                            if (r9.ᲇᛲᛲᛳ || ᛷᛵᛷᛳ.ᛵᛷᛶ(r8)) {
                                r9.ᛵᛷᛶ.ᛷᲇᛲᛷ(false);
                            }
                            r9.ᲇᲈᛱᛵ.ᛸᛲᛱᲀ();
                        }
                    }
                }
                ᛵᲈᛴᛳ r13 = r2.ᲈᛴᛱᲇ();
                Object[] objArr4 = r13.ᛴᛱᛲᛵ;
                int i11 = r13.ᲁᲈᲁᛶ;
                for (int i12 = 0; i12 < i11; i12++) {
                    ᲀᲇᲇᲇ r14 = ((ᲀᛷᲈᲁ) objArr4[i12]).ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᲀᛳᛶ;
                    r14.getClass();
                    r14.getClass();
                }
                break;
            case 1:
                r10.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ().ᲇᛸᛵᛶ(r10.ᲇᛵᲀᛷ);
                break;
            default:
                ᲈᛷᲀᛳ r15 = r10.ᛷᲈᛸᲀ;
                ᛴᛶᛴᲀ r16 = r15.ᛶᛴᛵᲁ().ᛵᲇᛴᲇ;
                ᛵᲈᛸᛶ placementScope = r16 != null ? r16.ᲇᲈᛱᛵ : ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r15.ᛶᛴᛵᲁ).getPlacementScope();
                ᲀᛸᲁᛱ r17 = r10.ᛷᲀᛴᛱ;
                if (r17 == null) {
                    ᛴᛶᛴᲀ r18 = r15.ᛶᛴᛵᲁ();
                    long j = r10.ᛵᛱᛲᛴ;
                    float f = r10.ᛶᛲᲈᲈ;
                    placementScope.getClass();
                    ᛵᲈᛸᛶ.ᛴᛱᛲᛵ(r18);
                    r18.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j, r18.ᲀᛵᛵᲁ), f, null);
                } else {
                    ᛴᛶᛴᲀ r19 = r15.ᛶᛴᛵᲁ();
                    long j2 = r10.ᛵᛱᛲᛴ;
                    float f2 = r10.ᛶᛲᲈᲈ;
                    placementScope.getClass();
                    ᛵᲈᛸᛶ.ᛴᛱᛲᛵ(r19);
                    r19.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j2, r19.ᲀᛵᛵᲁ), f2, r17);
                }
                break;
        }
        return r1;
    }
}
