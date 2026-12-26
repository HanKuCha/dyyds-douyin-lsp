package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᛸᛳ extends ᛱᛶᛴᛷ {
    public final ᛶᛸᲁᛴ ᛲᛲᛸᲈ;
    public final ᛳᲈᲁᛲ ᛴᛱᛲᛵ;
    public boolean ᛷᲈᛸᲀ;
    public final ᛴᲁᛱᛳ ᛸᛲᛵᲁ;
    public final ArrayList ᛸᛳᛱᛷ = new ArrayList();
    public final SimpleDateFormat ᲀᛵᛵᲁ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    public final ᛱᲈᛲᲈ ᲁᲈᲁᛶ;
    public final ᲁᛵᲇᛳ ᲇᛲᛲᛳ;
    public final ᛳᲈᲁᛲ ᲇᛸᛵᛶ;
    public final Context ᲈᛵᲇᛶ;

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛸᛳᛱᛷ.size();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0292  */
    /* JADX WARN: Code duplicated, block: B:61:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x0213  */
    /* JADX WARN: Code duplicated, block: B:81:0x0219  */
    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r23, int i) {
        String str;
        String str2;
        String str3;
        ᛶᛲᛱ r3 = (ᛶᛲᛱ) r23;
        TextView textView = r3.ᛱᛸᛷᛸ;
        TextView textView2 = r3.ᛲᲀᛳᛶ;
        View view = r3.ᲇᲀᛴᛸ;
        View view2 = r3.ᲈᛶᛱᛳ;
        TextView textView3 = r3.ᛸᛴᲈᛳ;
        ImageView imageView = r3.ᛵᲇᛴᲇ;
        TextView textView4 = r3.ᲈᛴᛱᲇ;
        ArrayList arrayList = this.ᛸᛳᛱᛷ;
        final ᛲᲁᛶᛱ r11 = (ᛲᲁᛶᛱ) arrayList.get(i);
        String str4 = r11.ᛸᛳᛱᛷ;
        String str5 = r11.ᲇᛲᛲᛳ;
        String str6 = r11.ᲇᛸᛵᛶ;
        String str7 = r11.ᲀᛵᛵᲁ;
        String str8 = r11.ᛴᛱᛲᛵ;
        String str9 = r11.ᲁᲈᛳᛸ;
        if ((str4 == null || str4.length() == 0) && (str7 == null || str7.length() == 0)) {
            ᛶᲀᛱᛴ.ᛶᛴᛵᲁ.getClass();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723187138039808L);
            ᛶᲀᛱᛴ.ᲈᛵᲇᛶ(textView3);
            textView3.setTag(1711866356, null);
            view2.setVisibility(8);
        } else {
            view2.setVisibility(0);
            if (str4 == null || str4.length() == 0) {
                ᛶᲀᛱᛴ.ᛶᛴᛵᲁ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723187138039808L);
                ᛶᲀᛱᛴ.ᲈᛵᲇᛶ(textView3);
                textView3.setTag(1711866356, null);
                textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1407697550839808L));
            } else {
                ᛶᲀᛱᛴ.ᛶᛴᛵᲁ.getClass();
                ᛶᲀᛱᛴ.ᛲᛲᛸᲈ(textView3, str4);
            }
            if (str7 != null && str7.length() != 0) {
                try {
                    ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(imageView.getContext()).ᲇᛲᛲᛳ(str7).ᲈᛵᲇᛶ()).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ)).ᛳᲈᲁᛲ(imageView);
                } catch (Exception e) {
                    String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1407564406853632L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str10, e);
                }
            }
            String str11 = r11.ᛷᲈᛸᲀ;
            if (str11 == null || str11.length() == 0) {
                imageView.setClickable(false);
                imageView.setAlpha(0.6f);
                imageView.setOnClickListener(null);
            } else {
                imageView.setClickable(true);
                imageView.setAlpha(1.0f);
                final byte b = 0;
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᲀᲀᛷᲇ
                    public final /* synthetic */ ᛳᛲᛸᛳ ᛲᛲᛸᲈ;

                    {
                        this.ᛲᛲᛸᲈ = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        byte b2 = b;
                        ᛲᲁᛶᛱ r0 = r11;
                        ᛳᛲᛸᛳ r2 = this.ᛲᛲᛸᲈ;
                        switch (b2) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                try {
                                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r2.ᲈᛵᲇᛶ, r0.ᛷᲈᛸᲀ, "");
                                } catch (Exception e2) {
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开用户主页失败", e2);
                                    return;
                                }
                                break;
                            case 1:
                                r2.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r0);
                                break;
                            case 2:
                                r2.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(r0);
                                break;
                            case 3:
                                r2.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(r0);
                                break;
                            default:
                                r2.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r0);
                                break;
                        }
                    }
                });
            }
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str9, "user")) {
            str = "主页";
        } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str9, "video") || ((str9 == null || str9.length() == 0) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str6, "-1"))) {
            str = "视频";
        } else {
            str = (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str9, "comment") || ((str9 == null || str9.length() == 0) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str6, "-1"))) ? "评论" : "未知";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 659866) {
            if (iHashCode != 1132427) {
                if (iHashCode == 1144950 && str.equals("评论")) {
                    textView4.setText("评论");
                    textView4.setBackgroundResource(1711800513);
                } else {
                    textView4.setText("未知");
                    textView4.setBackgroundResource(1711800500);
                }
            } else if (str.equals("视频")) {
                textView4.setText("视频");
                textView4.setBackgroundResource(1711800515);
            } else {
                textView4.setText("未知");
                textView4.setBackgroundResource(1711800500);
            }
        } else if (str.equals("主页")) {
            textView4.setText("主页");
            textView4.setBackgroundResource(1711800514);
        } else {
            textView4.setText("未知");
            textView4.setBackgroundResource(1711800500);
        }
        ᛶᲀᛱᛴ r2 = ᛶᲀᛱᛴ.ᛶᛴᛵᲁ;
        TextView textView5 = r3.ᛶᛱᛳᛸ;
        String str12 = r11.ᲈᛵᲇᛶ;
        r2.getClass();
        ᛶᲀᛱᛴ.ᛲᛲᛸᲈ(textView5, str12);
        TextView textView6 = r3.ᲇᲈᛷᲈ;
        long j = r11.ᲁᲈᲁᛶ;
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = this.ᲀᛵᛵᲁ;
        textView6.setText(simpleDateFormat.format(date));
        int iHashCode2 = str.hashCode();
        if (iHashCode2 != 659866) {
            if (iHashCode2 != 1132427) {
                if (iHashCode2 == 1144950 && str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1407963838812160L))) {
                    if (str8.length() == 0) {
                        str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1408032558288896L);
                        str8 = str2;
                    }
                } else if (str8.length() == 0) {
                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1408054033125376L);
                    str8 = str2;
                }
            } else if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1407976723714048L))) {
                if (str8.length() == 0) {
                    str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1408011083452416L);
                    str8 = str2;
                }
            } else if (str8.length() == 0) {
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1408054033125376L);
                str8 = str2;
            }
        } else if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1407950953910272L))) {
            if (str8.length() == 0) {
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1407989608615936L);
                str8 = str2;
            }
        } else if (str8.length() == 0) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1408054033125376L);
            str8 = str2;
        }
        ᛶᲀᛱᛴ.ᛲᛲᛸᲈ(r3.ᛳᲈᲁᛲ, str8);
        if (str5.length() > 0) {
            view.setVisibility(0);
            ᛶᲀᛱᛴ.ᛲᛲᛸᲈ(textView2, str5);
        } else {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-723187138039808L);
            ᛶᲀᛱᛴ.ᲈᛵᲇᛶ(textView2);
            textView2.setTag(1711866356, null);
            view.setVisibility(8);
        }
        long j2 = r11.ᛲᛲᛸᲈ;
        if (j2 < 10000000000L) {
            j2 *= 1000;
        }
        int iHashCode3 = str.hashCode();
        if (iHashCode3 != 659866) {
            if (iHashCode3 != 1132427) {
                if (iHashCode3 == 1144950 && str.equals("评论")) {
                    str3 = "评论";
                } else {
                    str3 = "时间";
                }
            } else if (str.equals("视频")) {
                str3 = "视频";
            } else {
                str3 = "时间";
            }
        } else if (str.equals("主页")) {
            str3 = "插眼";
        } else {
            str3 = "时间";
        }
        TextView textView7 = r3.ᲁᛵᛵᛶ;
        StringBuilder sb = new StringBuilder(str3);
        sb.append(": ");
        String str13 = simpleDateFormat.format(new Date(j2));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
        sb.append(str13);
        textView7.setText(sb.toString());
        final byte b2 = 1;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᲀᲀᛷᲇ
            public final /* synthetic */ ᛳᛲᛸᛳ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b2;
                ᛲᲁᛶᛱ r0 = r11;
                ᛳᛲᛸᛳ r4 = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        try {
                            ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r4.ᲈᛵᲇᛶ, r0.ᛷᲈᛸᲀ, "");
                        } catch (Exception e2) {
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开用户主页失败", e2);
                            return;
                        }
                        break;
                    case 1:
                        r4.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r0);
                        break;
                    case 2:
                        r4.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(r0);
                        break;
                    case 3:
                        r4.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(r0);
                        break;
                    default:
                        r4.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r0);
                        break;
                }
            }
        });
        textView.setOnLongClickListener(new ᛷᛳᛸᛲ(this, r11, (byte) 6));
        final byte b3 = 2;
        r3.ᲇᛵᲀᛷ.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᲀᲀᛷᲇ
            public final /* synthetic */ ᛳᛲᛸᛳ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = b3;
                ᛲᲁᛶᛱ r0 = r11;
                ᛳᛲᛸᛳ r4 = this.ᛲᛲᛸᲈ;
                switch (b4) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        try {
                            ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r4.ᲈᛵᲇᛶ, r0.ᛷᲈᛸᲀ, "");
                        } catch (Exception e2) {
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开用户主页失败", e2);
                            return;
                        }
                        break;
                    case 1:
                        r4.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r0);
                        break;
                    case 2:
                        r4.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(r0);
                        break;
                    case 3:
                        r4.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(r0);
                        break;
                    default:
                        r4.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r0);
                        break;
                }
            }
        });
        final byte b4 = 3;
        r3.ᲀᲈᛳᲁ.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᲀᲀᛷᲇ
            public final /* synthetic */ ᛳᛲᛸᛳ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b5 = b4;
                ᛲᲁᛶᛱ r0 = r11;
                ᛳᛲᛸᛳ r4 = this.ᛲᛲᛸᲈ;
                switch (b5) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        try {
                            ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r4.ᲈᛵᲇᛶ, r0.ᛷᲈᛸᲀ, "");
                        } catch (Exception e2) {
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开用户主页失败", e2);
                            return;
                        }
                        break;
                    case 1:
                        r4.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r0);
                        break;
                    case 2:
                        r4.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(r0);
                        break;
                    case 3:
                        r4.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(r0);
                        break;
                    default:
                        r4.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r0);
                        break;
                }
            }
        });
        View view3 = r3.ᛶᲈᛸ;
        final byte b5 = 4;
        view3.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᲀᲀᛷᲇ
            public final /* synthetic */ ᛳᛲᛸᛳ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b6 = b5;
                ᛲᲁᛶᛱ r0 = r11;
                ᛳᛲᛸᛳ r4 = this.ᛲᛲᛸᲈ;
                switch (b6) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        try {
                            ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r4.ᲈᛵᲇᛶ, r0.ᛷᲈᛸᲀ, "");
                        } catch (Exception e2) {
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("打开用户主页失败", e2);
                            return;
                        }
                        break;
                    case 1:
                        r4.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r0);
                        break;
                    case 2:
                        r4.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(r0);
                        break;
                    case 3:
                        r4.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(r0);
                        break;
                    default:
                        r4.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r0);
                        break;
                }
            }
        });
        if (i < arrayList.size() - 5 || this.ᛷᲈᛸᲀ) {
            return;
        }
        this.ᛷᲈᛸᲀ = true;
        this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        return new ᛶᛲᛱ(ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ).inflate(1712062647, viewGroup, false));
    }

    public ᛳᛲᛸᛳ(Context context, ᲁᛵᲇᛳ r4, ᛴᲁᛱᛳ r5, ᛳᲈᲁᛲ r6, ᛳᲈᲁᛲ r7, ᛶᛸᲁᛴ r8, ᛱᲈᛲᲈ r9) {
        this.ᲈᛵᲇᛶ = context;
        this.ᲇᛲᛲᛳ = r4;
        this.ᛸᛲᛵᲁ = r5;
        this.ᲇᛸᛵᛶ = r6;
        this.ᛴᛱᛲᛵ = r7;
        this.ᛲᛲᛸᲈ = r8;
        this.ᲁᲈᲁᛶ = r9;
    }
}
