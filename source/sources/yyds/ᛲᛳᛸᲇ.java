package yyds;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᛳᛸᲇ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Context ᛲᛴᲁᛷ;
    public final /* synthetic */ boolean ᛵᛷᛶ;
    public final /* synthetic */ Comment ᛶᛲᲁᲀ;
    public final /* synthetic */ String ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ Integer ᲁᛱᲇᛳ;
    public final /* synthetic */ Aweme ᲁᲈᛳᛸ;
    public final /* synthetic */ boolean ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛳᛸᲇ(String str, Aweme aweme, Comment comment, Integer num, Context context, boolean z, boolean z2, ᛲᛲᛷ r8) {
        super(2, r8);
        this.ᛷᲈᛸᲀ = str;
        this.ᲁᲈᛳᛸ = aweme;
        this.ᛶᛲᲁᲀ = comment;
        this.ᲁᛱᲇᛳ = num;
        this.ᛲᛴᲁᛷ = context;
        this.ᲇᲈᛱᛵ = z;
        this.ᛵᛷᛶ = z2;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        Context context = this.ᛲᛴᲁᛷ;
        boolean z = this.ᲀᛵᛵᲁ;
        try {
            if (!z) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲇᲈᲀᛸ r1 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                String str = this.ᛷᲈᛸᲀ;
                Aweme aweme = this.ᲁᲈᛳᛸ;
                Comment comment = this.ᛶᛲᲁᲀ;
                Integer num = this.ᲁᛱᲇᛳ;
                Context context2 = this.ᛲᛴᲁᛷ;
                boolean z2 = this.ᲇᲈᛱᛵ;
                boolean z3 = this.ᛵᛷᛶ;
                this.ᲀᛵᛵᲁ = true;
                obj = r1.ᲈᛵᲇᛶ(str, aweme, comment, num, context2, z2, z3, this);
                ᛱᲇᛶ r10 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj == r10) {
                    return r10;
                }
            } else {
                if (!z) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-685138022764544L));
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            ᛵᲈᛲᛷ r11 = (ᛵᲈᛲᛷ) obj;
            Object obj2 = r11.ᛴᛱᛲᛵ;
            Object obj3 = r11.ᛲᛲᛸᲈ;
            if (((Boolean) obj2).booleanValue()) {
                ᲇᲈᲀᛸ r12 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᲇᲈᲀᛸ.ᛷᲈᛸᲀ(context, (String) r11.ᲁᲈᲁᛶ);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-685017763680256L));
                ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context);
            } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-685039238516736L))) {
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-685056418385920L) + ((String) obj3));
            }
        } catch (Exception e) {
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-685086483156992L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-685107957993472L) + e.getMessage());
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛲᛳᛸᲇ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r11) {
        return new ᛲᛳᛸᲇ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, r11);
    }
}
