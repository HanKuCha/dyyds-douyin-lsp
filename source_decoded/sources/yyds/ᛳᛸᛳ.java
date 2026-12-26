package yyds;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᛳ implements ᲇᲇᛲᛸ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᲁᲈᲁᛶ;

    public ᛳᛸᛳ(ᛷᛵᲇᛶ r3) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = r3;
        ᛷᲇᛶᲇ r0 = ᛷᲇᛶᲇ.ᲇᛲᛲᛳ;
        Class<?> cls = r3.getClass();
        ᛴᛴᛴᛵ r1 = (ᛴᛴᛴᛵ) r0.ᛶᛴᛵᲁ.get(cls);
        this.ᲁᲈᲁᛶ = r1 == null ? r0.ᛶᛴᛵᲁ(cls, null) : r1;
    }

    @Override // yyds.ᲇᲇᛲᛸ
    public final void ᲇᛸᛵᛶ(ᛴᛶᛲᛲ r4, ᛶᛴᛳᛲ r5) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᛵᛷᛸ r1 = (ᛴᛵᛷᛸ) obj;
                switch (ᲇᲀᛶᛴ.ᛶᛴᛵᲁ[r5.ordinal()]) {
                    case 1:
                    case 4:
                    case 6:
                        break;
                    case 2:
                        r1.ᛸᛲᛵᲁ(r4);
                        break;
                    case 3:
                        r1.ᲇᛲᛲᛳ();
                        break;
                    case 5:
                        r1.ᲈᛵᲇᛶ(r4);
                        break;
                    case 7:
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("ON_ANY must not been send by anybody");
                        break;
                    default:
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        break;
                }
                ᲇᲇᛲᛸ r2 = (ᲇᲇᛲᛸ) obj2;
                if (r2 != null) {
                    r2.ᲇᛸᛵᛶ(r4, r5);
                }
                break;
            case 1:
                if (r5 == ᛶᛴᛳᛲ.ON_START) {
                    ((ᲀᲇᛷᛶ) obj).ᛴᛱᛲᛵ(this);
                    ((ᲇᛱᛳᛶ) obj2).ᲀᛱᛶ();
                }
                break;
            default:
                ᛷᛵᲇᛶ r3 = (ᛷᛵᲇᛶ) obj;
                HashMap map = ((ᛴᛴᛴᛵ) obj2).ᛶᛴᛵᲁ;
                ᛴᛴᛴᛵ.ᛶᛴᛵᲁ((List) map.get(r5), r4, r5, r3);
                ᛴᛴᛴᛵ.ᛶᛴᛵᲁ((List) map.get(ᛶᛴᛳᛲ.ON_ANY), r4, r5, r3);
                break;
        }
    }

    public /* synthetic */ ᛳᛸᛳ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }
}
