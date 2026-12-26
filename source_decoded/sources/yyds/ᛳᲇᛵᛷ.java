package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛵᛷ {
    public final int ᛶᛴᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛳᲇᛵᛷ(int i, int i2, boolean z) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᲇᛵᛷ)) {
            return false;
        }
        ᛳᲇᛵᛷ r3 = (ᛳᲇᛵᛷ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, Integer.hashCode(this.ᛶᛴᛵᲁ) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuxiliaryAlphaInfo(primaryItemId=");
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛶᛴᛵᲁ, -1417142183923712L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -1417206608433152L);
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}
