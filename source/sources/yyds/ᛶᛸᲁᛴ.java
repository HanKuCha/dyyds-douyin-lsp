package yyds;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛶᛸᲁᛴ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛶᛸᲁᛴ(Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [yyds.ᛲᛲᛷ] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.app.Activity] */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        String str;
        String str2;
        String str3;
        byte b = this.ᛴᛱᛲᛵ;
        ?? topActivity = 0;
        String str4 = null;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Context context = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (((Boolean) obj).booleanValue()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625910423752704L));
                    ᲇᲈᲀᛸ r13 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context);
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625944783491072L));
                }
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲇᛶᛳᛳ(context, topActivity, (byte) 0));
                return r2;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343125482016768L);
                ᛳᲁᛲᲁ.ᛳᲈᲁᛲ(context, (ᛳᛵᛳ) obj);
                return r2;
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-389730172145664L);
                ᛳᲁᛲᲁ.ᛳᲈᲁᛲ(context, (ᛳᛵᛳ) obj);
                return r2;
            case 3:
                ᛲᲁᲇᛶ r14 = (ᛲᲁᲇᛶ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177998404882432L);
                topActivity = context instanceof Activity ? (Activity) context : 0;
                if (topActivity == 0) {
                    topActivity = ActivityStack.getTopActivity();
                }
                if (topActivity == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178024174686208L));
                } else {
                    ᲈᲇᛸᛸ r15 = ᲈᲇᛸᛸ.ᛶᛴᛵᲁ;
                    String str5 = r14.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-902918634475520L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-902957289181184L);
                    ᲈᲇᛸᛸ.ᲈᛵᲇᛶ(topActivity, new ᛵᲈᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-902995943886848L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903034598592512L), str5, ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903047483494400L) : str5));
                }
                return r2;
            case 4:
                return Integer.valueOf((int) TypedValue.applyDimension(1, ((Integer) obj).intValue(), context.getResources().getDisplayMetrics()));
            case 5:
                ᛲᲁᛶᛱ r16 = (ᛲᲁᛶᛱ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176177338748928L);
                String str6 = r16.ᛸᛲᛵᲁ;
                String str7 = r16.ᲇᛸᛵᛶ;
                String str8 = r16.ᲁᲈᛳᛸ;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str8, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176215993454592L))) {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176237468291072L);
                } else {
                    str = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str8, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176258943127552L)) || ((str8 == null || str8.length() == 0) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str7, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176284712931328L)))) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176297597833216L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176323367636992L);
                }
                if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176357727375360L))) {
                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176383497179136L);
                } else {
                    str2 = str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176396382081024L)) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176417856917504L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176430741819392L);
                }
                ᲇᛱᲇᛴ r6 = ᲇᛱᲇᛴ.ᛶᛴᛵᲁ;
                if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176443626721280L)) && (str4 = r16.ᛷᲈᛸᲀ) == null) {
                    str4 = str6;
                }
                r6.getClass();
                String str9 = ᲇᛱᲇᛴ.ᛶᛴᛵᲁ(str6, str7, str, str4);
                if (str9 == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(str2.concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176465101557760L)));
                } else {
                    ᛱᲇᛵ r7 = ᛱᲇᛵ.ᛲᛲᛸᲈ;
                    String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176512346198016L);
                    String strConcat = str2.concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1176611130445824L));
                    Context context2 = this.ᛲᛲᛸᲈ;
                    ᛱᲇᛵ.ᲁᲈᲁᛶ(r7, context2, str10, str9, strConcat, 24);
                    ᛱᛸᛲᲀ.ᛲᛲᛸᲈ.getClass();
                    ᛱᛸᛲᲀ.ᲀᲈᛳᲁ(context2);
                }
                return r2;
            default:
                ᛲᲀᛳᲇ r17 = (ᛲᲀᛳᲇ) obj;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178135843835904L);
                Activity topActivity2 = context instanceof Activity ? (Activity) context : null;
                if (topActivity2 == null) {
                    topActivity2 = ActivityStack.getTopActivity();
                }
                if (topActivity2 == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178178793508864L));
                } else {
                    ᲈᲇᛸᛸ r18 = ᲈᲇᛸᛸ.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903064663363584L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903103318069248L);
                    String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903146267742208L);
                    String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-903167742578688L);
                    String str13 = r17.ᛶᛴᛵᲁ;
                    String str14 = r17.ᲈᛵᲇᛶ;
                    if (str14 == null) {
                        str3 = str13;
                    } else {
                        str3 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str14) ? null : str14;
                        if (str3 == null) {
                            str3 = str13;
                        }
                    }
                    ᲈᲇᛸᛸ.ᲈᛵᲇᛶ(topActivity2, new ᛵᲈᛷ(str11, str12, str13, str3));
                }
                return r2;
        }
    }
}
