package yyds;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛸᛳᛸ implements View.OnAttachStateChangeListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛴᛸᛳᛸ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    private final void ᛶᛴᛵᲁ(View view) {
    }

    private final void ᲇᛲᛲᛳ(View view) {
    }

    private final void ᲈᛵᲇᛶ(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        long j;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᲇᲈ r1 = (ᲀᲇᲈ) this.ᛲᛲᛸᲈ;
                Context context = view.getContext();
                if (r1.ᛶᛴᛵᲁ) {
                    return;
                }
                context.getApplicationContext().registerComponentCallbacks((ᛶᛸᲁᲁ) r1.ᛸᛲᛵᲁ);
                r1.ᛶᛴᛵᲁ = true;
                return;
            case 1:
                return;
            case 2:
                j = -1231221639614464L;
                break;
            case 3:
                return;
            case 4:
                j = -700183293202432L;
                break;
            default:
                return;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᲇᲈ r1 = (ᲀᲇᲈ) obj;
                Context context = view.getContext();
                if (r1.ᛶᛴᛵᲁ) {
                    context.getApplicationContext().unregisterComponentCallbacks((ᛶᛸᲁᲁ) r1.ᛸᛲᛵᲁ);
                    r1.ᛶᛴᛵᲁ = false;
                }
                break;
            case 1:
                ᛲᛴᲇᛶ r2 = (ᛲᛴᲇᛶ) obj;
                ViewTreeObserver viewTreeObserver = r2.ᲇᲀᛴᛸ;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        r2.ᲇᲀᛴᛸ = view.getViewTreeObserver();
                    }
                    r2.ᲇᲀᛴᛸ.removeGlobalOnLayoutListener(r2.ᲁᛱᲇᛳ);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1231230229549056L);
                ((ᲀᛳᛲᛴ) obj).ᲈᛵᲇᛶ(true);
                break;
            case 3:
                ᛲᛷᛲᛳ r3 = (ᛲᛷᛲᛳ) obj;
                ViewTreeObserver viewTreeObserver2 = r3.ᲈᛶᛱᛳ;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        r3.ᲈᛶᛱᛳ = view.getViewTreeObserver();
                    }
                    r3.ᲈᛶᛱᛳ.removeGlobalOnLayoutListener(r3.ᲁᛱᲇᛳ);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 4:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700191883137024L);
                ((ValueAnimator) obj).cancel();
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((ᛲᛶᛵᛴ) obj).ᲇᛲᛲᛳ(null);
                break;
        }
    }
}
