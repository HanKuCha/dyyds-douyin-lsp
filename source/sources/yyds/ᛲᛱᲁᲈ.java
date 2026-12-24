package yyds;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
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

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
    
        if (r11 != r6) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00aa, code lost:
    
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
                obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r11.ᛶᛴᛵᲁ, this, new ᛷᛸᛵᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1375536835727360L), str, str2, b2), false, true);
                if (obj != r6) {
                }
                return r6;
            }
            if (b == 1) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } else {
                if (b != 2) {
                    if (b != 3) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1403295209361408L));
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
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1403273734524928L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
            ᛳᛶᲈᲇ r12 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r13 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛷᲁᲇᛱ r3 = new ᛷᲁᲇᛱ(r0, r4, (byte) 11);
            this.ᛷᲈᛸᲀ = (byte) 3;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r13, r3, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r1, r5, r10) == r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00aa, code lost:
    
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
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1337337396596736L));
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
            obj = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r11.ᛶᛴᛵᲁ, this, new ᛷᛸᛵᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1375051504422912L), str2, str, b2), false, true);
            if (obj != r6) {
            }
            return r6;
            int iIntValue = ((Number) obj).intValue();
            ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᲈᲀᛲᛷ r5 = new ᲈᲀᛲᛷ(r0, iIntValue, r4, (byte) 4);
            this.ᛷᲈᛸᲀ = (byte) 2;
        } catch (Exception e) {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1337298741891072L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
            ᛳᛶᲈᲇ r12 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r13 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛷᲁᲇᛱ r3 = new ᛷᲁᲇᛱ(r0, r4, (byte) 18);
            this.ᛷᲈᛸᲀ = (byte) 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0414  */
    /* JADX WARN: Code duplicated, block: B:146:0x041d  */
    /* JADX WARN: Code duplicated, block: B:148:0x042b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0430  */
    /* JADX WARN: Code duplicated, block: B:153:0x043b  */
    /* JADX WARN: Code duplicated, block: B:155:0x044a  */
    /* JADX WARN: Code duplicated, block: B:158:0x046c  */
    /* JADX WARN: Code duplicated, block: B:160:0x046f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0479 A[Catch: CancellationException -> 0x0497, TryCatch #3 {CancellationException -> 0x0497, blocks: (B:163:0x0473, B:165:0x0479, B:168:0x0487, B:170:0x048b), top: B:272:0x0473 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0486  */
    /* JADX WARN: Code duplicated, block: B:168:0x0487 A[Catch: CancellationException -> 0x0497, TryCatch #3 {CancellationException -> 0x0497, blocks: (B:163:0x0473, B:165:0x0479, B:168:0x0487, B:170:0x048b), top: B:272:0x0473 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x048b A[Catch: CancellationException -> 0x0497, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0497, blocks: (B:163:0x0473, B:165:0x0479, B:168:0x0487, B:170:0x048b), top: B:272:0x0473 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:249:0x06c9 A[Catch: Exception -> 0x06dc, CancellationException -> 0x0720, all -> 0x0722, TryCatch #1 {all -> 0x0722, blocks: (B:233:0x0613, B:247:0x067d, B:249:0x06c9, B:250:0x06cc, B:260:0x06e2, B:264:0x0721, B:236:0x062a, B:245:0x066a, B:239:0x0635, B:243:0x0662), top: B:269:0x060d }] */
    /* JADX WARN: Code duplicated, block: B:308:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [byte] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x0484 -> B:178:0x04a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x0489 -> B:178:0x04a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x0494 -> B:178:0x04a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:176:0x04a3 -> B:132:0x03ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:179:0x04a9 -> B:142:0x040e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 1892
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
