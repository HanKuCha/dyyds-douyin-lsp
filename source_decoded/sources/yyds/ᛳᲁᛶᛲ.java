package yyds;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.android.NativeUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲁᛶᛲ implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    public final WeakReference ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public ViewTreeObserver ᛸᛳᛱᛷ;
    public final Object ᲀᛵᛵᲁ;
    public final WeakReference ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(145);
    }

    public ᛳᲁᛶᛲ(ImageView imageView, ᛷᛱᛱᛵ r4, ᛱᛱᲀᲁ r5) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = new WeakReference(imageView);
        this.ᲁᲈᲁᛶ = new WeakReference(r4);
        this.ᲀᛵᛵᲁ = new WeakReference(r5);
    }

    public static native void ᛶᛴᛵᲁ(View view, ArrayList arrayList);

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final native boolean onPreDraw();

    @Override // android.view.View.OnAttachStateChangeListener
    public final native void onViewAttachedToWindow(View view);

    @Override // android.view.View.OnAttachStateChangeListener
    public final native void onViewDetachedFromWindow(View view);

    public final native void ᛸᛲᛵᲁ();

    public final native void ᲇᛲᛲᛳ();

    public final native void ᲈᛵᲇᛶ();

    public ᛳᲁᛶᛲ(View view, ᛵᛷᛱᛵ r4) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = new WeakReference(view);
        this.ᲁᲈᲁᛶ = new WeakReference(r4);
        this.ᲀᛵᛵᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    }
}
