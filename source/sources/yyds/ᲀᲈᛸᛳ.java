package yyds;

import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.view.Display;
import android.view.MotionEvent;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᲈᛸᛳ extends SurfaceView {
    public static final /* synthetic */ int ᛸᛳᛱᛷ = 0;
    public SurfaceControlViewHost ᛲᛲᛸᲈ;
    public ViewGroup ᛴᛱᛲᛵ;
    public SurfaceControlViewHost.SurfacePackage ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᲈᛸᛳ(Context context) {
        super(context, null, 0);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-920583834963968L);
        setSecure(true);
        setZOrderOnTop(true);
        setClickable(true);
        setFocusable(true);
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new ᛵᲇᛵᲇ(this, (byte) 1));
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        ᲇᛲᛲᛳ();
        super.onDetachedFromWindow();
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup viewGroup = this.ᛴᛱᛲᛵ;
        if (viewGroup == null) {
            super.onMeasure(i, i2);
        } else {
            viewGroup.measure(i, i2);
            setMeasuredDimension(View.resolveSize(viewGroup.getMeasuredWidth(), i), View.resolveSize(viewGroup.getMeasuredHeight(), i2));
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new ᛵᲇᛵᲇ(this, (byte) 3));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-920618194702336L);
        ViewGroup viewGroup = this.ᛴᛱᛲᛵ;
        if (viewGroup == null) {
            return true;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        try {
            viewGroup.dispatchTouchEvent(motionEventObtain);
            return true;
        } finally {
            motionEventObtain.recycle();
        }
    }

    public final void ᛸᛲᛵᲁ(ViewGroup viewGroup) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-920643964506112L);
        if (this.ᛴᛱᛲᛵ == viewGroup) {
            return;
        }
        ᲇᛲᛲᛳ();
        ViewParent parent = viewGroup.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(viewGroup);
        }
        this.ᛴᛱᛲᛵ = viewGroup;
        requestLayout();
        post(new ᛵᲇᛵᲇ(this, (byte) 0));
    }

    public final void ᲇᛲᛲᛳ() {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                clearChildSurfacePackage();
            } catch (Throwable unused) {
            }
        }
        SurfaceControlViewHost.SurfacePackage surfacePackage = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = null;
        if (surfacePackage != null) {
            try {
                surfacePackage.release();
            } catch (Throwable unused2) {
            }
        }
        SurfaceControlViewHost surfaceControlViewHost = this.ᛲᛲᛸᲈ;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        this.ᛲᛲᛸᲈ = null;
    }

    public final void ᲈᛵᲇᛶ() {
        ViewGroup viewGroup;
        Object obj;
        Object hostToken;
        Object surfaceControlViewHost;
        Object surfacePackage;
        Object objValueOf;
        if (Build.VERSION.SDK_INT < 31 || !isAttachedToWindow() || getWidth() <= 0 || getHeight() <= 0 || (viewGroup = this.ᛴᛱᛲᛵ) == null) {
            return;
        }
        SurfaceControlViewHost surfaceControlViewHost2 = this.ᛲᛲᛸᲈ;
        if (surfaceControlViewHost2 != null) {
            try {
                surfaceControlViewHost2.relayout(getWidth(), getHeight());
                obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            if (obj instanceof ᛴᲇᛴᛶ) {
                ᲇᛲᛲᛳ();
                post(new ᛵᲇᛵᲇ(this, (byte) 2));
                return;
            }
            SurfaceControlViewHost.SurfacePackage surfacePackage2 = this.ᲁᲈᲁᛶ;
            if (surfacePackage2 != null) {
                ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                ᛲᛲᛸᛴ.ᲁᛱᲇᛳ(surfacePackage2);
                return;
            }
            return;
        }
        Display display = getDisplay();
        if (display != null) {
            try {
                hostToken = getHostToken();
            } catch (Throwable th2) {
                hostToken = new ᛴᲇᛴᛶ(th2);
            }
            if (hostToken instanceof ᛴᲇᛴᛶ) {
                hostToken = null;
            }
            IBinder iBinder = (IBinder) hostToken;
            if (iBinder != null) {
                try {
                    surfaceControlViewHost = new SurfaceControlViewHost(getContext(), display, iBinder);
                } catch (Throwable th3) {
                    surfaceControlViewHost = new ᛴᲇᛴᛶ(th3);
                }
                if (surfaceControlViewHost instanceof ᛴᲇᛴᛶ) {
                    surfaceControlViewHost = null;
                }
                SurfaceControlViewHost surfaceControlViewHost3 = (SurfaceControlViewHost) surfaceControlViewHost;
                if (surfaceControlViewHost3 != null) {
                    try {
                        surfaceControlViewHost3.setView(viewGroup, getWidth(), getHeight());
                        surfacePackage = surfaceControlViewHost3.getSurfacePackage();
                    } catch (Throwable th4) {
                        surfacePackage = new ᛴᲇᛴᛶ(th4);
                    }
                    SurfaceControlViewHost.SurfacePackage surfacePackage3 = (SurfaceControlViewHost.SurfacePackage) (surfacePackage instanceof ᛴᲇᛴᛶ ? null : surfacePackage);
                    if (surfacePackage3 == null) {
                        surfaceControlViewHost3.release();
                        return;
                    }
                    try {
                        setChildSurfacePackage(surfacePackage3);
                        this.ᛲᛲᛸᲈ = surfaceControlViewHost3;
                        this.ᲁᲈᲁᛶ = surfacePackage3;
                        ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                        objValueOf = Boolean.valueOf(ᛲᛲᛸᛴ.ᲁᛱᲇᛳ(surfacePackage3));
                    } catch (Throwable th5) {
                        objValueOf = new ᛴᲇᛴᛶ(th5);
                    }
                    if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objValueOf) != null) {
                        try {
                            surfacePackage3.release();
                        } catch (Throwable unused) {
                        }
                        surfaceControlViewHost3.release();
                    }
                }
            }
        }
    }
}
