package yyds;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᛳᛲ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Aweme ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Context ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛷᛵᛳᛲ(Context context, Aweme aweme, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = context;
        this.ᛶᛲᲁᲀ = aweme;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Aweme aweme = this.ᛶᛲᲁᲀ;
        Context context = this.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (!z) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛴᛳᛳᛵ r8 = ᛴᛳᛳᛵ.ᛶᛲᲁᲀ;
                    this.ᛷᲈᛸᲀ = true;
                    return r8.ᲁᛵᲀᛵ(context, aweme, null, this) == r4 ? r4 : r1;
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
                    ᛴᛳᛳᛵ r9 = ᛴᛳᛳᛵ.ᛶᛲᲁᲀ;
                    this.ᛷᲈᛸᲀ = true;
                    return r9.ᲈᛶᛱᛳ(context, aweme, null, this) == r4 ? r4 : r1;
                }
                if (z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r1;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.ᛷᲈᛸᲀ;
                if (!z3) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛴᛳᛳᛵ r10 = ᛴᛳᛳᛵ.ᛶᛲᲁᲀ;
                    this.ᛷᲈᛸᲀ = true;
                    return r10.ᲁᛵᲀᛵ(context, aweme, null, this) == r4 ? r4 : r1;
                }
                if (z3) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r1;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.ᛷᲈᛸᲀ;
                if (!z4) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᛴᛳᛳᛵ r11 = ᛴᛳᛳᛵ.ᛶᛲᲁᲀ;
                    this.ᛷᲈᛸᲀ = true;
                    return r11.ᲈᛶᛱᛳ(context, aweme, null, this) == r4 ? r4 : r1;
                }
                if (z4) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r1;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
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
            case 2:
                break;
        }
        return ((ᛷᛵᛳᛲ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        byte b = this.ᲀᛵᛵᲁ;
        Aweme aweme = this.ᛶᛲᲁᲀ;
        Context context = this.ᲁᲈᛳᛸ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛷᛵᛳᛲ(context, aweme, r4, (byte) 0);
            case 1:
                return new ᛷᛵᛳᛲ(context, aweme, r4, (byte) 1);
            case 2:
                return new ᛷᛵᛳᛲ(context, aweme, r4, (byte) 2);
            default:
                return new ᛷᛵᛳᛲ(context, aweme, r4, (byte) 3);
        }
    }
}
