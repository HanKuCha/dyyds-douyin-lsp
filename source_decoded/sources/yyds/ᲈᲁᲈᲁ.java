package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᲈᲁ {
    public final int ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    static {
        new ᲈᲁᲈᲁ(0, 0, 0, 0);
    }

    public ᲈᲁᲈᲁ(int i, int i2, int i3, int i4) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = i3;
        this.ᛸᛲᛵᲁ = i4;
        if (i > i3) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i3, "Left must be less than or equal to right, left: ", ", right: "));
            throw null;
        }
        if (i2 <= i4) {
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i2, i4, "top must be less than or equal to bottom, top: ", ", bottom: "));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ᲈᲁᲈᲁ.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        ᲈᲁᲈᲁ r5 = (ᲈᲁᲈᲁ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        return (((((this.ᛶᛴᛵᲁ * 31) + this.ᲈᛵᲇᛶ) * 31) + this.ᲇᛲᛲᛳ) * 31) + this.ᛸᛲᛵᲁ;
    }

    public final String toString() {
        return ᲈᲁᲈᲁ.class.getSimpleName() + " { [" + this.ᛶᛴᛵᲁ + ',' + this.ᲈᛵᲇᛶ + ',' + this.ᲇᛲᛲᛳ + ',' + this.ᛸᛲᛵᲁ + "] }";
    }
}
