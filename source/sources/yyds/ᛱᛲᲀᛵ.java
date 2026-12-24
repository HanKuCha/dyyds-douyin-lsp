package yyds;

import android.content.Context;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ss.android.ugc.awemes.ui.ProgressParticleView;
import java.io.File;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛲᲀᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Serializable ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ = 0;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public final /* synthetic */ int ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛲᲀᛵ(ᛷᛳᛳᲀ r2, int i, String str, ᛷᛷᛳᛸ r5, ᛷᛷᛳᛸ r6, ᛲᛲᛷ r7) {
        super(2, r7);
        this.ᲁᛱᲇᛳ = r2;
        this.ᲁᲈᛳᛸ = i;
        this.ᛲᛴᲁᛷ = str;
        this.ᛷᲈᛸᲀ = r5;
        this.ᛶᛲᲁᲀ = r6;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᛷᛳᛸ r2 = this.ᛶᛲᲁᲀ;
        int i = this.ᲁᲈᛳᛸ;
        Serializable serializable = this.ᛲᛴᲁᛷ;
        Object obj2 = this.ᲁᛱᲇᛳ;
        ᛷᛷᛳᛸ r11 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛷᛳᛳᲀ r5 = (ᛷᛳᛳᲀ) obj2;
                int i2 = i + 1;
                int i3 = r11.ᛴᛱᛲᛵ;
                int i4 = r2.ᛴᛱᛲᛵ;
                r5.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86728819347456L);
                ᛱᛸᲁᛳ r3 = r5.ᲇᛲᛲᛳ;
                TextView textView = r3.ᛸᛳᛱᛷ;
                ProgressBar progressBar = (ProgressBar) r3.ᛵᛷᛶ;
                StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86767474053120L));
                ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, i2, -86780358955008L);
                sb.append(r5.ᛶᛴᛵᲁ);
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86797538824192L));
                textView.setText(sb.toString());
                TextView textView2 = r3.ᲀᛵᛵᲁ;
                String name = new File((String) serializable).getName();
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(name)) {
                    name = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86810423726080L) + i2;
                }
                textView2.setText(name);
                progressBar.setProgress(0);
                progressBar.setIndeterminate(true);
                ((ProgressParticleView) r3.ᲁᛵᲀᛵ).ᲇᛲᛲᛳ(0.0f, true);
                r3.ᲁᲈᛳᛸ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86836193529856L));
                r3.ᛶᛲᲁᲀ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86849078431744L));
                r5.ᲈᛵᲇᛶ(i3, i4);
                r5.ᲇᛲᛲᛳ(i3);
                if (!r5.ᲇᛸᛵᛶ) {
                    r3.ᲁᲈᲁᛶ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-86887733137408L));
                }
                break;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (r11.ᛴᛱᛲᛵ > 0) {
                    ᲇᲈᲀᛸ r12 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    ᲇᲈᲀᛸ.ᛶᛲᲁᲀ((Context) obj2);
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(((AtomicBoolean) serializable).get() ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-122269673721856L) + r11.ᛴᛱᛲᛵ + '/' + i + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-122304033460224L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-122316918362112L) + r11.ᛴᛱᛲᛵ + '/' + r2.ᛴᛱᛲᛵ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-122364163002368L));
                break;
        }
        return r1;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛱᛲᲀᛵ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            default:
                ((ᛱᛲᲀᛵ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
        }
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r12) {
        byte b = this.ᲀᛵᛵᲁ;
        Serializable serializable = this.ᛲᛴᲁᛷ;
        Object obj2 = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛷᛳᛸ r7 = this.ᛷᲈᛸᲀ;
                ᛷᛷᛳᛸ r8 = this.ᛶᛲᲁᲀ;
                return new ᛱᛲᲀᛵ((ᛷᛳᛳᲀ) obj2, this.ᲁᲈᛳᛸ, (String) serializable, r7, r8, r12);
            default:
                int i = this.ᲁᲈᛳᛸ;
                ᛷᛷᛳᛸ r9 = this.ᛶᛲᲁᲀ;
                return new ᛱᛲᲀᛵ(this.ᛷᲈᛸᲀ, (Context) obj2, (AtomicBoolean) serializable, i, r9, r12);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛲᲀᛵ(ᛷᛷᛳᛸ r2, Context context, AtomicBoolean atomicBoolean, int i, ᛷᛷᛳᛸ r6, ᛲᛲᛷ r7) {
        super(2, r7);
        this.ᛷᲈᛸᲀ = r2;
        this.ᲁᛱᲇᛳ = context;
        this.ᛲᛴᲁᛷ = atomicBoolean;
        this.ᲁᲈᛳᛸ = i;
        this.ᛶᛲᲁᲀ = r6;
    }
}
