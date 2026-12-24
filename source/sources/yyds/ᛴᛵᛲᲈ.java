package yyds;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.SeekBar;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛴᛵᛲᲈ {
    public static final int ᛶᛴᛵᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-831394544095232L).hashCode();
    public static final int ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-831463263571968L).hashCode();
    public static final int ᲇᛲᛲᛳ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-831544867950592L).hashCode();

    public static View ᛲᛲᛸᲈ(View view, String str) {
        Context context;
        Resources resources;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-829423154106368L);
        Integer numValueOf = (view == null || (context = view.getContext()) == null || (resources = context.getResources()) == null) ? null : Integer.valueOf(resources.getIdentifier(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-829453218877440L), view.getContext().getPackageName()));
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return null;
        }
        return view.findViewById(numValueOf.intValue());
    }

    public static View ᛴᛱᛲᛵ(ViewGroup viewGroup, String str) {
        View view;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-830114643841024L);
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getClass().getName().equals(str)) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (view = ᛴᛱᛲᛵ((ViewGroup) childAt, str)) != null) {
                return view;
            }
        }
        return null;
    }

    public static void ᛶᛴᛵᲁ(View view, float f) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-828791793913856L);
        if (view.getAlpha() != f) {
            view.setAlpha(f);
        }
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        boolean z = ᛷᛸᛵᛴ.ᛴᲈᛱᲇ();
        int i = ᲇᛲᛲᛳ;
        int i2 = ᲈᛵᲇᛶ;
        int i3 = ᛶᛴᛵᲁ;
        if (z && f == 0.0f) {
            if (view.getVisibility() == 0) {
                Object tag = view.getTag(i3);
                Boolean bool = Boolean.TRUE;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(tag, bool)) {
                    view.setTag(i3, bool);
                    view.setTag(i2, Boolean.valueOf(view.isClickable()));
                    view.setTag(i, Boolean.valueOf(view.isFocusable()));
                }
                view.setClickable(false);
                view.setFocusable(false);
                view.setVisibility(4);
                return;
            }
            return;
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(view.getTag(i3), Boolean.TRUE)) {
            view.setTag(i3, null);
            if (view.getVisibility() == 4) {
                view.setVisibility(0);
            }
            Object tag2 = view.getTag(i2);
            Boolean bool2 = tag2 instanceof Boolean ? (Boolean) tag2 : null;
            view.setClickable(bool2 != null ? bool2.booleanValue() : true);
            Object tag3 = view.getTag(i);
            Boolean bool3 = tag3 instanceof Boolean ? (Boolean) tag3 : null;
            view.setFocusable(bool3 != null ? bool3.booleanValue() : true);
        }
    }

    public static ViewGroup ᛷᲈᛸᲀ(View view) {
        ViewParent parent;
        if (view == null || (parent = view.getParent()) == null) {
            return null;
        }
        return (ViewGroup) (parent instanceof ViewGroup ? parent : null);
    }

    public static int ᛸᛲᛵᲁ(Context context, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-829775341424640L);
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }

    public static ViewGroup ᛸᛳᛱᛷ(Activity activity) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-829809701163008L);
        return (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
    }

    public static int ᲀᛵᛵᲁ(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    public static int ᲁᲈᛳᛸ(MotionEvent motionEvent, Context context) {
        int i;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-829998679724032L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-830028744495104L);
        int i2 = context.getResources().getDisplayMetrics().widthPixels;
        int i3 = context.getResources().getDisplayMetrics().heightPixels;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        int i4 = 2;
        if (ᛷᛸᛵᛴ.ᛶᛲᲈᲈ() == 9) {
            if (motionEvent.getRawX() < i2 / 3) {
                i = 0;
            } else {
                i = motionEvent.getRawX() < ((float) ((i2 << 1) / 3)) ? 1 : 2;
            }
            if (motionEvent.getRawY() < i3 / 3) {
                i4 = 0;
            } else if (motionEvent.getRawY() < (i3 << 1) / 3) {
                i4 = 1;
            }
            return (i4 * 3) + i;
        }
        boolean z = motionEvent.getRawX() < ((float) (i2 / 2));
        boolean z2 = motionEvent.getRawY() < ((float) (i3 / 2));
        if (z) {
            if (z2) {
                return 0;
            }
            if (!z2) {
                return 2;
            }
        } else if (z2) {
            return 1;
        }
        return 3;
    }

    public static void ᲁᲈᲁᛶ(View view, ᲀᛸᲁᛱ r6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-829298600054784L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-829328664825856L);
        r6.ᲁᲈᲁᛶ(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-829354434629632L);
                ᲁᲈᲁᛶ(childAt, r6);
            }
        }
    }

    public static int ᲇᛲᛲᛳ(Context context, float f) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-831106781286400L);
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static View ᲇᛸᛵᛶ(View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-828933527834624L);
        if (SeekBar.class.isInstance(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-828963592605696L);
            View view2 = ᲇᛸᛵᛶ(childAt);
            if (view2 != null) {
                return view2;
            }
        }
        return null;
    }

    public static void ᲈᛵᲇᛶ(ViewGroup viewGroup) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-828770319077376L);
        if (viewGroup.getTag(1711866425) == null) {
            View.OnAttachStateChangeListener onAttachStateChangeListener = new ᛳᲀᲇᛸ(viewGroup);
            viewGroup.setTag(1711866425, onAttachStateChangeListener);
            viewGroup.addOnAttachStateChangeListener(onAttachStateChangeListener);
            if (viewGroup.isAttachedToWindow()) {
                onAttachStateChangeListener.onViewAttachedToWindow(viewGroup);
            }
        }
    }
}
