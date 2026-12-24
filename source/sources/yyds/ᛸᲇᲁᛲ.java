package yyds;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲇᲁᛲ extends View {
    public final Paint ᛲᛲᛸᲈ;
    public final String[] ᛴᛱᛲᛵ;
    public ValueAnimator ᛸᛳᛱᛷ;
    public final ArrayList ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᲇᲁᛲ(Context context) {
        super(context, null);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343517854535680L);
        this.ᛴᛱᛲᛵ = new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343552214274048L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343560804208640L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343573689110528L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343582279045120L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343595163947008L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343608048848896L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343620933750784L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343638113619968L)};
        Paint paint = new Paint(1);
        paint.setTextAlign(Paint.Align.CENTER);
        this.ᛲᛲᛸᲈ = paint;
        this.ᲁᲈᲁᛶ = new ArrayList();
        float f = getResources().getDisplayMetrics().density;
        float f2 = getResources().getDisplayMetrics().scaledDensity;
        for (int i = 0; i < 11; i++) {
            ArrayList arrayList = this.ᲁᲈᲁᛶ;
            String[] strArr = this.ᛴᛱᛲᛵ;
            ᛳᛵᛶᲁ r7 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
            int length = strArr.length;
            ᲈᛵᛷᛶ r9 = ᛵᲈᲈᛵ.ᛲᛲᛸᲈ;
            arrayList.add(new ᛷᲁᛲᲇ(strArr[r9.ᛲᛲᛸᲈ(length)], r7.ᛴᛱᛲᛵ(), r7.ᛴᛱᛲᛵ(), ((r7.ᛴᛱᛲᛵ() * 10.0f) + 15.0f) * f2, r9.ᛲᛲᛸᲈ(18) + 16, r7.ᛴᛱᛲᛵ() * 6.2831855f, (r7.ᛴᛱᛲᛵ() * 0.5f) + 0.35f, ((r7.ᛴᛱᛲᛵ() * 6.0f) + 4.0f) * f, ((r7.ᛴᛱᛲᛵ() * 7.0f) + 5.0f) * f, (r7.ᛴᛱᛲᛵ() * 8.0f) + 5.0f));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1343650998521856L);
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fUptimeMillis = SystemClock.uptimeMillis() / 1000.0f;
        for (ᛷᲁᛲᲇ r5 : this.ᲁᲈᲁᛶ) {
            float f = r5.ᛲᛲᛸᲈ;
            float f2 = r5.ᛸᛲᛵᲁ;
            float f3 = r5.ᛴᛱᛲᛵ;
            float fSin = ((float) Math.sin((fUptimeMillis * f) + f3)) * r5.ᲁᲈᲁᛶ;
            float f4 = f * fUptimeMillis;
            float fCos = ((float) Math.cos((1.3f * f3) + (0.9f * f4))) * r5.ᛸᛳᛱᛷ;
            float fSin2 = ((float) Math.sin((f4 * 0.7f) + f3)) * r5.ᲀᛵᛵᲁ;
            Paint paint = this.ᛲᛲᛸᲈ;
            paint.setTextSize(f2);
            paint.setAlpha(r5.ᲇᛸᛵᛶ);
            canvas.save();
            canvas.translate((r5.ᲈᛵᲇᛶ * width) + fSin, (r5.ᲇᛲᛲᛳ * height) + fCos);
            canvas.rotate(fSin2);
            canvas.drawText(r5.ᛶᛴᛵᲁ, 0.0f, f2 * 0.35f, paint);
            canvas.restore();
        }
    }
}
