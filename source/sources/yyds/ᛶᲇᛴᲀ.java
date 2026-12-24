package yyds;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲇᛴᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public Object ᛲᛴᲁᛷ;
    public final /* synthetic */ Context ᛳᲈᲁᛲ;
    public String ᛵᛷᛶ;
    public int ᛵᲇᛴᲇ;
    public /* synthetic */ Object ᛶᛱᛳᛸ;
    public ᛷᛷᛳᛸ ᛶᛲᲁᲀ;
    public AtomicReference ᛷᲈᛸᲀ;
    public String ᛸᛳᛶᲁ;
    public int ᛸᛴᲈᛳ;
    public AtomicBoolean ᲀᛵᛵᲁ;
    public ᛷᛳᛳᲀ ᲁᛱᲇᛳ;
    public ᛶᛴᲁᲇ ᲁᛵᲀᛵ;
    public ᛷᛷᛳᛸ ᲁᲈᛳᛸ;
    public Aweme ᲇᲈᛱᛵ;
    public final /* synthetic */ ArrayList ᲇᲈᛷᲈ;
    public byte ᲈᛴᛱᲇ;
    public int ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᲇᛴᲀ(ArrayList arrayList, Context context, ᛲᛲᛷ r3) {
        super(2, r3);
        this.ᲇᲈᛷᲈ = arrayList;
        this.ᛳᲈᲁᛲ = context;
    }

    /* JADX WARN: Code duplicated, block: B:258:0x0248 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0210 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x019e  */
    /* JADX WARN: Code duplicated, block: B:49:0x01ac A[Catch: all -> 0x057f, TRY_LEAVE, TryCatch #18 {all -> 0x057f, blocks: (B:47:0x01a0, B:49:0x01ac, B:52:0x01bc), top: B:281:0x01a0 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0216 A[Catch: all -> 0x0502, TRY_LEAVE, TryCatch #20 {all -> 0x0502, blocks: (B:62:0x0210, B:64:0x0216, B:68:0x0232), top: B:285:0x0210 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0239  */
    /* JADX WARN: Code duplicated, block: B:80:0x0288  */
    /* JADX WARN: Code duplicated, block: B:81:0x028b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0137: MOVE (r10 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:312), block:B:37:0x0136 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0136: MOVE (r7 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:311), block:B:37:0x0136 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:168:0x04a6 -> B:13:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:203:0x0558 -> B:283:0x0198). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 1638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛶᲇᛴᲀ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛶᲇᛴᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        ᛶᲇᛴᲀ r0 = new ᛶᲇᛴᲀ(this.ᲇᲈᛷᲈ, this.ᛳᲈᲁᛲ, r4);
        r0.ᛶᛱᛳᛸ = obj;
        return r0;
    }
}
