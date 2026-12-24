package yyds;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛸᛳᛵ implements Runnable {
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᛸᛳᛱᛷ;
    public Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲇᛸᛳᛵ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall = null;
        boolean z = false;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                View view = (View) this.ᛲᛲᛸᲈ;
                if (view.getParent() != ((ᛱᛴᲀᲁ) this.ᲁᲈᲁᛶ).ᲈᛶᛱᛳ()) {
                    if (view.getParent() != null) {
                        ((ViewGroup) view.getParent()).removeView(view);
                    }
                    ((FrameLayout) this.ᛸᛳᛱᛷ).addView(view);
                } else {
                    ᛱᛴᲀᲁ.ᲀᛵᛵᲁ(((ᛱᛴᲀᲁ) view.getTag()).ᛲᛲᛸᲈ().concat("已处于显示状态，请勿重复执行 show() 指令。"));
                }
                break;
            case 1:
                ᲀᛶᲀᛶ r0 = (ᲀᛶᲀᛶ) this.ᛸᛳᛱᛷ;
                Context context = (Context) this.ᲁᲈᲁᛶ;
                int i = ᛴᛵᛲᲈ.ᛶᛴᛵᲁ;
                View view2 = ᛴᛵᛲᲈ.ᛲᛲᛸᲈ((ViewGroup) this.ᛲᛲᛸᲈ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1231513697390592L));
                ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                if (viewGroup != null) {
                    ᛱᛸᛲᲁ r4 = ᛱᛸᛲᲁ.ᲀᛵᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906629486219264L);
                    View view3 = ᛴᛶᛲᲀ.ᛸᛳᛶᲁ(viewGroup, r4);
                    if (view3 == null) {
                        view3 = null;
                    }
                    ImageView imageView = (ImageView) view3;
                    if (imageView != null) {
                        View childAt = viewGroup.getChildAt(0);
                        ImageView imageView2 = childAt instanceof ImageView ? (ImageView) childAt : null;
                        if (imageView2 != null) {
                            imageView2.setOnLongClickListener(new ᲁᛱᛴᲇ(context, r0, (byte) 0));
                        }
                        imageView.setOnLongClickListener(new ᲁᛱᛴᲇ(context, r0, (byte) 1));
                    }
                }
                break;
            case 2:
                try {
                    objCall = ((ᛴᛴᲇᲀ) this.ᛲᛲᛸᲈ).call();
                    break;
                } catch (Exception unused) {
                }
                ((Handler) this.ᛸᛳᛱᛷ).post(new ᛲᲀᛱᲁ((byte) 7, (ᛴᛳᲇᲇ) this.ᲁᲈᲁᛶ, objCall, z));
                break;
            default:
                ᛶᛴᛲᛵ r3 = (ᛶᛴᛲᛵ) this.ᛲᛲᛸᲈ;
                try {
                    ᲀᛷᛷᛱ.ᛶᲈᛸ(r3.ᲀᛵᛵᲁ.ᲁᛱᲇᛳ(ᛱᲇᛵ.ᲁᲈᲁᛶ), new ᛱᲀᛸᲈ(this.ᲁᲈᲁᛶ, (Object) r3, this.ᛸᛳᛱᛷ, (ᛲᛲᛷ) null, (byte) 8));
                } catch (Throwable th) {
                    r3.ᛲᛴᲁᛷ(th);
                }
                break;
        }
    }

    public /* synthetic */ ᲇᛸᛳᛵ() {
        this.ᛴᛱᛲᛵ = (byte) 2;
    }
}
