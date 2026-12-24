package yyds;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᲀᛷᛱ {
    public static volatile ᛳᛱᲈᛴ ᲇᛲᛲᛳ = null;
    public static boolean ᲇᛸᛵᛶ = false;
    public static boolean ᲈᛵᲇᛶ = true;
    public static final ᛴᲀᛷᛱ ᛶᛴᛵᲁ = new ᛴᲀᛷᛱ();
    public static final ᲀᛵᲁᛸ ᛸᛲᛵᲁ = new ᲀᛵᲁᛸ(new ᛸᛳᛷᲁ((byte) 28));
    public static WeakReference ᛴᛱᛲᛵ = new WeakReference(null);

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    public static void ᛲᛲᛸᲈ() {
        ViewGroup viewGroup;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (ᛷᛸᛵᛴ.ᛴᲈᛱᲇ()) {
            boolean z = ᲇᛸᛵᛶ;
            ᲀᛵᲁᛸ r5 = ᛸᛲᛵᲁ;
            if (z && r5.ᲇᛸᛵᛶ) {
                viewGroup = ᲈᛵᛵᲇ.ᲈᛵᲇᛶ;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            } else {
                ViewGroup viewGroup2 = ᲈᛵᛵᲇ.ᲈᛵᲇᛶ;
                Float fValueOf = viewGroup2 != null ? Float.valueOf(viewGroup2.getAlpha()) : null;
                if (fValueOf == null || fValueOf.floatValue() != 0.0f) {
                    ViewGroup viewGroup3 = ᲈᛵᛵᲇ.ᲈᛵᲇᛶ;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(0);
                    }
                } else {
                    viewGroup = ᲈᛵᛵᲇ.ᲈᛵᲇᛶ;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                }
            }
            if (!ᲇᛸᛵᛶ || !r5.ᲇᛸᛵᛶ) {
                View view = ᲈᛵᛵᲇ.ᲇᛲᛲᛳ;
                Float fValueOf2 = view != null ? Float.valueOf(view.getAlpha()) : null;
                if (fValueOf2 == null || fValueOf2.floatValue() != 0.0f) {
                    View view2 = ᲈᛵᛵᲇ.ᲇᛲᛲᛳ;
                    if (view2 != null) {
                        view2.setVisibility(0);
                        return;
                    }
                    return;
                }
            }
            View view3 = ᲈᛵᛵᲇ.ᲇᛲᛲᛳ;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
    }

    public static boolean ᛴᛱᛲᛵ(Activity activity) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914390492123136L);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (ᛷᛸᛵᛴ.ᛷᲀᛸᛶ()) {
            boolean z = ᛴᛱᛲᛵ.get() == activity;
            boolean z2 = ᲈᛵᲇᛶ;
            ᲀᛵᲁᛸ r3 = ᛸᛲᛵᲁ;
            if (z) {
                z2 = r3.ᲇᛸᛵᛶ;
            } else {
                r3.getClass();
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static void ᛶᛴᛵᲁ(boolean z) {
        if (ᲈᛵᲇᛶ != z) {
            ᲈᛵᲇᛶ = z;
            ᛳᛱᲈᛴ r0 = ᲇᛲᛲᛳ;
            if (r0 != null) {
                r0.ᲁᲈᲁᛶ(Boolean.valueOf(z));
            }
            ᲈᛵᲇᛶ(true);
            ᛱᛵᲀᛸ.ᛵᛸᛵᛴ(ᛸᛲᛵᲁ.ᲇᛸᛵᛶ);
        }
    }

    public static boolean ᲇᛲᛲᛳ() {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        return ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914626715324416L), false);
    }

    public static void ᲇᛸᛵᛶ(Activity activity, ᛷᛲᲁᛶ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914360427352064L);
        if (activity == null || activity == ᛴᛱᛲᛵ.get()) {
            r4.ᲈᛵᲇᛶ();
            return;
        }
        ᛴᛱᛲᛵ = new WeakReference(activity);
        ᲀᛵᲁᛸ r0 = ᛸᛲᛵᲁ;
        boolean z = r0.ᲇᛸᛵᛶ;
        r4.ᲈᛵᲇᛶ();
        ᛷᛸᛵᛴ r5 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        r5.getClass();
        if (ᛷᛸᛵᛴ.ᛷᲀᛸᛶ() && z == r0.ᲇᛸᛵᛶ) {
            Map map = ᛷᛴᛱᛶ.ᛶᛴᛵᲁ;
            boolean z2 = ᛴᛱᛲᛵ(activity);
            r5.getClass();
            ᛷᛴᛱᛶ.ᲇᛲᛲᛳ(activity, z2, ᛷᛸᛵᛴ.ᛸᛲᲁᲀ());
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    public static void ᲈᛵᲇᛶ(boolean z) {
        View view;
        ViewGroup viewGroup;
        Activity topActivity;
        SeekBar seekBar;
        ViewGroup viewGroup2;
        View view2;
        ViewGroup viewGroup3;
        if (ᛸᛲᛵᲁ.ᲇᛸᛵᛶ) {
            if (ᲇᛸᛵᛶ) {
                seekBar = ᲈᛵᛵᲇ.ᛲᛴᲁᛷ;
                if (seekBar != null) {
                    seekBar.setVisibility(4);
                }
            } else {
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914429146828800L), false)) {
                    seekBar = ᲈᛵᛵᲇ.ᛲᛴᲁᛷ;
                    if (seekBar != null) {
                        seekBar.setVisibility(4);
                    }
                }
            }
            if (ᲇᛸᛵᛶ) {
                viewGroup2 = ᲈᛵᛵᲇ.ᛵᛸᛵᛴ;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            } else {
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914454916632576L), false)) {
                    viewGroup2 = ᲈᛵᛵᲇ.ᛵᛸᛵᛴ;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                    }
                }
            }
            if (!ᲇᛸᛵᛶ) {
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914489276370944L), false) && (viewGroup3 = ᲈᛵᛵᲇ.ᛵᛸᛵᛴ) != null) {
                    viewGroup3.setVisibility(0);
                }
            }
            if (ᲇᛸᛵᛶ) {
                view2 = ᲈᛵᛵᲇ.ᛶᲈᛸ;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914523636109312L), false)) {
                    view2 = ᲈᛵᛵᲇ.ᛶᲈᛸ;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            }
            if (ᲇᛸᛵᛶ) {
                ᛱᛵᲀᛸ.ᲀᲈᛳᲁ(8);
            }
        } else {
            SeekBar seekBar2 = ᲈᛵᛵᲇ.ᛲᛴᲁᛷ;
            if (seekBar2 != null) {
                seekBar2.setVisibility(0);
            }
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914557995847680L), false) && (viewGroup = ᲈᛵᛵᲇ.ᛵᛸᛵᛴ) != null) {
                viewGroup.setVisibility(0);
            }
            if (!ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914592355586048L), false) && (view = ᲈᛵᛵᲇ.ᛶᲈᛸ) != null) {
                view.setVisibility(0);
            }
            ᛱᛵᲀᛸ.ᲀᲈᛳᲁ(0);
        }
        ᛷᛸᛵᛴ r0 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        r0.getClass();
        if ((ᛷᛸᛵᛴ.ᛷᲀᛸᛶ() || ᛷᛸᛵᛴ.ᛸᛲᲁᲀ()) && (topActivity = ActivityStack.getTopActivity()) != null) {
            if (z && topActivity == ᛴᛱᛲᛵ.get()) {
                return;
            }
            Map map = ᛷᛴᛱᛶ.ᛶᛴᛵᲁ;
            boolean z2 = ᛴᛱᛲᛵ(topActivity);
            r0.getClass();
            ᛷᛴᛱᛶ.ᲇᛲᛲᛳ(topActivity, z2, ᛷᛸᛵᛴ.ᛸᛲᲁᲀ());
        }
    }

    public final synchronized boolean ᛸᛲᛵᲁ() {
        return ᲈᛵᲇᛶ;
    }
}
