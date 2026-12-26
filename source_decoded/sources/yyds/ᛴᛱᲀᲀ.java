package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛱᲀᲀ implements ᛷᲇᛸᛸ {
    public ᲀᛸᲁᛱ ᛲᛲᛸᲈ;
    public final ᲈᲈᲁᛲ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛱᛲᛵᛶ ᛸᛳᛱᛷ;
    public ᲀᛸᲁᛱ ᲁᲈᲁᛶ;

    public ᛴᛱᲀᲀ(ᛱᛲᛵᛶ r1, ᲈᲈᲁᛲ r2, ᲀᛸᲁᛱ r3, ᲀᛸᲁᛱ r4) {
        this.ᛸᛳᛱᛷ = r1;
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
    }

    @Override // yyds.ᛷᲇᛸᛸ
    public final Object getValue() {
        ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ());
        return this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ.getValue();
    }

    public final void ᛶᛴᛵᲁ(ᛸᲁᲇᛸ r9) {
        ᲈᲈᲁᛲ r0 = this.ᛴᛱᛲᛵ;
        ᛳᛷᲀᛴ r1 = r0.ᲀᛵᛵᲁ;
        ᛳᛷᲀᛴ r2 = r0.ᛲᛲᛸᲈ;
        ᛳᛷᲀᛴ r3 = r0.ᛶᛲᲁᲀ;
        ᛳᛵᛱᛷ r4 = r0.ᛷᲈᛸᲀ;
        Object obj = this.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ(r9.ᲈᛵᲇᛶ);
        if (this.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ()) {
            r0.ᛴᛱᛲᛵ(this.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ(r9.ᛶᛴᛵᲁ), obj, (ᛷᛳᲇᲁ) this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r9));
            return;
        }
        ᛷᛳᲇᲁ r8 = (ᛷᛳᲇᲁ) this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r9);
        if (r0.ᲁᲈᛳᛸ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, null)) {
            return;
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.getValue(), obj) && r4.ᛲᛲᛸᲈ() == -1.0f) {
            return;
        }
        r2.setValue(obj);
        r0.ᲁᲈᲁᛶ.setValue(r8);
        r0.ᲇᛸᛵᛶ(r4.ᛲᛲᛸᲈ() == -3.0f ? obj : r3.getValue(), !((Boolean) r1.getValue()).booleanValue());
        r1.setValue(Boolean.valueOf(r4.ᛲᛲᛸᲈ() == -3.0f));
        if (r4.ᛲᛲᛸᲈ() >= 0.0f) {
            r3.setValue(r0.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ((long) (r4.ᛲᛲᛸᲈ() * r0.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ())));
        } else if (r4.ᛲᛲᛸᲈ() == -3.0f) {
            r3.setValue(obj);
        }
        r0.ᲁᲈᛳᛸ = false;
        r4.ᲁᲈᲁᛶ(-1.0f);
    }
}
