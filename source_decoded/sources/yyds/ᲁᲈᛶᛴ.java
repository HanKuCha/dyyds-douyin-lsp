package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲈᛶᛴ implements ᛸᛵᲈᲇ {
    public final String ᛶᛴᛵᲁ;
    public final ᛳᛷᲀᛴ ᲈᛵᲇᛶ;

    public ᲁᲈᛶᛴ(ᛵᲀᛶᛸ r1, String str) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(r1);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ᲁᲈᛶᛴ) {
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᛸᛵᛶ(), ((ᲁᲈᛶᛴ) obj).ᲇᛸᛵᛶ());
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.ᛶᛴᛵᲁ);
        sb.append("(left=");
        sb.append(ᲇᛸᛵᛶ().ᛶᛴᛵᲁ);
        sb.append(", top=");
        sb.append(ᲇᛸᛵᛶ().ᲈᛵᲇᛶ);
        sb.append(", right=");
        sb.append(ᲇᛸᛵᛶ().ᲇᛲᛲᛳ);
        sb.append(", bottom=");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, ᲇᛸᛵᛶ().ᛸᛲᛵᲁ, ')');
    }

    public final void ᛴᛱᛲᛵ(ᛵᲀᛶᛸ r1) {
        this.ᲈᛵᲇᛶ.setValue(r1);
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

    public final ᛵᲀᛶᛸ ᲇᛸᛵᛶ() {
        return (ᛵᲀᛶᛸ) this.ᲈᛵᲇᛶ.getValue();
    }

    @Override // yyds.ᛸᛵᲈᲇ
    public final int ᲈᛵᲇᛶ(ᛵᲇᛳᲀ r1) {
        return ᲇᛸᛵᛶ().ᲈᛵᲇᛶ;
    }
}
