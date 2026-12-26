package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛳᛸᛱ extends ᛵᲁᛴᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛳᛸᛱ(ᛶᲁᛵᛸ r1, ᛶᲀᲇᲁ r2, int i) {
        super(2);
        this.ᛲᛲᛸᲈ = (byte) 1;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = r2;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj3 = this.ᛸᛳᛱᛷ;
        Object obj4 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                int iIntValue = ((Number) obj).intValue();
                ᛵᛲᛸ r8 = (ᛵᛲᛸ) obj2;
                ᛴᛸᲁᛵ r4 = (ᛴᛸᲁᛵ) obj3;
                if (!((ᛵᛶᲁᛱ) obj4).ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(r8.ᛴᛱᛲᛵ)) {
                    r4.ᛷᲈᛸᲀ(iIntValue, r8);
                    r4.ᲁᲈᛳᛸ.ᛸᛳᛶᲁ(r3);
                }
                break;
            case 1:
                ((Number) obj2).intValue();
                ᲀᛷᛷᛱ.ᲇᛲᛲᛳ((ᛶᲁᛵᛸ) obj4, (ᛶᲀᲇᲁ) obj3, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1));
                break;
            case 2:
                ᛶᲁᲀᲁ r7 = (ᛶᲁᲀᲁ) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!r7.ᛶᛵ(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    r7.ᛶᛱᛸᛲ();
                } else {
                    Boolean bool = (Boolean) ((ᲇᛲᛷᲀ) obj4).ᛴᛱᛲᛵ.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    ᛶᲀᲇᲁ r5 = (ᛶᲀᲇᲁ) obj3;
                    if (!r7.ᛸᛲᲁᲀ && r7.ᛶᲈᛸ.ᛲᛲᛸᲈ() == 207 && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᛶᲈᛸ.ᛴᛱᛲᛵ(), bool) && r7.ᛳᲈᲁᛲ < 0) {
                        r7.ᛳᲈᲁᛲ = r7.ᛶᲈᛸ.ᛲᛲᛸᲈ;
                        r7.ᲇᲈᛷᲈ = true;
                    }
                    r7.ᛸᛲᲁᲀ(207, 0, null, bool);
                    boolean z = r7.ᛲᛲᛸᲈ(zBooleanValue);
                    if (zBooleanValue) {
                        r5.ᛴᛱᛲᛵ(r7, 0);
                    } else {
                        if (r7.ᲁᲈᛳᛸ != 0) {
                            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("No nodes can be emitted before calling deactivateToEndGroup");
                        }
                        if (!r7.ᛸᛲᲁᲀ) {
                            if (z) {
                                ᲁᛳᲁᛵ r6 = r7.ᛶᲈᛸ;
                                int i = r6.ᛲᛲᛸᲈ;
                                int i2 = r6.ᲁᲈᲁᛶ;
                                ᛷᲇᲈᲇ r0 = r7.ᲇᛱᲈᛵ;
                                r0.getClass();
                                r0.ᛸᛲᛵᲁ(false);
                                r0.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲇᲈᛸᛵ.ᲇᛲᛲᛳ);
                                ᲈᛳᛷᛷ.ᲇᲀᛴᛸ(r7.ᲁᛵᲀᛵ, i, i2);
                                r7.ᛶᲈᛸ.ᲈᛶᛱᛳ();
                            } else {
                                r7.ᛳᲁᲇ();
                            }
                        }
                    }
                    if (r7.ᲇᲈᛷᲈ && r7.ᛶᲈᛸ.ᛸᛳᛱᛷ == r7.ᛳᲈᲁᛲ) {
                        r7.ᛳᲈᲁᛲ = -1;
                        r7.ᲇᲈᛷᲈ = false;
                    }
                    r7.ᲇᲈᛱᛵ(false);
                }
                break;
            default:
                ᛱᲀᛱᲈ r9 = (ᛱᲀᛱᲈ) obj;
                ᛸᛷᲀᲁ r10 = (ᛸᛷᲀᲁ) obj2;
                ᛴᛶᛴᲀ r11 = (ᛴᛶᛴᲀ) obj4;
                ᲀᛷᲈᲁ r1 = r11.ᲁᛵᲀᛵ;
                if (!r1.ᲀᲈᛳᲁ()) {
                    r11.ᛶᛵ = true;
                } else {
                    r11.ᛶᛲᲈᲈ = r9;
                    r11.ᛵᛱᛲᛴ = r10;
                    ᛱᲀᛶᲈ snapshotObserver = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r1).getSnapshotObserver();
                    ᛱᲇᛶᛲ r12 = ᛴᛶᛴᲀ.ᛳᲁᲇ;
                    snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r11, ᲀᛷᛱᲁ.ᲁᛵᛵᛶ, (ᛱᲀᲀ) obj3);
                    r11.ᛶᛵ = false;
                }
                break;
        }
        return r3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛳᛸᛱ(Object obj, Object obj2, byte b) {
        super(2);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = obj2;
    }
}
