package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᛸᛲ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛳᛲᛸᲁ ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛱᛸᛲ(ᛳᛲᛸᲁ r1, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛳᛲᛸᲁ r7 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (r7.ᛱᛸᛷᛸ == null) {
                    ᛵᛷᲇᲁ r8 = new ᛵᛷᲇᲁ();
                    ᛶᛵᲁᛵ r0 = r7.ᛸᛴᲈᛳ;
                    if (r0 != null) {
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r7.ᛸᛲᛱᲀ(), new ᛵᛱᛲᛴ(r0, r8, null, (byte) 0));
                    }
                    r7.ᛱᛸᛷᛸ = r8;
                }
                break;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (r7.ᛱᛸᛷᛸ != null) {
                    ᛸᛴᲀᛵ r9 = new ᛸᛴᲀᛵ();
                    ᛶᛵᲁᛵ r2 = r7.ᛸᛴᲈᛳ;
                    if (r2 != null) {
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r7.ᛸᛲᛱᲀ(), new ᛵᛱᛲᛴ(r2, r9, null, (byte) 1));
                    }
                    r7.ᛱᛸᛷᛸ = null;
                }
                break;
        }
        return r1;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛶᛱᛸᛲ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            default:
                ((ᛶᛱᛸᛲ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
        }
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛳᛲᛸᲁ r1 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛶᛱᛸᛲ(r1, r3, (byte) 0);
            default:
                return new ᛶᛱᛸᛲ(r1, r3, (byte) 1);
        }
    }
}
