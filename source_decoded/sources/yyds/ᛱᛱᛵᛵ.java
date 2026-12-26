package yyds;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.TypedValue;
import android.widget.ImageView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛱᛵᛵ extends ImageView {
    public static final /* synthetic */ int ᛵᛷᛶ = 0;
    public final float ᛲᛲᛸᲈ;
    public long ᛲᛴᲁᛷ;
    public final float ᛴᛱᛲᛵ;
    public final Paint ᛶᛲᲁᲀ;
    public final int ᛷᲈᛸᲀ;
    public final RectF ᛸᛳᛱᛷ;
    public final Path ᲀᛵᛵᲁ;
    public ᲈᛲᲈᛸ ᲁᛱᲇᛳ;
    public final Paint ᲁᲈᛳᛸ;
    public final RectF ᲁᲈᲁᛶ;
    public final ᲀᛱᛶ ᲇᲈᛱᛵ;

    static {
        NativeUtil.classesInit0(67);
    }

    public static native String ᛶᛴᛵᲁ(ᲈᛲᲈᛸ r0);

    public static native boolean ᲇᛲᛲᛳ(ᲈᛲᲈᛸ r0);

    @Override // android.widget.ImageView, android.view.View
    public final native void onDetachedFromWindow();

    @Override // android.widget.ImageView, android.view.View
    public final native void onDraw(Canvas canvas);

    public final native void setRunning(boolean z);

    public final native void setState(ᲈᛲᲈᛸ r1);

    public final native void ᛸᛲᛵᲁ(ᲈᛲᲈᛸ r1, long j);

    public final native void ᲈᛵᲇᛶ(Canvas canvas);

    public ᛱᛱᛵᛵ(Context context) {
        int color;
        super(context, null, 0);
        float f = getResources().getDisplayMetrics().density;
        this.ᛴᛱᛲᛵ = f;
        float f2 = f * 1.5f;
        this.ᛲᛲᛸᲈ = f2;
        this.ᲁᲈᲁᛶ = new RectF();
        this.ᛸᛳᛱᛷ = new RectF();
        this.ᲀᛵᛵᲁ = new Path();
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R.attr.textColorPrimary, typedValue, true)) {
            if (typedValue.resourceId != 0) {
                color = getContext().getColor(typedValue.resourceId);
            } else {
                color = typedValue.data;
            }
        } else {
            color = -1;
        }
        this.ᛷᲈᛸᲀ = color;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setColor(color);
        this.ᲁᲈᛳᛸ = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(color);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.ᛶᛲᲁᲀ = paint2;
        ᲈᛲᲈᛸ r5 = ᲈᛲᲈᛸ.ᛴᛱᛲᛵ;
        this.ᲁᛱᲇᛳ = r5;
        this.ᲇᲈᛱᛵ = new ᲀᛱᛶ(this, (byte) 19);
        setContentDescription(ᛶᛴᛵᲁ(r5));
    }
}
