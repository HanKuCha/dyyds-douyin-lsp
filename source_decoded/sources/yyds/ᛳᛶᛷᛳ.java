package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᛷᛳ implements ᛷᲁᲈᲈ {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public ᛳᛶᛷᛳ(ᲀᲈᲁᲈ r1, ᛶᲀᛳᛲ r2, ᛷᲁᲈᲈ r3) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // yyds.ᛷᲁᲈᲈ
    public final Object ᛸᛲᛵᲁ(Object obj, ᛲᛲᛷ r12) {
        ᛷᛸᛴᲈ r0;
        ᲈᛵᛵᲈ r1;
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        ᛱᲇᛶ r5 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r12 instanceof ᛷᛸᛴᲈ) {
                    r0 = (ᛷᛸᛴᲈ) r12;
                    int i = r0.ᛷᲈᛸᲀ;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
                    } else {
                        r0 = new ᛷᛸᛴᲈ(this, r12);
                    }
                } else {
                    r0 = new ᛷᛸᛴᲈ(this, r12);
                }
                Object obj3 = r0.ᛸᛳᛱᛷ;
                int i2 = r0.ᛷᲈᛸᲀ;
                if (i2 != 0) {
                    if (i2 == 1) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                        return r2;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                ᛶᲀᛳᛲ r10 = this.ᛲᛲᛸᲈ;
                Object obj4 = r10.ᛴᛱᛲᛵ;
                if (obj4 != ᛳᛲᛵᲁ.ᲇᛸᛵᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj4, obj)) {
                    return r2;
                }
                r10.ᛴᛱᛲᛵ = obj;
                r0.ᛷᲈᛸᲀ = 1;
                return ((ᛷᲁᲈᲈ) obj2).ᛸᛲᛵᲁ(obj, r0) == r5 ? r5 : r2;
            default:
                if (r12 instanceof ᲈᛵᛵᲈ) {
                    r1 = (ᲈᛵᛵᲈ) r12;
                    int i3 = r1.ᛷᲈᛸᲀ;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        r1.ᛷᲈᛸᲀ = i3 - Integer.MIN_VALUE;
                    } else {
                        r1 = new ᲈᛵᛵᲈ(this, r12);
                    }
                } else {
                    r1 = new ᲈᛵᛵᲈ(this, r12);
                }
                Object obj5 = r1.ᲀᛵᛵᲁ;
                int i4 = r1.ᛷᲈᛸᲀ;
                if (i4 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj5);
                    r1.ᛸᛳᛱᛷ = this;
                    r1.ᛶᛲᲁᲀ = obj;
                    r1.ᛷᲈᛸᲀ = 1;
                    obj5 = ((ᛶᲀᲇᲁ) obj2).ᛴᛱᛲᛵ(obj, r1);
                    if (obj5 == r5) {
                        return r5;
                    }
                } else {
                    if (i4 != 1) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = r1.ᛶᛲᲁᲀ;
                    this = r1.ᛸᛳᛱᛷ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj5);
                }
                if (!((Boolean) obj5).booleanValue()) {
                    return r2;
                }
                this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ = obj;
                throw new ᲇᛵᲀᛷ(this);
        }
    }

    public ᛳᛶᛷᛳ(ᛶᲀᲇᲁ r2, ᛶᲀᛳᛲ r3) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = r3;
    }
}
