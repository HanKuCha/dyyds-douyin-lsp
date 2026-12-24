package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.android.app.CustomCardView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛶᛵᛸᲈ implements View.OnClickListener {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ TextView ᲁᲈᲁᛶ;

    public /* synthetic */ ᛶᛵᛸᲈ(Context context, TextView textView, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        TextView textView = this.ᲁᲈᲁᛶ;
        Context context = this.ᛲᛲᛸᲈ;
        byte b2 = 1;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛳᲇᛳ r9 = new ᲁᛳᲇᛳ();
                r9.ᛶᛲᲁᲀ = context;
                r9.ᲁᛱᲀᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-119254606680064L);
                r9.ᛶᛱᛸᛲ();
                r9.ᛷᲀᛴᛱ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-119284671451136L);
                r9.ᛶᛱᛸᛲ();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                r9.ᲁᛳᛵᲀ = String.valueOf(ᛷᛸᛵᛴ.ᲈᛵᛷᛶ());
                r9.ᛶᛱᛸᛲ();
                r9.ᛶᛵ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-119619678900224L);
                r9.ᛶᛱᛸᛲ();
                ᛳᲈᛵᛱ r8 = new ᛳᲈᛵᛱ();
                r8.ᲈᛵᲇᛶ = (byte) 2;
                r8.ᛶᛴᛵᲁ = 10;
                r8.ᛸᛲᛵᲁ = true;
                r9.ᛶᛱᛸᛲ = r8;
                r9.ᛶᛱᛸᛲ();
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-119649743671296L);
                ᲈᛱᲁᛷ r2 = new ᲈᛱᲁᛷ(textView, (byte) 1);
                r9.ᛵᛱᛲᛴ = str;
                r9.ᛸᛲᲁᲀ = r2;
                r9.ᛶᛱᛸᛲ();
                r9.ᛶᛲᲈᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-119662628573184L);
                r9.ᛶᛱᛸᛲ();
                r9.ᛳᛱᲈᛳ();
                break;
            default:
                ᛶᲀᛳᛲ r10 = new ᛶᲀᛳᛲ();
                View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062560, (ViewGroup) null, false);
                int i = 1711867023;
                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867023)) != null) {
                    i = 1711867024;
                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867024)) != null) {
                        i = 1711867025;
                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867025)) != null) {
                            i = 1711867026;
                            if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867026)) != null) {
                                i = 1711867027;
                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867027)) != null) {
                                    i = 1711867021;
                                    SeekBar seekBar = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867021);
                                    if (seekBar != null) {
                                        i = 1711867022;
                                        TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867022);
                                        if (textView2 != null) {
                                            ᛳᲇᛶᛲ r3 = new ᛳᲇᛶᛲ((CustomCardView) viewInflate, seekBar, textView2);
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329879802875904L);
                                            ᛱᛷᲇᛸ r4 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                                            r4.ᲁᛱᲀᲈ = false;
                                            r4.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329935637450752L);
                                            r4.ᛶᛷᛷᛶ();
                                            r4.ᲇᛵᲀᛷ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329965702221824L);
                                            r4.ᛶᛷᛷᛶ();
                                            r4.ᲇᲀᛴᛸ = new ᲇᛵᛴᛸ(r3, r10, b2);
                                            r4.ᛶᛷᛷᛶ();
                                            r4.ᛳᛱᲈᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-330064486469632L), new ᛱᲀᲈᛴ(r10, textView, (byte) 3));
                                            r4.ᲀᛱᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-330077371371520L));
                                            r4.ᛷᲀᛸᛶ(context);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1429954071367680L).concat(viewInflate.getResources().getResourceName(i)));
                break;
        }
    }
}
