package yyds;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛷᛳᛵ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᛷᛵᲁᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲀᛷᛳᛵ(ᛷᛵᲁᛶ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛷᛵᲁᛶ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᛳᲁᛳ r0 = new ᛴᛳᲁᛳ((Method) ((Member) obj));
                Object obj2 = r1.ᲈᛵᲇᛶ;
                if (obj2 != null) {
                    r0.ᲀᲈᛳᲁ(obj2);
                }
                return r0;
            case 1:
                ᛵᲁᛸᛵ r2 = new ᛵᲁᛸᛵ((Constructor) ((Member) obj));
                Object obj3 = r1.ᲈᛵᲇᛶ;
                return r2;
            case 2:
                ᲀᛱᲀᲈ r3 = new ᲀᛱᲀᲈ((Field) ((Member) obj));
                Object obj4 = r1.ᲈᛵᲇᛶ;
                if (obj4 != null) {
                    r3.ᲀᲈᛳᲁ(obj4);
                }
                return r3;
            case 3:
                ᛴᛳᲁᛳ r4 = new ᛴᛳᲁᛳ((Method) ((Member) obj));
                Object obj5 = r1.ᲈᛵᲇᛶ;
                if (obj5 != null) {
                    r4.ᲀᲈᛳᲁ(obj5);
                }
                return r4;
            case 4:
                ᛵᲁᛸᛵ r5 = new ᛵᲁᛸᛵ((Constructor) ((Member) obj));
                Object obj6 = r1.ᲈᛵᲇᛶ;
                return r5;
            case 5:
                ᲀᛱᲀᲈ r6 = new ᲀᛱᲀᲈ((Field) ((Member) obj));
                Object obj7 = r1.ᲈᛵᲇᛶ;
                if (obj7 != null) {
                    r6.ᲀᲈᛳᲁ(obj7);
                }
                return r6;
            case 6:
                ᛴᛳᲁᛳ r7 = new ᛴᛳᲁᛳ((Method) ((Member) obj));
                Object obj8 = r1.ᲈᛵᲇᛶ;
                if (obj8 != null) {
                    r7.ᲀᲈᛳᲁ(obj8);
                }
                return r7;
            case 7:
                ᛵᲁᛸᛵ r8 = new ᛵᲁᛸᛵ((Constructor) ((Member) obj));
                Object obj9 = r1.ᲈᛵᲇᛶ;
                return r8;
            default:
                ᲀᛱᲀᲈ r9 = new ᲀᛱᲀᲈ((Field) ((Member) obj));
                Object obj10 = r1.ᲈᛵᲇᛶ;
                if (obj10 != null) {
                    r9.ᲀᲈᛳᲁ(obj10);
                }
                return r9;
        }
    }
}
