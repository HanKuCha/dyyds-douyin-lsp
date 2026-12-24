package yyds;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᲀᲈᲀ {
    public static long ᛸᛲᛵᲁ;
    public static final LinkedHashMap ᲇᛸᛵᛶ = new LinkedHashMap();
    public final Object ᛶᛴᛵᲁ;
    public final ᛶᲀᲇᲁ ᲇᛲᛲᛳ;
    public final ᛶᲀᲇᲁ ᲈᛵᲇᛶ;

    public ᲈᲀᲈᲀ(Object obj, ᛶᲀᲇᲁ r4, ᛶᲀᲇᲁ r5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880477430353920L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880507495124992L);
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object ᛶᛴᛵᲁ(ᛳᛲᲇᲇ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880576214601728L);
        return this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ(((ᲁᲇᲇᛲ) r3).ᛸᛳᛱᛷ, this.ᛶᛴᛵᲁ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲇᛲᛲᛳ(ᛳᛲᲇᲇ r3, Object obj) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880614869307392L);
        ᛸᛲᛵᲁ = System.currentTimeMillis();
        this.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ(((ᲁᲇᲇᛲ) r3).ᛸᛳᛱᛷ, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲈᛵᲇᛶ(ᛳᛲᲇᲇ r6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880537559896064L);
        String str = ((ᲁᲇᲇᛲ) r6).ᛸᛳᛱᛷ;
        byte b = 3;
        ᲇᛸᛵᛶ.put(str, new ᛵᲇᲈᛳ(str, this.ᛶᛴᛵᲁ, new ᲀᛶᛱᲀ(this, r6, b), new ᲁᛱᲀᲈ(this, r6, b)));
    }
}
