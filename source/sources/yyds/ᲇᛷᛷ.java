package yyds;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛷᛷ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛲᛴᲁᛷ;
    public final /* synthetic */ long ᛵᛷᛶ;
    public final /* synthetic */ ᛸᛴᲇ ᛵᲇᛴᲇ;
    public final /* synthetic */ String ᛶᛲᲁᲀ;
    public final /* synthetic */ String ᛷᲈᛸᲀ;
    public final /* synthetic */ String ᛸᛳᛶᲁ;
    public final /* synthetic */ ᛶᛸᲁᛴ ᛸᛴᲈᛳ;
    public byte ᲀᛵᛵᲁ;
    public final /* synthetic */ String ᲁᛱᲇᛳ;
    public final /* synthetic */ String ᲁᛵᲀᛵ;
    public final /* synthetic */ String ᲁᲈᛳᛸ;
    public final /* synthetic */ String ᲇᲈᛱᛵ;
    public final /* synthetic */ String ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛷᛷ(String str, String str2, String str3, String str4, String str5, String str6, long j, String str7, String str8, String str9, ᛸᛴᲇ r12, ᛶᛸᲁᛴ r13, ᛲᛲᛷ r14) {
        super(2, r14);
        this.ᛷᲈᛸᲀ = str;
        this.ᲁᲈᛳᛸ = str2;
        this.ᛶᛲᲁᲀ = str3;
        this.ᲁᛱᲇᛳ = str4;
        this.ᛲᛴᲁᛷ = str5;
        this.ᲇᲈᛱᛵ = str6;
        this.ᛵᛷᛶ = j;
        this.ᛸᛳᛶᲁ = str7;
        this.ᲁᛵᲀᛵ = str8;
        this.ᲈᛶᛱᛳ = str9;
        this.ᛵᲇᛴᲇ = r12;
        this.ᛸᛴᲈᛳ = r13;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f4, code lost:
    
        if (r0 != r8) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x012c, code lost:
    
        if (r0 == r8) goto L36;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        byte b;
        Object obj3;
        byte b2 = this.ᲀᛵᛵᲁ;
        ᛶᛸᲁᛴ r3 = this.ᛸᛴᲈᛳ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            if (b2 != 0) {
                if (b2 == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    b = 0;
                } else {
                    if (b2 != 2) {
                        if (b2 != 3) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405505587023872L));
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        obj2 = obj;
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj3 = obj;
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            String str = this.ᛷᲈᛸᲀ;
            int length = str.length();
            String str2 = this.ᲁᛱᲇᛳ;
            String str3 = this.ᛲᛴᲁᛷ;
            if (length == 0) {
                if (str3.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405363853103104L)) && str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405376738004992L))) {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405389622906880L);
                } else {
                    str = str3.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405411097743360L)) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405423982645248L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405449752449024L);
                }
            }
            String str4 = str;
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            sb.append('_');
            sb.append(UUID.randomUUID());
            ᛲᲁᛶᛱ r10 = new ᛲᲁᛶᛱ(sb.toString(), this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, str2, str3, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, System.currentTimeMillis(), this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, str4);
            ᲈᲀᲇᛳ r0 = (ᲈᲀᲇᛳ) this.ᛵᲇᛴᲇ.ᛲᛲᛸᲈ;
            this.ᲀᛵᛵᲁ = (byte) 1;
            b = 0;
            if (ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᲀᲇᲀᛸ(r0, r10, (byte) 0), false, true) != r8) {
            }
            return r8;
            ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛸᲈᲁᲁ r4 = new ᛸᲈᲁᲁ(r3, null, b);
            this.ᲀᛵᛵᲁ = (byte) 2;
            obj3 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r4, this);
        } catch (Exception e) {
            String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405484112187392L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e);
            ᛳᛶᲈᲇ r5 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r6 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛸᲈᲁᲁ r7 = new ᛸᲈᲁᲁ(r3, null, (byte) 1);
            this.ᲀᛵᛵᲁ = (byte) 3;
            obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r6, r7, this);
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲇᛷᛷ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r17) {
        return new ᲇᛷᛷ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, r17);
    }
}
