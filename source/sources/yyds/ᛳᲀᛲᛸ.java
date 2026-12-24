package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᲀᛲᛸ {
    public static final ᛳᲀᛲᛸ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-437563222921216L);
        ᛶᛴᛵᲁ = new ᛳᲀᛲᛸ();
    }

    public static byte[] ᛶᛴᛵᲁ(ᛴᛲᲀᲈ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-434200263528448L);
        String str = ᲈᛵᲇᛶ(r3);
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-434238918234112L));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-434466551500800L));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-434629760258048L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, str, -434917523066880L);
        byte[] bytes = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-435029192216576L, sb).getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-435115091562496L);
        if (bytes.length <= 61440) {
            return bytes;
        }
        return null;
    }

    public static String ᲇᛲᛲᛳ(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\t') {
                sb.append('\t');
            } else if (cCharAt == '\n') {
                sb.append('\n');
            } else if (cCharAt == '\"') {
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-437503093379072L));
            } else if (cCharAt == '<') {
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-437460143706112L));
            } else if (cCharAt == '>') {
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-437481618542592L));
            } else if (cCharAt == '&') {
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-437434373902336L));
            } else if (cCharAt == '\'') {
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-437533158150144L));
            } else if (cCharAt >= ' ') {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String ᲈᛵᲇᛶ(ᛴᛲᲀᲈ r5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-435175221104640L);
        if (!r5.ᛶᛴᛵᲁ()) {
            return null;
        }
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-435213875810304L));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-435389969469440L));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-435531703390208L));
        String str = r5.ᛸᛲᛵᲁ;
        ᛳᲀᛲᛸ r2 = ᛶᛴᛵᲁ;
        if (str != null) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-435548883259392L));
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str));
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-435759336656896L));
        }
        String str2 = r5.ᲇᛸᛵᛶ;
        if (str2 != null) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-435896775610368L));
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str2));
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-436132998811648L));
        }
        String str3 = r5.ᲈᛵᲇᛶ;
        if (str3 != null) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-436296207568896L));
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str3));
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-436425056587776L));
        }
        String str4 = r5.ᲇᛲᛲᛳ;
        if (str4 != null) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-436571085475840L));
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str4));
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-436717114363904L));
        }
        String str5 = r5.ᛶᛴᛵᲁ;
        if (str5 != null) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-436880323121152L));
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str5));
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-436949042597888L));
        }
        return ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-437026352009216L, sb);
    }
}
