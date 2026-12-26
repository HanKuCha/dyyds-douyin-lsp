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
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᛵᛲᲈ {
    public static final int ᛶᛴᛵᲁ = "dp_hidden_by_us".hashCode();
    public static final int ᲈᛵᲇᛶ = "dp_saved_clickable".hashCode();
    public static final int ᲇᛲᛲᛳ = "dp_saved_focusable".hashCode();

    public static ViewGroup ᛷᲈᛸᲀ(View view) {
        ViewParent parent;
        if (view == null || (parent = view.getParent()) == null) {
            return null;
        }
        return (ViewGroup) (parent instanceof ViewGroup ? parent : null);
    }

    public static int ᲀᛵᛵᲁ(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    public static View ᛲᛲᛸᲈ(View view, String str) {
        Integer numValueOf;
        Context context;
        Resources resources;
        if (view != null && (context = view.getContext()) != null && (resources = context.getResources()) != null) {
            numValueOf = Integer.valueOf(resources.getIdentifier(str, Name.MARK, view.getContext().getPackageName()));
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return null;
        }
        return view.findViewById(numValueOf.intValue());
    }

    public static View ᛴᛱᛲᛵ(ViewGroup viewGroup, String str) {
        View view;
        if (viewGroup != null) {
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
        return null;
    }

    public static void ᛶᛴᛵᲁ(View view, float f) {
        Boolean bool;
        boolean zBooleanValue;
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
                Boolean bool2 = Boolean.TRUE;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(tag, bool2)) {
                    view.setTag(i3, bool2);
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
            Boolean bool3 = null;
            view.setTag(i3, null);
            if (view.getVisibility() == 4) {
                view.setVisibility(0);
            }
            Object tag2 = view.getTag(i2);
            if (tag2 instanceof Boolean) {
                bool = (Boolean) tag2;
            } else {
                bool = null;
            }
            boolean zBooleanValue2 = true;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            view.setClickable(zBooleanValue);
            Object tag3 = view.getTag(i);
            if (tag3 instanceof Boolean) {
                bool3 = (Boolean) tag3;
            }
            if (bool3 != null) {
                zBooleanValue2 = bool3.booleanValue();
            }
            view.setFocusable(zBooleanValue2);
        }
    }

    public static int ᛸᛲᛵᲁ(Context context, int i) {
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }

    public static ViewGroup ᛸᛳᛱᛷ(Activity activity) {
        return (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
    }

    public static int ᲇᛲᛲᛳ(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static View ᲇᛸᛵᛶ(View view) {
        if (SeekBar.class.isInstance(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View view2 = ᲇᛸᛵᛶ(viewGroup.getChildAt(i));
                if (view2 != null) {
                    return view2;
                }
            }
            return null;
        }
        return null;
    }

    public static void ᲈᛵᲇᛶ(ViewGroup viewGroup) {
        if (viewGroup.getTag(1711866425) == null) {
            View.OnAttachStateChangeListener onAttachStateChangeListener = new ᛳᲀᲇᛸ(viewGroup);
            viewGroup.setTag(1711866425, onAttachStateChangeListener);
            viewGroup.addOnAttachStateChangeListener(onAttachStateChangeListener);
            if (viewGroup.isAttachedToWindow()) {
                onAttachStateChangeListener.onViewAttachedToWindow(viewGroup);
            }
        }
    }

    public static int ᲁᲈᛳᛸ(MotionEvent motionEvent, Context context) {
        boolean z;
        boolean z2;
        int i;
        int i2 = context.getResources().getDisplayMetrics().widthPixels;
        int i3 = context.getResources().getDisplayMetrics().heightPixels;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        int i4 = 2;
        if (ᛷᛸᛵᛴ.ᛶᛲᲈᲈ() == 9) {
            if (motionEvent.getRawX() < i2 / 3) {
                i = 0;
            } else if (motionEvent.getRawX() < (i2 << 1) / 3) {
                i = 1;
            } else {
                i = 2;
            }
            if (motionEvent.getRawY() < i3 / 3) {
                i4 = 0;
            } else if (motionEvent.getRawY() < (i3 << 1) / 3) {
                i4 = 1;
            }
            return (i4 * 3) + i;
        }
        if (motionEvent.getRawX() < i2 / 2) {
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getRawY() < i3 / 2) {
            z2 = true;
        } else {
            z2 = false;
        }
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
        r6.ᲁᲈᲁᛶ(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                ᲁᲈᲁᛶ(viewGroup.getChildAt(i), r6);
            }
        }
    }
}
