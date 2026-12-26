package yyds;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᛸᲀᲀ extends ᛵᛴᲇ implements ᲀᛸᲁᛱ {
    public static final ᲇᛸᲀᲀ ᛶᛲᲁᲀ = new ᲇᛸᲀᲀ(1, ᲀᲈᲈᛴ.class, "next", "next()Lkotlin/text/MatchResult;", 0);

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᲀᲈᲈᛴ r4 = (ᲀᲈᲈᛴ) obj;
        CharSequence charSequence = r4.ᲈᛵᲇᛶ;
        Matcher matcher = r4.ᛶᛴᛵᲁ;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        if (iEnd <= charSequence.length()) {
            return ᛶᛵᲈ.ᛷᲈᛸᲀ(matcher.pattern().matcher(charSequence), iEnd, charSequence);
        }
        return null;
    }
}
