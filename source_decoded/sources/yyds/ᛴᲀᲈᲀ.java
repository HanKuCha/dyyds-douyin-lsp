package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛴᲀᲈᲀ implements View.OnLongClickListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᲀᲈᲀ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲁᛸᛲᛶ) obj).ᛶᛴᛵᲁ();
                return true;
            case 1:
                ᛷᛴᛸᛴ.ᛸᛲᛵᲁ(obj);
                return true;
            case 2:
                MainActivity mainActivity = (MainActivity) obj;
                ᛶᛵᲀᛱ r8 = mainActivity.ᛱᛸᛷᛸ;
                if (r8 != null) {
                    ᲈᛳᛷᛷ.ᛶᲈᛸ(mainActivity, r8.ᛴᛱᛲᛵ("xy"), Boolean.TRUE);
                }
                return true;
            case 3:
                ᛲᛸᛳᛱ r7 = (ᛲᛸᛳᛱ) ᲈᛴᛸᛸ.ᲁᲈᲁᛶ.get((TextView) obj);
                if (r7 == null || !((String) r7.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ).equals("fans")) {
                    return false;
                }
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                if (!r7.ᛶᛴᛵᲁ(ᛵᛸᛶᛳ.ᲁᛱᲇᛳ())) {
                    return false;
                }
                ᛴᛳᛳᛵ.ᲈᛴᛸᲀ(view.getContext(), null);
                return true;
            case 4:
                Context context = (Context) obj;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setPadding(0, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(8), 0, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(4));
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                linearLayout.addView(ᲁᛲᲇᛳ.ᲇᲀᛴᛸ(context, "启用调试日志", ᛷᛸᛵᛴ.ᛶᛱᛳᛸ(), new ᛴᲈᛶᛱ((byte) 4)));
                linearLayout.addView(ᲁᛲᲇᛳ.ᲇᲀᛴᛸ(context, "启用网络请求日志", ((Boolean) ᛷᛸᛵᛴ.ᛲᛶᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[67])).booleanValue(), new ᛴᲈᛶᛱ((byte) 5)));
                new AlertDialog.Builder(context).setTitle("调试模式").setView(linearLayout).setPositiveButton("关闭", (DialogInterface.OnClickListener) null).show();
                return true;
            case 5:
                ᛴᛳᛳᛵ.ᲈᛴᛸᲀ(view.getContext(), new ᛷᲀᛴᛱ((LinkedHashMap) obj, (byte) 28));
                return true;
            default:
                ᛴᛳᛳᛵ.ᲀᛱᛶ(((ᛶᛳᛴᛴ) obj).getContext());
                return true;
        }
    }
}
