package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᲁᛳ extends ᛸᲁᲇᛱ {
    public final ᛸᲁᲇᛱ ᛲᛲᛸᲈ;
    public final int ᲁᲈᲁᛶ;

    public ᛷᲀᲁᛳ(ᛸᲁᲇᛱ r1, int i) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛷᲀᲁᛳ)) {
            return false;
        }
        ᛷᲀᲁᛳ r3 = (ᛷᲀᲁᛳ) obj;
        return r3.ᛲᛲᛸᲈ.equals(this.ᛲᛲᛸᲈ) && r3.ᲁᲈᲁᛶ == this.ᲁᲈᲁᛶ;
    }

    public final int hashCode() {
        return this.ᛲᛲᛸᲈ.hashCode() + (this.ᲁᲈᲁᛶ * 31);
    }
}
