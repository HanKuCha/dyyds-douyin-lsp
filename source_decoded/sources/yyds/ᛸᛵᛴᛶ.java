package yyds;

import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᛴᛶ implements View.OnTouchListener {
    public final /* synthetic */ ᛳᛳᛸᛳ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛱᛷᲇᛸ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛷᛵᲀᲀ ᛸᛳᛱᛷ;
    public final /* synthetic */ View ᲁᲈᲁᛶ;

    public ᛸᛵᛴᛶ(ᛷᛵᲀᲀ r1, ᛱᛷᲇᛸ r2, ᛳᛳᛸᛳ r3, View view) {
        this.ᛸᛳᛱᛷ = r1;
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = view;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:42:0x010a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:47:0x012e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0145  */
    /* JADX WARN: Code duplicated, block: B:50:0x0153  */
    /* JADX WARN: Code duplicated, block: B:51:0x0157  */
    /* JADX WARN: Code duplicated, block: B:53:0x0161  */
    /* JADX WARN: Code duplicated, block: B:56:0x0180  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout;
        RelativeLayout relativeLayout;
        ᛷᲇᲀᛲ r11;
        ᛱᛷᲇᛸ r12 = this.ᛴᛱᛲᛵ;
        r12.getClass();
        new ᛶᛷᛵᛴ((byte) 1);
        int action = motionEvent.getAction();
        ᛷᛵᲀᲀ r3 = this.ᛸᛳᛱᛷ;
        ᛳᛳᛸᛳ r4 = this.ᛲᛲᛸᲈ;
        if (action == 0) {
            r3.ᲈᛵᲇᛶ = motionEvent.getY();
            r3.ᛶᛴᛵᲁ = true;
            r3.ᲇᛲᛲᛳ = r4.ᲇᛲᛲᛳ.getY();
            return false;
        }
        if (action == 1) {
            ᛷᲇᲀᛲ r13 = r4.ᛴᛱᛲᛵ;
            dialogXBaseRelativeLayout = r4.ᲈᛵᲇᛶ;
            relativeLayout = r4.ᲇᛲᛲᛳ;
            r13.getScrollDistance();
            r3.ᛶᛴᛵᲁ = false;
            if (r3.ᲇᛲᛲᛳ == dialogXBaseRelativeLayout.getUnsafePlace().top) {
                if (relativeLayout.getY() > dialogXBaseRelativeLayout.getUnsafePlace().top + r4.ᲁᛵᲀᛵ + ᛱᲇᲇᲈ.ᲇᛸᛵᛶ) {
                    r4.ᲈᛵᲇᛶ();
                } else if (relativeLayout.getY() != r3.ᲇᛲᛲᛳ) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "y", relativeLayout.getY(), r4.ᲁᛵᲀᛵ);
                    objectAnimatorOfFloat.setDuration(300L);
                    objectAnimatorOfFloat.start();
                }
            } else if (relativeLayout.getY() > r3.ᲇᛲᛲᛳ + ᛱᲇᲇᲈ.ᲇᛸᛵᛶ) {
                r4.ᲈᛵᲇᛶ();
            } else if (relativeLayout.getY() != r3.ᲇᛲᛲᛳ) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relativeLayout, "y", relativeLayout.getY(), dialogXBaseRelativeLayout.getUnsafePlace().top);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.start();
            }
            r11 = r4.ᛴᛱᛲᛵ;
            if (r11 != null) {
                r11.ᲈᛵᲇᛶ(false);
            }
        } else if (action != 2) {
            if (action == 3) {
                ᛷᲇᲀᛲ r14 = r4.ᛴᛱᛲᛵ;
                dialogXBaseRelativeLayout = r4.ᲈᛵᲇᛶ;
                relativeLayout = r4.ᲇᛲᛲᛳ;
                r14.getScrollDistance();
                r3.ᛶᛴᛵᲁ = false;
                if (r3.ᲇᛲᛲᛳ == dialogXBaseRelativeLayout.getUnsafePlace().top) {
                    if (relativeLayout.getY() > dialogXBaseRelativeLayout.getUnsafePlace().top + r4.ᲁᛵᲀᛵ + ᛱᲇᲇᲈ.ᲇᛸᛵᛶ) {
                        r4.ᲈᛵᲇᛶ();
                    } else if (relativeLayout.getY() != r3.ᲇᛲᛲᛳ) {
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(relativeLayout, "y", relativeLayout.getY(), r4.ᲁᛵᲀᛵ);
                        objectAnimatorOfFloat3.setDuration(300L);
                        objectAnimatorOfFloat3.start();
                    }
                } else if (relativeLayout.getY() > r3.ᲇᛲᛲᛳ + ᛱᲇᲇᲈ.ᲇᛸᛵᛶ) {
                    r4.ᲈᛵᲇᛶ();
                } else if (relativeLayout.getY() != r3.ᲇᛲᛲᛳ) {
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(relativeLayout, "y", relativeLayout.getY(), dialogXBaseRelativeLayout.getUnsafePlace().top);
                    objectAnimatorOfFloat4.setDuration(300L);
                    objectAnimatorOfFloat4.start();
                }
                r11 = r4.ᛴᛱᛲᛵ;
                if (r11 != null) {
                    r11.ᲈᛵᲇᛶ(false);
                }
            }
        } else if (r3.ᛶᛴᛵᲁ && r12.ᛳᲁᲇ()) {
            RelativeLayout relativeLayout2 = r4.ᲇᛲᛲᛳ;
            RelativeLayout relativeLayout3 = r4.ᲇᛲᛲᛳ;
            DialogXBaseRelativeLayout dialogXBaseRelativeLayout2 = r4.ᲈᛵᲇᛶ;
            float y = (motionEvent.getY() + relativeLayout2.getY()) - r3.ᲈᛵᲇᛶ;
            if (r4.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ()) {
                View view2 = (View) r4.ᛴᛱᛲᛵ;
                RectF rectF = new RectF();
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                view2.getLocationInWindow(iArr);
                this.ᲁᲈᲁᛶ.getLocationInWindow(iArr2);
                float f = iArr[0] - iArr2[0];
                rectF.left = f;
                rectF.top = iArr[1] - iArr2[1];
                rectF.right = f + view2.getWidth();
                rectF.bottom = rectF.top + view2.getHeight();
                if (motionEvent.getX() >= rectF.left && motionEvent.getX() <= rectF.right && motionEvent.getY() >= rectF.top && motionEvent.getY() <= rectF.bottom) {
                    float f2 = dialogXBaseRelativeLayout2.getUnsafePlace().top;
                    ᛷᲇᲀᛲ r15 = r4.ᛴᛱᛲᛵ;
                    if (y <= f2) {
                        r15.ᲈᛵᲇᛶ(false);
                        relativeLayout3.setY(dialogXBaseRelativeLayout2.getUnsafePlace().top);
                        return false;
                    }
                    if (r15.getScrollDistance() != 0) {
                        r3.ᲈᛵᲇᛶ = motionEvent.getY();
                        return false;
                    }
                    r4.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(true);
                    relativeLayout3.setY(y);
                    return false;
                }
            }
            if (y > dialogXBaseRelativeLayout2.getUnsafePlace().top) {
                relativeLayout3.setY(y);
                return true;
            }
            relativeLayout3.setY(dialogXBaseRelativeLayout2.getUnsafePlace().top);
            return false;
        }
        return false;
    }
}
