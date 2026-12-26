package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛶᛷᲇ implements ᛸᛵᲈᲇ {
    public final ᛶᛶᲁᛲ ᛶᛴᛵᲁ;
    public final ᛸᛵᲈᲇ ᲈᛵᲇᛶ;

    public ᛶᛶᛷᲇ(ᛶᛶᲁᛲ r1, ᛸᛵᲈᲇ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛶᛷᲇ)) {
            return false;
        }
        ᛶᛶᛷᲇ r3 = (ᛶᛶᛷᲇ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛶᛴᛵᲁ, this.ᛶᛴᛵᲁ) && r3.ᲈᛵᲇᛶ.equals(this.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.ᛶᛴᛵᲁ + " - " + this.ᲈᛵᲇᛶ + ')';
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᛶᛴᛵᲁ(ᛵᲇᛳᲀ r2, ᲀᲈᲈᲁ r3) {
        int i = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r2, r3) - this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(r2, r3);
        if (i < 0) {
            return 0;
        }
        return i;
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᛸᛲᛵᲁ(ᛵᲇᛳᲀ r2) {
        int i = this.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(r2) - this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ(r2);
        if (i < 0) {
            return 0;
        }
        return i;
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᲇᛲᛲᛳ(ᛵᲇᛳᲀ r2, ᲀᲈᲈᲁ r3) {
        int i = this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(r2, r3) - this.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(r2, r3);
        if (i < 0) {
            return 0;
        }
        return i;
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᲈᛵᲇᛶ(ᛵᲇᛳᲀ r2) {
        int i = this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r2) - this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(r2);
        if (i < 0) {
            return 0;
        }
        return i;
    }
}
