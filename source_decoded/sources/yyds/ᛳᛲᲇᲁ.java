package yyds;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᛲᲇᲁ implements View.OnClickListener {
    public final /* synthetic */ ᲇᲈᲁᲈ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛲᲇᲁ(ᲇᲈᲁᲈ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        byte b = this.ᛴᛱᛲᛵ;
        ᲇᲈᲁᲈ r3 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("未找到可用页面");
                } else {
                    Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.addCategory("android.intent.category.OPENABLE");
                    intent.setType("image/*");
                    intent.addFlags(1);
                    try {
                        ᛷᛷᛵᛶ r1 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                        ᛷᛷᛵᛶ.ᲇᛲᛲᛳ(r3);
                        topActivity.startActivityForResult(intent, r3.ᛲᛲᛸᲈ);
                    } catch (Exception e) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("无法打开图片选择器");
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开图标选择器失败", e);
                        return;
                    }
                }
                break;
            default:
                ᛷᛷᛵᛶ r4 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                boolean z = ᛷᛷᛵᛶ.ᛸᛲᛵᲁ(r3);
                String str = r3.ᛴᛱᛲᛵ;
                if (!z) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(str.concat("当前就是默认图标"));
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(str.concat("已恢复默认"));
                }
                break;
        }
    }
}
