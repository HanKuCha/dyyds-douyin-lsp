package yyds;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛵᲀᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public ᛵᲀᛲᲀ ᛲᛴᲁᛷ;
    public boolean ᛵᛷᛶ;
    public final /* synthetic */ Aweme ᛵᲇᛴᲇ;
    public int ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public final /* synthetic */ List ᛸᛳᛶᲁ;
    public int ᲀᛵᛵᲁ;
    public AtomicBoolean ᲁᛱᲇᛳ;
    public final /* synthetic */ ArrayList ᲁᛵᲀᛵ;
    public int ᲁᲈᛳᛸ;
    public Iterator ᲇᲈᛱᛵ;
    public final /* synthetic */ Context ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛵᲀᲈ(List list, ArrayList arrayList, Context context, Aweme aweme, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᛸᛳᛶᲁ = list;
        this.ᲁᛵᲀᛵ = arrayList;
        this.ᲈᛶᛱᛳ = context;
        this.ᛵᲇᛴᲇ = aweme;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0066  */
    /* JADX WARN: Code duplicated, block: B:15:0x0076  */
    /* JADX WARN: Code duplicated, block: B:18:0x0085 A[Catch: Exception -> 0x00cf, TryCatch #0 {Exception -> 0x00cf, blocks: (B:16:0x007f, B:18:0x0085, B:21:0x0097), top: B:44:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x0113  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b6 -> B:26:0x00bd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛱᛵᲀᲈ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛱᛵᲀᲈ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r8) {
        return new ᛱᛵᲀᲈ(this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, r8);
    }
}
