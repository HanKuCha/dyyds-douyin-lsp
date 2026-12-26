package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛵᲈ extends ᛱᛸᛷᲁ {
    public static ᛴᲀᛵᲈ ᲁᲈᲁᛶ;

    public final boolean ᛶᛲᲁᲀ(int i) {
        String str = (String) this.ᛴᛱᛲᛵ;
        if (str == null) {
            str = null;
        }
        if (str.charAt(i) == '\n') {
            return false;
        }
        if (i != 0) {
            String str2 = (String) this.ᛴᛱᛲᛵ;
            if ((str2 != null ? str2 : null).charAt(i - 1) != '\n') {
                return false;
            }
        }
        return true;
    }

    @Override // yyds.ᛱᛸᛷᲁ
    public final int[] ᲀᛵᛵᲁ(int i) {
        String str = (String) this.ᛴᛱᛲᛵ;
        if (str == null) {
            str = null;
        }
        int length = str.length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0) {
            String str2 = (String) this.ᛴᛱᛲᛵ;
            if (str2 == null) {
                str2 = null;
            }
            if (str2.charAt(i - 1) != '\n' || ᲁᲈᛳᛸ(i)) {
                break;
            }
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && !ᛶᛲᲁᲀ(i2)) {
            i2--;
        }
        return ᲁᲈᲁᛶ(i2, i);
    }

    public final boolean ᲁᲈᛳᛸ(int i) {
        if (i <= 0) {
            return false;
        }
        String str = (String) this.ᛴᛱᛲᛵ;
        if (str == null) {
            str = null;
        }
        if (str.charAt(i - 1) == '\n') {
            return false;
        }
        String str2 = (String) this.ᛴᛱᛲᛵ;
        if (str2 == null) {
            str2 = null;
        }
        if (i == str2.length()) {
            return true;
        }
        String str3 = (String) this.ᛴᛱᛲᛵ;
        return (str3 != null ? str3 : null).charAt(i) == '\n';
    }

    @Override // yyds.ᛱᛸᛷᲁ
    public final int[] ᲇᛸᛵᛶ(int i) {
        String str = (String) this.ᛴᛱᛲᛵ;
        if (str == null) {
            str = null;
        }
        int length = str.length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length) {
            String str2 = (String) this.ᛴᛱᛲᛵ;
            if (str2 == null) {
                str2 = null;
            }
            if (str2.charAt(i) != '\n' || ᛶᛲᲁᲀ(i)) {
                break;
            }
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !ᲁᲈᛳᛸ(i2)) {
            i2++;
        }
        return ᲁᲈᲁᛶ(i, i2);
    }
}
