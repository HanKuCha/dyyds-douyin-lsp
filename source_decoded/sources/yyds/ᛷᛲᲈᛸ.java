package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛷᛲᲈᛸ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛷᛲᲈᛸ(Context context, ᛶᲀᛳᛲ r3, ᛶᲀᛳᛲ r4, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, ᛵᲈᛸᛸ r8) {
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = r7;
        this.ᛶᛲᲁᲀ = r8;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᲇᲀᛶᛲ r8;
        String str;
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲁᲈᛳᛸ;
        Object obj3 = this.ᛷᲈᛸᲀ;
        Object obj4 = this.ᲀᛵᛵᲁ;
        Object obj5 = this.ᛲᛲᛸᲈ;
        Object obj6 = this.ᛶᛲᲁᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᲈᛸᛸ r12 = (ᛵᲈᛸᛸ) obj6;
                r12.ᛴᛱᛲᛵ.post(new ᛶᛵᲇᛸ((ᛱᛴᛱᛱ) obj, (Context) obj5, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, (ᛶᲀᛳᛲ) obj4, (ᛶᲀᛳᛲ) obj3, (ᛶᲀᛳᛲ) obj2, r12));
                break;
            case 1:
                ᲈᛶᛶᛱ r10 = (ᲈᛶᛶᛱ) obj;
                new AlertDialog.Builder((Context) obj5).setTitle("确认删除").setMessage("确定要删除「" + r10.ᛸᛳᛱᛷ() + "」的续火吗？").setPositiveButton("删除", new ᛲᲁᛶᛲ(r10, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, (ᛶᲀᛳᛲ) obj4, (ᛶᲀᛳᛲ) obj3, (ᛶᲀᛳᛲ) obj2, (ᛵᲈᛸᛸ) obj6)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                break;
            default:
                ᛷᛷᛳᛸ r9 = (ᛷᛷᛳᛸ) obj6;
                LinearLayout linearLayout = (LinearLayout) obj5;
                CustomRecyclerView customRecyclerView = (CustomRecyclerView) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str2 = (String) this.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ;
                String str3 = str2 != null ? ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) ? "未分类" : str2 : null;
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((CharSequence) this.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ)) {
                    r8 = new ᲇᲀᛶᛲ("没有匹配的插眼", "换个关键词试试");
                } else if (str3 != null) {
                    StringBuilder sb = new StringBuilder("「");
                    sb.append(str3);
                    r8 = new ᲇᲀᛶᛲ("当前分类暂无插眼", ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-1174794359279616L, sb));
                } else {
                    int i = r9.ᛴᛱᛲᛵ;
                    if (i != 0) {
                        if (i == 1) {
                            str = "视频";
                        } else if (i != 2) {
                            str = i != 3 ? "当前类型" : "主页";
                        } else {
                            str = "评论";
                        }
                        r8 = new ᲇᲀᛶᛲ("当前类型暂无插眼", str.concat(" 插眼会显示在这里"));
                    } else {
                        r8 = new ᲇᲀᛶᛲ("还没有插眼哦", "长按评论可以插眼保存");
                    }
                }
                String str4 = (String) r8.ᛴᛱᛲᛵ;
                String str5 = (String) r8.ᛲᛲᛸᲈ;
                if (!zBooleanValue) {
                    linearLayout.setVisibility(8);
                    customRecyclerView.setVisibility(0);
                } else {
                    textView.setText(str4);
                    textView2.setText(str5);
                    linearLayout.setVisibility(0);
                    customRecyclerView.setVisibility(8);
                }
                break;
        }
        return r3;
    }

    public /* synthetic */ ᛷᛲᲈᛸ(ᛵᲈᛸᛸ r2, Context context, ᛶᲀᛳᛲ r4, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, ᛶᲀᛳᛲ r8) {
        this.ᛶᛲᲁᲀ = r2;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛸᛳᛱᛷ = r5;
        this.ᲀᛵᛵᲁ = r6;
        this.ᛷᲈᛸᲀ = r7;
        this.ᲁᲈᛳᛸ = r8;
    }

    public /* synthetic */ ᛷᛲᲈᛸ(ᛶᲀᛳᛲ r2, ᛶᲀᛳᛲ r3, ᛷᛷᛳᛸ r4, LinearLayout linearLayout, CustomRecyclerView customRecyclerView, TextView textView, TextView textView2) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
        this.ᛶᛲᲁᲀ = r4;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲀᛵᛵᲁ = customRecyclerView;
        this.ᛷᲈᛸᲀ = textView;
        this.ᲁᲈᛳᛸ = textView2;
    }
}
