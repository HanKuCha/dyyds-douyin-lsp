package yyds;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᛶ {
    public static final ᛸᲀᲈᛷ ᲈᛵᲇᛶ;
    public final ᛳᲇᛳᛲ ᛶᛴᛵᲁ = new ᛳᲇᛳᛲ(ᲈᛵᲇᛶ, 1);

    static {
        ᛸᲀᲈᛷ r0 = new ᛸᲀᲈᛷ((byte) 27);
        ᲈᛵᲇᛶ = r0;
        ᛸᲀᲈᛷ r3 = null;
        r0.ᛱᛸᛷᛸ(Long.class, new ᛸᲈᲈᲀ(r3, (byte) 9));
        r0.ᛱᛸᛷᛸ(Long.TYPE, new ᛸᲈᲈᲀ(r3, (byte) 9));
        r0.ᛱᛸᛷᛸ(Integer.class, new ᛸᲈᲈᲀ(r3, (byte) 8));
        r0.ᛱᛸᛷᛸ(Integer.TYPE, new ᛸᲈᲈᲀ(r3, (byte) 8));
        r0.ᛱᛸᛷᛸ(Double.class, new ᛸᲈᲈᲀ(r3, (byte) 6));
        r0.ᛱᛸᛷᛸ(Double.TYPE, new ᛸᲈᲈᲀ(r3, (byte) 6));
        r0.ᛱᛸᛷᛸ(Float.class, new ᛸᲈᲈᲀ(r3, (byte) 7));
        r0.ᛱᛸᛷᛸ(Float.TYPE, new ᛸᲈᲈᲀ(r3, (byte) 7));
        r0.ᛱᛸᛷᛸ(BigDecimal.class, new ᛸᲈᲈᲀ(r3, (byte) 2));
        r0.ᛱᛸᛷᛸ(String.class, new ᛸᲈᲈᲀ(r3, (byte) 10));
        r0.ᛱᛸᛷᛸ(Date.class, new ᛸᲈᲈᲀ(r3, (byte) 5));
        r0.ᛱᛸᛷᛸ(BigInteger.class, new ᛸᲈᲈᲀ(r3, (byte) 3));
        r0.ᛱᛸᛷᛸ(Boolean.TYPE, new ᛸᲈᲈᲀ(r3, (byte) 4));
    }

    public final Object ᛶᛴᛵᲁ(Object obj, Class cls, ᛷᛷᛴᲈ r4) {
        if (cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        try {
            ᛶᲀᛸᛱ r5 = r4.ᛶᛴᛵᲁ;
            if (!(obj instanceof Map) && !(obj instanceof List)) {
                return ((ᛸᲀᲈᛷ) this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ).ᛵᲇᛴᲇ(cls).ᲈᛵᲇᛶ(obj);
            }
            String str = r5.ᲁᛵᛵᛶ(obj);
            ᛱᛳᛳᛶ r2 = ᛱᛸᛸ.ᛶᛴᛵᲁ;
            try {
                int i = ᛸᛵᛸᲇ.ᲈᛵᲇᛶ;
                ᛸᛵᛸᲇ r3 = new ᛸᛵᛸᲇ(i);
                ᛶᛶᛲᛵ r6 = ᛱᛸᛸ.ᲇᛲᛲᛳ.ᛵᲇᛴᲇ(cls);
                ᛵᛴᛲ r0 = r3.ᛶᛴᛵᲁ;
                if (r0 == null) {
                    r0 = new ᛵᛴᛲ(i);
                    r3.ᛶᛴᛵᲁ = r0;
                }
                return r0.ᛸᛲᛵᲁ(str, r6);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception e) {
            throw new ᛲᛲᛴᛱ(e);
        }
    }
}
