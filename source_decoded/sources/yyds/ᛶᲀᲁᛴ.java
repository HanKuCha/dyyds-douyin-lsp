package yyds;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲀᲁᛴ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛶᲀᲁᛴ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        long j;
        Object obj2;
        ᛶᲁᛵᛷ r9;
        Object obj3;
        ᛶᲁᛵᛷ r10;
        byte b = 5;
        byte b2 = 3;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛳᛶᛳ r5 = (ᛶᛳᛶᛳ) obj;
                synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                    j = ᛲᲁᲈᲇ.ᲇᛸᛵᛶ;
                    ᛲᲁᲈᲇ.ᲇᛸᛵᛶ = 1 + j;
                }
                return new ᛷᲁᛷᛳ(j, r5, (ᲀᛸᲁᛱ) this.ᛲᛲᛸᲈ, (ᲀᛸᲁᛱ) this.ᲁᲈᲁᛶ);
            case 1:
                ᲀᲇᲈ r11 = (ᲀᲇᲈ) this.ᛲᛲᛸᲈ;
                Object obj4 = r11.ᲇᛲᛲᛳ;
                ᛶᛴᛲᛵ r12 = (ᛶᛴᛲᛵ) this.ᲁᲈᲁᛶ;
                synchronized (obj4) {
                    ((ArrayList) r11.ᲈᛵᲇᛶ).remove(r12);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                Class cls = (Class) obj;
                ᛱᛱᛷᛲ r6 = (ᛱᛱᛷᛲ) ((ᲇᲈᲈᛸ) this.ᛲᛲᛸᲈ);
                ᛷᛵᲁᛶ r13 = (ᛷᛵᲁᛶ) this.ᲁᲈᲁᛶ;
                r13.getClass();
                ᲁᛷᛱᲀ r7 = ᛵᛸᲁᲇ.ᛶᛴᛵᲁ;
                try {
                    obj2 = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(cls.getDeclaredMethods());
                    break;
                } catch (Throwable th) {
                    obj2 = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th2 != null) {
                    ᛷᲀᛲᛶ r8 = ᛲᛴᛶᛷ.ᛶᛴᛵᲁ;
                    ᛲᛴᛶᛷ.ᛶᛴᛵᲁ("Failed to get declared methods in " + r7 + " because got an exception.", th2);
                }
                if (obj2 instanceof ᛴᲇᛴᛶ) {
                    obj2 = null;
                }
                Object obj5 = (List) obj2;
                if (obj5 == null) {
                    obj5 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
                ᲈᛶᛴᲁ r14 = ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᛲᛲᛸᲈ(ᛵᛸᲁᲇ.ᛶᛴᛵᲁ(new ᛵᛴᛲᛷ(obj5, (byte) 1), r6, r13), r6, r13), r13, "returnType", r6.ᲇᲀᛴᛸ, new ᛶᲇᛸᛸ(r13, (byte) 0)), r13, "returnTypeCondition", r6.ᛱᛸᛷᛸ, new ᲈᛲᲀᲇ(b2)), r13, "isBridge", null, new ᲈᛲᲀᲇ(b)), r13, "isBridgeNot", null, new ᲈᛲᲀᲇ((byte) 12)), r13, "isDefault", null, new ᲈᛲᲀᲇ((byte) 20)), r13, "isDefaultNot", null, new ᲈᛲᲀᲇ((byte) 21));
                ᛱᛲᛸᲁ r1 = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Method.class);
                if (r1.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Method.class))) {
                    r9 = new ᛶᲁᛵᛷ(r14, new ᲀᛷᛳᛵ(r13, (byte) 6));
                } else if (r1.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Constructor.class))) {
                    r9 = new ᛶᲁᛵᛷ(r14, new ᲀᛷᛳᛵ(r13, (byte) 7));
                } else {
                    if (!r1.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Field.class))) {
                        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r14, "Unsupported member type: ");
                        return null;
                    }
                    r9 = new ᛶᲁᛵᛷ(r14, new ᲀᛷᛳᛵ(r13, (byte) 8));
                }
                return ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(r9);
            default:
                Class cls2 = (Class) obj;
                ᲈᛳᛳᛲ r15 = (ᲈᛳᛳᛲ) this.ᛲᛲᛸᲈ;
                ᛷᛵᲁᛶ r16 = (ᛷᛵᲁᛶ) this.ᲁᲈᲁᛶ;
                r16.getClass();
                ᲁᛷᛱᲀ r17 = ᛵᛸᲁᲇ.ᛶᛴᛵᲁ;
                try {
                    obj3 = ᲁᲇᲁᲈ.ᛸᲀᲇᛲ(cls2.getDeclaredFields());
                    break;
                } catch (Throwable th3) {
                    obj3 = new ᛴᲇᛴᛶ(th3);
                }
                Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                if (th4 != null) {
                    ᛷᲀᛲᛶ r18 = ᛲᛴᛶᛷ.ᛶᛴᛵᲁ;
                    ᛲᛴᛶᛷ.ᛶᛴᛵᲁ("Failed to get declared fields in " + r17 + " because got an exception.", th4);
                }
                if (obj3 instanceof ᛴᲇᛴᛶ) {
                    obj3 = null;
                }
                Object obj6 = (List) obj3;
                if (obj6 == null) {
                    obj6 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
                ᲈᛶᛴᲁ r19 = ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᲇᲈᛱᛵ(ᛵᛸᲁᲇ.ᛶᛴᛵᲁ(new ᛵᛴᛲᛷ(obj6, (byte) 1), r15, r16), r16, "isEnumConstant", null, new ᲈᛲᲀᲇ((byte) 22)), r16, "isEnumConstantNot", null, new ᲈᛲᲀᲇ((byte) 23)), r16, "type", r15.ᲁᲈᲁᛶ, new ᛶᲇᛸᛸ(r16, (byte) 17)), r16, "typeCondition", r15.ᛸᛳᛱᛷ, new ᲈᛲᲀᲇ((byte) 24)), r16, "genericType", null, new ᛴᛶᲈᛱ((byte) 26)), r16, "genericTypeCondition", null, new ᛴᛶᲈᛱ((byte) 27));
                ᛱᛲᛸᲁ r3 = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Field.class);
                if (r3.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Method.class))) {
                    r10 = new ᛶᲁᛵᛷ(r19, new ᲀᛷᛳᛵ(r16, (byte) 3));
                } else if (r3.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Constructor.class))) {
                    r10 = new ᛶᲁᛵᛷ(r19, new ᲀᛷᛳᛵ(r16, (byte) 4));
                } else {
                    if (!r3.equals(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Field.class))) {
                        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r19, "Unsupported member type: ");
                        return null;
                    }
                    r10 = new ᛶᲁᛵᛷ(r19, new ᲀᛷᛳᛵ(r16, (byte) 5));
                }
                return ᲇᛸᛴᲇ.ᛷᲇᛲᛷ(r10);
        }
    }
}
