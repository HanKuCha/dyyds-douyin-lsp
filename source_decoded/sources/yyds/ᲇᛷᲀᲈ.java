package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᲀᲈ implements CharSequence {
    public String ᛲᛲᛸᲈ;
    public char[] ᛴᛱᛲᛵ;

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.ᛴᛱᛲᛵ[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.ᛴᛱᛲᛵ.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new String(this.ᛴᛱᛲᛵ, i, i2 - i);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.ᛲᛲᛸᲈ;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.ᛴᛱᛲᛵ);
        this.ᛲᛲᛸᲈ = str2;
        return str2;
    }
}
