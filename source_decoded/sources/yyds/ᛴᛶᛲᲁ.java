package yyds;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛶᛲᲁ implements ᛵᛴᛴᛷ, ᲇᛸᲁᛷ {
    public final /* synthetic */ ᲇᛷᲀᛳ ᛴᛱᛲᛵ;

    public /* synthetic */ ᛴᛶᛲᲁ(ᲇᛷᲀᛳ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᛵᛴᛴᛷ
    public final ᲀᲇᲈᲇ ᲇᛲᛲᛳ(View view, ᲀᲇᲈᲇ r18) {
        boolean z;
        ᲀᲇᲈᲇ r0;
        ᛲᲈᲀᛲ r5;
        boolean z2;
        int i;
        int i2;
        ᛱᛲᛱᛴ r3 = r18.ᛶᛴᛵᲁ;
        int i3 = r3.ᛷᲈᛸᲀ().ᲈᛵᲇᛶ;
        ᲇᛷᲀᛳ r6 = this.ᛴᛱᛲᛵ;
        Context context = r6.ᲇᲈᛱᛵ;
        int i4 = r3.ᛷᲈᛸᲀ().ᲈᛵᲇᛶ;
        ActionBarContextView actionBarContextView = r6.ᛳᲈᲁᛲ;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r6.ᛳᲈᲁᛲ.getLayoutParams();
            if (r6.ᛳᲈᲁᛲ.isShown()) {
                if (r6.ᛶᛵᛵᛷ == null) {
                    r6.ᛶᛵᛵᛷ = new Rect();
                    r6.ᛳᛵᲀᛶ = new Rect();
                }
                Rect rect = r6.ᛶᛵᛵᛷ;
                Rect rect2 = r6.ᛳᛵᲀᛶ;
                rect.set(r3.ᛷᲈᛸᲀ().ᛶᛴᛵᲁ, r3.ᛷᲈᛸᲀ().ᲈᛵᲇᛶ, r3.ᛷᲈᛸᲀ().ᲇᛲᛲᛳ, r3.ᛷᲈᛸᲀ().ᛸᛲᛵᲁ);
                ViewGroup viewGroup = r6.ᲀᲈᛳᲁ;
                Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i5 = rect.top;
                int i6 = rect.left;
                int i7 = rect.right;
                ViewGroup viewGroup2 = r6.ᲀᲈᛳᲁ;
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                ᲀᲇᲈᲇ r13 = ᛷᲀᲀ.ᛶᛴᛵᲁ(viewGroup2);
                if (r13 == null) {
                    i2 = 0;
                    i = 0;
                } else {
                    ᛱᛲᛱᛴ r14 = r13.ᛶᛴᛵᲁ;
                    i = r14.ᛷᲈᛸᲀ().ᛶᛴᛵᲁ;
                    i2 = r14.ᛷᲈᛸᲀ().ᲇᛲᛲᛳ;
                }
                if (marginLayoutParams.topMargin == i5 && marginLayoutParams.leftMargin == i6 && marginLayoutParams.rightMargin == i7) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i5;
                    marginLayoutParams.leftMargin = i6;
                    marginLayoutParams.rightMargin = i7;
                    z2 = true;
                }
                if (i5 <= 0 || r6.ᛵᛸᛵᛴ != null) {
                    View view2 = r6.ᛵᛸᛵᛴ;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i8 = marginLayoutParams2.height;
                        int i9 = marginLayoutParams.topMargin;
                        if (i8 != i9 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
                            marginLayoutParams2.height = i9;
                            marginLayoutParams2.leftMargin = i;
                            marginLayoutParams2.rightMargin = i2;
                            r6.ᛵᛸᛵᛴ.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    r6.ᛵᛸᛵᛴ = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i;
                    layoutParams.rightMargin = i2;
                    r6.ᲀᲈᛳᲁ.addView(r6.ᛵᛸᛵᛴ, -1, layoutParams);
                }
                View view4 = r6.ᛵᛸᛵᛴ;
                z = view4 != null;
                if (z && view4.getVisibility() != 0) {
                    View view5 = r6.ᛵᛸᛵᛴ;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(1711669254) : context.getColor(1711669253));
                }
                if (!r6.ᲇᛱᲈᛵ && z) {
                    i4 = 0;
                }
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
                z2 = true;
            } else {
                z = false;
                z2 = false;
            }
            if (z2) {
                r6.ᛳᲈᲁᛲ.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = r6.ᛵᛸᛵᛴ;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        if (i3 != i4) {
            int i10 = r3.ᛷᲈᛸᲀ().ᛶᛴᛵᲁ;
            int i11 = r3.ᛷᲈᛸᲀ().ᲇᛲᛲᛳ;
            int i12 = r3.ᛷᲈᛸᲀ().ᛸᛲᛵᲁ;
            int i13 = Build.VERSION.SDK_INT;
            if (i13 >= 36) {
                r5 = new ᲈᛸᛲᛶ(r18);
            } else if (i13 >= 35) {
                r5 = new ᲈᛶᛵᲁ(r18);
            } else if (i13 >= 34) {
                r5 = new ᛵᛳᛱᛳ(r18);
            } else {
                r5 = i13 >= 31 ? new ᲀᛶᛴᲁ(r18) : new ᛱᲁᛵᲁ(r18);
            }
            r5.ᛸᛲᛵᲁ(ᛱᛵᲁᲇ.ᛶᛴᛵᲁ(i10, i4, i11, i12));
            r0 = r5.ᲈᛵᲇᛶ();
        } else {
            r0 = r18;
        }
        WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        WindowInsets windowInsets = r0.ᲈᛵᲇᛶ();
        if (windowInsets == null) {
            return r0;
        }
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
        return !windowInsetsOnApplyWindowInsets.equals(windowInsets) ? ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(view, windowInsetsOnApplyWindowInsets) : r0;
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final boolean ᲇᛸᛵᛶ(ᛳᛱᛶᲈ r2) {
        Window.Callback callback = this.ᛴᛱᛲᛵ.ᛵᛷᛶ.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, r2);
        return true;
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r1, boolean z) {
        this.ᛴᛱᛲᛵ.ᲁᛱᲇᛳ(r1);
    }
}
