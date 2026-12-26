package yyds;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᲈᛴ {
    public final Matcher ᛶᛴᛵᲁ;
    public ᛱᛳᛷᛱ ᛸᛲᛵᲁ;
    public final ᛲᛴᛸᛴ ᲇᛲᛲᛳ = new ᛲᛴᛸᛴ(this, 0);
    public final CharSequence ᲈᛵᲇᛶ;

    public ᲀᲈᲈᛴ(Matcher matcher, CharSequence charSequence) {
        this.ᛶᛴᛵᲁ = matcher;
        this.ᲈᛵᲇᛶ = charSequence;
    }

    public final List ᛶᛴᛵᲁ() {
        ᛱᛳᛷᛱ r0 = this.ᛸᛲᛵᲁ;
        if (r0 != null) {
            return r0;
        }
        ᛱᛳᛷᛱ r1 = new ᛱᛳᛷᛱ(this, (byte) 0);
        this.ᛸᛲᛵᲁ = r1;
        return r1;
    }

    public final ᲁᛴᛲᲇ ᲈᛵᲇᛶ() {
        Matcher matcher = this.ᛶᛴᛵᲁ;
        return ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(matcher.start(), matcher.end());
    }
}
