package yyds;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛷᲈᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Aweme ᛲᛴᲁᛷ;
    public final /* synthetic */ String ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ String ᲁᛱᲇᛳ;
    public final /* synthetic */ Context ᲁᲈᛳᛸ;
    public final /* synthetic */ Integer ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲈᛷᲈᛶ(Context context, String str, String str2, Aweme aweme, Integer num, ᛲᛲᛷ r6, byte b) {
        super(2, r6);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = context;
        this.ᛶᛲᲁᲀ = str;
        this.ᲁᛱᲇᛳ = str2;
        this.ᛲᛴᲁᛷ = aweme;
        this.ᲇᲈᛱᛵ = num;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r9 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛱᲇᛶ r10 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                boolean z = this.ᛷᲈᛸᲀ;
                if (z) {
                    if (z) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r9;
                    }
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-938223265648640L));
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛴᛳᛳᛵ r0 = ᛴᛳᛳᛵ.ᛶᛲᲁᲀ;
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-938193200877568L);
                this.ᛷᲈᛸᲀ = true;
                return r0.ᛶᛵ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, str, this.ᛲᛴᲁᛷ, null, this.ᲇᲈᛱᛵ, this) == r10 ? r10 : r9;
            default:
                boolean z2 = this.ᛷᲈᛸᲀ;
                if (!z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1304974818021376L);
                    this.ᛷᲈᛸᲀ = true;
                    return ᛴᛳᛳᛵ.ᛴᛸᲁᛷ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, str2, this.ᛲᛴᲁᛷ, null, this.ᲇᲈᛱᛵ, this, 32) == r10 ? r10 : r9;
                }
                if (z2) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r9;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1305004882792448L));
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
        }
        return ((ᲈᛷᲈᛶ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r11) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲈᛷᲈᛶ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, r11, (byte) 0);
            default:
                return new ᲈᛷᲈᛶ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, r11, (byte) 1);
        }
    }
}
