package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᲁᲁ implements ᛵᛳᛸᲀ {
    public final short ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲀᲈᲁᲁ(int i) {
        this.ᲈᛵᲇᛶ = i;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return ᲀᲈᲁᲁ.class.equals(obj != null ? obj.getClass() : null) && this.ᲈᛵᲇᛶ == ((ᲀᲈᲁᲁ) obj).ᲈᛵᲇᛶ;
        }
        return true;
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ;
    }

    public final String toString() {
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder("AndroidPointerIcon(type="), this.ᲈᛵᲇᛶ, ')');
    }
}
