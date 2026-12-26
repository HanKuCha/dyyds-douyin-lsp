package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᲇᲈ extends Number {
    public final String ᛴᛱᛲᛵ;

    public ᛸᛲᲇᲈ(String str) {
        this.ᛴᛱᛲᛵ = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.ᛴᛱᛲᛵ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛸᛲᲇᲈ) {
            return this.ᛴᛱᛲᛵ.equals(((ᛸᛲᲇᲈ) obj).ᛴᛱᛲᛵ);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.ᛴᛱᛲᛵ;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return ᛳᛲᛵᲁ.ᛸᛴᲈᛳ(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.ᛴᛱᛲᛵ;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return ᛳᛲᛵᲁ.ᛸᛴᲈᛳ(str).longValue();
        }
    }

    public final String toString() {
        return this.ᛴᛱᛲᛵ;
    }
}
