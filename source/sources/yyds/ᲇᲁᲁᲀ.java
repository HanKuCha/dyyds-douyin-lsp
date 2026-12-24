package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲇᲁᲁᲀ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᲀᛸᲁᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᲁᲁᲀ(ᲀᛸᲁᛱ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᛵᛶᛲᛵ r7;
        byte b = this.ᛴᛱᛲᛵ;
        ᲀᛸᲁᛱ r8 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303023372374016L);
                ᛱᛴᛱᛱ r9 = (ᛱᛴᛱᛱ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ((List) obj);
                if (r9 != null) {
                    r8.ᲁᲈᲁᛶ(r9);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᲀᛲᲁᛸ r10 = (ᲀᛲᲁᛸ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1244875340648448L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲇᛲᛲᛳ()) {
                    r8.ᲁᲈᲁᛶ(r10.ᲈᛵᲇᛶ);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                ᲇᲇᛵᲁ r11 = (ᲇᲇᛵᲁ) obj;
                double d = 50.0d;
                if (r11 != null && (r7 = (ᛵᛶᛲᛵ) r8.ᲁᲈᲁᛶ(r11)) != null) {
                    d = r7.ᛶᛴᛵᲁ(r11);
                }
                return Double.valueOf(d);
            case 3:
                ᛵᛵᛵ r12 = (ᛵᛵᛵ) obj;
                if (!(r12 instanceof ᲁᛸᲀᛷ)) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Node is not a GestureNode instance");
                    return null;
                }
                Boolean bool = (Boolean) r8.ᲁᲈᲁᛶ(((ᲁᛸᲀᛷ) r12).ᲈᛶᛱᛳ);
                bool.getClass();
                return bool;
            case 4:
                ᛷᛳᲇᛲ r13 = (ᛷᛳᲇᛲ) r8.ᲁᲈᲁᛶ((ᛶᛳᛶᛳ) obj);
                synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                    ᛲᲁᲈᲇ.ᛸᛲᛵᲁ = ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(r13.ᛲᛲᛸᲈ());
                }
                return r13;
            case 5:
                Long l = (Long) obj;
                l.getClass();
                return r8.ᲁᲈᲁᛶ(l);
            default:
                ᲀᛲᲁᛸ r14 = (ᲀᛲᲁᛸ) obj;
                ᛲᛱᛴᲀ r0 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077775343030272L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᲀᛷᛲᲈ() && ((Boolean) r8.ᲁᲈᲁᛶ(r14.ᛶᛴᛵᲁ)).booleanValue()) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1077848357474304L);
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
                        int length = str.length();
                        int i = 0;
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = str.substring(i, i2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                    r14.ᛶᛴᛵᲁ(null);
                }
                return r0;
        }
    }
}
