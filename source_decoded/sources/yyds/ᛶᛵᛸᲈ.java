package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.android.app.CustomCardView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛵᛸᲈ implements View.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ TextView ᲁᲈᲁᛶ;

    public /* synthetic */ ᛶᛵᛸᲈ(Context context, TextView textView, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        TextView textView = this.ᲁᲈᲁᛶ;
        Context context = this.ᛲᛲᛸᲈ;
        byte b2 = 1;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛳᲇᛳ r9 = new ᲁᛳᲇᛳ();
                r9.ᛶᛲᲁᲀ = context;
                r9.ᲁᛱᲀᲈ = "离线缓存数量";
                r9.ᛶᛱᛸᛲ();
                r9.ᛷᲀᛴᛱ = "输入 0 跟随抖音；输入正整数覆盖抖音固定的 50/100/150/200 条上限。数量越大，占用的存储和流量越多；下次启动或更新离线缓存任务时完整生效。";
                r9.ᛶᛱᛸᛲ();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                r9.ᲁᛳᛵᲀ = String.valueOf(ᛷᛸᛵᛴ.ᲈᛵᛷᛶ());
                r9.ᛶᛱᛸᛲ();
                r9.ᛶᛵ = "例如 500";
                r9.ᛶᛱᛸᛲ();
                ᛳᲈᛵᛱ r8 = new ᛳᲈᛵᛱ();
                r8.ᲈᛵᲇᛶ = (byte) 2;
                r8.ᛶᛴᛵᲁ = 10;
                r8.ᛸᛲᛵᲁ = true;
                r9.ᛶᛱᛸᛲ = r8;
                r9.ᛶᛱᛸᛲ();
                ᲈᛱᲁᛷ r2 = new ᲈᛱᲁᛷ(textView, (byte) 1);
                r9.ᛵᛱᛲᛴ = "保存";
                r9.ᛸᛲᲁᲀ = r2;
                r9.ᛶᛱᛸᛲ();
                r9.ᛶᛲᲈᲈ = "取消";
                r9.ᛶᛱᛸᛲ();
                r9.ᛳᛱᲈᛳ();
                break;
            default:
                ᛶᲀᛳᛲ r10 = new ᛶᲀᛳᛲ();
                View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062560, (ViewGroup) null, false);
                int i = 1711867023;
                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867023)) != null) {
                    i = 1711867024;
                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867024)) != null) {
                        i = 1711867025;
                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867025)) != null) {
                            i = 1711867026;
                            if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867026)) != null) {
                                i = 1711867027;
                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867027)) != null) {
                                    i = 1711867021;
                                    SeekBar seekBar = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867021);
                                    if (seekBar != null) {
                                        i = 1711867022;
                                        TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867022);
                                        if (textView2 != null) {
                                            ᛳᲇᛶᛲ r3 = new ᛳᲇᛶᛲ((CustomCardView) viewInflate, seekBar, textView2);
                                            ᛱᛷᲇᛸ r4 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                                            r4.ᲁᛱᲀᲈ = false;
                                            r4.ᛱᛸᛷᛸ = "默认播放倍速";
                                            r4.ᛶᛷᛷᛶ();
                                            r4.ᲇᛵᲀᛷ = "拖动滑块调整播放倍速（0-3倍，精度0.1）";
                                            r4.ᛶᛷᛷᛶ();
                                            r4.ᲇᲀᛴᛸ = new ᲇᛵᛴᛸ(r3, r10, b2);
                                            r4.ᛶᛷᛷᛶ();
                                            r4.ᛳᛱᲈᛳ("保存", new ᛱᲀᲈᛴ(r10, textView, (byte) 3));
                                            r4.ᲀᛱᛶ("取消");
                                            r4.ᛷᲀᛸᛶ(context);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
                break;
        }
    }
}
