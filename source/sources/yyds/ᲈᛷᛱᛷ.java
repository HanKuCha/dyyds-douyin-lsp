package yyds;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛷᛱᛷ extends View {
    public final Paint ᛲᛲᛸᲈ;
    public final ArrayList ᛴᛱᛲᛵ;
    public final float ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛷᛱᛷ(MainActivity mainActivity) {
        super(mainActivity, null);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-385405140078592L);
        this.ᛴᛱᛲᛵ = new ArrayList();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.ᛲᛲᛸᲈ = paint;
        this.ᲁᲈᲁᛶ = getResources().getDisplayMetrics().density;
        setLayerType(2, null);
        setClickable(false);
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-385439499816960L);
        super.onDraw(canvas);
        ArrayList<ᛲᲀᲇᛴ> arrayList = this.ᛴᛱᛲᛵ;
        if (arrayList.isEmpty()) {
            return;
        }
        for (ᛲᲀᲇᛴ r3 : arrayList) {
            int i2 = 0;
            int i3 = 0;
            while (i3 < 3) {
                float f = r3.ᛸᛲᛵᲁ;
                float f2 = r3.ᲈᛵᲇᛶ;
                float f3 = r3.ᛶᛴᛵᲁ;
                int i4 = r3.ᲇᛲᛲᛳ;
                float f4 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f - (i3 * 0.15f), 0.0f, 1.0f);
                if (f4 > 0.0f) {
                    float f5 = r3.ᲇᛸᛵᛶ * f4;
                    float f6 = (8.0f - (6.0f * f4)) * this.ᲁᲈᲁᛶ;
                    int iArgb = Color.argb(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) ((1.0f - f4) * 180.0f), i2, 255), Color.red(i4), Color.green(i4), Color.blue(i4));
                    Paint paint = this.ᛲᛲᛸᲈ;
                    paint.setColor(iArgb);
                    paint.setStrokeWidth(f6);
                    canvas.drawCircle(f3, f2, f5, paint);
                    if (f4 < 0.3f) {
                        int i5 = (int) ((1.0f - (f4 / 0.3f)) * 100.0f);
                        i = 0;
                        paint.setColor(Color.argb(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i5, 0, 255), Color.red(i4), Color.green(i4), Color.blue(i4)));
                        paint.setStrokeWidth(f6 * 2.0f);
                        canvas.drawCircle(f3, f2, f5 * 0.7f, paint);
                    } else {
                        i = 0;
                    }
                } else {
                    i = i2;
                }
                i3++;
                i2 = i;
            }
        }
    }
}
