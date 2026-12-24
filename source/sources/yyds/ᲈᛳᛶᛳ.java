package yyds;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛳᛶᛳ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public Class ᛲᛲᛸᲈ;
    public final /* synthetic */ Class ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public /* synthetic */ ᛲᛲᛷ ᲁᲈᛳᛸ;
    public Object[] ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛳᛶᛳ(Class cls, ᛲᛲᛷ r2) {
        super(r2);
        this.ᛶᛲᲁᲀ = cls;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0036 -> B:13:0x0044). Please report as a decompilation issue!!! */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Class superclass;
        Object[] declaredMethods;
        int length;
        int i;
        ᲈᛴᛳᛲ r0 = (ᲈᛴᛳᛲ) this.ᲁᲈᛳᛸ;
        boolean z = this.ᛷᲈᛸᲀ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            superclass = this.ᛶᛲᲁᲀ;
            if (superclass != null || superclass.equals(Object.class)) {
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            declaredMethods = superclass.getDeclaredMethods();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-663920884322304L);
            length = declaredMethods.length;
            i = 0;
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-664023963537408L));
                return null;
            }
            length = this.ᲀᛵᛵᲁ;
            int i2 = this.ᛸᛳᛱᛷ;
            declaredMethods = this.ᲁᲈᲁᛶ;
            superclass = this.ᛲᛲᛸᲈ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            i = i2 + 1;
        }
        if (i >= length) {
            superclass = superclass.getSuperclass();
            if (superclass != null) {
            }
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        Method method = (Method) declaredMethods[i];
        this.ᲁᲈᛳᛸ = r0;
        this.ᛲᛲᛸᲈ = superclass;
        this.ᲁᲈᲁᛶ = declaredMethods;
        this.ᛸᛳᛱᛷ = i;
        this.ᲀᛵᛵᲁ = length;
        this.ᛷᲈᛸᲀ = true;
        r0.ᲇᛲᛲᛳ(method, this);
        return ᛱᲇᛶ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲈᛳᛶᛳ) ᲁᲈᛳᛸ((ᲈᛴᛳᛲ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        ᲈᛳᛶᛳ r0 = new ᲈᛳᛶᛳ(this.ᛶᛲᲁᲀ, r3);
        r0.ᲁᲈᛳᛸ = (ᛲᛲᛷ) obj;
        return r0;
    }
}
