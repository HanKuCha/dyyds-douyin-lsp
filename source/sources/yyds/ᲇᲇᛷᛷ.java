package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᲇᛷᛷ {
    public final String ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public ᲇᲇᛷᛷ(String str, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-819604858867712L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᲇᛷᛷ)) {
            return false;
        }
        ᲇᲇᛷᛷ r3 = (ᲇᲇᛷᛷ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-819656398475264L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -819746592788480L);
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}
