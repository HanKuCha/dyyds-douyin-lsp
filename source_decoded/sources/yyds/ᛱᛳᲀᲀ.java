package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᲀᲀ {
    public Button ᛲᛲᛸᲈ;
    public ListAdapter ᛲᛴᲁᛷ;
    public Button ᛴᛱᛲᛵ;
    public final int ᛵᛷᛶ;
    public final boolean ᛵᲇᛴᲇ;
    public TextView ᛶᛲᲁᲀ;
    public final Context ᛶᛴᛵᲁ;
    public ImageView ᛷᲈᛸᲀ;
    public CharSequence ᛸᛲᛵᲁ;
    public NestedScrollView ᛸᛳᛱᛷ;
    public final int ᛸᛳᛶᲁ;
    public final ᲀᛷᲇᛷ ᛸᛴᲈᛳ;
    public Drawable ᲀᛵᛵᲁ;
    public View ᲁᛱᲇᛳ;
    public final int ᲁᛵᲀᛵ;
    public TextView ᲁᲈᛳᛸ;
    public Button ᲁᲈᲁᛶ;
    public final Window ᲇᛲᛲᛳ;
    public AlertController$RecycleListView ᲇᛸᛵᛶ;
    public int ᲇᲈᛱᛵ = -1;
    public final ᛷᛴᲀᲈ ᲈᛴᛱᲇ = new ᛷᛴᲀᲈ(this, 1);
    public final ᛶᲇᛳᲀ ᲈᛵᲇᛶ;
    public final int ᲈᛶᛱᛳ;

    public ᛱᛳᲀᲀ(Context context, ᛶᲇᛳᲀ r6, Window window) {
        this.ᛶᛴᛵᲁ = context;
        this.ᲈᛵᲇᛶ = r6;
        this.ᲇᛲᛲᛳ = window;
        ᲀᛷᲇᛷ r7 = new ᲀᛷᲇᛷ();
        r7.ᛶᛴᛵᲁ = new WeakReference(r6);
        this.ᛸᛴᲈᛳ = r7;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, ᛵᛸᛸᛵ.ᲇᛸᛵᛶ, 1711538218, 0);
        this.ᛵᛷᛶ = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.ᛸᛳᛶᲁ = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.ᲁᛵᲀᛵ = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.ᲈᛶᛱᛳ = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.ᛵᲇᛴᲇ = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        r6.ᛴᛱᛲᛵ().ᲇᛸᛵᛶ(1);
    }

    public static ViewGroup ᛶᛴᛵᲁ(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
