package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᛳᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public Object ᛲᛴᲁᛷ;
    public final /* synthetic */ Object ᛵᛷᛶ;
    public Object ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ = 0;
    public Object ᲁᛱᲇᛳ;
    public Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᲈᛳᛵ(Context context, String str, AlertDialog alertDialog, TextView textView, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᲁᛱᲇᛳ = context;
        this.ᛲᛴᲁᛷ = str;
        this.ᲇᲈᛱᛵ = alertDialog;
        this.ᛵᛷᛶ = textView;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲈᲈᛳᛵ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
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
        }
        return ((ᲈᲈᛳᛵ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r12) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛵᛷᛶ;
        Object obj3 = this.ᲇᲈᛱᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲈᲈᛳᛵ((Context) this.ᲁᛱᲇᛳ, (String) this.ᛲᛴᲁᛷ, (AlertDialog) obj3, (TextView) obj2, r12);
            case 1:
                ᲈᲈᛳᛵ r10 = new ᲈᲈᛳᛵ((ᲇᛷᛶᛵ) obj3, (ᲀᛸᲁᛱ) obj2, r12);
                r10.ᛲᛴᲁᛷ = obj;
                return r10;
            default:
                return new ᲈᲈᛳᛵ((ᲇᛱᛳᛶ) this.ᛶᛲᲁᲀ, (String) this.ᲁᛱᲇᛳ, (String) obj3, (byte[]) obj2, r12);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᲈᛳᛵ(ᲇᛱᛳᛶ r2, String str, String str2, byte[] bArr, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᛶᛲᲁᲀ = r2;
        this.ᲁᛱᲇᛳ = str;
        this.ᲇᲈᛱᛵ = str2;
        this.ᛵᛷᛶ = bArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᲈᛳᛵ(ᲇᛷᛶᛵ r2, ᲀᛸᲁᛱ r3, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᲇᲈᛱᛵ = r2;
        this.ᛵᛷᛶ = r3;
    }
}
