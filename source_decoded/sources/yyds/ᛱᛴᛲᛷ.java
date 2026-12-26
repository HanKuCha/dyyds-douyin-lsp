package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛴᛲᛷ {
    public final boolean ᛶᛴᛵᲁ;
    public final int ᲈᛵᲇᛶ;

    public ᛱᛴᛲᛷ(int i, boolean z) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛴᛲᛷ)) {
            return false;
        }
        ᛱᛴᛲᛷ r5 = (ᛱᛴᛲᛷ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᲈᛵᲇᛶ) + (Boolean.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.ᛶᛴᛵᲁ + ", emojiSupportMatch=" + ((Object) ᛲᛴᛲᲇ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ)) + ')';
    }
}
