package yyds;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛱᲈᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public Object ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛱᲈᛵ(ᲇᛱᛳᛶ r2, String str, String str2, boolean z, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲀᛵᛵᲁ = (byte) 20;
        this.ᲁᲈᛳᛸ = r2;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = str2;
        this.ᛷᲈᛸᲀ = z;
    }

    private final Object ᛵᛷᛶ(Object obj) {
        Activity activity = (Activity) this.ᛶᛲᲁᲀ;
        ᛱᛴᛳᛴ r4 = (ᛱᛴᛳᛴ) this.ᲁᲈᛳᛸ;
        List list = (List) r4.ᲇᛲᛲᛳ;
        boolean z = this.ᛷᲈᛸᲀ;
        ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        try {
            if (!z) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1210605796593664L) + list.size());
                ArrayList arrayList = ᛳᛱᲁᲀ.ᛲᛲᛸᲈ.ᲀᲈᛳᲁ(list);
                if (arrayList == null) {
                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1210751825481728L));
                    return r8;
                }
                ᲁᲀᛲ r12 = ᲁᲀᛲ.ᛶᛴᛵᲁ;
                if (!r12.ᛸᛲᛵᲁ(activity, r4)) {
                    r12.ᲈᛵᲇᛶ(r4, false);
                    return r8;
                }
                if (arrayList.isEmpty()) {
                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1210988048683008L));
                    r12.ᲈᛵᲇᛶ(r4, true);
                    return r8;
                }
                ᛳᛶᲈᲇ r13 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r14 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛱᛲᛵᲀ r1 = new ᛱᛲᛵᲀ(activity, this.ᲁᛱᲇᛳ, r4, arrayList, null, (byte) 7);
                this.ᛷᲈᛸᲀ = true;
                obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r14, r1, this);
                ᛱᲇᛶ r11 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj == r11) {
                    return r11;
                }
            } else {
                if (!z) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1211357415870464L));
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            ᲁᲀᛲ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r4, ((Boolean) obj).booleanValue());
            return r8;
        } catch (Throwable th) {
            try {
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1211228566851584L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th);
            } finally {
                ᲁᲀᛲ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r4, false);
            }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x05f4 */
    /* JADX WARN: Code duplicated, block: B:198:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:201:0x05c7 A[Catch: all -> 0x05f4, TryCatch #10 {, blocks: (B:191:0x0598, B:199:0x05bf, B:201:0x05c7, B:202:0x05d4, B:209:0x05e4, B:196:0x05b1, B:211:0x05e7, B:213:0x05ec, B:214:0x05ed, B:195:0x05ac, B:203:0x05d5, B:205:0x05db), top: B:384:0x058c, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x05db A[Catch: all -> 0x05eb, TRY_LEAVE, TryCatch #4 {all -> 0x05eb, blocks: (B:203:0x05d5, B:205:0x05db), top: B:372:0x05d5, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x05e7 A[Catch: all -> 0x05f4, TryCatch #10 {, blocks: (B:191:0x0598, B:199:0x05bf, B:201:0x05c7, B:202:0x05d4, B:209:0x05e4, B:196:0x05b1, B:211:0x05e7, B:213:0x05ec, B:214:0x05ed, B:195:0x05ac, B:203:0x05d5, B:205:0x05db), top: B:384:0x058c, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:372:0x05d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:205:0x05db, B:208:0x05e3], limit reached: 437 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [long] */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r2v54, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v41, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4, types: [yyds.ᛵᛲᛵᛳ, yyds.ᲇᛳᛸᛱ] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:197:0x05bb -> B:199:0x05bf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 2308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲇᛱᲈᛵ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 1:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᲇᲁᛵᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 2:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 3:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 4:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 5:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 6:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 7:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 8:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛲᲀᲀᛶ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 9:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 10:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 11:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 12:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 13:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 14:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 15:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 16:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 17:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 18:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 19:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            default:
                return ((ᲇᛱᲈᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r11) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 0);
            case 1:
                ᲇᛱᲈᛵ r12 = new ᲇᛱᲈᛵ((ᲀᛳᛶᲁ) this.ᛶᛲᲁᲀ, (ᛶᛴᛶᛵ) obj2, r11, (byte) 1);
                r12.ᲁᲈᛳᛸ = obj;
                return r12;
            case 2:
                ᲇᛱᲈᛵ r13 = new ᲇᛱᲈᛵ((ᛷᲁᲈᲈ) this.ᛶᛲᲁᲀ, (ᛲᛸᛶᛲ) obj2, r11, (byte) 2);
                r13.ᲁᲈᛳᛸ = obj;
                return r13;
            case 3:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 3);
            case 4:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 4);
            case 5:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 5);
            case 6:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 6);
            case 7:
                return new ᲇᛱᲈᛵ((Context) this.ᛶᛲᲁᲀ, (String) obj2, r11, (byte) 7);
            case 8:
                ᲇᛱᲈᛵ r14 = new ᲇᛱᲈᛵ((ᛱᲀᛸᲈ) this.ᛶᛲᲁᲀ, (ᲁᲁᲀᛶ) obj2, r11, (byte) 8);
                r14.ᲁᲈᛳᛸ = obj;
                return r14;
            case 9:
                ᲇᛱᲈᛵ r15 = new ᲇᛱᲈᛵ((ᲁᲁᲀᛶ) this.ᛶᛲᲁᲀ, (ᛸᛷᛸᲇ) obj2, r11, (byte) 9);
                r15.ᲁᲈᛳᛸ = obj;
                return r15;
            case 10:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 10);
            case 11:
                return new ᲇᛱᲈᛵ((ᲁᲁᛴ) obj2, r11);
            case 12:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 12);
            case 13:
                ᲇᛱᲈᛵ r16 = new ᲇᛱᲈᛵ((ᛴᛴᛱᛷ) this.ᛶᛲᲁᲀ, (ᛵᛸᛶᲁ) obj2, r11, (byte) 13);
                r16.ᲁᲈᛳᛸ = obj;
                return r16;
            case 14:
                ᲇᛱᲈᛵ r17 = new ᲇᛱᲈᛵ((ᛶᲈᲈᛴ) this.ᛶᛲᲁᲀ, (ᛶᲀᲇᲁ) obj2, r11, (byte) 14);
                r17.ᲁᲈᛳᛸ = obj;
                return r17;
            case 15:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 15);
            case 16:
                ᲇᛱᲈᛵ r18 = new ᲇᛱᲈᛵ((ᛶᲀᲇᲁ) this.ᛶᛲᲁᲀ, (ᛶᛴᛶᛵ) obj2, r11, (byte) 16);
                r18.ᲁᲈᛳᛸ = obj;
                return r18;
            case 17:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 17);
            case 18:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, obj2, r11, (byte) 18);
            case 19:
                return new ᲇᛱᲈᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, r11, (byte) 19);
            default:
                return new ᲇᛱᲈᛵ((ᲇᛱᛳᛶ) this.ᲁᲈᛳᛸ, (String) this.ᛶᛲᲁᲀ, (String) obj2, this.ᛷᲈᛸᲀ, r11);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲇᛱᲈᛵ(Object obj, Object obj2, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᛶᛲᲁᲀ = obj;
        this.ᲁᛱᲇᛳ = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛱᲈᛵ(ᲁᲁᛴ r2, ᛲᛲᛷ r3) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = (byte) 11;
        this.ᲁᛱᲇᛳ = r2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲇᛱᲈᛵ(Object obj, Object obj2, Object obj3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = obj;
        this.ᛶᛲᲁᲀ = obj2;
        this.ᲁᛱᲇᛳ = obj3;
    }
}
