package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᲀᛲ {
    public int ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛳᛲᲀᛲ(int i, boolean z) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛲᲀᛲ)) {
            return false;
        }
        ᛳᛲᲀᛲ r5 = (ᛳᛲᲀᛲ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲈᛵᲇᛶ) + (Integer.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigationBarState(requestedColor=");
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛶᛴᛵᲁ, -606445631967232L);
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}
