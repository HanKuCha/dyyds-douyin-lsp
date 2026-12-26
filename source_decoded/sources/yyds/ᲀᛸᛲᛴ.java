package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲀᛸᛲᛴ implements View.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛱᛸᲁᛳ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲀᛸᛲᛴ(Context context, ᛶᲀᛳᛲ r2, ᛱᛸᲁᛳ r3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛱᛸᲁᛳ r0 = this.ᛸᛳᛱᛷ;
        ᛶᲀᛳᛲ r1 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛴᛱᛱ r6 = (ᛱᛴᛱᛱ) r1.ᛴᛱᛲᛵ;
                Context context = this.ᛲᛲᛸᲈ;
                ᛴᛳᛳᛵ.ᛲᛲᛱᲀ(context, "选择接收对象", r6, null, new ᛳᲈᲁᛲ(r1, (ᛷᛵᲇᛴ) r0, context, (byte) 10), 8);
                break;
            case 1:
                String[] strArr = {"文本", "收藏/大图表情", "图片"};
                new AlertDialog.Builder(this.ᛲᛲᛸᲈ).setTitle("选择内容类型").setItems(strArr, new ᛲᛸᲇᲇ(r1, strArr, r0, (byte) 4)).show();
                break;
            default:
                Object obj = r1.ᛴᛱᛲᛵ;
                ᛳᛷᲁᲈ.ᛸᛳᛱᛷ(this.ᛲᛲᛸᲈ, obj != null ? Collections.singletonList(obj) : ᛶᛳᛲᲇ.ᛴᛱᛲᛵ, 1, "选择我的收藏表情", "读取当前账号聊天表情面板的爱心收藏，单选", new ᛲᛳᛱ(r1, r0, (byte) 7));
                break;
        }
    }
}
