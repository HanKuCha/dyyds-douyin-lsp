package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᛶᛶ extends ᛸᛶᲁᛲ {
    public final Boolean ᛴᛱᛲᛵ;

    public ᛶᲈᛶᛶ(String str) {
        this.ᛴᛱᛲᛵ = Boolean.valueOf(Boolean.parseBoolean(str.toString()));
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛶᲈᛶᛶ) && this.ᛴᛱᛲᛵ.equals(((ᛶᲈᛶᛶ) obj).ᛴᛱᛲᛵ);
        }
        return true;
    }

    public final String toString() {
        return this.ᛴᛱᛲᛵ.toString();
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᛶᲈᛶᛶ ᛶᛴᛵᲁ() {
        return this;
    }
}
