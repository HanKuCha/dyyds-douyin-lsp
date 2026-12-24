package yyds;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛷᛶᲈᲈ implements View.OnTouchListener {
    public final /* synthetic */ ᲁᛱᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛷᛷᲈᛸ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᛸᛳᛱᛷ;
    public final /* synthetic */ WindowManager.LayoutParams ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛷᛵᲇᛴ ᲁᛱᲇᛳ;
    public final /* synthetic */ DisplayMetrics ᲁᲈᛳᛸ;
    public final /* synthetic */ ᲁᛱᛲ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛷᛶᲈᲈ(ᛷᛵᲇᛴ r1, ᲁᛱᛲ r2, ᲁᛱᛲ r3, ᛷᛷᛳᛸ r4, WindowManager.LayoutParams layoutParams, ᛷᛷᛳᛸ r6, DisplayMetrics displayMetrics, ᛷᛷᲈᛸ r8, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᛱᲇᛳ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = layoutParams;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = displayMetrics;
        this.ᛶᛲᲁᲀ = r8;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛷᛷᲈᛸ r4 = this.ᛶᛲᲁᲀ;
        DisplayMetrics displayMetrics = this.ᲁᲈᛳᛸ;
        ᛷᛷᛳᛸ r6 = this.ᛷᲈᛸᲀ;
        WindowManager.LayoutParams layoutParams = this.ᲀᛵᛵᲁ;
        ᛷᛷᛳᛸ r8 = this.ᛸᛳᛱᛷ;
        ᲁᛱᛲ r9 = this.ᲁᲈᲁᛶ;
        ᲁᛱᛲ r10 = this.ᛲᛲᛸᲈ;
        ᛷᛵᲇᛴ r13 = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᲇᛴᲁ r14 = (ᛸᲇᛴᲁ) r13;
                ImageView imageView = r14.ᛸᛳᛱᛷ;
                LinearLayout linearLayout = r14.ᛴᛱᛲᛵ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90078893838336L);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int rawX = (int) ((motionEvent.getRawX() - r10.ᛴᛱᛲᛵ) + r8.ᛴᛱᛲᛵ);
                            int rawY = (int) ((motionEvent.getRawY() - r9.ᛴᛱᛲᛵ) + r6.ᛴᛱᛲᛵ);
                            int width = displayMetrics.widthPixels - linearLayout.getWidth();
                            if (width < 0) {
                                width = 0;
                            }
                            int height = displayMetrics.heightPixels - linearLayout.getHeight();
                            if (height < 0) {
                                height = 0;
                            }
                            r4.ᲀᛵᛵᲁ(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(rawX, 0, width), ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(rawY, 0, height));
                        } else if (actionMasked != 3) {
                            return false;
                        }
                    }
                } else {
                    if (motionEvent.getX() >= imageView.getLeft() && motionEvent.getX() <= imageView.getRight() && motionEvent.getY() >= imageView.getTop() && motionEvent.getY() <= imageView.getBottom()) {
                        return false;
                    }
                    r10.ᛴᛱᛲᛵ = motionEvent.getRawX();
                    r9.ᛴᛱᛲᛵ = motionEvent.getRawY();
                    r8.ᛴᛱᛲᛵ = layoutParams.x;
                    r6.ᛴᛱᛲᛵ = layoutParams.y;
                }
                return true;
            default:
                ᲈᲁᛴᛳ r15 = (ᲈᲁᛴᛳ) r13;
                ImageView imageView2 = (ImageView) r15.ᛲᛴᲁᛷ;
                LinearLayout linearLayout2 = (LinearLayout) r15.ᛴᛱᛲᛵ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-359777070223360L);
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            int rawX2 = (int) ((motionEvent.getRawX() - r10.ᛴᛱᛲᛵ) + r8.ᛴᛱᛲᛵ);
                            int rawY2 = (int) ((motionEvent.getRawY() - r9.ᛴᛱᛲᛵ) + r6.ᛴᛱᛲᛵ);
                            int width2 = displayMetrics.widthPixels - linearLayout2.getWidth();
                            if (width2 < 0) {
                                width2 = 0;
                            }
                            int height2 = displayMetrics.heightPixels - linearLayout2.getHeight();
                            if (height2 < 0) {
                                height2 = 0;
                            }
                            r4.ᲀᛵᛵᲁ(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(rawX2, 0, width2), ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(rawY2, 0, height2));
                        } else if (actionMasked2 != 3) {
                            return false;
                        }
                    }
                } else {
                    if (motionEvent.getX() >= imageView2.getLeft() && motionEvent.getX() <= imageView2.getRight() && motionEvent.getY() >= imageView2.getTop() && motionEvent.getY() <= imageView2.getBottom()) {
                        return false;
                    }
                    r10.ᛴᛱᛲᛵ = motionEvent.getRawX();
                    r9.ᛴᛱᛲᛵ = motionEvent.getRawY();
                    r8.ᛴᛱᛲᛵ = layoutParams.x;
                    r6.ᛴᛱᛲᛵ = layoutParams.y;
                }
                return true;
        }
    }
}
