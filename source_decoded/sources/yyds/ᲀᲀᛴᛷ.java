package yyds;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲀᲀᛴᛷ implements View.OnClickListener {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Context ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲁᲀᛵᲇ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲀᲀᛴᛷ(Context context, ᛶᲀᛳᛲ r3, ᲁᲀᛵᲇ r4) {
        this.ᛸᛳᛱᛷ = context;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 1;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Context context = this.ᛸᛳᛱᛷ;
                ᛶᲀᛳᛲ r8 = this.ᛲᛲᛸᲈ;
                ᛳᛷᲁᲈ.ᛸᛳᛱᛷ(context, ᛳᛷᲁᲈ.ᛸᛲᛵᲁ(r8), null, "选择收藏表情", "读取当前账号聊天表情面板的爱心收藏，可多选；续火时随机发送", new ᲁᛱᲀᲈ((Object) r8, (Object) this.ᲁᲈᲁᛶ, (byte) 20));
                break;
            case 1:
                ᛶᲀᛳᛲ r9 = this.ᛲᛲᛸᲈ;
                ᲁᲀᛵᲇ r1 = this.ᲁᲈᲁᛶ;
                Context context2 = this.ᛸᛳᛱᛷ;
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("未找到可用页面，请稍后重试");
                } else {
                    ᛳᛷᲁᲈ.ᲈᛵᲇᛶ = new ᛳᲈᲁᛲ(r9, (ᛷᛵᲇᛴ) r1, context2, (byte) 6);
                    Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.addCategory("android.intent.category.OPENABLE");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                    try {
                        topActivity.startActivityForResult(intent, 6614);
                    } catch (Exception e) {
                        ᛳᛷᲁᲈ.ᲈᛵᲇᛶ = null;
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("无法打开相册");
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开续火图片选择器失败", e);
                        return;
                    }
                }
                break;
            default:
                ᛶᲀᛳᛲ r10 = this.ᛲᛲᛸᲈ;
                Context context3 = this.ᛸᛳᛱᛷ;
                ᲁᲀᛵᲇ r7 = this.ᲁᲈᲁᛶ;
                String[] strArr = {ᲀᛴᛶᛴ.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ, ᲀᛴᛶᛴ.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ};
                int iOrdinal = ((ᲀᛴᛶᛴ) r10.ᛴᛱᛲᛵ).ordinal();
                byte b = 0;
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    } else {
                        i = 0;
                    }
                }
                new AlertDialog.Builder(context3).setTitle("选择失败策略").setSingleChoiceItems(strArr, i, new ᲈᛵᲁᲀ(r10, r7, b)).show();
                break;
        }
    }

    public /* synthetic */ ᲀᲀᛴᛷ(ᛶᲀᛳᛲ r2, Context context, ᲁᲀᛵᲇ r4) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᛸᛳᛱᛷ = context;
        this.ᲁᲈᲁᛶ = r4;
    }

    public /* synthetic */ ᲀᲀᛴᛷ(ᛶᲀᛳᛲ r2, ᲁᲀᛵᲇ r3, Context context) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = context;
    }
}
