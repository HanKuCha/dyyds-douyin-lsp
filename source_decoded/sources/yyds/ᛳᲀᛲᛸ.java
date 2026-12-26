package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᛲᛸ {
    public static final ᛳᲀᛲᛸ ᛶᛴᛵᲁ = new ᛳᲀᛲᛸ();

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
                sb.append("&quot;");
            } else if (cCharAt == '<') {
                sb.append("&lt;");
            } else if (cCharAt == '>') {
                sb.append("&gt;");
            } else if (cCharAt == '&') {
                sb.append("&amp;");
            } else if (cCharAt == '\'') {
                sb.append("&apos;");
            } else if (cCharAt >= ' ') {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static byte[] ᛶᛴᛵᲁ(ᛴᛲᲀᲈ r3) {
        String str = ᲈᛵᲇᛶ(r3);
        if (str != null) {
            StringBuilder sb = new StringBuilder("<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>\n");
            sb.append("<x:xmpmeta xmlns:x=\"adobe:ns:meta/\">\n");
            sb.append("<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">\n");
            ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, str, -434917523066880L);
            byte[] bytes = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-435029192216576L, sb).getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
            if (bytes.length <= 61440) {
                return bytes;
            }
            return null;
        }
        return null;
    }

    public static String ᲈᛵᲇᛶ(ᛴᛲᲀᲈ r5) {
        if (!r5.ᛶᛴᛵᲁ()) {
            return null;
        }
        StringBuilder sb = new StringBuilder("<rdf:Description rdf:about=\"\" xmlns:dc=\"");
        sb.append("http://purl.org/dc/elements/1.1/");
        sb.append("\">\n");
        String str = r5.ᛸᛲᛵᲁ;
        ᛳᲀᛲᛸ r2 = ᛶᛴᛵᲁ;
        if (str != null) {
            sb.append("<dc:title><rdf:Alt><rdf:li xml:lang=\"x-default\">");
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str));
            sb.append("</rdf:li></rdf:Alt></dc:title>\n");
        }
        String str2 = r5.ᲇᛸᛵᛶ;
        if (str2 != null) {
            sb.append("<dc:description><rdf:Alt><rdf:li xml:lang=\"x-default\">");
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str2));
            sb.append("</rdf:li></rdf:Alt></dc:description>\n");
        }
        String str3 = r5.ᲈᛵᲇᛶ;
        if (str3 != null) {
            sb.append("<dc:creator><rdf:Seq><rdf:li>");
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str3));
            sb.append("</rdf:li></rdf:Seq></dc:creator>\n");
        }
        String str4 = r5.ᲇᛲᛲᛳ;
        if (str4 != null) {
            sb.append("<dc:contributor><rdf:Seq><rdf:li>");
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str4));
            sb.append("</rdf:li></rdf:Seq></dc:contributor>\n");
        }
        String str5 = r5.ᛶᛴᛵᲁ;
        if (str5 != null) {
            sb.append("<dc:identifier>");
            r2.getClass();
            sb.append(ᲇᛲᛲᛳ(str5));
            sb.append("</dc:identifier>\n");
        }
        return ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-437026352009216L, sb);
    }
}
