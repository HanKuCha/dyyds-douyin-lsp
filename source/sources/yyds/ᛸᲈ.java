package yyds;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛸᲈ implements Runnable {
    public final /* synthetic */ MainActivity ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᲈ(MainActivity mainActivity, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        View view = null;
        MainActivity mainActivity = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                View view2 = mainActivity.ᛲᲀᛳᛶ;
                if (view2 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415646004809728L);
                } else {
                    view = view2;
                }
                view.animate().scaleX(1.12f).scaleY(1.12f).setDuration(1800L).withEndAction(new ᛸᲈ(mainActivity, (byte) 2)).start();
                break;
            case 1:
                List list = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲇᛱᲈᛵ();
                break;
            case 2:
                View view3 = mainActivity.ᛲᲀᛳᛶ;
                if (view3 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415607350104064L);
                } else {
                    view = view3;
                }
                view.animate().scaleX(0.92f).scaleY(0.92f).setDuration(1800L).withEndAction(new ᛸᲈ(mainActivity, (byte) 3)).start();
                break;
            case 3:
                if (mainActivity.ᛶᛵ && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                    mainActivity.ᛵᛸᛵᛴ();
                    break;
                }
                break;
            case 4:
                View view4 = mainActivity.ᛲᲀᛳᛶ;
                if (view4 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415530040692736L);
                } else {
                    view = view4;
                }
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(new OvershootInterpolator(2.2f)).start();
                break;
            case 5:
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲇᛱᲈᛵ();
                break;
            case 6:
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲇᛱᲈᛵ();
                break;
            default:
                ᛶᲇᛸᛵ r0 = mainActivity.ᛸᛳᛱᛷ;
                if (r0 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385771742793728L);
                    r0 = null;
                }
                int childCount = r0.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ᛶᲇᛸᛵ r2 = mainActivity.ᛸᛳᛱᛷ;
                    if (r2 == null) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385827577368576L);
                        r2 = null;
                    }
                    View childAt = r2.getChildAt(i);
                    childAt.animate().alpha(1.0f).rotationX(0.0f).translationX(0.0f).translationY(0.0f).translationZ(0.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(((long) i) * 40).setDuration(600L).setInterpolator(new OvershootInterpolator(0.8f)).withEndAction(new ᲈᲈᲁᲀ(childAt, mainActivity, (byte) 15)).start();
                }
                break;
        }
    }
}
