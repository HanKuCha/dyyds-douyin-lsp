package yyds;

import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᲁᛴᲈ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public Object[] ᛲᛲᛸᲈ;
    public /* synthetic */ ᛲᛲᛷ ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ Class ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᲁᛴᲈ(Class cls, ᛲᛲᛷ r2) {
        super(r2);
        this.ᲁᲈᛳᛸ = cls;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object[] declaredConstructors;
        int length;
        int i;
        ᲈᛴᛳᛲ r0 = (ᲈᛴᛳᛲ) this.ᛷᲈᛸᲀ;
        boolean z = this.ᲀᛵᛵᲁ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            declaredConstructors = this.ᲁᲈᛳᛸ.getDeclaredConstructors();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424970378809344L);
            length = declaredConstructors.length;
            i = 0;
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-425094932860928L));
                return null;
            }
            length = this.ᛸᛳᛱᛷ;
            int i2 = this.ᲁᲈᲁᛶ;
            declaredConstructors = this.ᛲᛲᛸᲈ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            i = i2 + 1;
        }
        if (i >= length) {
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        Constructor constructor = (Constructor) declaredConstructors[i];
        this.ᛷᲈᛸᲀ = r0;
        this.ᛲᛲᛸᲈ = declaredConstructors;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = length;
        this.ᲀᛵᛵᲁ = true;
        r0.ᲇᛲᛲᛳ(constructor, this);
        return ᛱᲇᛶ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲁᲁᛴᲈ) ᲁᲈᛳᛸ((ᲈᛴᛳᛲ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        ᲁᲁᛴᲈ r0 = new ᲁᲁᛴᲈ(this.ᲁᲈᛳᛸ, r3);
        r0.ᛷᲈᛸᲀ = (ᛲᛲᛷ) obj;
        return r0;
    }
}
