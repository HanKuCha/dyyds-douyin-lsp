package yyds;

import android.app.Activity;
import android.graphics.Color;
import android.widget.TextView;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛱᲀᲁ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ long ᛷᲈᛸᲀ;
    public final /* synthetic */ Activity ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛱᲀᲁ(Activity activity, long j, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = activity;
        this.ᛷᲈᛸᲀ = j;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛲᲁᲇᛱ r10 = ᛱᲁᛷᲀ.ᛶᛴᛵᲁ;
        long jCurrentTimeMillis = this.ᛷᲈᛸᲀ - System.currentTimeMillis();
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            TextView textView = new TextView(topActivity);
            textView.setTextSize(18.0f);
            textView.setPadding(70, 0, 40, 40);
            textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-639246297206784L));
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(topActivity);
            ᛴᛲᛴᛸ r11 = new ᛴᛲᛴᛸ(textView);
            ᛳᲇᲇᛶ r5 = ᛳᲇᲇᛶ.ᲁᛳᛵᲀ(topActivity);
            r5.ᲁᛱᲀᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-639289246879744L);
            r5.ᛶᛱᛸᛲ();
            r5.ᛸᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-639310721716224L), new ᛶᲇᛶᲈ((byte) 2));
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-639332196552704L);
            ᛶᲇᛶᲈ r2 = new ᛶᲇᛶᲈ((byte) 3);
            r5.ᛶᛲᲈᲈ = str;
            r5.ᛶᛷᛷᛶ = r2;
            r5.ᛶᛱᛸᛲ();
            r5.ᛱᛸᛷᛸ = new ᛸᛶᛸᛷ(r11, (byte) 0);
            r5.ᛶᛱᛸᛲ();
            ᛷᲁᲁᛶ r12 = new ᛷᲁᲁᛶ();
            r12.ᲇᛲᛲᛳ = Color.parseColor(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-639353671389184L));
            r12.ᛸᛲᛵᲁ = true;
            r5.ᛳᲁᲇ = r12;
            r5.ᛶᛱᛸᛲ();
            r5.ᲀᲈᛳᲁ = 1711341581;
            r5.ᛶᲈᛸ = 1711341582;
            r5.ᛶᛷᛷᛶ(topActivity);
            ᛲᲁᲇᛱ r9 = ᛱᲁᛷᲀ.ᛶᛴᛵᲁ;
            ᛳᛶᲈᲇ r13 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛸᲁᲇᛱ.ᛵᛷᛶ(2, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ, r9, new ᛲᛲᛶᛸ(jCurrentTimeMillis, r5, textView, null));
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛶᛱᲀᲁ r0 = (ᛶᛱᲀᲁ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2);
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        r0.ᛲᛴᲁᛷ(r1);
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r5) {
        return new ᛶᛱᲀᲁ(this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, r5);
    }
}
