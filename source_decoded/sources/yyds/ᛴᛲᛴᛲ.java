package yyds;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛴᛲᛴᛲ extends ᛵᛴᲇ implements ᛴᲇᛷᲁ {
    public final /* synthetic */ byte ᛶᛲᲁᲀ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛴᛲᛴᛲ(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.ᛶᛲᲁᲀ = b;
    }

    @Override // yyds.ᛴᲇᛷᲁ
    public final Object ᲀᛵᛵᲁ(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5;
        byte b = this.ᛶᛲᲁᲀ;
        Object obj6 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛴᛸᛱ.ᲇᲈᛷᲈ((ᲇᛴᲀᲁ) obj6, -713128324632576L, -713154094436352L);
                ᲀᛸᛷ.ᛴᛱᛲᛵ();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                long jLongValue = ((Number) obj4).longValue();
                ((ᛳᛴᛲᛱ) obj6).getClass();
                int i = 0;
                boolean zBooleanValue = false;
                try {
                    ᲈᛲᲀᛸ.ᛲᛲᛸᲈ.getClass();
                    if (ᲈᛲᲀᛸ.ᛵᛸᛵᛴ()) {
                        Constructor constructor = (Constructor) ᛳᛴᛲᛱ.ᲇᛲᛲᛳ.getValue();
                        ᲀᲀᛳᛳ.ᛶᛴᛵᲁ.getClass();
                        Object objNewInstance = constructor.newInstance(ᲀᲀᛳᛳ.ᲇᛸᛵᛶ(str), str2, Long.valueOf(jLongValue), new String[]{str3});
                        try {
                            ((Method) ᛳᛴᛲᛱ.ᲇᛸᛵᛶ.getValue()).invoke(objNewInstance, 10);
                            break;
                        } catch (Throwable unused) {
                        }
                        ((Method) ᛳᛴᛲᛱ.ᛸᛲᛵᲁ.getValue()).invoke(null, objNewInstance);
                        obj5 = Boolean.TRUE;
                        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj5);
                        Object obj7 = obj5;
                        if (th != null) {
                            String strConcat = "视频原画预加载失败 ".concat(th.getClass().getSimpleName());
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ() && strConcat.length() != 0) {
                                int length = strConcat.length();
                                while (i < length) {
                                    int i2 = i + 2000;
                                    if (i2 > length) {
                                        i2 = length;
                                    }
                                    String strSubstring = strConcat.substring(i, i2);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                    i = i2;
                                }
                            }
                            obj7 = Boolean.FALSE;
                        }
                        zBooleanValue = ((Boolean) obj7).booleanValue();
                    }
                } catch (Throwable th2) {
                    obj5 = new ᛴᲇᛴᛶ(th2);
                }
                return Boolean.valueOf(zBooleanValue);
        }
    }
}
