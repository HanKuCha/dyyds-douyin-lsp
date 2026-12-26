package yyds;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛱᛱ implements Serializable {
    public final Pattern ᛴᛱᛲᛵ;

    public ᛵᛶᛱᛱ(String str) {
        this.ᛴᛱᛲᛵ = Pattern.compile(str);
    }

    public static ᲀᲈᲈᛴ ᛶᛴᛵᲁ(ᛵᛶᛱᛱ r1, String str) {
        return ᛶᛵᲈ.ᛷᲈᛸᲀ(r1.ᛴᛱᛲᛵ.matcher(str), 0, str);
    }

    public final String toString() {
        return this.ᛴᛱᛲᛵ.toString();
    }

    public final boolean ᲇᛲᛲᛳ(CharSequence charSequence) {
        return this.ᛴᛱᛲᛵ.matcher(charSequence).matches();
    }

    public final ᲀᲈᲈᛴ ᲈᛵᲇᛶ(int i, String str) {
        Matcher matcherRegion = this.ᛴᛱᛲᛵ.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new ᲀᲈᲈᛴ(matcherRegion, str);
        }
        return null;
    }
}
