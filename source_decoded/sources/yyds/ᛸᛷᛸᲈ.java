package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᛸᲈ implements Cloneable {
    public final boolean equals(Object obj) {
        return (obj instanceof ᛸᛷᛸᲈ) && ᲈᛵᲇᛶ(obj);
    }

    public final int hashCode() {
        return ᲈᛴᛳ.ᛶᛴᛵᲁ.hashCode();
    }

    /* JADX INFO: renamed from: ᛶᛴᛵᲁ, reason: merged with bridge method [inline-methods] */
    public final ᛸᛷᛸᲈ clone() {
        try {
            return (ᛸᛷᛸᲈ) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final boolean ᲈᛵᲇᛶ(Object obj) {
        return obj instanceof ᛸᛷᛸᲈ;
    }
}
