package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲇᛸ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ, ᲇᛲᛳᛷ {
    public ᲀᛸᲁᛱ ᲈᛶᛱᛳ;

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.ᲈᛶᛱᛳ + ')';
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final boolean ᛴᛱᛲᛵ() {
        return false;
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final void ᛶᲈᛸ(ᛳᛷᛴᛱ r5) {
        ᛸᛴᲇᲈ r4;
        boolean z;
        ᛴᛶᛴᲀ r0 = ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(this, 2);
        if (r0.ᛷᲀᛴᛱ) {
            r4 = r0.ᛵᛸᛵᛴ;
            z = r0.ᲁᛱᲀᲈ;
        } else {
            ᛱᲇᛶᛲ r1 = ᛶᛵᲈ.ᲈᛵᲇᛶ;
            if (r1 == null) {
                ᛶᛵᲈ.ᲈᛵᲇᛶ = new ᛱᲇᛶᛲ();
            } else {
                r1.ᛶᛴᛵᲁ();
            }
            ᛱᲇᛶᛲ r2 = ᛶᛵᲈ.ᲈᛵᲇᛶ;
            r2.ᲁᛵᲀᛵ = r0.ᲁᛵᲀᛵ.ᲁᛵᛵᛶ;
            r2.ᛸᛳᛶᲁ = ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(r0.ᲁᲈᲁᛶ);
            ᛷᛳᲇᛲ r3 = ᛸᲁᛴᛵ.ᲁᛱᲇᛳ();
            ᲀᛸᲁᛱ r6 = r3 != null ? r3.ᲇᛸᛵᛶ() : null;
            ᛷᛳᲇᛲ r7 = ᛸᲁᛴᛵ.ᛶᛱᛳᛸ(r3);
            try {
                this.ᲈᛶᛱᛳ.ᲁᲈᲁᛶ(r2);
                ᛸᲁᛴᛵ.ᛶᲈᛸ(r3, r7, r6);
                r4 = r2.ᲇᲈᛱᛵ;
                z = r2.ᛵᛷᛶ;
            } catch (Throwable th) {
                ᛸᲁᛴᛵ.ᛶᲈᛸ(r3, r7, r6);
                throw th;
            }
        }
        if (z) {
            ᛸᛷᲀᲈ.ᲈᛵᲇᛶ(r5, r4);
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final boolean ᛸᲀᲇᛲ() {
        return false;
    }

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r3, ᛲᲈᲀᲇ r4, long j) {
        ᛳᛱ r5 = r4.ᲇᛸᛵᛶ(j);
        return r3.ᲀᛱᛶ(r5.ᛴᛱᛲᛵ, r5.ᛲᛲᛸᲈ, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᛳᛱᛴᛱ(r5, this, (byte) 2));
    }
}
