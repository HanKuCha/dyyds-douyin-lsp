package yyds;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᛶᲁ implements ᛴᛴᲇᲈ {
    public final ᛸᛴᲇ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲀᛸᛶᲁ(ᛸᛴᲇ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᛴᛴᲇᲈ
    public final ᛲᲁᛵᲈ ᛶᛴᛵᲁ(ᛷᛷᛶᛶ r10, ᛳᛶᲀᛲ r11) {
        Type[] actualTypeArguments;
        byte b = this.ᛴᛱᛲᛵ;
        ᛸᛴᲇ r1 = this.ᛲᛲᛸᲈ;
        Type type = Object.class;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Type type2 = r11.ᲈᛵᲇᛶ;
                Class cls = r11.ᛶᛴᛵᲁ;
                if (!Collection.class.isAssignableFrom(cls)) {
                    return null;
                }
                Type type3 = ᛷᛵᛷᛳ.ᲇᲈᛱᛵ(type2, cls, Collection.class);
                type = type3 instanceof ParameterizedType ? ((ParameterizedType) type3).getActualTypeArguments()[0] : Object.class;
                return new ᛳᲇᛴᛷ(new ᛲᲀᛱᛵ(r10, r10.ᲇᛸᛵᛶ(new ᛳᛶᲀᛲ(type)), type, (byte) 2), r1.ᛵᲇᛴᲇ(r11, false), (byte) 0);
            default:
                Type type4 = r11.ᲈᛵᲇᛶ;
                Class cls2 = r11.ᛶᛴᛵᲁ;
                if (!Map.class.isAssignableFrom(cls2)) {
                    return null;
                }
                if (Properties.class.isAssignableFrom(cls2)) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    Type type5 = ᛷᛵᛷᛳ.ᲇᲈᛱᛵ(type4, cls2, Map.class);
                    actualTypeArguments = type5 instanceof ParameterizedType ? ((ParameterizedType) type5).getActualTypeArguments() : new Type[]{type, type};
                }
                Type type6 = actualTypeArguments[0];
                Type type7 = actualTypeArguments[1];
                return new ᛲᲀᛱᛵ(this, new ᛲᲀᛱᛵ(r10, (type6 == Boolean.TYPE || type6 == Boolean.class) ? ᲀᛷ.ᲇᛲᛲᛳ : r10.ᲇᛸᛵᛶ(new ᛳᛶᲀᛲ(type6)), type6, (byte) 2), new ᛲᲀᛱᛵ(r10, r10.ᲇᛸᛵᛶ(new ᛳᛶᲀᛲ(type7)), type7, (byte) 2), r1.ᛵᲇᛴᲇ(r11, false));
        }
    }
}
