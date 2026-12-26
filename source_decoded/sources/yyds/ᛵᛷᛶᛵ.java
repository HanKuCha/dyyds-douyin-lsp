package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᛶᛵ extends ᛵᲇᛷᲀ {
    public final void ᛶᛲᲁᲀ(ᲈᲇᛱᛵ r2) {
        ᲈᲇᛱᛵ r1 = this.ᲁᲈᲁᛶ;
        r1.ᛷᲈᛸᲀ.add(r2);
        r2.ᲁᲈᛳᛸ.add(r1);
    }

    @Override // yyds.ᛸᲈᛵᛷ
    public final void ᛶᛴᛵᲁ(ᛸᲈᛵᛷ r3) {
        ᲈᲇᛱᛵ r4 = this.ᲁᲈᲁᛶ;
        if (!r4.ᲇᛲᛲᛳ || r4.ᲀᛵᛵᲁ) {
            return;
        }
        r4.ᛸᛲᛵᲁ((int) ((((ᲈᲇᛱᛵ) r4.ᲁᲈᛳᛸ.get(0)).ᛲᛲᛸᲈ * ((ᛷᛲᛷᛸ) this.ᲈᛵᲇᛶ).ᛸᛸᛶᲈ) + 0.5f));
    }

    @Override // yyds.ᛵᲇᛷᲀ
    public final void ᛸᛲᛵᲁ() {
        ᛷᛶᲈᛲ r0 = this.ᲈᛵᲇᛶ;
        ᛷᛲᛷᛸ r1 = (ᛷᛲᛷᛸ) r0;
        int i = r1.ᛲᛸᛱᛷ;
        int i2 = r1.ᛲᛶᲀᲀ;
        int i3 = r1.ᛷᛵᲈᛱ;
        ᲈᲇᛱᛵ r5 = this.ᲁᲈᲁᛶ;
        if (i3 == 1) {
            if (i != -1) {
                r5.ᲁᲈᛳᛸ.add(r0.ᛸᛲᲁᲀ.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ);
                this.ᲈᛵᲇᛶ.ᛸᛲᲁᲀ.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ.ᛷᲈᛸᲀ.add(r5);
                r5.ᛴᛱᛲᛵ = i;
            } else if (i2 != -1) {
                r5.ᲁᲈᛳᛸ.add(r0.ᛸᛲᲁᲀ.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ);
                this.ᲈᛵᲇᛶ.ᛸᛲᲁᲀ.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ.add(r5);
                r5.ᛴᛱᛲᛵ = -i2;
            } else {
                r5.ᲈᛵᲇᛶ = true;
                r5.ᲁᲈᛳᛸ.add(r0.ᛸᛲᲁᲀ.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ);
                this.ᲈᛵᲇᛶ.ᛸᛲᲁᲀ.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ.add(r5);
            }
            ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ);
            ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ);
            return;
        }
        if (i != -1) {
            r5.ᲁᲈᛳᛸ.add(r0.ᛸᛲᲁᲀ.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ);
            this.ᲈᛵᲇᛶ.ᛸᛲᲁᲀ.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ.ᛷᲈᛸᲀ.add(r5);
            r5.ᛴᛱᛲᛵ = i;
        } else if (i2 != -1) {
            r5.ᲁᲈᛳᛸ.add(r0.ᛸᛲᲁᲀ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ);
            this.ᲈᛵᲇᛶ.ᛸᛲᲁᲀ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ.add(r5);
            r5.ᛴᛱᛲᛵ = -i2;
        } else {
            r5.ᲈᛵᲇᛶ = true;
            r5.ᲁᲈᛳᛸ.add(r0.ᛸᛲᲁᲀ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ);
            this.ᲈᛵᲇᛶ.ᛸᛲᲁᲀ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ.add(r5);
        }
        ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ);
        ᛶᛲᲁᲀ(this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ);
    }
}
