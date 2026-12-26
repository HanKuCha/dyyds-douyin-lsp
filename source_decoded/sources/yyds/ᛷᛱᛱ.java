package yyds;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.tencent.mmkv.MMKV;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛱᛱ {
    public static final Map ᛶᛴᛵᲁ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ("710000", "台湾省"), new ᲇᲀᛶᛲ("710100", "台湾省-台北市"), new ᲇᲀᛶᛲ("710200", "台湾省-高雄市"), new ᲇᲀᛶᛲ("710300", "台湾省-台南市"), new ᲇᲀᛶᛲ("710400", "台湾省-台中市"), new ᲇᲀᛶᛲ("710500", "台湾省-金门县"), new ᲇᲀᛶᛲ("710600", "台湾省-南投县"), new ᲇᲀᛶᛲ("710700", "台湾省-基隆市"), new ᲇᲀᛶᛲ("710800", "台湾省-新竹市"), new ᲇᲀᛶᛲ("710900", "台湾省-嘉义市"), new ᲇᲀᛶᛲ("711100", "台湾省-新北市"), new ᲇᲀᛶᛲ("711200", "台湾省-宜兰县"), new ᲇᲀᛶᛲ("711300", "台湾省-新竹县"), new ᲇᲀᛶᛲ("711400", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627052885053440L)), new ᲇᲀᛶᛲ("711500", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627117309562880L)), new ᲇᲀᛶᛲ("711700", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627181734072320L)), new ᲇᲀᛶᛲ("711900", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627246158581760L)), new ᲇᲀᛶᛲ("712100", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627310583091200L)), new ᲇᲀᛶᛲ("712400", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627375007600640L)), new ᲇᲀᛶᛲ("712500", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627439432110080L)), new ᲇᲀᛶᛲ("712600", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627503856619520L)), new ᲇᲀᛶᛲ("712700", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627568281128960L)), new ᲇᲀᛶᛲ("810000", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627632705638400L)), new ᲇᲀᛶᛲ("810100", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627697130147840L)), new ᲇᲀᛶᛲ("810200", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627744374788096L)), new ᲇᲀᛶᛲ("810300", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627795914395648L)), new ᲇᲀᛶᛲ("820100", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627847454003200L)), new ᲇᲀᛶᛲ("820200", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627898993610752L)), new ᲇᲀᛶᛲ("820000", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627950533218304L)));

    public static String ᛲᛲᛸᲈ(Video video) {
        if (video != null) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            Object obj = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(video, "play_addr"), "url_list");
            List list = obj instanceof List ? (List) obj : null;
            Object obj2 = list != null ? ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list) : null;
            if (obj2 instanceof String) {
                return (String) obj2;
            }
        }
        return null;
    }

    public static String ᛴᛱᛲᛵ(Object obj) {
        if (obj != null) {
            try {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                Object obj2 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, "video");
                if (obj2 != null) {
                    return ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj2, (String) ᲇᛸᛵᛶ().ᲁᲈᲁᛶ), "uri");
                }
            } catch (Exception e) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("getVideoUrl error", e);
                return null;
            }
        }
        return null;
    }

    public static void ᛷᲈᛸᲀ(Context context, Aweme aweme, Comment comment, boolean z, User user, ᛱᛴᛴᛵ r33, int i) {
        String str;
        String str2;
        ᛱᛴᛴᛵ r34;
        Aweme aweme2;
        Comment comment2;
        AlertDialog.Builder builder;
        ᛶᲀᛳᛲ r35;
        EditText editText;
        CharSequence charSequence;
        byte b;
        Collection<String> collection;
        String str3;
        String str4;
        String str5;
        int iIndexOf;
        Aweme aweme3 = (i & 2) != 0 ? null : aweme;
        Comment comment3 = (i & 4) != 0 ? null : comment;
        User user2 = (i & 16) != 0 ? null : user;
        ᛱᛴᛴᛵ r2 = (i & 32) != 0 ? null : r33;
        if (z) {
            AlertDialog.Builder builder2 = new AlertDialog.Builder(context);
            builder2.setTitle("确认取消插眼");
            builder2.setMessage("确定要取消这个插眼吗？");
            builder2.setPositiveButton("确定", new ᛲᛵᛵᛶ(context, aweme3, comment3, user2));
            builder2.setNegativeButton("取消", new ᛵᛱᲀ());
            builder2.setOnDismissListener(new ᲁᲈᛶᛸ(r2, (byte) 2));
            builder2.show();
            return;
        }
        AlertDialog.Builder builder3 = new AlertDialog.Builder(context, 1712259276);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062646, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(1711867211);
        if (aweme3 != null) {
            str = "视频插眼";
        } else if (comment3 != null) {
            str = "评论插眼";
        } else {
            str = user2 != null ? "主页插眼" : "插眼";
        }
        textView.setText(str);
        Spinner spinner = (Spinner) viewInflate.findViewById(1711867028);
        ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
        ArrayList arrayList = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, 1712062640, arrayList);
        arrayAdapter.setDropDownViewResource(1712062639);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        String str6 = ᲈᛶᛸᛱ.ᲇᛲᛲᛳ(context);
        ᛶᲀᛳᛲ r12 = new ᛶᲀᛳᛲ();
        if (str6 == null) {
            str2 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(arrayList);
            if (str2 == null) {
                str2 = "默认";
            }
        } else {
            str2 = str6;
        }
        r12.ᛴᛱᛲᛵ = str2;
        if (str6 != null && (iIndexOf = arrayList.indexOf(str6)) >= 0) {
            spinner.setSelection(iIndexOf);
        }
        spinner.setOnItemSelectedListener(new ᲈᛳᲀᲀ(r12, arrayList, (byte) 0));
        TextView textView2 = (TextView) viewInflate.findViewById(1711866075);
        byte b2 = 4;
        if (textView2 != null) {
            textView2.setOnClickListener(new ᲈᛶᛱᛳ(context, spinner, r12, b2));
        }
        EditText editText2 = (EditText) viewInflate.findViewById(1711866378);
        ᛶᲀᛳᛲ r14 = new ᛶᲀᛳᛲ();
        ᛶᲀᛳᛲ r7 = new ᛶᲀᛳᛲ();
        ᛶᲀᛳᛲ r13 = new ᛶᲀᛳᛲ();
        try {
            if (aweme3 != null) {
                User user3 = aweme3.author;
                if (user3 != null) {
                    r14.ᛴᛱᛲᛵ = user3.nickname;
                    r13.ᛴᛱᛲᛵ = user3.uid;
                    UrlModel urlModel = user3.avatarThumb;
                    if (urlModel != null) {
                        List list = urlModel.urlList;
                        if (list != null) {
                            ᲇᲈᲀᛸ r1 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                            str5 = ᲇᲈᲀᛸ.ᛸᛲᛵᲁ(list);
                        } else {
                            str5 = null;
                        }
                        r7.ᛴᛱᛲᛵ = str5;
                    }
                }
            } else if (comment3 != null) {
                User user4 = comment3.user;
                if (user4 != null) {
                    r14.ᛴᛱᛲᛵ = user4.nickname;
                    r13.ᛴᛱᛲᛵ = user4.uid;
                    UrlModel urlModel2 = user4.avatarThumb;
                    if (urlModel2 != null) {
                        List list2 = urlModel2.urlList;
                        if (list2 != null) {
                            ᲇᲈᲀᛸ r3 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                            str4 = ᲇᲈᲀᛸ.ᛸᛲᛵᲁ(list2);
                        } else {
                            str4 = null;
                        }
                        r7.ᛴᛱᛲᛵ = str4;
                    }
                }
            } else if (user2 != null) {
                r14.ᛴᛱᛲᛵ = user2.nickname;
                r13.ᛴᛱᛲᛵ = user2.uid;
                UrlModel urlModel3 = user2.avatarThumb;
                if (urlModel3 != null) {
                    List list3 = urlModel3.urlList;
                    if (list3 != null) {
                        ᲇᲈᲀᛸ r4 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                        str3 = ᲇᲈᲀᛸ.ᛸᛲᛵᲁ(list3);
                    } else {
                        str3 = null;
                    }
                    r7.ᛴᛱᛲᛵ = str3;
                }
            }
        } catch (Exception e) {
            String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625051430293504L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, e);
        }
        CharSequence charSequence2 = (CharSequence) r13.ᛴᛱᛲᛵ;
        if (charSequence2 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(charSequence2) || (charSequence = (CharSequence) r14.ᛴᛱᛲᛵ) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(charSequence)) {
            r34 = r2;
            aweme2 = aweme3;
            comment2 = comment3;
            user2 = user2;
            builder = builder3;
            r35 = r12;
            editText = editText2;
        } else {
            ᛸᛴᲇ r5 = ᛸᛴᲇ.ᲈᛶᛱᛳ.ᲇᛸᛵᛶ(context);
            String str8 = (String) r13.ᛴᛱᛲᛵ;
            aweme2 = aweme3;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332307989893120L);
            boolean z2 = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str8);
            comment2 = comment3;
            ᛲᛲᲈᛶ r6 = ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
            List list4 = z2 ? ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(0, 0, 0, 0) : (List) ᲀᛷᛷᛱ.ᛶᲈᛸ(r6, new ᲀᛵᛳᲈ(r5, str8, null));
            int iIntValue = ((Number) list4.get(0)).intValue();
            int iIntValue2 = ((Number) list4.get(1)).intValue();
            r35 = r12;
            int iIntValue3 = ((Number) list4.get(2)).intValue();
            editText = editText2;
            int iIntValue4 = ((Number) list4.get(3)).intValue();
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(1711867362);
            r34 = r2;
            TextView textView3 = (TextView) viewInflate.findViewById(1711867206);
            builder = builder3;
            TextView textView4 = (TextView) viewInflate.findViewById(1711867208);
            Spinner spinner2 = spinner;
            ImageView imageView = (ImageView) viewInflate.findViewById(1711866564);
            ArrayList arrayList2 = arrayList;
            linearLayout.setVisibility(0);
            textView3.setText((CharSequence) r14.ᛴᛱᛲᛵ);
            if (iIntValue == 0) {
                textView4.setText("首次插眼此用户");
                textView4.setTextColor(context.getColor(1711669273));
            } else {
                textView4.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625124444737536L) + iIntValue + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625145919574016L) + iIntValue2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625175984345088L) + iIntValue3 + " 条，主页 " + iIntValue4 + " 条）");
                textView4.setTextColor(context.getColor(1711669509));
            }
            CharSequence charSequence3 = (CharSequence) r7.ᛴᛱᛲᛵ;
            if (charSequence3 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(charSequence3)) {
                try {
                    ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(context).ᲈᛵᲇᛶ(context).ᲇᛲᛲᛳ((String) r7.ᛴᛱᛲᛵ).ᲈᛵᲇᛶ()).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ)).ᛳᲈᲁᛲ(imageView);
                } catch (Exception e2) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("加载头像失败", e2);
                }
            }
            if (iIntValue > 0) {
                try {
                    LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(1711866621);
                    LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(1711866622);
                    String str9 = (String) r13.ᛴᛱᛲᛵ;
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str9)) {
                        collection = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                        b = 0;
                    } else {
                        b = 0;
                        collection = (List) ᲀᛷᛷᛱ.ᛶᲈᛸ(r6, new ᛵᛸᛶᛲ(r5, str9, null, b));
                    }
                    if (collection.isEmpty()) {
                        linearLayout2.setVisibility(8);
                    } else {
                        linearLayout2.setVisibility(b);
                        linearLayout3.removeAllViews();
                        for (String str10 : collection) {
                            View viewInflate2 = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062599, (ViewGroup) linearLayout3, false);
                            TextView textView5 = (TextView) viewInflate2.findViewById(1711867168);
                            textView5.setText(str10);
                            Spinner spinner3 = spinner2;
                            ArrayList arrayList3 = arrayList2;
                            textView5.setOnClickListener(new ᲈᛶᛱᛳ((Object) arrayList3, (Object) str10, (Object) spinner3, (byte) 5));
                            linearLayout3.addView(viewInflate2);
                            spinner2 = spinner3;
                            arrayList2 = arrayList3;
                        }
                    }
                } catch (Exception e3) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("显示历史分类失败", e3);
                }
            }
        }
        AlertDialog.Builder builder4 = builder;
        builder4.setView(viewInflate);
        final AlertDialog alertDialogShow = builder4.show();
        Window window = alertDialogShow.getWindow();
        if (window != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(window, alertDialogShow);
        }
        final ᛱᛴᛴᛵ r8 = r34;
        final byte b3 = 0;
        alertDialogShow.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: yyds.ᲈᛱᛶᛳ
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b4 = b3;
                Object obj = r8;
                Object obj2 = alertDialogShow;
                switch (b4) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        AlertDialog alertDialog = (AlertDialog) obj2;
                        ᛷᛲᲁᛶ r0 = (ᛷᛲᲁᛶ) obj;
                        Window window2 = alertDialog.getWindow();
                        if (window2 != null) {
                            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                            ᛲᛲᛸᛴ.ᲁᛵᲀᛵ(window2, alertDialog);
                        }
                        if (r0 != null) {
                            r0.ᲈᛵᲇᛶ();
                        }
                        break;
                    case 1:
                        ((ᲇᲇᛱᛱ) obj2).ᛴᛱᛲᛵ = true;
                        ᛵᛳᛵᛶ r9 = (ᛵᛳᛵᛶ) ((ᛶᲀᛳᛲ) obj).ᛴᛱᛲᛵ;
                        if (r9 != null) {
                            r9.ᲇᛲᛲᛳ(null);
                        }
                        break;
                    default:
                        ᛴᛲᛴᛳ r10 = (ᛴᛲᛴᛳ) obj;
                        if (!((ᲇᲇᛱᛱ) obj2).ᛴᛱᛲᛵ) {
                            r10.ᲈᛵᲇᛶ();
                        }
                        break;
                }
            }
        });
        Window window2 = alertDialogShow.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.color.transparent);
        }
        ((ImageView) viewInflate.findViewById(1711866556)).setOnClickListener(new ᲈᲁᲀᛶ(alertDialogShow, (byte) 3));
        ((TextView) viewInflate.findViewById(1711866089)).setOnClickListener(new ᲈᲁᲀᛶ(alertDialogShow, (byte) 4));
        ((TextView) viewInflate.findViewById(1711866090)).setOnClickListener(new ᛱᛸᲁᛷ(r35, editText, aweme2, comment2, user2, context, r14, r7, r13, alertDialogShow));
    }

    public static List ᛸᛳᛱᛷ(Video video) {
        if (video == null) {
            return null;
        }
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        Object obj = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(video, "play_addr"), "url_list");
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    public static String ᲁᲈᲁᛶ(Aweme aweme) {
        if (aweme != null) {
            try {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                Object obj = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(aweme, "video");
                if (obj != null) {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    String str = (String) ᛷᛸᛵᛴ.ᛵᛸᛷᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[159]);
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "高清") || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "原画")) {
                        return "https://www.iesdouyin.com/aweme/v1/play/?video_id=" + ᛴᛱᛲᛵ(aweme) + "&ratio=default&line=0&is_play_url=1&watermark=0&source=PackSourceEnum_PUBLISH";
                    }
                    Object obj2 = ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, (String) ᲇᛸᛵᛶ().ᲁᲈᲁᛶ), "urlList");
                    List list = obj2 instanceof List ? (List) obj2 : null;
                    if (list != null && !list.isEmpty()) {
                        Object obj3 = list.get(0);
                        if (obj3 instanceof String) {
                            return (String) obj3;
                        }
                    }
                }
            } catch (Exception e) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("getVideoUrl error", e);
                return null;
            }
        }
        return null;
    }

    public static String ᲇᛲᛲᛳ(Object obj) {
        String string;
        return (obj == null || (string = obj.toString()) == null) ? "0" : string;
    }

    public static ᛵᲈᛲᛷ ᲇᛸᛵᛶ() {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str = (String) ᛷᛸᛵᛴ.ᛵᛸᛷᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[159]);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "H265")) {
            return new ᛵᲈᛲᛷ("_playAddrH265", "playAddrH265", "play_addr_265");
        }
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "H264") ? new ᛵᲈᛲᛷ("_h264PlayAddr", "h264PlayAddr", "play_addr_h264") : new ᛵᲈᛲᛷ("_playAddr", "playAddr", "play_addr");
    }

    public static Object ᛶᛴᛵᲁ(Aweme aweme, ᛸᛶᛶᛳ r6) {
        String str;
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        byte b = 0;
        String str2 = ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(aweme, new String[]{"region"}[0]);
        ᛲᛲᛷ r2 = null;
        if (str2 == null) {
            str2 = null;
        }
        if (str2 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) && !str2.equals("CN") && (str = (String) ᛳᛱᛷᲁ.ᲈᛵᲇᛶ.get(str2)) != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            return str;
        }
        String str3 = aweme.city;
        if (str3 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3) && !str3.equals("0")) {
            String str4 = (String) ᛶᛴᛵᲁ.get(str3);
            if (str4 != null) {
                return str4;
            }
            String string = ((MMKV) ᲈᛶᲇᛷ.ᛶᛴᛵᲁ.getValue()).getString(str3, "");
            if (string != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
                return string;
            }
            ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛶᛵᛱᛶ(str3, str3, r2, b), r6);
        }
        return "";
    }

    public static String ᛸᛲᛵᲁ(Aweme aweme) {
        UrlModel urlModel;
        List list;
        Object next;
        Music music = aweme.music;
        if (music != null && (urlModel = music.playUrl) != null && (list = urlModel.urlList) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String str = (String) next;
                    if (str != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str2 = (String) next;
            if (str2 != null) {
                return ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString();
            }
        }
        return null;
    }

    public static void ᲀᛵᛵᲁ(String str, String str2, List list, Activity activity) {
        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ("linkVideo id = " + str + " cid = " + str2 + " ids = " + list + " activity = " + activity);
        Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ("com.ss.android.ugc.aweme.detail.ui.DetailActivity", null, 3);
        if (cls == null) {
            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ("linkVideo error clazz is null");
            return;
        }
        if (activity == null && (activity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) cls);
        intent.putExtra(Name.MARK, str);
        if (str2 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) && !str2.equals("-1")) {
            intent.putExtra("cid", str2);
            intent.putExtra("comment_list_tab", 1);
        }
        if (list != null && !list.isEmpty()) {
            intent.putExtra("ids", ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list, ",", null, null, null, 62));
        }
        activity.startActivity(intent);
    }

    public static String ᲈᛵᲇᛶ(Aweme aweme, String str) {
        Date date = new Date(aweme.createTime * 1000);
        if (str == null) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        return new SimpleDateFormat(str).format(date);
    }
}
