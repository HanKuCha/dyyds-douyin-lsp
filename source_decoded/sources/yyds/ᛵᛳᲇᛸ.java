package yyds;

import java.io.StringWriter;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᲇᛸ extends ᛸᛶᲁᛲ {
    public final boolean ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;

    public ᛵᛳᲇᛸ(CharSequence charSequence, boolean z) {
        this.ᛲᛲᛸᲈ = true;
        if (!z || charSequence.length() <= 1) {
            this.ᛴᛱᛲᛵ = charSequence.toString();
            return;
        }
        char cCharAt = charSequence.charAt(0);
        char cCharAt2 = charSequence.charAt(charSequence.length() - 1);
        if (cCharAt == '\'' && cCharAt2 == '\'') {
            charSequence = charSequence.subSequence(1, charSequence.length() - 1);
        } else if (cCharAt == '\"' && cCharAt2 == '\"') {
            charSequence = charSequence.subSequence(1, charSequence.length() - 1);
            this.ᛲᛲᛸᲈ = false;
        }
        this.ᛴᛱᛲᛵ = ᛵᛳᲁᲈ.ᛱᛸᛷᛸ(charSequence.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛳᲇᛸ) && !(obj instanceof ᲀᛷᛱᛸ)) {
            return false;
        }
        ᛵᛳᲇᛸ r4 = ((ᛸᛶᲁᛲ) obj).ᲁᲈᲁᛶ();
        String str = this.ᛴᛱᛲᛵ;
        return str == null ? r4.ᛴᛱᛲᛵ == null : str.equals(r4.ᛴᛱᛲᛵ);
    }

    public final String toString() {
        String string;
        String str = this.ᛲᛲᛸᲈ ? "'" : "\"";
        String str2 = this.ᛴᛱᛲᛵ;
        if (str2 == null) {
            string = null;
        } else {
            int length = str2.length();
            StringWriter stringWriter = new StringWriter(length << 1);
            for (int i = 0; i < length; i++) {
                char cCharAt = str2.charAt(i);
                if (cCharAt > 4095) {
                    stringWriter.write("\\u" + Integer.toHexString(cCharAt).toUpperCase());
                } else if (cCharAt > 255) {
                    stringWriter.write("\\u0" + Integer.toHexString(cCharAt).toUpperCase());
                } else if (cCharAt > 127) {
                    stringWriter.write("\\u00" + Integer.toHexString(cCharAt).toUpperCase());
                } else if (cCharAt < ' ') {
                    switch (cCharAt) {
                        case '\b':
                            stringWriter.write(92);
                            stringWriter.write(98);
                            break;
                        case '\t':
                            stringWriter.write(92);
                            stringWriter.write(116);
                            break;
                        case '\n':
                            stringWriter.write(92);
                            stringWriter.write(110);
                            break;
                        case 11:
                        default:
                            if (cCharAt > 15) {
                                stringWriter.write("\\u00" + Integer.toHexString(cCharAt).toUpperCase());
                            } else {
                                stringWriter.write("\\u000" + Integer.toHexString(cCharAt).toUpperCase());
                            }
                            break;
                        case '\f':
                            stringWriter.write(92);
                            stringWriter.write(102);
                            break;
                        case '\r':
                            stringWriter.write(92);
                            stringWriter.write(114);
                            break;
                    }
                } else if (cCharAt == '\"') {
                    stringWriter.write(92);
                    stringWriter.write(34);
                } else if (cCharAt == '\'') {
                    stringWriter.write(92);
                    stringWriter.write(39);
                } else if (cCharAt == '/') {
                    stringWriter.write(92);
                    stringWriter.write(47);
                } else if (cCharAt != '\\') {
                    stringWriter.write(cCharAt);
                } else {
                    stringWriter.write(92);
                    stringWriter.write(92);
                }
            }
            string = stringWriter.toString();
        }
        return ᲁᛸᛵᛴ.ᛴᛱᛲᛵ(str, string, str);
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᲀᛷᛱᛸ ᛸᛲᛵᲁ() {
        try {
            return new ᲀᛷᛱᛸ(new BigDecimal(this.ᛴᛱᛲᛵ));
        } catch (NumberFormatException unused) {
            return ᲀᛷᛱᛸ.ᛲᛲᛸᲈ;
        }
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final Class ᲀᛵᛵᲁ(ᲈᛱᛶ r1) {
        return String.class;
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᛵᛳᲇᛸ ᲁᲈᲁᛶ() {
        return this;
    }
}
