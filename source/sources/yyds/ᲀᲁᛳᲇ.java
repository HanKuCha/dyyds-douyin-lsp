package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᲁᛳᲇ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ int ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛸᛴᲇ ᛷᲈᛸᲀ;
    public byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲁᛲᲁᲀ ᲁᛱᲇᛳ;
    public final /* synthetic */ String ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᲁᛳᲇ(ᛸᛴᲇ r1, String str, int i, ᲁᛲᲁᲀ r4, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᛷᲈᛸᲀ = r1;
        this.ᲁᲈᛳᛸ = str;
        this.ᛶᛲᲁᲀ = i;
        this.ᲁᛱᲇᛳ = r4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r11, r4, r10) == r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00cf, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r11, r0, r10) == r6) goto L26;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᲁᛲᲁᲀ r1 = this.ᲁᛱᲇᛳ;
        byte b2 = 1;
        ᛲᛲᛷ r5 = null;
        ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            if (b != 0) {
                if (b == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                } else {
                    if (b != 2 && b != 3) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1399975199641600L));
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᲈᲀᲇᛳ r11 = (ᲈᲀᲇᛳ) this.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ;
            String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(this.ᲁᲈᛳᛸ).toString();
            int i = this.ᛶᛲᲁᲀ;
            this.ᲀᛵᛵᲁ = (byte) 1;
            r11.getClass();
            obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r11.ᛶᛴᛵᲁ, this, new ᛷᛴᛳᛶ(b2, i, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1367762944921600L), string), true, false);
            if (obj != r6) {
            }
            return r6;
            List<ᛴᛶᛲᲇ> list = (List) obj;
            ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
            for (ᛴᛶᛲᲇ r4 : list) {
                arrayList.add(new ᛲᲁᲇᛶ(r4.ᛶᛴᛵᲁ, r4.ᲈᛵᲇᛶ));
            }
            ᛳᛶᲈᲇ r12 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r13 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛷᲁᛷᛷ r7 = new ᛷᲁᛷᛷ(r1, arrayList, null, (byte) 20);
            this.ᲀᛵᛵᲁ = (byte) 2;
        } catch (Exception e) {
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1399953724805120L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
            ᛳᛶᲈᲇ r14 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r15 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛷᲁᲇᛱ r0 = new ᛷᲁᲇᛱ(r1, r5, (byte) 12);
            this.ᲀᛵᛵᲁ = (byte) 3;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲀᲁᛳᲇ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        return new ᲀᲁᛳᲇ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r8);
    }
}
