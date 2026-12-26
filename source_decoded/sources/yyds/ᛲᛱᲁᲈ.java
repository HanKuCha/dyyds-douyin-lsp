package yyds;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᲁᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public Object ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public /* synthetic */ Object ᲁᛱᲇᛳ;
    public Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛱᲁᲈ(Aweme aweme, TextView textView, String str, String str2, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲀᛵᛵᲁ = (byte) 6;
        this.ᲁᲈᛳᛸ = aweme;
        this.ᛲᛴᲁᛷ = textView;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
    
        if (r11 != r6) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0085, code lost:
    
        if (r11 == r6) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object ᛵᛷᛶ(Object obj) {
        ᛱᲇᲇᲀ r0 = (ᛱᲇᲇᲀ) this.ᛲᛴᲁᛷ;
        byte b = this.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r4 = null;
        byte b2 = 1;
        ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            if (b == 0) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲈᲀᲇᛳ r11 = (ᲈᲀᲇᛳ) ((ᛸᛴᲇ) this.ᲁᲈᛳᛸ).ᛲᛲᛸᲈ;
                String str = (String) this.ᛶᛲᲁᲀ;
                String str2 = (String) this.ᲁᛱᲇᛳ;
                this.ᛷᲈᛸᲀ = (byte) 1;
                r11.getClass();
                obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r11.ᛶᛴᛵᲁ, this, new ᛷᛸᛵᲈ("DELETE FROM ward_items WHERE awemeId = ? AND cid = ?", str, str2, b2), false, true);
                if (obj != r6) {
                }
                return r6;
            }
            if (b == 1) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } else {
                if (b != 2) {
                    if (b != 3) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            int iIntValue = ((Number) obj).intValue();
            ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᲈᲀᛲᛷ r7 = new ᲈᲀᛲᛷ(r0, iIntValue, r4, b2);
            this.ᛷᲈᛸᲀ = (byte) 2;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r7, this);
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("执行失败", e);
            ᛳᛶᲈᲇ r12 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r13 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛷᲁᲇᛱ r3 = new ᛷᲁᲇᛱ(r0, r4, (byte) 11);
            this.ᛷᲈᛸᲀ = (byte) 3;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r13, r3, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r1, r5, r10) == r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r11, r1, r10) == r6) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object ᛸᛳᛶᲁ(Object obj) {
        ᛷᛱᲁᛳ r0 = (ᛷᛱᲁᛳ) this.ᛲᛴᲁᛷ;
        byte b = this.ᛷᲈᛸᲀ;
        byte b2 = 2;
        ᛲᛲᛷ r4 = null;
        ᛱᲇᛶ r6 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            if (b != 0) {
                if (b == 1) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                } else {
                    if (b != 2 && b != 3) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᲈᲀᲇᛳ r11 = (ᲈᲀᲇᛳ) ((ᛸᛴᲇ) this.ᲁᲈᛳᛸ).ᛲᛲᛸᲈ;
            String str = (String) this.ᛶᛲᲁᲀ;
            String str2 = (String) this.ᲁᛱᲇᛳ;
            this.ᛷᲈᛸᲀ = (byte) 1;
            r11.getClass();
            obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r11.ᛶᛴᛵᲁ, this, new ᛷᛸᛵᲈ("UPDATE ward_items SET category = ? WHERE category = ?", str2, str, b2), false, true);
            if (obj != r6) {
            }
            return r6;
            int iIntValue = ((Number) obj).intValue();
            ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᲈᲀᛲᛷ r5 = new ᲈᲀᛲᛷ(r0, iIntValue, r4, (byte) 4);
            this.ᛷᲈᛸᲀ = (byte) 2;
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("修改插眼分类失败", e);
            ᛳᛶᲈᲇ r12 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r13 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛷᲁᲇᛱ r3 = new ᛷᲁᲇᛱ(r0, r4, (byte) 18);
            this.ᛷᲈᛸᲀ = (byte) 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:146:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:148:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:150:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:158:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:160:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:165:0x0406 A[Catch: CancellationException -> 0x0424, TryCatch #12 {CancellationException -> 0x0424, blocks: (B:163:0x0400, B:165:0x0406, B:168:0x0414, B:170:0x0418), top: B:276:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0413  */
    /* JADX WARN: Code duplicated, block: B:168:0x0414 A[Catch: CancellationException -> 0x0424, TryCatch #12 {CancellationException -> 0x0424, blocks: (B:163:0x0400, B:165:0x0406, B:168:0x0414, B:170:0x0418), top: B:276:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0418 A[Catch: CancellationException -> 0x0424, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x0424, blocks: (B:163:0x0400, B:165:0x0406, B:168:0x0414, B:170:0x0418), top: B:276:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0436  */
    /* JADX WARN: Code duplicated, block: B:249:0x0622 A[Catch: Exception -> 0x0635, CancellationException -> 0x0672, all -> 0x0674, TryCatch #10 {all -> 0x0674, blocks: (B:233:0x057b, B:247:0x05de, B:249:0x0622, B:250:0x0625, B:260:0x063b, B:264:0x0673, B:236:0x058b, B:245:0x05cb, B:239:0x0596, B:243:0x05c3), top: B:273:0x0575 }] */
    /* JADX WARN: Code duplicated, block: B:307:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x0411 -> B:178:0x0433). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x0416 -> B:178:0x0433). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x0421 -> B:178:0x0433). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:176:0x0430 -> B:132:0x035b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:179:0x0436 -> B:142:0x039b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 1718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛲᛱᲁᲈ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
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
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
        }
        return ((ᛲᛱᲁᲈ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r12) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛲᛴᲁᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛲᛱᲁᲈ((ᲁᛸᛲᛶ) this.ᲁᲈᛳᛸ, (String) this.ᛶᛲᲁᲀ, (ᲇᲈᛳᛲ) obj2, (String) this.ᲁᛱᲇᛳ, r12);
            case 1:
                return new ᛲᛱᲁᲈ((Comment) this.ᛶᛲᲁᲀ, (Context) this.ᲁᛱᲇᛳ, (Dialog) obj2, r12);
            case 2:
                ᛲᛱᲁᲈ r10 = new ᛲᛱᲁᲈ((ᲁᲁᲀᛶ) obj2, r12);
                r10.ᲁᛱᲇᛳ = obj;
                return r10;
            case 3:
                return new ᛲᛱᲁᲈ((Context) this.ᲁᲈᛳᛸ, (Uri) this.ᛶᛲᲁᲀ, (ᛵᲈᲈᛷ) this.ᲁᛱᲇᛳ, (ᲇᲈᲁᲈ) obj2, r12, (byte) 3);
            case 4:
                return new ᛲᛱᲁᲈ((ᛵᛱᲇᛷ) this.ᲁᲈᛳᛸ, (ᛴᛲᛲᛱ) this.ᛶᛲᲁᲀ, (ᛶᛵᲇᛴ) this.ᲁᛱᲇᛳ, (Float) obj2, r12, (byte) 4);
            case 5:
                return new ᛲᛱᲁᲈ((Activity) this.ᲁᲈᛳᛸ, (Uri) this.ᛶᛲᲁᲀ, (ᲁᛸ) this.ᲁᛱᲇᛳ, (ᲇᲇᛷᛷ) obj2, r12, (byte) 5);
            case 6:
                return new ᛲᛱᲁᲈ((Aweme) this.ᲁᲈᛳᛸ, (TextView) obj2, (String) this.ᛶᛲᲁᲀ, (String) this.ᲁᛱᲇᛳ, r12);
            case 7:
                return new ᛲᛱᲁᲈ((ᛸᛴᲇ) this.ᲁᲈᛳᛸ, (String) this.ᛶᛲᲁᲀ, (String) this.ᲁᛱᲇᛳ, (ᛱᲇᲇᲀ) obj2, r12, (byte) 7);
            case 8:
                return new ᛲᛱᲁᲈ((ᛸᛴᲇ) this.ᲁᲈᛳᛸ, (String) this.ᛶᛲᲁᲀ, (String) this.ᲁᛱᲇᛳ, (ᛷᛱᲁᛳ) obj2, r12, (byte) 8);
            default:
                return new ᛲᛱᲁᲈ((Context) obj2, (String) this.ᛶᛲᲁᲀ, (String) this.ᲁᛱᲇᛳ, r12);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛱᲁᲈ(Comment comment, Context context, Dialog dialog, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = (byte) 1;
        this.ᛶᛲᲁᲀ = comment;
        this.ᲁᛱᲇᛳ = context;
        this.ᛲᛴᲁᛷ = dialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛱᲁᲈ(Context context, String str, String str2, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = (byte) 9;
        this.ᛲᛴᲁᛷ = context;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛲᛱᲁᲈ(Object obj, Object obj2, Object obj3, Object obj4, ᛲᛲᛷ r5, byte b) {
        super(2, r5);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = obj;
        this.ᛶᛲᲁᲀ = obj2;
        this.ᲁᛱᲇᛳ = obj3;
        this.ᛲᛴᲁᛷ = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛱᲁᲈ(ᲁᛸᛲᛶ r2, String str, ᲇᲈᛳᛲ r4, String str2, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲀᛵᛵᲁ = (byte) 0;
        this.ᲁᲈᛳᛸ = r2;
        this.ᛶᛲᲁᲀ = str;
        this.ᛲᛴᲁᛷ = r4;
        this.ᲁᛱᲇᛳ = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛱᲁᲈ(ᲁᲁᲀᛶ r2, ᛲᛲᛷ r3) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = (byte) 2;
        this.ᛲᛴᲁᛷ = r2;
    }
}
