package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᲁᛲ implements ᛷᲇᛸᛸ {
    public final ᛳᛷᲀᛴ ᛲᛲᛸᲈ;
    public final ᲁᛶᛴᲀ ᛲᛴᲁᛷ;
    public final ᲀᛶᛵᲈ ᛴᛱᛲᛵ;
    public final ᛷᲁᲇᛷ ᛵᛷᛶ;
    public final ᛳᛷᲀᛴ ᛶᛲᲁᲀ;
    public final ᛳᛵᛱᛷ ᛷᲈᛸᲀ;
    public final ᛳᛷᲀᛴ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲀᛳᛶᲁ ᛸᛳᛶᲁ;
    public final ᛳᛷᲀᛴ ᲀᛵᛵᲁ;
    public ᛴᛸᲁᛴ ᲁᛱᲇᛳ;
    public boolean ᲁᲈᛳᛸ;
    public final ᛳᛷᲀᛴ ᲁᲈᲁᛶ;
    public boolean ᲇᲈᛱᛵ;

    public ᲈᲈᲁᛲ(ᲀᛳᛶᲁ r10, Object obj, ᛴᛸᲁᛴ r12, ᲀᛶᛵᲈ r13) {
        this.ᛸᛳᛶᲁ = r10;
        this.ᛴᛱᛲᛵ = r13;
        ᛳᛷᲀᛴ r11 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(obj);
        this.ᛲᛲᛸᲈ = r11;
        Object obj2 = null;
        this.ᲁᲈᲁᛶ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(ᛳᲁᛲᲁ.ᛲᲀᛳᛶ(0.0f, 0.0f, null, 7));
        this.ᛸᛳᛱᛷ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(new ᲈᛸᛵᲈ(ᲈᛵᲇᛶ(), r13, obj, r11.getValue(), r12));
        this.ᲀᛵᛵᲁ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.TRUE);
        this.ᛷᲈᛸᲀ = new ᛳᛵᛱᛷ(-1.0f);
        this.ᛶᛲᲁᲀ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(obj);
        this.ᲁᛱᲇᛳ = r12;
        this.ᛲᛴᲁᛷ = new ᲁᛶᛴᲀ(ᛶᛴᛵᲁ().ᛶᛴᛵᲁ());
        Float f = (Float) ᛴᛱᛲᛶ.ᛶᛴᛵᲁ.get(r13);
        if (f != null) {
            float fFloatValue = f.floatValue();
            ᛴᛸᲁᛴ r14 = (ᛴᛸᲁᛴ) r13.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(obj);
            int i = r14.ᲈᛵᲇᛶ();
            for (int i2 = 0; i2 < i; i2++) {
                r14.ᲇᛸᛵᛶ(i2, fFloatValue);
            }
            obj2 = this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r14);
        }
        this.ᛵᛷᛶ = ᛳᲁᛲᲁ.ᛲᲀᛳᛶ(0.0f, 0.0f, obj2, 3);
    }

    @Override // yyds.ᛷᲇᛸᛸ
    public final Object getValue() {
        return this.ᛶᛲᲁᲀ.getValue();
    }

    public final String toString() {
        return "current value: " + this.ᛶᛲᲁᲀ.getValue() + ", target: " + this.ᛲᛲᛸᲈ.getValue() + ", spec: " + ᲈᛵᲇᛶ();
    }

    public final void ᛴᛱᛲᛵ(Object obj, Object obj2, ᛷᛳᲇᲁ r4) {
        this.ᛲᛲᛸᲈ.setValue(obj2);
        this.ᲁᲈᲁᛶ.setValue(r4);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛶᛴᛵᲁ().ᛸᛲᛵᲁ, obj) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛶᛴᛵᲁ().ᲇᛲᛲᛳ, obj2)) {
            return;
        }
        ᲇᛸᛵᛶ(obj, false);
    }

    public final ᲈᛸᛵᲈ ᛶᛴᛵᲁ() {
        return (ᲈᛸᛵᲈ) this.ᛸᛳᛱᛷ.getValue();
    }

    public final void ᲇᛲᛲᛳ() {
        if (this.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ() == -1.0f) {
            this.ᲇᲈᛱᛵ = true;
            boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛶᛴᛵᲁ().ᲇᛲᛲᛳ, ᛶᛴᛵᲁ().ᛸᛲᛵᲁ);
            ᛳᛷᲀᛴ r1 = this.ᛶᛲᲁᲀ;
            if (z) {
                r1.setValue(ᛶᛴᛵᲁ().ᲇᛲᛲᛳ);
            } else {
                r1.setValue(ᛶᛴᛵᲁ().ᲈᛵᲇᛶ(0L));
                this.ᲁᛱᲇᛳ = ᛶᛴᛵᲁ().ᲇᛲᛲᛳ(0L);
            }
        }
    }

    public final void ᲇᛸᛵᛶ(Object obj, boolean z) {
        ᲀᛳᛶᲁ r0 = this.ᛸᛳᛶᲁ;
        ᛳᛷᲀᛴ r1 = r0.ᲁᲈᲁᛶ;
        ᛳᛷᲀᛴ r2 = this.ᛲᛲᛸᲈ;
        boolean z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(null, r2.getValue());
        ᲁᛶᛴᲀ r4 = this.ᛲᛴᲁᛷ;
        ᛳᛷᲀᛴ r5 = this.ᛸᛳᛱᛷ;
        ᲀᛶᛵᲈ r8 = this.ᛴᛱᛲᛵ;
        if (z2) {
            r5.setValue(new ᲈᛸᛵᲈ(this.ᛵᛷᛶ, r8, obj, obj, this.ᲁᛱᲇᛳ.ᲇᛲᛲᛳ()));
            this.ᲁᲈᛳᛸ = true;
            r4.ᲁᲈᲁᛶ(ᛶᛴᛵᲁ().ᛶᛴᛵᲁ());
            return;
        }
        ᛷᛳᲇᲁ r13 = (!z || this.ᲇᲈᛱᛵ || (ᲈᛵᲇᛶ() instanceof ᛷᲁᲇᛷ)) ? ᲈᛵᲇᛶ() : this.ᛵᛷᛶ;
        r5.setValue(new ᲈᛸᛵᲈ(r0.ᲇᛸᛵᛶ() <= 0 ? r13 : new ᛷᛵᛷᛵ(r0.ᲇᛸᛵᛶ(), r13), r8, obj, r2.getValue(), this.ᲁᛱᲇᛳ));
        r4.ᲁᲈᲁᛶ(ᛶᛴᛵᲁ().ᛶᛴᛵᲁ());
        this.ᲁᲈᛳᛸ = false;
        r1.setValue(Boolean.TRUE);
        if (r0.ᛲᛲᛸᲈ()) {
            ᛱᲀᲀᲈ r12 = r0.ᛸᛳᛱᛷ;
            int size = r12.size();
            for (int i = 0; i < size; i++) {
                ᲈᲈᲁᛲ r3 = (ᲈᲈᲁᛲ) r12.get(i);
                r3.ᛲᛴᲁᛷ.ᛲᛲᛸᲈ();
                r3.ᲇᛲᛲᛳ();
            }
            r1.setValue(Boolean.FALSE);
        }
    }

    public final ᛷᛳᲇᲁ ᲈᛵᲇᛶ() {
        return (ᛷᛳᲇᲁ) this.ᲁᲈᲁᛶ.getValue();
    }
}
