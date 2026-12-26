package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᛸᛶ implements ᛸᛵᲈᲇ {
    public final short ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;
    public final ᛳᛷᲀᛴ ᲇᛲᛲᛳ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(ᛱᛵᲁᲇ.ᲇᛸᛵᛶ);
    public final ᛳᛷᲀᛴ ᛸᛲᛵᲁ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.TRUE);

    /* JADX WARN: Multi-variable type inference failed */
    public ᛱᲇᛸᛶ(int i, String str) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛱᲇᛸᛶ) {
            return this.ᛶᛴᛵᲁ == ((ᛱᲇᛸᛶ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.ᲈᛵᲇᛶ);
        sb.append('(');
        sb.append(ᲇᛸᛵᛶ().ᛶᛴᛵᲁ);
        sb.append(", ");
        sb.append(ᲇᛸᛵᛶ().ᲈᛵᲇᛶ);
        sb.append(", ");
        sb.append(ᲇᛸᛵᛶ().ᲇᛲᛲᛳ);
        sb.append(", ");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, ᲇᛸᛵᛶ().ᛸᛲᛵᲁ, ')');
    }

    public final void ᛲᛲᛸᲈ(ᲀᲇᲈᲇ r3, int i) {
        short s = this.ᛶᛴᛵᲁ;
        if (i == 0 || (i & s) != 0) {
            this.ᲇᛲᛲᛳ.setValue(r3.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(s));
            ᛴᛱᛲᛵ(r3.ᛶᛴᛵᲁ.ᛵᛷᛶ(s));
        }
    }

    public final void ᛴᛱᛲᛵ(boolean z) {
        this.ᛸᛲᛵᲁ.setValue(Boolean.valueOf(z));
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᛶᛴᛵᲁ(ᛵᲇᛳᲀ r1, ᲀᲈᲈᲁ r2) {
        return ᲇᛸᛵᛶ().ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᛸᛲᛵᲁ(ᛵᲇᛳᲀ r1) {
        return ᲇᛸᛵᛶ().ᛸᛲᛵᲁ;
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᲇᛲᛲᛳ(ᛵᲇᛳᲀ r1, ᲀᲈᲈᲁ r2) {
        return ᲇᛸᛵᛶ().ᲇᛲᛲᛳ;
    }

    public final ᛱᛵᲁᲇ ᲇᛸᛵᛶ() {
        return (ᛱᛵᲁᲇ) this.ᲇᛲᛲᛳ.getValue();
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᲈᛵᲇᛶ(ᛵᲇᛳᲀ r1) {
        return ᲇᛸᛵᛶ().ᲈᛵᲇᛶ;
    }
}
