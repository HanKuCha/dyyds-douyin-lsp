package yyds;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.android.app.CustomRecyclerView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᛷᲇᛱ implements Runnable {
    public final /* synthetic */ ᛶᛶᛳᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᛷᲇᛱ(ᛶᛶᛳᛱ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        byte b = this.ᛴᛱᛲᛵ;
        ᛶᛶᛳᛱ r15 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (!r15.ᲁᛵᲀᛵ) {
                    ᲈᛸᲇᲇ r0 = r15.ᲇᛸᛵᛶ;
                    View view = r15.ᛸᛳᛱᛷ;
                    View view2 = r15.ᲀᛵᛵᲁ;
                    CustomRecyclerView customRecyclerView = r0.ᛶᛴᛵᲁ;
                    if (r0.ᲈᛵᲇᛶ) {
                        r0.ᲈᛵᲇᛶ = false;
                        z = customRecyclerView.getLayoutDirection() == 1;
                        int iMax = Math.max(view.getWidth(), view2.getWidth());
                        if (z) {
                            if (view.getLeft() == 0) {
                                iMax = -iMax;
                                f = iMax;
                            } else {
                                f = 0.0f;
                            }
                        } else if (view.getRight() != customRecyclerView.getWidth()) {
                            f = 0.0f;
                        } else {
                            f = iMax;
                        }
                        ViewPropertyAnimator duration = view.animate().alpha(0.0f).translationX(f).setDuration(200L);
                        ᛵᲁᛳᲀ r5 = ᲈᛸᲇᲇ.ᲇᛸᛵᛶ;
                        duration.setInterpolator(r5).start();
                        view2.animate().alpha(0.0f).translationX(f).setDuration(200L).setInterpolator(r5).start();
                    }
                }
                break;
            case 1:
                int i = r15.ᛲᛲᛸᲈ;
                int i2 = r15.ᛴᛱᛲᛵ;
                CustomRecyclerView customRecyclerView2 = r15.ᲇᛲᛲᛳ;
                ᛴᛷᛲᛲ r6 = r15.ᛷᲈᛸᲀ;
                View view3 = r15.ᲀᛵᛵᲁ;
                r15.ᲁᲈᲁᛶ();
                View view4 = r15.ᛸᛳᛱᛷ;
                view4.setVisibility(r15.ᲁᲈᛳᛸ ? 0 : 4);
                view3.setVisibility(r15.ᲁᲈᛳᛸ ? 0 : 4);
                if (!r15.ᲁᲈᛳᛸ) {
                    r6.setVisibility(4);
                } else {
                    int layoutDirection = customRecyclerView2.getLayoutDirection();
                    view4.setLayoutDirection(layoutDirection);
                    view3.setLayoutDirection(layoutDirection);
                    r6.setLayoutDirection(layoutDirection);
                    z = layoutDirection == 1;
                    int width = customRecyclerView2.getWidth();
                    int height = customRecyclerView2.getHeight();
                    Rect rect = r15.ᛶᛴᛵᲁ();
                    int i3 = z ? rect.left : (width - rect.right) - i2;
                    int i4 = rect.top;
                    int iMax2 = Math.max(height - rect.bottom, i4);
                    int scrollX = customRecyclerView2.getScrollX();
                    int scrollY = customRecyclerView2.getScrollY();
                    view4.layout(i3 + scrollX, i4 + scrollY, scrollX + i2 + i3, scrollY + iMax2);
                    int i5 = z ? rect.left : (width - rect.right) - i;
                    int i6 = rect.top + r15.ᛶᛲᲁᲀ;
                    int i7 = r15.ᲁᲈᲁᛶ + i6;
                    int scrollX2 = customRecyclerView2.getScrollX();
                    int scrollY2 = customRecyclerView2.getScrollY();
                    view3.layout(i5 + scrollX2, i6 + scrollY2, scrollX2 + i + i5, scrollY2 + i7);
                    ((ᛶᲇᛸᛵ) r15.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ).getAdapter();
                    r6.setVisibility(4);
                }
                break;
            default:
                r15.ᲁᲈᲁᛶ();
                if (r15.ᲁᲈᛳᛸ) {
                    r15.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ(r15.ᛸᛳᛱᛷ, r15.ᲀᛵᛵᲁ);
                    r15.ᲇᛸᛵᛶ();
                }
                break;
        }
    }
}
