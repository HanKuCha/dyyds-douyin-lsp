package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛵᛳᲇᛴ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛵᛳᲇᛴ(int i) {
        this.ᛴᛱᛲᛵ = (byte) 6;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Integer.valueOf(((ᲀᲀᛸᛶ) obj2).ᛶᛴᛵᲁ);
            case 1:
                ᲁᛴᲀᛲ r6 = (ᲁᛴᲀᛲ) obj2;
                return ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(ᛵᛴᲈᛴ.ᛶᛴᛵᲁ(new ᲇᛴᛶᛸ(r6.ᛶᛴᛵᲁ), ᛵᛳᲁᲈ.ᛵᛷᛶ, (ᲀᲁᛷᛳ) obj), Boolean.valueOf(r6.ᲈᛵᲇᛶ));
            case 2:
                return Integer.valueOf(((ᲇᛴᛶᛸ) obj2).ᛶᛴᛵᲁ);
            case 3:
                ᲁᛴᲀᛳ r7 = (ᲁᛴᲀᛳ) obj2;
                if (!(r7 instanceof ᛷᲈᲇᛷ)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? r7 : Integer.valueOf(iIntValue + 1);
            case 4:
                ᛷᲈᲇᛷ r5 = (ᛷᲈᲇᛷ) obj;
                ᲁᛴᲀᛳ r8 = (ᲁᛴᲀᛳ) obj2;
                if (r5 != null) {
                    return r5;
                }
                if (r8 instanceof ᛷᲈᲇᛷ) {
                    return (ᛷᲈᲇᛷ) r8;
                }
                return null;
            case 5:
                ᲇᲈᛱ r9 = (ᲇᲈᛱ) obj;
                ᲁᛴᲀᛳ r10 = (ᲁᛴᲀᛳ) obj2;
                if (r10 instanceof ᛷᲈᲇᛷ) {
                    ᛷᲈᲇᛷ r11 = (ᛷᲈᲇᛷ) r10;
                    ᲁᲇᛷᛱ r4 = r9.ᛶᛴᛵᲁ;
                    Object obj3 = r11.ᛲᛲᛸᲈ();
                    Object[] objArr = r9.ᲈᛵᲇᛶ;
                    int i = r9.ᛸᛲᛵᲁ;
                    objArr[i] = obj3;
                    ᛷᲈᲇᛷ[] r12 = r9.ᲇᛲᛲᛳ;
                    r9.ᛸᛲᛵᲁ = i + 1;
                    r12[i] = r11;
                }
                return r9;
            case 6:
                ((Integer) obj2).getClass();
                ᲀᛵᛴᛶ.ᲇᛲᛲᛳ((ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1));
                return r1;
            default:
                View view = (View) obj;
                ᛵᛷᲀᛵ r13 = (ᛵᛷᲀᛵ) obj2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-924599629385728L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-924621104222208L);
                float translationX = view.getTranslationX();
                float f = r13.ᛶᛴᛵᲁ;
                if (translationX != f) {
                    view.setTranslationX(f);
                }
                float translationY = view.getTranslationY();
                float f2 = r13.ᲈᛵᲇᛶ;
                if (translationY != f2) {
                    view.setTranslationY(f2);
                }
                float scaleX = view.getScaleX();
                float f3 = r13.ᲇᛲᛲᛳ;
                if (scaleX != f3) {
                    view.setScaleX(f3);
                }
                float scaleY = view.getScaleY();
                float f4 = r13.ᛸᛲᛵᲁ;
                if (scaleY != f4) {
                    view.setScaleY(f4);
                }
                return r1;
        }
    }

    public /* synthetic */ ᛵᛳᲇᛴ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }
}
