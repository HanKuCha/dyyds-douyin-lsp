package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛶᛲ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛸᛴᲇ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛵᛸᛶᛲ(ᛸᛴᲇ r1, String str, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = r1;
        this.ᛶᛲᲁᲀ = str;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        String str = this.ᛶᛲᲁᲀ;
        ᛸᛴᲇ r7 = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                try {
                    if (!z) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        ᲈᲀᲇᛳ r14 = (ᲈᲀᲇᛳ) r7.ᛲᛲᛸᲈ;
                        this.ᛷᲈᛸᲀ = true;
                        r14.getClass();
                        obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r14.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ("SELECT DISTINCT category FROM ward_items WHERE authorUid = ? AND category IS NOT NULL AND category != '' ORDER BY category ASC", str, (byte) 16), true, false);
                        if (obj == r8) {
                            return r8;
                        }
                    } else {
                        if (!z) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : (Iterable) obj) {
                        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj2)) {
                            arrayList.add(obj2);
                        }
                        break;
                    }
                    return arrayList;
                } catch (Exception e) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("获取历史分类失败", e);
                    return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
            default:
                boolean z2 = this.ᛷᲈᛸᲀ;
                try {
                    if (!z2) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        ᲈᲀᲇᛳ r15 = (ᲈᲀᲇᛳ) r7.ᛲᛲᛸᲈ;
                        this.ᛷᲈᛸᲀ = true;
                        r15.getClass();
                        obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r15.ᛶᛴᛵᲁ, this, new ᛳᲁᛷᲁ("SELECT * FROM ward_items WHERE authorUid = ? AND type = 'user' LIMIT 1", str, (byte) 12), true, false);
                        if (obj == r8) {
                            return r8;
                        }
                    } else {
                        if (!z2) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    return (ᛲᲁᛶᛱ) obj;
                } catch (Exception e2) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("执行失败", e2);
                }
                break;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ((ᛵᛸᛶᛲ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        String str = this.ᛶᛲᲁᲀ;
        ᛸᛴᲇ r2 = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛵᛸᛶᛲ(r2, str, r4, (byte) 0);
            default:
                return new ᛵᛸᛶᛲ(r2, str, r4, (byte) 1);
        }
    }
}
