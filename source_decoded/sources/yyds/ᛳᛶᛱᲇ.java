package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᛱᲇ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲀᛴᲈᛴ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛳᛶᛱᲇ(ᲀᛴᲈᛴ r1, byte b) {
        super(0);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        ᲁᛶᛵᲀ r2;
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲀᛴᲈᛴ r9 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᛷᲀᛳ r0 = r9.ᛷᲈᛸᲀ;
                r0.ᲁᲈᲁᛶ = 0;
                ᛵᲈᛴᛳ r3 = r0.ᛶᛴᛵᲁ.ᲈᛴᛱᲇ();
                Object[] objArr = r3.ᛴᛱᛲᛵ;
                int i = r3.ᲁᲈᲁᛶ;
                for (int i2 = 0; i2 < i; i2++) {
                    ᲀᛴᲈᛴ r7 = ((ᲀᛷᲈᲁ) objArr[i2]).ᛵᛸᛵᛴ.ᛵᛷᛶ;
                    r7.ᛶᛲᲁᲀ = r7.ᲁᛱᲇᛳ;
                    r7.ᲁᛱᲇᛳ = Integer.MAX_VALUE;
                    if (r7.ᛲᛴᲁᛷ == 2) {
                        r7.ᛲᛴᲁᛷ = 3;
                    }
                }
                ᲀᛷᲈᲁ r4 = r0.ᛶᛴᛵᲁ;
                ᲀᛷᲈᲁ r5 = r0.ᛶᛴᛵᲁ;
                ᛵᲈᛴᛳ r6 = r4.ᲈᛴᛱᲇ();
                Object[] objArr2 = r6.ᛴᛱᛲᛵ;
                int i3 = r6.ᲁᲈᲁᛶ;
                for (int i4 = 0; i4 < i3; i4++) {
                    ((ᲀᛷᲈᲁ) objArr2[i4]).ᛵᛸᛵᛴ.ᛵᛷᛶ.ᛸᛴᲈᛳ.getClass();
                }
                ᛷᛳᛱ r8 = r9.ᛶᛲᲁᲀ().ᛳᛱᲈᛳ;
                if (r8 != null) {
                    boolean z = r8.ᛲᛴᲁᛷ;
                    ᛳᛶᛸᲀ r10 = (ᛳᛶᛸᲀ) r5.ᲁᲈᛳᛸ();
                    int i5 = r10.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
                    for (int i6 = 0; i6 < i5; i6++) {
                        ᲁᛶᛵᲀ r11 = ((ᛴᛶᛴᲀ) ((ᲀᛷᲈᲁ) r10.get(i6)).ᛶᲈᛸ.ᛸᛳᛱᛷ).ᲈᛷᛵᛱ();
                        if (r11 != null) {
                            r11.ᛲᛴᲁᛷ = z;
                        }
                    }
                }
                r9.ᛶᛲᲁᲀ().ᛳᛱᲈᛳ.ᛵᛵᛴ().ᲈᛵᲇᛶ();
                if (r9.ᛶᛲᲁᲀ().ᛳᛱᲈᛳ != null) {
                    ᛳᛶᛸᲀ r12 = (ᛳᛶᛸᲀ) r5.ᲁᲈᛳᛸ();
                    int i7 = r12.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
                    for (int i8 = 0; i8 < i7; i8++) {
                        ᲁᛶᛵᲀ r13 = ((ᛴᛶᛴᲀ) ((ᲀᛷᲈᲁ) r12.get(i8)).ᛶᲈᛸ.ᛸᛳᛱᛷ).ᲈᛷᛵᛱ();
                        if (r13 != null) {
                            r13.ᛲᛴᲁᛷ = false;
                        }
                    }
                }
                ᛵᲈᛴᛳ r14 = r5.ᲈᛴᛱᲇ();
                Object[] objArr3 = r14.ᛴᛱᛲᛵ;
                int i9 = r14.ᲁᲈᲁᛶ;
                for (int i10 = 0; i10 < i9; i10++) {
                    ᲀᛴᲈᛴ r15 = ((ᲀᛷᲈᲁ) objArr3[i10]).ᛵᛸᛵᛴ.ᛵᛷᛶ;
                    int i11 = r15.ᛶᛲᲁᲀ;
                    int i12 = r15.ᲁᛱᲇᛳ;
                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                        r15.ᛷᲇᛲᛷ(true);
                    }
                }
                ᛵᲈᛴᛳ r16 = r5.ᲈᛴᛱᲇ();
                Object[] objArr4 = r16.ᛴᛱᛲᛵ;
                int i13 = r16.ᲁᲈᲁᛶ;
                for (int i14 = 0; i14 < i13; i14++) {
                    ᲀᲇᲇᲇ r17 = ((ᲀᛷᲈᲁ) objArr4[i14]).ᛵᛸᛵᛴ.ᛵᛷᛶ.ᛸᛴᲈᛳ;
                    r17.getClass();
                    r17.getClass();
                }
                break;
            case 1:
                ᲈᛷᲀᛳ r18 = r9.ᛷᲈᛸᲀ;
                ᛵᲈᛸᛶ placementScope = null;
                if (ᛷᛵᛷᛳ.ᛵᛷᛶ(r18.ᛶᛴᛵᲁ) || r18.ᲇᛲᛲᛳ) {
                    ᛴᛶᛴᲀ r19 = r18.ᛶᛴᛵᲁ().ᛵᲇᛴᲇ;
                    if (r19 != null) {
                        placementScope = r19.ᲇᲈᛱᛵ;
                    }
                } else {
                    ᛴᛶᛴᲀ r20 = r18.ᛶᛴᛵᲁ().ᛵᲇᛴᲇ;
                    if (r20 != null && (r2 = r20.ᲈᛷᛵᛱ()) != null) {
                        placementScope = r2.ᲇᲈᛱᛵ;
                    }
                }
                if (placementScope == null) {
                    placementScope = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r18.ᛶᛴᛵᲁ).getPlacementScope();
                }
                ᛵᲈᛸᛶ.ᛸᛳᛱᛷ(placementScope, r18.ᛶᛴᛵᲁ().ᲈᛷᛵᛱ(), r9.ᲁᛵᲀᛵ);
                break;
            default:
                r9.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ().ᲈᛷᛵᛱ().ᲇᛸᛵᛶ(r9.ᲇᲀᛴᛸ);
                break;
        }
        return r1;
    }
}
