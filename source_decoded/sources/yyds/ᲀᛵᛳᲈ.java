package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᛳᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛲᛴᲁᛷ;
    public byte ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public int ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛸᛴᲇ ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᛵᛳᲈ(ᛸᛴᲇ r1, String str, ᛲᛲᛷ r3) {
        super(2, r3);
        this.ᲁᛱᲇᛳ = r1;
        this.ᛲᛴᲁᛷ = str;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c0  */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        int iIntValue;
        int iIntValue2;
        Object obj2;
        int i;
        int iIntValue3;
        Object obj3;
        int i2;
        int i3;
        int i4;
        ᲈᲀᲇᛳ r0 = (ᲈᲀᲇᛳ) this.ᲁᛱᲇᛳ.ᛲᛲᛸᲈ;
        byte b = this.ᛶᛲᲁᲀ;
        String str = this.ᛲᛴᲁᛷ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            if (b == 0) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                this.ᛶᛲᲁᲀ = (byte) 1;
                r0.getClass();
                obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ("SELECT COUNT(*) FROM ward_items WHERE authorUid = ? AND authorUid IS NOT NULL AND authorUid != ''", str, (byte) 13), true, false);
                if (obj != r8) {
                }
                return r8;
            }
            if (b == 1) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } else {
                if (b == 2) {
                    iIntValue = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    iIntValue2 = ((Number) obj).intValue();
                    this.ᲀᛵᛵᲁ = iIntValue;
                    this.ᛷᲈᛸᲀ = iIntValue2;
                    this.ᛶᛲᲁᲀ = (byte) 3;
                    r0.getClass();
                    obj2 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ("SELECT COUNT(*) FROM ward_items WHERE authorUid = ? AND (type = 'comment') AND authorUid IS NOT NULL AND authorUid != ''", str, (byte) 15), true, false);
                    if (obj2 != r8) {
                        i = iIntValue2;
                        obj = obj2;
                        iIntValue3 = ((Number) obj).intValue();
                        this.ᲀᛵᛵᲁ = iIntValue;
                        this.ᛷᲈᛸᲀ = i;
                        this.ᲁᲈᛳᛸ = iIntValue3;
                        this.ᛶᛲᲁᲀ = (byte) 4;
                        r0.getClass();
                        obj3 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ("SELECT COUNT(*) FROM ward_items WHERE authorUid = ? AND type = 'user' AND authorUid IS NOT NULL AND authorUid != ''", str, (byte) 14), true, false);
                        if (obj3 != r8) {
                            i2 = iIntValue3;
                            obj = obj3;
                            i3 = iIntValue;
                            i4 = i;
                        }
                    }
                    return r8;
                }
                if (b == 3) {
                    int i5 = this.ᛷᲈᛸᲀ;
                    int i6 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i5;
                    iIntValue = i6;
                    iIntValue3 = ((Number) obj).intValue();
                    this.ᲀᛵᛵᲁ = iIntValue;
                    this.ᛷᲈᛸᲀ = i;
                    this.ᲁᲈᛳᛸ = iIntValue3;
                    this.ᛶᛲᲁᲀ = (byte) 4;
                    r0.getClass();
                    obj3 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ("SELECT COUNT(*) FROM ward_items WHERE authorUid = ? AND type = 'user' AND authorUid IS NOT NULL AND authorUid != ''", str, (byte) 14), true, false);
                    if (obj3 != r8) {
                        i2 = iIntValue3;
                        obj = obj3;
                        i3 = iIntValue;
                        i4 = i;
                    }
                    return r8;
                }
                if (b != 4) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.ᲁᲈᛳᛸ;
                i4 = this.ᛷᲈᛸᲀ;
                i3 = this.ᲀᛵᛵᲁ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            return ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new Integer(i3), new Integer(i4), new Integer(i2), new Integer(((Number) obj).intValue()));
            iIntValue = ((Number) obj).intValue();
            this.ᲀᛵᛵᲁ = iIntValue;
            this.ᛶᛲᲁᲀ = (byte) 2;
            r0.getClass();
            obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ("SELECT COUNT(*) FROM ward_items WHERE authorUid = ? AND (type = 'video') AND authorUid IS NOT NULL AND authorUid != ''", str, (byte) 17), true, false);
            if (obj != r8) {
                iIntValue2 = ((Number) obj).intValue();
                this.ᲀᛵᛵᲁ = iIntValue;
                this.ᛷᲈᛸᲀ = iIntValue2;
                this.ᛶᛲᲁᲀ = (byte) 3;
                r0.getClass();
                obj2 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ("SELECT COUNT(*) FROM ward_items WHERE authorUid = ? AND (type = 'comment') AND authorUid IS NOT NULL AND authorUid != ''", str, (byte) 15), true, false);
                if (obj2 != r8) {
                    i = iIntValue2;
                    obj = obj2;
                    iIntValue3 = ((Number) obj).intValue();
                    this.ᲀᛵᛵᲁ = iIntValue;
                    this.ᛷᲈᛸᲀ = i;
                    this.ᲁᲈᛳᛸ = iIntValue3;
                    this.ᛶᛲᲁᲀ = (byte) 4;
                    r0.getClass();
                    obj3 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ("SELECT COUNT(*) FROM ward_items WHERE authorUid = ? AND type = 'user' AND authorUid IS NOT NULL AND authorUid != ''", str, (byte) 14), true, false);
                    if (obj3 != r8) {
                        i2 = iIntValue3;
                        obj = obj3;
                        i3 = iIntValue;
                        i4 = i;
                        return ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new Integer(i3), new Integer(i4), new Integer(i2), new Integer(((Number) obj).intValue()));
                    }
                }
            }
            return r8;
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("执行失败", e);
            return ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new Integer(0), new Integer(0), new Integer(0), new Integer(0));
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲀᛵᛳᲈ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        return new ᲀᛵᛳᲈ(this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, r3);
    }
}
