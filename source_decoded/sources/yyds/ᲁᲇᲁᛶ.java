package yyds;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲇᲁᛶ {
    public static final ViewGroup.LayoutParams ᛶᛴᛵᲁ = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    public static final ᛸᛴᲈᲀ ᛶᛴᛵᲁ(ᛷᲀᛸᛶ r7, ᛵᲀᛴᲁ r8, ᲁᛷᛷᛴ r9) {
        ᲈᛲᛵᛷ r0;
        ᛸᛴᲈᲀ r3;
        if (ᛵᲈᛶᛷ.ᛶᛴᛵᲁ.compareAndSet(false, true)) {
            ᲁᲁᛴ r1 = ᛱᛶᲀᲁ.ᛶᛴᛵᲁ(1, 0, 6);
            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲀᛷᛷᛱ.ᛶᛴᛵᲁ((ᲁᲇᛷᛱ) ᲁᛶᛸ.ᛵᛷᛶ.getValue()), new ᲇᛱᲈᛵ(r1, null));
            ᲁᛷᛸᲇ r4 = new ᲁᛷᛸᲇ(r1, (byte) 10);
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                ᛲᲁᲈᲇ.ᛸᛳᛱᛷ = ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(ᛲᲁᲈᲇ.ᛸᛳᛱᛷ, r4);
            }
            ᛲᲁᲈᲇ.ᲇᛲᛲᛳ();
        }
        if (r7.getChildCount() > 0) {
            View childAt = r7.getChildAt(0);
            r0 = childAt instanceof ᲈᛲᛵᛷ ? (ᲈᛲᛵᛷ) childAt : null;
            if (r0 != null) {
                r0.setComposeViewContext(r8);
            }
            if (r0 == null) {
                r0 = new ᲈᛲᛵᛷ(r7.getContext(), r8);
                r7.addView(r0.getView(), ᛶᛴᛵᲁ);
            }
            r0.setComposeViewContext(r8);
            if (r7.getComposeViewContext$ui() != null) {
                r8.ᲇᛲᛲᛳ();
                r0.setComposeViewContextIncrementedDuringInit$ui(true);
            }
            Object tag = r0.getTag(1711867462);
            r3 = tag instanceof ᛸᛴᲈᲀ ? (ᛸᛴᲈᲀ) tag : null;
            if (r3 == null) {
                r3 = new ᛸᛴᲈᲀ(r0, new ᲇᛸᲇᛶ(r8.ᲈᛵᲇᛶ, new ᲁᛴᛱᛵ(r0.getRoot())));
                r0.setTag(1711867462, r3);
            }
            r3.ᛴᛱᛲᛵ(r9);
            r0.setFrameEndScheduler$ui(new ᛳᲇᛸᲁ(r8.ᲈᛵᲇᛶ));
            return r3;
        }
        r7.removeAllViews();
        r0 = null;
        if (r0 == null) {
            r0 = new ᲈᛲᛵᛷ(r7.getContext(), r8);
            r7.addView(r0.getView(), ᛶᛴᛵᲁ);
        }
        r0.setComposeViewContext(r8);
        if (r7.getComposeViewContext$ui() != null) {
            r8.ᲇᛲᛲᛳ();
            r0.setComposeViewContextIncrementedDuringInit$ui(true);
        }
        Object tag2 = r0.getTag(1711867462);
        if (tag2 instanceof ᛸᛴᲈᲀ) {
        }
        if (r3 == null) {
            r3 = new ᛸᛴᲈᲀ(r0, new ᲇᛸᲇᛶ(r8.ᲈᛵᲇᛶ, new ᲁᛴᛱᛵ(r0.getRoot())));
            r0.setTag(1711867462, r3);
        }
        r3.ᛴᛱᛲᛵ(r9);
        r0.setFrameEndScheduler$ui(new ᛳᲇᛸᲁ(r8.ᲈᛵᲇᛶ));
        return r3;
    }
}
