package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᛳᲀ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲇᛷᛳᲀ(Object obj, Object obj2, Object obj3, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = obj2;
        this.ᲀᛵᛵᲁ = obj3;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        boolean zBooleanValue;
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛵᛳᛸ r3 = null;
        Object obj2 = this.ᲀᛵᛵᲁ;
        Object obj3 = this.ᛸᛳᛱᛷ;
        Object obj4 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᛵᛵ r7 = (ᛵᛵᛵ) obj;
                ᛶᛴᛱᛸ r0 = (ᛶᛴᛱᛸ) r7;
                if (!((ᛷᛷᛷᛶ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ((ᛶᛴᛱᛸ) obj3).getDragAndDropManager()).ᲈᛵᲇᛶ.contains(r0) || !ᛵᛳᲁᲈ.ᲁᲈᲁᛶ(r0, ᲁᛱᛶᛷ.ᛵᛷᛶ((ᛶᲀᛸᛱ) obj2))) {
                    return ᛲᛸᛲᛶ.ᛴᛱᛲᛵ;
                }
                ((ᛶᲀᛳᛲ) obj4).ᛴᛱᛲᛵ = r7;
                return ᛲᛸᛲᛶ.ᲁᲈᲁᛶ;
            case 1:
                ᛱᲇᛶᛲ r8 = (ᛱᲇᛶᛲ) obj;
                ᛴᛱᲀᲀ r5 = (ᛴᛱᲀᲀ) obj3;
                ᛴᛱᲀᲀ r6 = (ᛴᛱᲀᲀ) obj4;
                r8.ᲇᛲᛲᛳ(r6 != null ? ((Number) r6.getValue()).floatValue() : 1.0f);
                r8.ᲇᛸᛵᛶ(r5 != null ? ((Number) r5.getValue()).floatValue() : 1.0f);
                r8.ᛴᛱᛲᛵ(r5 != null ? ((Number) r5.getValue()).floatValue() : 1.0f);
                ᛴᛱᲀᲀ r4 = (ᛴᛱᲀᲀ) obj2;
                r8.ᛲᛲᛸᲈ(r4 != null ? ((ᛲᛵᛳᛸ) r4.getValue()).ᛶᛴᛵᲁ : 4539628425446424576L);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                ᲇᛱᛶᛸ r1 = ((ᲁᛲᲁᲁ) obj3).ᛶᛴᛵᲁ;
                ᛶᛱᛳᛵ r9 = (ᛶᛱᛳᛵ) obj2;
                int iOrdinal = ((ᲀᛱᲇᲇ) obj).ordinal();
                if (iOrdinal == 0) {
                    ᛶᛵᲇᛲ r10 = r1.ᛸᛲᛵᲁ;
                    if (r10 != null) {
                        r3 = new ᛲᛵᛳᛸ(r10.ᛶᛴᛵᲁ);
                    } else {
                        ᛶᛵᲇᛲ r11 = r9.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ;
                        if (r11 != null) {
                            r3 = new ᛲᛵᛳᛸ(r11.ᛶᛴᛵᲁ);
                        }
                    }
                } else if (iOrdinal == 1) {
                    r3 = (ᛲᛵᛳᛸ) obj4;
                } else {
                    if (iOrdinal != 2) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return null;
                    }
                    ᛶᛵᲇᛲ r12 = r9.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ;
                    if (r12 != null) {
                        r3 = new ᛲᛵᛳᛸ(r12.ᛶᛴᛵᲁ);
                    } else {
                        ᛶᛵᲇᛲ r13 = r1.ᛸᛲᛵᲁ;
                        if (r13 != null) {
                            r3 = new ᛲᛵᛳᛸ(r13.ᛶᛴᛵᲁ);
                        }
                    }
                }
                return new ᛲᛵᛳᛸ(r3 != null ? r3.ᛶᛴᛵᲁ : 4539628425446424576L);
            default:
                ᛴᛵᛳᛷ r14 = (ᛴᛵᛳᛷ) obj;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r14, (ᛴᛵᛳᛷ) obj4)) {
                    zBooleanValue = false;
                } else {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r14, (ᛴᛵᛳᛷ) ((ᲇᛴᲀᲈ) obj3).ᛸᛳᛱᛷ)) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Focus search landed at the root.");
                        return null;
                    }
                    zBooleanValue = ((Boolean) ((ᲀᛸᲁᛱ) obj2).ᲁᲈᲁᛶ(r14)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
        }
    }
}
