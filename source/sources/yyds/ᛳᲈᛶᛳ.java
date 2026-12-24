package yyds;

import android.content.Context;
import android.view.MotionEvent;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᲈᛶᛳ extends FrameLayout {
    public final /* synthetic */ MainActivity ᛲᛲᛸᲈ;
    public ᲁᛵᛲᛸ ᛴᛱᛲᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛳᲈᛶᛳ(MainActivity mainActivity, Context context) {
        super(context);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405711745454080L);
        this.ᛲᛲᛸᲈ = mainActivity;
        setClickable(true);
        setFocusable(true);
        setClipChildren(false);
        setClipToPadding(false);
        List list = MainActivity.ᛴᛸᲁᛷ;
        setCameraDistance(mainActivity.getResources().getDisplayMetrics().density * 7200.0f);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ᲁᛵᛲᛸ r1;
        Float fValueOf = Float.valueOf(-1.0f);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-405746105192448L);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            animate().cancel();
            setPivotX(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(motionEvent.getX(), 0.0f, getWidth()));
            setPivotY(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(motionEvent.getY(), 0.0f, getHeight()));
            ᲈᛵᲇᛶ(motionEvent.getX(), motionEvent.getY());
            ᲁᛵᛲᛸ r0 = this.ᛴᛱᛲᛵ;
            if (r0 != null) {
                r0.ᲇᛸᛵᛶ(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()), Boolean.TRUE);
            }
        } else if (actionMasked == 1) {
            ᛶᛴᛵᲁ();
            r1 = this.ᛴᛱᛲᛵ;
            if (r1 != null) {
                r1.ᲇᛸᛵᛶ(fValueOf, fValueOf, Boolean.FALSE);
            }
        } else if (actionMasked == 2) {
            ᲈᛵᲇᛶ(motionEvent.getX(), motionEvent.getY());
            ᲁᛵᛲᛸ r2 = this.ᛴᛱᛲᛵ;
            if (r2 != null) {
                r2.ᲇᛸᛵᛶ(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()), Boolean.TRUE);
            }
        } else if (actionMasked == 3) {
            ᛶᛴᛵᲁ();
            r1 = this.ᛴᛱᛲᛵ;
            if (r1 != null) {
                r1.ᲇᛸᛵᛶ(fValueOf, fValueOf, Boolean.FALSE);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    public final void ᛶᛴᛵᲁ() {
        animate().cancel();
        setPivotX(getWidth() / 2.0f);
        setPivotY(getHeight() / 2.0f);
        animate().rotationX(0.0f).rotationY(0.0f).translationX(0.0f).translationY(0.0f).translationZ(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(280L).setInterpolator(new OvershootInterpolator(1.1f)).start();
    }

    public final void ᲈᛵᲇᛶ(float f, float f2) {
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float f3 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(((f / getWidth()) * 2.0f) - 1.0f, -1.0f, 1.0f);
        float f4 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(((f2 / getHeight()) * 2.0f) - 1.0f, -1.0f, 1.0f);
        setRotationX(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ((-f4) * 7.5f, -9.0f, 9.0f));
        setRotationY(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(10.0f * f3, -12.0f, 12.0f));
        List list = MainActivity.ᛴᛸᲁᛷ;
        MainActivity mainActivity = this.ᛲᛲᛸᲈ;
        setTranslationX(mainActivity.ᛵᛷᛶ(7) * f3);
        setTranslationY((mainActivity.ᛵᛷᛶ(3) * f4) + (-mainActivity.ᛵᛷᛶ(4)));
        setTranslationZ(0.0f);
        setScaleX(0.985f);
        setScaleY(0.985f);
    }
}
