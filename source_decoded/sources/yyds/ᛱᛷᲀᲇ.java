package yyds;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᲀᲇ {
    public final String ᛶᛴᛵᲁ;
    public final String[] ᲈᛵᲇᛶ;
    public static final ᛵᛶᛱᛱ ᲇᛲᛲᛳ = new ᛵᛶᛱᛱ("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final ᛵᛶᛱᛱ ᛸᛲᛵᲁ = new ᛵᛶᛱᛱ(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public ᛱᛷᲀᲇ(String[] strArr, String str) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = strArr;
    }

    public static Charset ᛶᛴᛵᲁ(ᛱᛷᲀᲇ r5) {
        String str;
        String[] strArr = r5.ᲈᛵᲇᛶ;
        int i = 0;
        int i2 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(0, strArr.length - 1, 2);
        if (i2 < 0) {
            str = null;
            break;
        }
        while (true) {
            if (!ᲇᛱᛴᛱ.ᛷᲀᛴᛱ(strArr[i], "charset")) {
                if (i == i2) {
                    str = null;
                    break;
                }
                i += 2;
            } else {
                str = strArr[i + 1];
                break;
            }
        }
        if (str == null) {
            return null;
        }
        try {
            return Charset.forName(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᛱᛷᲀᲇ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᛱᛷᲀᲇ) obj).ᛶᛴᛵᲁ, this.ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return this.ᛶᛴᛵᲁ;
    }
}
