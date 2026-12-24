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

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛱᛱ {
    public static final Map ᛶᛴᛵᲁ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626202481528832L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626232546299904L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626249726169088L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626279790940160L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626314150678528L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626344215449600L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626378575187968L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626408639959040L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626442999697408L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626473064468480L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626507424206848L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626537488977920L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626571848716288L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626601913487360L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626636273225728L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626666337996800L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626700697735168L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626730762506240L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626765122244608L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626795187015680L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626829546754048L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626859611525120L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626893971263488L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626924036034560L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626958395772928L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-626988460544000L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627022820282368L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627052885053440L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627087244791808L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627117309562880L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627151669301248L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627181734072320L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627216093810688L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627246158581760L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627280518320128L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627310583091200L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627344942829568L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627375007600640L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627409367339008L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627439432110080L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627473791848448L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627503856619520L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627538216357888L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627568281128960L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627602640867328L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627632705638400L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627667065376768L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627697130147840L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627714310017024L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627744374788096L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627765849624576L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627795914395648L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627817389232128L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627847454003200L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627868928839680L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627898993610752L)), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627920468447232L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-627950533218304L)));

    public static String ᛲᛲᛸᲈ(Video video) {
        if (video != null) {
            ᛴᲁᲀᛱ r1 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625442272317440L);
            r1.getClass();
            Object obj = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(video, str), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625485221990400L));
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
                ᛴᲁᲀᛱ r1 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625322013233152L);
                r1.getClass();
                Object obj2 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, str);
                if (obj2 != null) {
                    return ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj2, (String) ᲇᛸᛵᛶ().ᲁᲈᲁᛶ), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625347783036928L));
                }
            } catch (Exception e) {
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625364962906112L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e);
                return null;
            }
        }
        return null;
    }

    public static Object ᛶᛴᛵᲁ(Aweme aweme, ᛸᛶᛶᛳ r6) {
        String str;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624029228077056L);
        ᛴᲁᲀᛱ r0 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        String[] strArr = {ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624054997880832L)};
        r0.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-882470295179264L);
        byte b = 0;
        String str2 = ᛴᲁᲀᛱ.ᛸᛳᛶᲁ(aweme, strArr[0]);
        ᛲᛲᛷ r2 = null;
        if (str2 == null) {
            str2 = null;
        }
        if (str2 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) && !str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624085062651904L)) && (str = (String) ᛳᛱᛷᲁ.ᲈᛵᲇᛶ.get(str2)) != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            return str;
        }
        String str3 = aweme.city;
        if (str3 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3) || str3.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624097947553792L))) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624106537488384L);
        }
        String str4 = (String) ᛶᛴᛵᲁ.get(str3);
        if (str4 != null) {
            return str4;
        }
        String string = ((MMKV) ᲈᛶᲇᛷ.ᛶᛴᛵᲁ.getValue()).getString(str3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624110832455680L));
        if (string != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
            return string;
        }
        ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛶᛵᛱᛶ(str3, str3, r2, b), r6);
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
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624819502059520L);
        if (z) {
            AlertDialog.Builder builder2 = new AlertDialog.Builder(context);
            builder2.setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624853861797888L));
            builder2.setMessage(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624883926568960L));
            builder2.setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624935466176512L), new ᛲᛵᛵᛶ(context, aweme3, comment3, user2));
            builder2.setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624948351078400L), new ᛵᛱᲀ());
            builder2.setOnDismissListener(new ᲁᲈᛶᛸ(r2, (byte) 2));
            builder2.show();
            return;
        }
        AlertDialog.Builder builder3 = new AlertDialog.Builder(context, 1712259276);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062646, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(1711867211);
        if (aweme3 != null) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624961235980288L);
        } else if (comment3 != null) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624982710816768L);
        } else {
            str = user2 != null ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625004185653248L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625025660489728L);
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
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625038545391616L);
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
                textView4.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625090084999168L));
                textView4.setTextColor(context.getColor(1711669273));
            } else {
                textView4.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625124444737536L) + iIntValue + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625145919574016L) + iIntValue2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625175984345088L) + iIntValue3 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625206049116160L) + iIntValue4 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625236113887232L));
                textView4.setTextColor(context.getColor(1711669509));
            }
            CharSequence charSequence3 = (CharSequence) r7.ᛴᛱᛲᛵ;
            if (charSequence3 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(charSequence3)) {
                try {
                    ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(context).ᲈᛵᲇᛶ(context).ᲇᛲᛲᛳ((String) r7.ᛴᛱᛲᛵ).ᲈᛵᲇᛶ()).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ)).ᛳᲈᲁᛲ(imageView);
                } catch (Exception e2) {
                    String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625253293756416L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str9, e2);
                }
            }
            if (iIntValue > 0) {
                try {
                    LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(1711866621);
                    LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(1711866622);
                    String str10 = (String) r13.ᛴᛱᛲᛵ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332350939566080L);
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str10)) {
                        collection = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                        b = 0;
                    } else {
                        b = 0;
                        collection = (List) ᲀᛷᛷᛱ.ᛶᲈᛸ(r6, new ᛵᛸᛶᛲ(r5, str10, null, b));
                    }
                    if (collection.isEmpty()) {
                        linearLayout2.setVisibility(8);
                    } else {
                        linearLayout2.setVisibility(b);
                        linearLayout3.removeAllViews();
                        for (String str11 : collection) {
                            View viewInflate2 = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062599, (ViewGroup) linearLayout3, false);
                            TextView textView5 = (TextView) viewInflate2.findViewById(1711867168);
                            textView5.setText(str11);
                            Spinner spinner3 = spinner2;
                            ArrayList arrayList3 = arrayList2;
                            textView5.setOnClickListener(new ᲈᛶᛱᛳ((Object) arrayList3, (Object) str11, (Object) spinner3, (byte) 5));
                            linearLayout3.addView(viewInflate2);
                            spinner2 = spinner3;
                            arrayList2 = arrayList3;
                        }
                    }
                } catch (Exception e3) {
                    String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625283358527488L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str12, e3);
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

    public static String ᛸᛲᛵᲁ(Aweme aweme) {
        UrlModel urlModel;
        List list;
        Object next;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622560349261824L);
        Music music = aweme.music;
        if (music != null && (urlModel = music.playUrl) != null && (list = urlModel.urlList) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str = (String) next;
                if (str != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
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

    public static List ᛸᛳᛱᛷ(Video video) {
        if (video == null) {
            return null;
        }
        ᛴᲁᲀᛱ r0 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625523876696064L);
        r0.getClass();
        Object obj = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(video, str), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-625566826369024L));
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    public static void ᲀᛵᛵᲁ(String str, String str2, List list, Activity activity) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624128012324864L);
        ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624140897226752L) + str + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624209616703488L) + str2 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624243976441856L) + list + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624278336180224L) + activity);
        Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624334170755072L), null, 3);
        if (cls == null) {
            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624548919119872L));
            return;
        }
        if (activity == null && (activity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) cls);
        intent.putExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624677768138752L), str);
        if (str2 != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) && !str2.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624690653040640L))) {
            intent.putExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624703537942528L), str2);
            intent.putExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624720717811712L), 1);
        }
        if (list != null && !list.isEmpty()) {
            intent.putExtra(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624793732255744L), ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624810912124928L), null, null, null, 62));
        }
        activity.startActivity(intent);
    }

    public static String ᲁᲈᲁᛶ(Aweme aweme) {
        if (aweme != null) {
            try {
                ᛴᲁᲀᛱ r1 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623311968538624L);
                r1.getClass();
                Object obj = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(aweme, str);
                if (obj != null) {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    String str2 = (String) ᛷᛸᛵᛴ.ᛵᛸᛷᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[159]);
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623337738342400L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623350623244288L))) {
                        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623363508146176L) + ᛴᛱᛲᛵ(aweme) + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623582551478272L);
                    }
                    Object obj2 = ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj, (String) ᲇᛸᛵᛶ().ᲁᲈᲁᛶ), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623917558927360L));
                    List list = obj2 instanceof List ? (List) obj2 : null;
                    if (list != null && !list.isEmpty()) {
                        Object obj3 = list.get(0);
                        if (obj3 instanceof String) {
                            return (String) obj3;
                        }
                    }
                }
            } catch (Exception e) {
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623951918665728L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
                return null;
            }
        }
        return null;
    }

    public static String ᲇᛲᛲᛳ(Object obj) {
        String string;
        return (obj == null || (string = obj.toString()) == null) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622646248607744L) : string;
    }

    public static ᛵᲈᛲᛷ ᲇᛸᛵᛶ() {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str = (String) ᛷᛸᛵᛴ.ᛵᛸᛷᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[159]);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622654838542336L))) {
            return new ᛵᲈᛲᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622676313378816L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622736442920960L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622792277495808L));
        }
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622852407037952L)) ? new ᛵᲈᛲᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622873881874432L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622934011416576L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622989845991424L)) : new ᛵᲈᛲᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623054270500864L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623097220173824L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-623135874879488L));
    }

    public static String ᲈᛵᲇᛶ(Aweme aweme, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622367075733504L);
        Date date = new Date(aweme.createTime * 1000);
        if (str == null) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622392845537280L);
        }
        String str2 = new SimpleDateFormat(str).format(date);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-622478744883200L);
        return str2;
    }
}
