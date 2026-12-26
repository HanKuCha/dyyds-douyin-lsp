package yyds;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᛵᲁᲇ {
    public static final ᲇᛷᲇᛸ[] ᛶᛴᛵᲁ;
    public static final Map ᲈᛵᲇᛶ;

    static {
        ᲇᛷᲇᛸ r1 = new ᲇᛷᲇᛸ("", ᲇᛷᲇᛸ.ᛸᛳᛱᛷ);
        ᲈᲇᛱᲈ r3 = ᲇᛷᲇᛸ.ᛴᛱᛲᛵ;
        ᲇᛷᲇᛸ r0 = new ᲇᛷᲇᛸ("GET", r3);
        ᲇᛷᲇᛸ r4 = new ᲇᛷᲇᛸ("POST", r3);
        ᲈᲇᛱᲈ r5 = ᲇᛷᲇᛸ.ᛲᛲᛸᲈ;
        ᲇᛷᲇᛸ r6 = new ᲇᛷᲇᛸ("/", r5);
        ᲇᛷᲇᛸ r7 = new ᲇᛷᲇᛸ("/index.html", r5);
        ᲈᲇᛱᲈ r8 = ᲇᛷᲇᛸ.ᲁᲈᲁᛶ;
        ᲇᛷᲇᛸ r9 = new ᲇᛷᲇᛸ("http", r8);
        ᲇᛷᲇᛸ r10 = new ᲇᛷᲇᛸ("https", r8);
        ᲈᲇᛱᲈ r11 = ᲇᛷᲇᛸ.ᲇᛸᛵᛶ;
        ᲇᛷᲇᛸ[] r2 = {r1, r0, r4, r6, r7, r9, r10, new ᲇᛷᲇᛸ("200", r11), new ᲇᛷᲇᛸ("204", r11), new ᲇᛷᲇᛸ("206", r11), new ᲇᛷᲇᛸ("304", r11), new ᲇᛷᲇᛸ("400", r11), new ᲇᛷᲇᛸ("404", r11), new ᲇᛷᲇᛸ("500", r11), new ᲇᛷᲇᛸ("accept-charset", ""), new ᲇᛷᲇᛸ("accept-encoding", "gzip, deflate"), new ᲇᛷᲇᛸ("accept-language", ""), new ᲇᛷᲇᛸ("accept-ranges", ""), new ᲇᛷᲇᛸ("accept", ""), new ᲇᛷᲇᛸ("access-control-allow-origin", ""), new ᲇᛷᲇᛸ("age", ""), new ᲇᛷᲇᛸ("allow", ""), new ᲇᛷᲇᛸ("authorization", ""), new ᲇᛷᲇᛸ("cache-control", ""), new ᲇᛷᲇᛸ("content-disposition", ""), new ᲇᛷᲇᛸ("content-encoding", ""), new ᲇᛷᲇᛸ("content-language", ""), new ᲇᛷᲇᛸ("content-length", ""), new ᲇᛷᲇᛸ("content-location", ""), new ᲇᛷᲇᛸ("content-range", ""), new ᲇᛷᲇᛸ("content-type", ""), new ᲇᛷᲇᛸ("cookie", ""), new ᲇᛷᲇᛸ("date", ""), new ᲇᛷᲇᛸ("etag", ""), new ᲇᛷᲇᛸ("expect", ""), new ᲇᛷᲇᛸ("expires", ""), new ᲇᛷᲇᛸ("from", ""), new ᲇᛷᲇᛸ("host", ""), new ᲇᛷᲇᛸ("if-match", ""), new ᲇᛷᲇᛸ("if-modified-since", ""), new ᲇᛷᲇᛸ("if-none-match", ""), new ᲇᛷᲇᛸ("if-range", ""), new ᲇᛷᲇᛸ("if-unmodified-since", ""), new ᲇᛷᲇᛸ("last-modified", ""), new ᲇᛷᲇᛸ("link", ""), new ᲇᛷᲇᛸ("location", ""), new ᲇᛷᲇᛸ("max-forwards", ""), new ᲇᛷᲇᛸ("proxy-authenticate", ""), new ᲇᛷᲇᛸ("proxy-authorization", ""), new ᲇᛷᲇᛸ("range", ""), new ᲇᛷᲇᛸ("referer", ""), new ᲇᛷᲇᛸ("refresh", ""), new ᲇᛷᲇᛸ("retry-after", ""), new ᲇᛷᲇᛸ("server", ""), new ᲇᛷᲇᛸ("set-cookie", ""), new ᲇᛷᲇᛸ("strict-transport-security", ""), new ᲇᛷᲇᛸ("transfer-encoding", ""), new ᲇᛷᲇᛸ("user-agent", ""), new ᲇᛷᲇᛸ("vary", ""), new ᲇᛷᲇᛸ("via", ""), new ᲇᛷᲇᛸ("www-authenticate", "")};
        ᛶᛴᛵᲁ = r2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61, 1.0f);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(r2[i].ᛶᛴᛵᲁ)) {
                linkedHashMap.put(r2[i].ᛶᛴᛵᲁ, Integer.valueOf(i));
            }
        }
        ᲈᛵᲇᛶ = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void ᛶᛴᛵᲁ(ᲈᲇᛱᲈ r4) throws IOException {
        int i = r4.ᲈᛵᲇᛶ();
        for (int i2 = 0; i2 < i; i2++) {
            byte b = r4.ᲇᛸᛵᛶ(i2);
            if (65 <= b && b < 91) {
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("PROTOCOL_ERROR response malformed: mixed case name: ".concat(r4.ᛷᲈᛸᲀ()));
                return;
            }
        }
    }
}
