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
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛴᛶᛲ extends ᲈᛵᛶᛴ {
    public final ᛷᛲᲈᛸ ᲇᛲᛲᛳ;

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00fd: INVOKE (r7 I:java.lang.String) = (r7 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:349), block:B:21:0x00fb */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r18, int i) {
        String str;
        String str2;
        ?? r7;
        ᲁᛲᲁᛲ r0 = (ᲁᛲᲁᛲ) r18;
        ᲈᛶᛶᛱ r1 = (ᲈᛶᛶᛱ) this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ.get(i);
        ᛶᛸᲁᛳ r2 = r0.ᲈᛶᛱᛳ;
        TextView textView = (TextView) r2.ᛷᲈᛸᲀ;
        ImageView imageView = (ImageView) r2.ᲁᛱᲇᛳ;
        textView.setText(r1.ᛸᛳᛱᛷ());
        ((TextView) r2.ᲇᲈᛱᛵ).setText("UID: " + r1.ᛷᲈᛸᲀ());
        ((TextView) r2.ᛲᛴᲁᛷ).setText(r1.ᲀᛵᛵᲁ().ᛴᛱᛲᛵ);
        ᛷᛷᛶᛶ r3 = ᛵᛷᛳᛵ.ᛶᛴᛵᲁ;
        ᲀᛷᛶᛳ r4 = ᛵᛷᛳᛵ.ᲇᛸᛵᛶ(r1.ᲇᛸᛵᛶ());
        TextView textView2 = (TextView) r2.ᛸᛳᛱᛷ;
        if (r4 == null || (str = r4.ᲁᲈᛳᛸ()) == null) {
            str = "未知";
        }
        textView2.setText("分组: ".concat(str));
        long j = r1.ᲈᛵᲇᛶ();
        ((TextView) r2.ᛲᛲᛸᲈ).setText("添加: ".concat(new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(new Date(j))));
        if (r1.ᛲᛲᛸᲈ() > 0) {
            long j2 = r1.ᛲᛲᛸᲈ();
            long jCurrentTimeMillis = System.currentTimeMillis() - j2;
            if (jCurrentTimeMillis < 60000) {
                str2 = "刚刚";
            } else if (jCurrentTimeMillis < 3600000) {
                str2 = (jCurrentTimeMillis / 60000) + "分钟前";
            } else if (jCurrentTimeMillis < 86400000) {
                str2 = (jCurrentTimeMillis / 3600000) + "小时前";
            } else if (jCurrentTimeMillis < 604800000) {
                str2 = (jCurrentTimeMillis / 86400000) + "天前";
            } else {
                str2 = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r7), Locale.getDefault()).format(new Date(j2));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
            }
        } else {
            str2 = "从未";
        }
        ((TextView) r2.ᲀᛵᛵᲁ).setText("最后续火: ".concat(str2));
        ((TextView) r2.ᲁᲈᲁᛶ).setText("🔥 " + r1.ᛸᛲᛵᲁ() + (char) 22825);
        try {
            ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(r0.ᛶᛴᛵᲁ.getContext()).ᲇᛲᛲᛳ(r1.ᲇᛲᛲᛳ()).ᲈᛵᲇᛶ()).ᛷᲈᛸᲀ()).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ)).ᛴᛱᛲᛵ()).ᛳᲈᲁᛲ(imageView);
        } catch (Exception unused) {
            imageView.setImageResource(1711800662);
        }
        ((ImageView) r2.ᛶᛲᲁᲀ).setOnClickListener(new ᛲᛲᛸᲈ(r0, r1, (byte) 15));
    }

    public ᛳᛴᛶᛲ(ᛷᛲᲈᛸ r3) {
        super(new ᛱᲇᲁᛳ((byte) 2));
        this.ᲇᛲᛲᛳ = r3;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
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
                                            return new ᲁᛲᲁᛲ(new ᛶᛸᲁᛳ((CustomCardView) viewInflate, imageView, imageView2, textView, textView2, textView3, textView4, textView5, textView6, textView7), this.ᲇᛲᛲᛳ);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }
}
