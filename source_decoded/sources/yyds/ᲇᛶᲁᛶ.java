package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᲁᛶ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public int ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᛲᛴᲁᛷ;
    public final /* synthetic */ boolean ᛶᛲᲁᲀ;
    public /* synthetic */ ᛲᛲᛷ ᛷᲈᛸᲀ;
    public long ᛸᛳᛱᛷ;
    public byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᛴᛶᛵ ᲁᛱᲇᛳ;
    public final /* synthetic */ int ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛶᲁᛶ(int i, boolean z, ᛶᛴᛶᛵ r3, ᛶᛴᛶᛵ r4, ᛲᛲᛷ r5) {
        super(r5);
        this.ᲁᲈᛳᛸ = i;
        this.ᛶᛲᲁᲀ = z;
        this.ᲁᛱᲇᛳ = r3;
        this.ᛲᛴᲁᛷ = r4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (r2 != r8) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a8, code lost:
    
        if (r11 == r8) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00aa, code lost:
    
        return r8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a8 -> B:20:0x00ab). Please report as a decompilation issue!!! */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        int i;
        int i2;
        long j;
        Object obj3;
        Object next;
        ᛴᛶᛵᲁ r1 = (ᛴᛶᛵᲁ) this.ᛷᲈᛸᲀ;
        byte b = this.ᲀᛵᛵᲁ;
        ᛶᛴᛶᛵ r3 = this.ᲁᛱᲇᛳ;
        byte b2 = 2;
        Object obj4 = null;
        ᛶᛴᛶᛵ r7 = this.ᛲᛴᲁᛷ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (b != 0) {
            if (b == 1) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj2 = obj;
            } else {
                if (b != 2) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.ᛸᛳᛱᛷ;
                i = this.ᲁᲈᲁᛶ;
                i2 = this.ᛲᛲᛸᲈ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj3 = obj;
            }
            ᛵᛷᲁᛴ r11 = (ᛵᛷᲁᛴ) obj3;
            Iterator it = r11.ᛶᛴᛵᲁ.iterator();
            do {
                if (!it.hasNext()) {
                    next = obj4;
                    break;
                }
                next = it.next();
            } while (!ᛶᛸᛵᛶ.ᛲᛴᲁᛷ(((ᲈᛱᛴᲀ) next).ᛶᛴᛵᲁ, j));
            ᲈᛱᛴᲀ r13 = (ᲈᛱᛴᲀ) next;
            if ((r13 != null || (r13 = (ᲈᛱᛴᲀ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r11.ᛶᛴᛵᲁ)) != null) && r13.ᛸᛲᛵᲁ) {
                ᲇᲀᛶᛲ r4 = ᛳᲁᛲᲁ.ᲈᛶᛱᛳ(r13.ᲇᛲᛲᛳ, ((ᛸᲇᛵᛶ) r7.getValue()).ᛶᛴᛵᲁ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ);
                ((ᛶᲀᲇᲁ) r3.getValue()).ᛴᛱᛲᛵ(new Integer(((Number) r4.ᛴᛱᛲᛵ).intValue()), new Integer(((Number) r4.ᛲᛲᛸᲈ).intValue()));
                r13.ᛶᛴᛵᲁ();
                b2 = 2;
                obj4 = null;
                this.ᛷᲈᛸᲀ = r1;
                this.ᛲᛲᛸᲈ = i2;
                this.ᲁᲈᲁᛶ = i;
                this.ᛸᛳᛱᛷ = j;
                this.ᲀᛵᛵᲁ = b2;
                obj3 = r1.ᲇᛲᛲᛳ(ᛴᛳᲁᛸ.ᛲᛲᛸᲈ, this);
            }
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        this.ᛷᲈᛸᲀ = r1;
        this.ᲀᛵᛵᲁ = (byte) 1;
        obj2 = ᛴᛵᛶᲁ.ᲈᛵᲇᛶ(r1, this);
        ᲈᛱᛴᲀ r2 = (ᲈᛱᛴᲀ) obj2;
        if (((int) (((ᛸᲇᛵᛶ) r7.getValue()).ᛶᛴᛵᲁ >> 32)) != 0 && ((int) (((ᛸᲇᛵᛶ) r7.getValue()).ᛶᛴᛵᲁ & 4294967295L)) != 0) {
            ᲇᲀᛶᛲ r5 = ᛳᲁᛲᲁ.ᲈᛶᛱᛳ(r2.ᲇᛲᛲᛳ, ((ᛸᲇᛵᛶ) r7.getValue()).ᛶᛴᛵᲁ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ);
            int iIntValue = ((Number) r5.ᛴᛱᛲᛵ).intValue();
            int iIntValue2 = ((Number) r5.ᛲᛲᛸᲈ).intValue();
            ((ᛶᲀᲇᲁ) r3.getValue()).ᛴᛱᛲᛵ(new Integer(iIntValue), new Integer(iIntValue2));
            long j2 = r2.ᛶᛴᛵᲁ;
            i = iIntValue2;
            i2 = iIntValue;
            j = j2;
            this.ᛷᲈᛸᲀ = r1;
            this.ᛲᛲᛸᲈ = i2;
            this.ᲁᲈᲁᛶ = i;
            this.ᛸᛳᛱᛷ = j;
            this.ᲀᛵᛵᲁ = b2;
            obj3 = r1.ᲇᛲᛲᛳ(ᛴᛳᲁᛸ.ᛲᛲᛸᲈ, this);
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲇᛶᲁᛶ) ᲁᲈᛳᛸ((ᛴᛶᛵᲁ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        ᲇᛶᲁᛶ r0 = new ᲇᛶᲁᛶ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, r8);
        r0.ᛷᲈᛸᲀ = (ᛲᛲᛷ) obj;
        return r0;
    }
}
