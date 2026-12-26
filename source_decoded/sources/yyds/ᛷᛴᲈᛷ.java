package yyds;

import android.view.View;
import android.view.ViewGroup;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᲈᛷ implements Runnable {
    public final /* synthetic */ View ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛱᛴᲀᲁ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛷᛴᲈᛷ(View view, ᛱᛴᲀᲁ r2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = view;
        this.ᲁᲈᲁᛶ = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        View view = this.ᛲᛲᛸᲈ;
        ᛱᛴᲀᲁ r4 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (view.getParent() == r4.ᲈᛶᛱᛳ()) {
                    ᛱᛴᲀᲁ.ᲀᛵᛵᲁ(((ᛱᛴᲀᲁ) view.getTag()).ᛲᛲᛸᲈ().concat("已处于显示状态，请勿重复执行 show() 指令。"));
                } else {
                    if (view.getParent() != null) {
                        ((ViewGroup) view.getParent()).removeView(view);
                    }
                    r4.ᲈᛶᛱᛳ().addView(view);
                }
                break;
            default:
                if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) view.getParent()).removeView(view);
                } else if (r4.ᲈᛶᛱᛳ() != null) {
                    r4.ᲈᛶᛱᛳ().removeView(view);
                }
                if (ᛱᛴᲀᲁ.ᛳᲈᲁᛲ != null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(ᛱᛴᲀᲁ.ᛳᲈᲁᛲ);
                    for (int size = copyOnWriteArrayList.size() - 1; size >= 0; size--) {
                        ᛱᛴᲀᲁ r1 = (ᛱᛴᲀᲁ) copyOnWriteArrayList.get(size);
                        if (r1.ᛵᛷᛶ() == ᛱᛴᲀᲁ.ᛵᲇᛴᲇ() && r1.ᛲᛴᲁᛷ && r1.ᛲᛴᲁᛷ() != null) {
                            View viewFindViewById = r1.ᛲᛴᲁᛷ().findViewById(1711866044);
                            if ((viewFindViewById instanceof DialogXBaseRelativeLayout) && ((DialogXBaseRelativeLayout) viewFindViewById).ᲁᲈᲁᛶ) {
                                viewFindViewById.requestFocus();
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
