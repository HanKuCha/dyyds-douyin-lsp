package yyds;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᛱᛷ extends LinearLayout {
    public final RectF ᛲᛲᛸᲈ;
    public final Paint ᛴᛱᛲᛵ;
    public boolean ᛷᲈᛸᲀ;
    public float ᛸᛳᛱᛷ;
    public float ᲀᛵᛵᲁ;
    public final /* synthetic */ MainActivity ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        List list = MainActivity.ᛴᛸᲁᛷ;
        MainActivity mainActivity = this.ᲁᲈᛳᛸ;
        float f = mainActivity.ᛵᛷᛶ(22);
        float width = getWidth() - 0.5f;
        float height = getHeight() - 0.5f;
        RectF rectF = this.ᛲᛲᛸᲈ;
        rectF.set(0.5f, 0.5f, width, height);
        int i = mainActivity.ᛸᛳᛶᲁ() ? -1206511065 : -553648129;
        int i2 = mainActivity.ᛸᛳᛶᲁ() ? -1743776736 : -1124665093;
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.ᛴᛱᛲᛵ;
        paint.setStyle(style);
        float width2 = getWidth() * 0.9f;
        float height2 = getHeight();
        int i3 = this.ᲁᲈᲁᛶ;
        int i4 = mainActivity.ᛸᛳᛶᲁ() ? 74 : 42;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, width2, height2, new int[]{MainActivity.ᲀᛵᛵᲁ(i3, i4), i, i2}, new float[]{0.0f, 0.28f, 1.0f}, tileMode));
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setShader(null);
        paint.setColor(MainActivity.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ, this.ᛷᲈᛸᲀ ? 224 : 164));
        canvas.drawRoundRect(new RectF(0.0f, mainActivity.ᛵᛷᛶ(18), mainActivity.ᛵᛷᛶ(3), getHeight() - mainActivity.ᛵᛷᛶ(18)), mainActivity.ᛵᛷᛶ(2), mainActivity.ᛵᛷᛶ(2), paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.ᛷᲈᛸᲀ ? mainActivity.ᲇᲈᛱᛵ(1.35f) : mainActivity.ᛵᛷᛶ(1));
        paint.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight() * 0.35f, new int[]{MainActivity.ᲀᛵᛵᲁ(-1, this.ᛷᲈᛸᲀ ? 184 : 122), MainActivity.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ, this.ᛷᲈᛸᲀ ? 148 : 74), MainActivity.ᲀᛵᛵᲁ(-1, 34)}, (float[]) null, tileMode));
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setShader(null);
        if (!this.ᛷᲈᛸᲀ || this.ᛸᛳᛱᛷ < 0.0f || this.ᲀᛵᛵᲁ < 0.0f) {
            return;
        }
        paint.setStyle(style);
        paint.setShader(new RadialGradient(this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, Math.max(getWidth(), getHeight()) * 0.72f, new int[]{MainActivity.ᲀᛵᛵᲁ(-1, 72), MainActivity.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ, 42), 0}, new float[]{0.0f, 0.32f, 1.0f}, tileMode));
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setShader(null);
    }

    public final void ᛶᛴᛵᲁ(float f, float f2) {
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float f3 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(((f / getWidth()) * 2.0f) - 1.0f, -1.0f, 1.0f);
        float f4 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(((f2 / getHeight()) * 2.0f) - 1.0f, -1.0f, 1.0f);
        setRotationX(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ((-f4) * 2.4f, -3.2f, 3.2f));
        setRotationY(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(1.8f * f3, -2.4f, 2.4f));
        List list = MainActivity.ᛴᛸᲁᛷ;
        MainActivity mainActivity = this.ᲁᲈᛳᛸ;
        setTranslationX(mainActivity.ᲇᲈᛱᛵ(2.8f) * f3);
        setTranslationY((mainActivity.ᲇᲈᛱᛵ(1.2f) * f4) + (-mainActivity.ᲇᲈᛱᛵ(1.4f)));
        setScaleX(0.992f);
        setScaleY(0.992f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᲀᛱᛷ(MainActivity mainActivity, Context context) {
        super(context);
        this.ᲁᲈᛳᛸ = mainActivity;
        this.ᛴᛱᛲᛵ = new Paint(1);
        this.ᛲᛲᛸᲈ = new RectF();
        List list = MainActivity.ᛴᛸᲁᛷ;
        this.ᲁᲈᲁᛶ = mainActivity.ᛷᲀᛴᛱ(true);
        this.ᛸᛳᛱᛷ = -1.0f;
        this.ᲀᛵᛵᲁ = -1.0f;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        setCameraDistance(mainActivity.getResources().getDisplayMetrics().density * 5600.0f);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        this.ᛷᲈᛸᲀ = false;
                        this.ᛸᛳᛱᛷ = -1.0f;
                        this.ᲀᛵᛵᲁ = -1.0f;
                        setPivotX(getWidth() / 2.0f);
                        setPivotY(getHeight() / 2.0f);
                        animate().rotationX(0.0f).rotationY(0.0f).translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(new OvershootInterpolator(1.05f)).start();
                        invalidate();
                    }
                } else {
                    this.ᛸᛳᛱᛷ = motionEvent.getX();
                    this.ᲀᛵᛵᲁ = motionEvent.getY();
                    ᛶᛴᛵᲁ(motionEvent.getX(), motionEvent.getY());
                    invalidate();
                }
            } else {
                this.ᛷᲈᛸᲀ = false;
                this.ᛸᛳᛱᛷ = -1.0f;
                this.ᲀᛵᛵᲁ = -1.0f;
                setPivotX(getWidth() / 2.0f);
                setPivotY(getHeight() / 2.0f);
                animate().rotationX(0.0f).rotationY(0.0f).translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(new OvershootInterpolator(1.05f)).start();
                invalidate();
            }
        } else {
            animate().cancel();
            setPivotX(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(motionEvent.getX(), 0.0f, getWidth()));
            setPivotY(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(motionEvent.getY(), 0.0f, getHeight()));
            this.ᛷᲈᛸᲀ = true;
            this.ᛸᛳᛱᛷ = motionEvent.getX();
            this.ᲀᛵᛵᲁ = motionEvent.getY();
            ᛶᛴᛵᲁ(motionEvent.getX(), motionEvent.getY());
            invalidate();
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
