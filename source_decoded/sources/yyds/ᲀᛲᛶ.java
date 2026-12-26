package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛲᛶ extends ᲈᛴᛴ {
    public final Throwable ᛶᛴᛵᲁ;

    public ᲀᛲᛶ(Throwable th) {
        this.ᛶᛴᛵᲁ = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᲀᛲᛶ) {
            return this.ᛶᛴᛵᲁ.equals(((ᲀᛲᛶ) obj).ᛶᛴᛵᲁ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    @Override // yyds.ᲈᛴᛴ
    public final String toString() {
        return "Closed(" + this.ᛶᛴᛵᲁ + ')';
    }
}
