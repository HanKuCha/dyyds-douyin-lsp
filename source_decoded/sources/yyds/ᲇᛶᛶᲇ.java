package yyds;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛶᲇ extends ᛸᛶᲁᛲ {
    public final Pattern ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;
    public final String ᲁᲈᲁᛶ;

    public ᲇᛶᛶᲇ(CharSequence charSequence) {
        String string = charSequence.toString();
        int iIndexOf = string.indexOf(47);
        int iLastIndexOf = string.lastIndexOf(47);
        String strSubstring = string.substring(iIndexOf + 1, iLastIndexOf);
        this.ᛴᛱᛲᛵ = strSubstring;
        int i = iLastIndexOf + 1;
        String strSubstring2 = string.length() > i ? string.substring(i) : "";
        this.ᲁᲈᲁᛶ = strSubstring2;
        this.ᛲᛲᛸᲈ = Pattern.compile(strSubstring, ᲁᛴᛸᛱ.ᛶᛴᛵᲁ(strSubstring2.toCharArray()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛶᛶᲇ)) {
            return false;
        }
        Pattern pattern = ((ᲇᛶᛶᲇ) obj).ᛲᛲᛸᲈ;
        Pattern pattern2 = this.ᛲᛲᛸᲈ;
        return pattern2 == null ? pattern == null : pattern2.equals(pattern);
    }

    public final String toString() {
        String str = this.ᛴᛱᛲᛵ;
        if (str.startsWith("/")) {
            return str;
        }
        return "/" + str + "/" + this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᲇᛶᛶᲇ ᛲᛲᛸᲈ() {
        return this;
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final Class ᲀᛵᛵᲁ(ᲈᛱᛶ r1) {
        return Void.TYPE;
    }

    public ᲇᛶᛶᲇ(Pattern pattern) {
        this.ᛴᛱᛲᛵ = pattern.pattern();
        this.ᛲᛲᛸᲈ = pattern;
        int iFlags = pattern.flags();
        StringBuilder sb = new StringBuilder();
        for (int i : ᲁᛸᛵᛴ.ᛳᲈᲁᛲ(7)) {
            short s = ᲁᛴᛸᛱ.ᛸᛲᛵᲁ(i);
            if ((s & iFlags) == s) {
                sb.append(ᲁᛴᛸᛱ.ᲇᛸᛵᛶ(i));
            }
        }
        this.ᲁᲈᲁᛶ = sb.toString();
    }
}
