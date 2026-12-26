package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛲᛴᛶ implements ᛳᛳᛶᛸ {
    public final long ᛴᛱᛲᛵ;

    public ᛲᛲᛴᛶ(long j) {
        this.ᛴᛱᛲᛵ = j;
        if (j != 16) {
            return;
        }
        ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᛲᛴᛶ)) {
            return false;
        }
        long j = ((ᛲᛲᛴᛶ) obj).ᛴᛱᛲᛵ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, j);
    }

    public final int hashCode() {
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return Long.hashCode(this.ᛴᛱᛲᛵ);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᛴᛱᛲᛵ)) + ')';
    }

    @Override // yyds.ᛳᛳᛶᛸ
    public final long ᛸᛲᛵᲁ() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛳᛳᛶᛸ
    public final ᛵᛶᲈᛱ ᛸᛳᛱᛷ() {
        return null;
    }

    @Override // yyds.ᛳᛳᛶᛸ
    public final float ᲀᛵᛵᲁ() {
        return ᲀᛷᛳᲇ.ᲇᛲᛲᛳ(this.ᛴᛱᛲᛵ);
    }
}
