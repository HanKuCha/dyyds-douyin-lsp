package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲇᲁ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᛶᛴᛶᛵ ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛵᲇᛳᲀ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛱᲀᛳᛱ ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛱᛷᛴᛷ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲇᛴᛵᛲ ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛱᲇᛸᛶ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᲇᲁ(ᛱᛷᛴᛷ r1, ᛱᲀᛳᛱ r2, ᛱᲇᛸᛶ r3, ᛵᲇᛳᲀ r4, ᲇᛴᛵᛲ r5, ᛶᛴᛶᛵ r6, ᛶᛴᛶᛵ r7, ᛲᛲᛷ r8) {
        super(2, r8);
        this.ᲀᛵᛵᲁ = r1;
        this.ᛷᲈᛸᲀ = r2;
        this.ᲁᲈᛳᛸ = r3;
        this.ᛶᛲᲁᲀ = r4;
        this.ᲁᛱᲇᛳ = r5;
        this.ᛲᛴᲁᛷ = r6;
        this.ᲇᲈᛱᛵ = r7;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲇᛴᛵᛲ r5;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        Boolean bool = (Boolean) this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ.getValue();
        boolean zBooleanValue = bool.booleanValue();
        ᛶᛴᛶᛵ r1 = this.ᲇᲈᛱᛵ;
        ᛶᛴᛶᛵ r2 = this.ᛲᛴᲁᛷ;
        ᛱᲀᛳᛱ r3 = this.ᛷᲈᛸᲀ;
        if (!zBooleanValue) {
            if (this.ᲁᲈᛳᛸ.ᲇᛸᛵᛶ().ᛸᛲᛵᲁ > 0 && (r5 = this.ᲁᛱᲇᛳ) != null) {
                ᛴᛲᲈᲀ r6 = ((ᛵᛴᛷᛳ) r5).ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
                r6.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(ᲈᲀᲀᛶ.ᛲᛲᛸᲈ);
                if (r6.ᲇᛸᛵᛶ == null) {
                    ᲀᛱᛶ r0 = new ᲀᛱᛶ(r6, (byte) 21);
                    r6.ᲇᛲᛲᛳ.execute(r0);
                    r6.ᲇᛸᛵᛶ = r0;
                }
            }
            Boolean bool2 = Boolean.FALSE;
            r1.setValue(bool2);
            r3.ᲇᛲᛲᛳ.setValue(bool2);
        } else if (r3.ᛶᛴᛵᲁ() || ((Boolean) r2.getValue()).booleanValue()) {
            r3.ᲇᛲᛲᛳ.setValue(Boolean.TRUE);
        } else {
            r1.setValue(Boolean.TRUE);
        }
        r2.setValue(bool);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᲇᲇᲁ r0 = (ᲇᲇᲁ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2);
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        r0.ᛲᛴᲁᛷ(r1);
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r11) {
        return new ᲇᲇᲁ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, r11);
    }
}
