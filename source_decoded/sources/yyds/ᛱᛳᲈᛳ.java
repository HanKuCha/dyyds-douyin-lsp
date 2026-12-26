package yyds;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᲈᛳ extends ᛷᲈᛱᲇ {
    public static final ᲁᛳᲀᛸ ᛴᛱᛲᛵ = new ᲁᛳᲀᛸ((byte) 14);

    public static void ᲀᛵᛵᲁ(ᛷᲈᛱᲇ r11, String str, ᲈᲇᲁᛴ r13, Object obj, ᛱᛵᛵᛵ r15, ᛲᲈᲈᛸ r16) {
        ᛱᛵᛵᛵ r4 = r15;
        ᛲᲈᲈᛸ r5 = r16;
        Object obj2 = ᛶᲀᛸᛱ.ᲁᲈᲁᛶ;
        ᛷᛷᛴᲈ r0 = r4.ᛶᛴᛵᲁ;
        ᛶᲀᛸᛱ r1 = r0.ᛶᛴᛵᲁ;
        if (obj instanceof Map) {
            if (r5.ᛲᛴᲁᛷ(obj)) {
                r11.ᛶᛴᛵᲁ(str, r13, obj, r15);
            }
            for (String str2 : r0.ᛶᛴᛵᲁ.ᲁᛵᲀᛵ(obj)) {
                String str3 = str + "['" + str2 + "']";
                Map map = (Map) obj;
                Object obj3 = !map.containsKey(str2) ? obj2 : map.get(str2);
                if (obj3 != obj2) {
                    ᲇᛷᛸᛱ r2 = new ᲇᛷᛸᛱ(obj);
                    r2.ᲁᲈᲁᛶ = str2;
                    ᲀᛵᛵᲁ(r11, str3, r2, obj3, r4, r5);
                }
            }
            return;
        }
        ᛶᲀᛸᛱ r3 = r0.ᛶᛴᛵᲁ;
        if (obj instanceof List) {
            if (r5.ᛲᛴᲁᛷ(obj)) {
                if (r11.ᲇᛸᛵᛶ()) {
                    r11.ᛶᛴᛵᲁ(str, r13, obj, r15);
                } else {
                    ᛷᲈᛱᲇ r6 = r11.ᛸᛳᛱᛷ();
                    int i = 0;
                    for (Object obj4 : r3.ᛲᲀᛳᛶ(obj)) {
                        r6.ᲇᛸᛵᛶ = i;
                        r6.ᛶᛴᛵᲁ(str + "[" + i + "]", r13, obj4, r15);
                        i++;
                    }
                }
            }
            int i2 = 0;
            for (Object obj5 : r3.ᛲᲀᛳᛶ(obj)) {
                ᛷᛸᲁᛱ r7 = new ᛷᛸᲁᛱ(obj);
                r7.ᲁᲈᲁᛶ = i2;
                ᲀᛵᛵᲁ(r11, str + "[" + i2 + "]", r7, obj5, r4, r5);
                i2++;
                r4 = r15;
                r5 = r16;
            }
        }
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final boolean ᛲᛲᛸᲈ() {
        return false;
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final void ᛶᛴᛵᲁ(String str, ᲈᲇᲁᛴ r8, Object obj, ᛱᛵᛵᛵ r10) {
        ᛲᲈᲈᛸ r6;
        ᛷᲈᛱᲇ r0 = ᛸᛳᛱᛷ();
        boolean z = false;
        if (r0 instanceof ᛲᛷᲈ) {
            r6 = new ᲇᛱᛳᛶ((byte) 18, r0, (Object) r10, z);
        } else if (r0 instanceof ᲈᛳᛲᛸ) {
            r6 = new ᛸᛴᲀᲈ((Object) r10, (byte) 6);
        } else if (r0 instanceof ᲁᲇᲀᲈ) {
            r6 = new ᲀᛷᲇᛵ((byte) 14);
        } else if (r0 instanceof ᲇᛸᲈᛴ) {
            r6 = new ᲇᛱᛳᛶ((byte) 17, r0, (Object) r10, z);
        } else {
            r6 = ᛴᛱᛲᛵ;
        }
        ᲀᛵᛵᲁ(r0, str, r8, obj, r10, r6);
    }
}
