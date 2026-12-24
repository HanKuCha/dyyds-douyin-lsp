package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.app.CustomCardView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛴᛶᛲ extends ᲈᛵᛶᛴ {
    public final ᛷᛲᲈᛸ ᲇᛲᛲᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛳᛴᛶᛲ(ᛷᛲᲈᛸ r3) {
        super(new ᛱᲇᲁᛳ((byte) 2));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304689819684864L);
        this.ᲇᛲᛲᛳ = r3;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304749949227008L);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(viewGroup.getContext()).inflate(1712062594, viewGroup, false);
        int i2 = 1711866138;
        ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866138);
        if (imageView != null) {
            i2 = 1711866566;
            ImageView imageView2 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866566);
            if (imageView2 != null) {
                i2 = 1711867214;
                TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867214);
                if (textView != null) {
                    i2 = 1711867234;
                    TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867234);
                    if (textView2 != null) {
                        i2 = 1711867271;
                        TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867271);
                        if (textView3 != null) {
                            i2 = 1711867289;
                            TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867289);
                            if (textView4 != null) {
                                i2 = 1711867303;
                                TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867303);
                                if (textView5 != null) {
                                    i2 = 1711867334;
                                    TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867334);
                                    if (textView6 != null) {
                                        i2 = 1711867335;
                                        TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867335);
                                        if (textView7 != null) {
                                            ᛶᛸᲁᛳ r1 = new ᛶᛸᲁᛳ((CustomCardView) viewInflate, imageView, imageView2, textView, textView2, textView3, textView4, textView5, textView6, textView7);
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304780013998080L);
                                            return new ᲁᛲᲁᛲ(r1, this.ᲇᛲᛲᛳ);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1441455993786368L).concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r18, int i) {
        String str;
        String str2;
        ᲁᛲᲁᛲ r0 = (ᲁᛲᲁᛲ) r18;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304835848572928L);
        Object obj = this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ.get(i);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304865913344000L);
        ᲈᛶᛶᛱ r1 = (ᲈᛶᛶᛱ) obj;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355821405343744L);
        ᛶᛸᲁᛳ r2 = r0.ᲈᛶᛱᛳ;
        TextView textView = (TextView) r2.ᛷᲈᛸᲀ;
        ImageView imageView = (ImageView) r2.ᲁᛱᲇᛳ;
        textView.setText(r1.ᛸᛳᛱᛷ());
        ((TextView) r2.ᲇᲈᛱᛵ).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355842880180224L) + r1.ᛷᲈᛸᲀ());
        ((TextView) r2.ᛲᛴᲁᛷ).setText(r1.ᲀᛵᛵᲁ().ᛴᛱᛲᛵ);
        ᛷᛷᛶᛶ r3 = ᛵᛷᛳᛵ.ᛶᛴᛵᲁ;
        ᲀᛷᛶᛳ r4 = ᛵᛷᛳᛵ.ᲇᛸᛵᛶ(r1.ᲇᛸᛵᛶ());
        TextView textView2 = (TextView) r2.ᛸᛳᛱᛷ;
        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355868649984000L);
        if (r4 == null || (str = r4.ᲁᲈᛳᛸ()) == null) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355890124820480L);
        }
        textView2.setText(str3.concat(str));
        String str4 = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355984614100992L), Locale.getDefault()).format(new Date(r1.ᲈᛵᲇᛶ()));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356036153708544L);
        ((TextView) r2.ᛲᛲᛸᲈ).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355903009722368L).concat(str4));
        if (r1.ᛲᛲᛸᲈ() > 0) {
            long j = r1.ᛲᛲᛸᲈ();
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (jCurrentTimeMillis < 60000) {
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356087693316096L);
            } else if (jCurrentTimeMillis < 3600000) {
                str2 = (jCurrentTimeMillis / 60000) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356100578217984L);
            } else if (jCurrentTimeMillis < 86400000) {
                str2 = (jCurrentTimeMillis / 3600000) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356117758087168L);
            } else if (jCurrentTimeMillis < 604800000) {
                str2 = (jCurrentTimeMillis / 86400000) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356134937956352L);
            } else {
                str2 = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355984614100992L), Locale.getDefault()).format(new Date(j));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356036153708544L);
            }
        } else {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355924484558848L);
        }
        ((TextView) r2.ᲀᛵᛵᲁ).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355937369460736L).concat(str2));
        ((TextView) r2.ᲁᲈᲁᛶ).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-355967434231808L) + r1.ᛸᛲᛵᲁ() + (char) 22825);
        try {
            ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(r0.ᛶᛴᛵᲁ.getContext()).ᲇᛲᛲᛳ(r1.ᲇᛲᛲᛳ()).ᲈᛵᲇᛶ()).ᛷᲈᛸᲀ()).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ)).ᛴᛱᛲᛵ()).ᛳᲈᲁᛲ(imageView);
        } catch (Exception unused) {
            imageView.setImageResource(1711800662);
        }
        ((ImageView) r2.ᛶᛲᲁᲀ).setOnClickListener(new ᛲᛲᛸᲈ(r0, r1, (byte) 15));
    }
}
