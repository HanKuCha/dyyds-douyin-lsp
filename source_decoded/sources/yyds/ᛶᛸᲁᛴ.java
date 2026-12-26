package yyds;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛸᲁᛴ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛶᛸᲁᛴ(Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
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
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("插眼成功 📌");
                    ᲇᲈᲀᛸ r13 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context);
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("插眼失败，请重试");
                }
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲇᛶᛳᛳ(context, topActivity, (byte) 0));
                return r2;
            case 1:
                ᛳᲁᛲᲁ.ᛳᲈᲁᛲ(context, (ᛳᛵᛳ) obj);
                return r2;
            case 2:
                ᛳᲁᛲᲁ.ᛳᲈᲁᛲ(context, (ᛳᛵᛳ) obj);
                return r2;
            case 3:
                ᛲᲁᲇᛶ r14 = (ᛲᲁᲇᛶ) obj;
                topActivity = context instanceof Activity ? (Activity) context : 0;
                if (topActivity == 0) {
                    topActivity = ActivityStack.getTopActivity();
                }
                if (topActivity == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("无法打开保存界面");
                } else {
                    ᲈᲇᛸᛸ r15 = ᲈᲇᛸᛸ.ᛶᛴᛵᲁ;
                    String str5 = r14.ᛶᛴᛵᲁ;
                    ᲈᲇᛸᛸ.ᲈᛵᲇᛶ(topActivity, new ᛵᲈᛷ("category", "分类", str5, ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5) ? "未分类" : str5));
                }
                return r2;
            case 4:
                return Integer.valueOf((int) TypedValue.applyDimension(1, ((Integer) obj).intValue(), context.getResources().getDisplayMetrics()));
            case 5:
                ᛲᲁᛶᛱ r16 = (ᛲᲁᛶᛱ) obj;
                String str6 = r16.ᛸᛲᛵᲁ;
                String str7 = r16.ᲇᛸᛵᛶ;
                String str8 = r16.ᲁᲈᛳᛸ;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str8, "user")) {
                    str = "user";
                } else {
                    str = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str8, "video") || ((str8 == null || str8.length() == 0) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str7, "-1"))) ? "video" : "comment";
                }
                if (str.equals("video")) {
                    str2 = "视频";
                } else {
                    str2 = str.equals("user") ? "主页" : "评论";
                }
                ᲇᛱᲇᛴ r6 = ᲇᛱᲇᛴ.ᛶᛴᛵᲁ;
                if (str.equals("user") && (str4 = r16.ᛷᲈᛸᲀ) == null) {
                    str4 = str6;
                }
                r6.getClass();
                String str9 = ᲇᛱᲇᛴ.ᛶᛴᛵᲁ(str6, str7, str, str4);
                if (str9 == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(str2.concat("信息不完整，无法分享"));
                } else {
                    ᛱᲇᛵ r7 = ᛱᲇᛵ.ᛲᛲᛸᲈ;
                    String strConcat = str2.concat("口令已复制");
                    Context context2 = this.ᛲᛲᛸᲈ;
                    ᛱᲇᛵ.ᲁᲈᲁᛶ(r7, context2, "DYXPOSED_COMMENT_SHARE", str9, strConcat, 24);
                    ᛱᛸᛲᲀ.ᛲᛲᛸᲈ.getClass();
                    ᛱᛸᛲᲀ.ᲀᲈᛳᲁ(context2);
                }
                return r2;
            default:
                ᛲᲀᛳᲇ r17 = (ᛲᲀᛳᲇ) obj;
                Activity topActivity2 = context instanceof Activity ? (Activity) context : null;
                if (topActivity2 == null) {
                    topActivity2 = ActivityStack.getTopActivity();
                }
                if (topActivity2 == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("无法打开保存界面");
                } else {
                    ᲈᲇᛸᛸ r18 = ᲈᲇᛸᛸ.ᛶᛴᛵᲁ;
                    String str10 = r17.ᛶᛴᛵᲁ;
                    String str11 = r17.ᲈᛵᲇᛶ;
                    if (str11 == null) {
                        str3 = str10;
                    } else {
                        str3 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str11) ? null : str11;
                        if (str3 == null) {
                            str3 = str10;
                        }
                    }
                    ᲈᲇᛸᛸ.ᲈᛵᲇᛶ(topActivity2, new ᛵᲈᛷ("user", "用户", str10, str3));
                }
                return r2;
        }
    }
}
