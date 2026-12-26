package yyds;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲇᛳᲈ implements AutoCloseable {
    public final ᛶᲁᲁᲁ ᛴᛱᛲᛵ;

    public ᛶᲇᛳᲈ(ᛶᲁᲁᲁ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.ᛴᛱᛲᛵ.close();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ᛷᛱᲁᛵ ᲈᛵᲇᛶ(String str) {
        int i;
        ᛶᲁᲁᲁ r13 = this.ᛴᛱᛲᛵ;
        ᛶᲀᲇᛶ r1 = null;
        if (!r13.isOpen()) {
            ᛶᛱᛱᛸ.ᛵᲇᛴᲇ(21, "connection is closed");
            throw null;
        }
        String upperCase = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString().toUpperCase(Locale.ROOT);
        int i2 = 2;
        int length = upperCase.length() - 2;
        if (length < 0) {
            i = -1;
            break;
        }
        i = 0;
        loop0: while (true) {
            if (i < length) {
                char cCharAt = upperCase.charAt(i);
                if (ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt != '/') {
                            break;
                        }
                        int i3 = i + 1;
                        if (upperCase.charAt(i3) != '*') {
                            break;
                        }
                        while (true) {
                            i3 = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(upperCase, '*', i3 + 1, 4);
                            if (i3 >= 0) {
                                int i4 = i3 + 1;
                                if (i4 >= length || upperCase.charAt(i4) == '/') {
                                    i = i3 + 2;
                                }
                            }
                        }
                    } else {
                        if (upperCase.charAt(i + 1) != '-') {
                            break;
                        }
                        i = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(upperCase, '\n', i + 2, 4);
                        if (i < 0) {
                        }
                    }
                }
                i++;
            }
            i = -1;
            break;
        }
        String strSubstring = (i < 0 || i > upperCase.length()) ? null : upperCase.substring(i, Math.min(i + 3, upperCase.length()));
        if (strSubstring == null) {
            return new ᛵᛷᲀᛸ(r13, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    i2 = 0;
                } else if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "EXCLUSIVE", false)) {
                    i2 = !ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, "IMMEDIATE", false) ? 5 : 4;
                } else {
                    i2 = 3;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                break;
            case 81327:
                if (!strSubstring.equals("ROL") || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(upperCase, " TO ", false)) {
                    i2 = 0;
                }
                break;
            default:
                i2 = 0;
                break;
        }
        if (i2 != 0) {
            return new ᲈᛵᛶᛲ(r13, str, i2);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            int i5 = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(lowerCase, "journal_mode", 0, false, 6);
            if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(i5 == -1 ? "" : lowerCase.substring(12 + i5, lowerCase.length()), "=", false)) {
                r1 = ᛶᲀᲇᛶ.ᲇᲀᛴᛸ;
            }
        }
        if (r1 != null) {
            return new ᛵᛷᲀᛸ(r13, str, new ᲈᲀᛸᛴ(r13, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new ᛵᛷᲀᛸ(r13, str) : new ᲈᲀᛸᛴ(r13, str);
    }
}
