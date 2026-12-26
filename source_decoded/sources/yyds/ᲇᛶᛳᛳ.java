package yyds;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛳᛳ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Context ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲇᛶᛳᛳ(Context context, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = context;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Context context = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (!z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ r9 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = true;
                    return r9.ᲇᛲᛲᛳ(context, this) == r4 ? r4 : r1;
                }
                if (z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r1;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (!z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᛴ r10 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = true;
                    return r10.ᲈᛵᲇᛶ(context, this) == r4 ? r4 : r1;
                }
                if (z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r1;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.ᛷᲈᛸᲀ;
                if (!z3) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛵᲀᛲᲀ.ᲀᛱᛶ("恢复中...");
                    ᲈᛴ r11 = ᲈᛴ.ᛶᛴᛵᲁ;
                    this.ᛷᲈᛸᲀ = true;
                    obj2 = r11.ᲁᛱᲇᛳ(context, this);
                    if (obj2 == r4) {
                        return r4;
                    }
                } else {
                    if (!z3) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    obj2 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                }
                ᛵᲀᛲᲀ.ᛶᛵ();
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ((String) obj2);
                }
                Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th == null) {
                    return r1;
                }
                String message = th.getMessage();
                if (message == null) {
                    message = "恢复失败";
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(message);
                return r1;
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
            case 1:
                break;
        }
        return ((ᲇᛶᛳᛳ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲇᛶᛳᛳ(this.ᲁᲈᛳᛸ, r3, (byte) 0);
            case 1:
                return new ᲇᛶᛳᛳ(this.ᲁᲈᛳᛸ, r3, (byte) 1);
            default:
                return new ᲇᛶᛳᛳ(this.ᲁᲈᛳᛸ, r3, (byte) 2);
        }
    }
}
