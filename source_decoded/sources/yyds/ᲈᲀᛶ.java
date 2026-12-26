package yyds;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᛶ extends ᲈᲇᛱᲀ {
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲈᲀᛶ(ᛷᛵᲇᛴ r1, Object obj, Object obj2, Object obj3, byte b) {
        super(r1);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = obj;
        this.ᲁᲈᛳᛸ = obj2;
        this.ᛶᛲᲁᲀ = obj3;
    }

    public static final void ᲀᛵᛵᲁ(EditText editText, TextView textView) {
        List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(editText.getText().toString(), new String[]{"\n"}, 6);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        textView.setText("已设置 " + arrayList2.size() + " 个关键词");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v13 */
    @Override // yyds.ᲈᲇᛱᲀ
    public final void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r33, View view, ᛷᛵᲇᛴ r35) {
        int i;
        ArrayList arrayList;
        byte b = this.ᲀᛵᛵᲁ;
        ᲇᛲᛲᛵ r2 = ᲇᛲᛲᛵ.ᲈᛵᲇᛶ;
        int i2 = 4;
        char c = 16;
        int i3 = 0;
        Object obj = this.ᛶᛲᲁᲀ;
        Object obj2 = this.ᲁᲈᛳᛸ;
        Object obj3 = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛴ r1 = (ᲈᲀᛴ) r35;
                EditText editText = r1.ᛸᛳᛱᛷ;
                TextView textView = r1.ᛲᛲᛸᲈ;
                r1.ᲁᲈᲁᛶ.setText((String) obj3);
                editText.setText(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ((Set) obj2, "\n", null, null, null, 62));
                ᲀᛵᛵᲁ(editText, textView);
                editText.addTextChangedListener(new ᛷᛲᛶᛳ((ᛶᲀᛳᛲ) obj, editText, textView));
                return;
            case 1:
                Comment comment = (Comment) obj3;
                Context context = (Context) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                int i4 = 0;
                for (Object obj4 : comment.imageList) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                        throw null;
                    }
                    CommentImageStruct commentImageStruct = (CommentImageStruct) obj4;
                    Integer numValueOf = comment.imageList.size() > 1 ? Integer.valueOf(i5) : null;
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    Object obj5 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(commentImageStruct, "origin_url"), "url_list");
                    List list = obj5 instanceof List ? (List) obj5 : null;
                    String str = list != null ? (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list) : null;
                    View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062499, (ViewGroup) linearLayout, false);
                    ImageView imageView = (ImageView) viewInflate.findViewById(1711866577);
                    Button button = (Button) viewInflate.findViewById(1711866141);
                    Button button2 = (Button) viewInflate.findViewById(1711866143);
                    ((Button) viewInflate.findViewById(1711866142)).setOnClickListener(new ᛷᲇᛱᲁ(context, str, comment, numValueOf));
                    ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(context).ᲈᛵᲇᛶ(context).ᲇᛲᛲᛳ(str).ᲇᛸᛵᛶ(r2)).ᛳᲈᲁᛲ(imageView);
                    linearLayout.addView(viewInflate);
                    Object obj6 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(commentImageStruct, "live_video");
                    Object obj7 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj6, "url_list");
                    List list2 = obj7 instanceof List ? (List) obj7 : null;
                    if (obj6 != null && list2 != null && !list2.isEmpty()) {
                        button.setVisibility(0);
                        button2.setVisibility(0);
                        String str2 = (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list2);
                        button.setOnClickListener(new ᲇᲈᛷᲈ((Object) context, (Object) str, (Object) str2, (Object) comment, (Object) numValueOf, (byte) 3));
                        button2.setOnClickListener(new ᛷᲇᛱᲁ(comment, numValueOf, context, str2));
                    }
                    i4 = i5;
                }
                return;
            case 2:
                ᛴᲁᲀᛱ r3 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                Context context2 = view.getContext();
                r3.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context2);
                Context context3 = (Context) obj3;
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context3);
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(1711866354);
                ArrayList arrayList2 = (ArrayList) obj2;
                Comment comment2 = (Comment) obj;
                int i6 = (int) (6.0f * context3.getResources().getDisplayMetrics().density);
                int i7 = -1;
                int i8 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(0, arrayList2.size() - 1, 4);
                if (i8 < 0) {
                    return;
                }
                int i9 = 0;
                while (true) {
                    LinearLayout linearLayout3 = new LinearLayout(context3);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i7, -2);
                    layoutParams.topMargin = i9 == 0 ? 0 : i6;
                    linearLayout3.setLayoutParams(layoutParams);
                    ?? r9 = 0;
                    linearLayout3.setOrientation(0);
                    int i10 = 0;
                    while (i10 < i2) {
                        int i11 = i9 + i10;
                        if (i11 < arrayList2.size()) {
                            ᲁᛸᲀᲈ r14 = (ᲁᛸᲀᲈ) arrayList2.get(i11);
                            View viewInflate2 = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context3).inflate(1712062504, linearLayout3, (boolean) r9);
                            i = i6;
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(r9, -2, 1.0f);
                            layoutParams2.leftMargin = i10 == 0 ? 0 : i;
                            viewInflate2.setLayoutParams(layoutParams2);
                            try {
                                ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(context3).ᲈᛵᲇᛶ(context3).ᲇᛲᛲᛳ(r14.ᲈᛵᲇᛶ).ᲇᛸᛵᛶ(r2)).ᛳᲈᲁᛲ((ImageView) viewInflate2.findViewById(1711866355));
                            } catch (Exception e) {
                                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-131512443342848L) + e.getMessage();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (str3.length() != 0) {
                                    int length = str3.length();
                                    int i12 = 0;
                                    while (i12 < length) {
                                        int i13 = i12 + 2000;
                                        if (i13 > length) {
                                            i13 = length;
                                        }
                                        String strSubstring = str3.substring(i12, i13);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                        i12 = i13;
                                    }
                                }
                            }
                            arrayList = arrayList2;
                            ((TextView) viewInflate2.findViewById(1711866895)).setOnClickListener(new ᛱᲁᛲᛵ(context3, r14, comment2, arrayList, i11));
                            linearLayout3.addView(viewInflate2);
                        } else {
                            i = i6;
                            arrayList = arrayList2;
                            View view2 = new View(context3);
                            view2.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
                            linearLayout3.addView(view2);
                        }
                        i10++;
                        arrayList2 = arrayList;
                        i6 = i;
                        i2 = 4;
                        r9 = 0;
                        break;
                    }
                    int i14 = i6;
                    ArrayList arrayList3 = arrayList2;
                    linearLayout2.addView(linearLayout3);
                    if (i9 == i8) {
                        return;
                    }
                    i9 += 4;
                    arrayList2 = arrayList3;
                    i6 = i14;
                    i2 = 4;
                    i7 = -1;
                }
                break;
            case 3:
                ᛱᛷᲇᛸ r4 = (ᛱᛷᲇᛸ) r33;
                ᲀᛴᛵᲈ r5 = (ᲀᛴᛵᲈ) r35;
                ᛶᛲᛴᲁ r6 = ᛶᛲᛴᲁ.ᛶᛴᛵᲁ;
                Context context4 = (Context) obj3;
                EditText editText2 = r5.ᛶᛲᲁᲀ;
                TextView textView2 = r5.ᛷᲈᛸᲀ;
                TextView textView3 = r5.ᲀᛵᛵᲁ;
                TextView textView4 = r5.ᛸᛳᛱᛷ;
                TextView textView5 = r5.ᲁᲈᛳᛸ;
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj2;
                ᛸᲀᛱᛶ r15 = (ᛸᲀᛱᛶ) linkedHashMap.get("digg");
                if (r15 == null) {
                    r15 = new ᛸᲀᛱᛶ();
                }
                r6.getClass();
                ᲇᲀᛶᛲ r7 = new ᲇᲀᛶᛲ("digg", ᛶᛲᛴᲁ.ᛶᛴᛵᲁ(context4, editText2, textView2, textView3, textView4, textView5, r15));
                Context context5 = (Context) obj3;
                EditText editText3 = r5.ᲁᛵᛵᛶ;
                TextView textView6 = r5.ᛳᲈᲁᛲ;
                TextView textView7 = r5.ᲇᲈᛷᲈ;
                TextView textView8 = r5.ᛶᛱᛳᛸ;
                TextView textView9 = r5.ᛲᲀᛳᛶ;
                ᛸᲀᛱᛶ r16 = (ᛸᲀᛱᛶ) linkedHashMap.get("mutual");
                if (r16 == null) {
                    r16 = new ᛸᲀᛱᛶ();
                }
                ᲇᲀᛶᛲ r8 = new ᲇᲀᛶᛲ("mutual", ᛶᛲᛴᲁ.ᛶᛴᛵᲁ(context5, editText3, textView6, textView7, textView8, textView9, r16));
                Context context6 = (Context) obj3;
                EditText editText4 = r5.ᲈᛴᛱᲇ;
                TextView textView10 = r5.ᛵᲇᛴᲇ;
                TextView textView11 = r5.ᲈᛶᛱᛳ;
                TextView textView12 = r5.ᲁᛵᲀᛵ;
                TextView textView13 = r5.ᛸᛴᲈᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83254190804992L);
                ᛸᲀᛱᛶ r17 = (ᛸᲀᛱᛶ) linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83314320347136L));
                if (r17 == null) {
                    r17 = new ᛸᲀᛱᛶ();
                }
                ᲇᲀᛶᛲ r10 = new ᲇᲀᛶᛲ("following", ᛶᛲᛴᲁ.ᛶᛴᛵᲁ(context6, editText4, textView10, textView11, textView12, textView13, r17));
                Context context7 = (Context) obj3;
                EditText editText5 = r5.ᛸᛳᛶᲁ;
                TextView textView14 = r5.ᲇᲈᛱᛵ;
                TextView textView15 = r5.ᛲᛴᲁᛷ;
                TextView textView16 = r5.ᲁᛱᲇᛳ;
                TextView textView17 = r5.ᛵᛷᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83580608319488L);
                ᛸᲀᛱᛶ r11 = (ᛸᲀᛱᛶ) linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83619263025152L));
                if (r11 == null) {
                    r11 = new ᛸᲀᛱᛶ();
                }
                ᲇᲀᛶᛲ[] r0 = {r7, r8, r10, new ᲇᲀᛶᛲ("fans", ᛶᛲᛴᲁ.ᛶᛴᛵᲁ(context7, editText5, textView14, textView15, textView16, textView17, r11))};
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(4));
                ᛲᲈᛴᛵ.ᛸᛳᛶᲁ(linkedHashMap2, r0);
                r5.ᛲᛲᛸᲈ.setOnClickListener(new ᲀᲈᛳᲀ(r4, (byte) 1));
                r5.ᲁᲈᲁᛶ.setOnClickListener(new ᲈᛶᛱᛳ(obj, (Object) r4, (Object) linkedHashMap2, (byte) c));
                return;
            case 4:
                Context context8 = (Context) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                frameLayout.animate().alpha(0.0f).setDuration(200L).withEndAction(new ᲈᲈᲁᲀ(frameLayout, context8, (byte) 19)).start();
                TextView textView18 = (TextView) obj;
                textView18.setOnClickListener(new ᲈᛶᛱᛳ((Object) context8, (Object) textView18, (Object) frameLayout, (byte) 18));
                return;
            default:
                final ᛱᛷᲇᛸ r25 = (ᛱᛷᲇᛸ) r33;
                ᛱᲀᲀᲇ r18 = (ᛱᲀᲀᲇ) r35;
                Context context9 = (Context) obj3;
                final Aweme aweme = (Aweme) obj2;
                final ᲀᛳᛱᲈ r12 = (ᲀᛳᛱᲈ) obj;
                ᛶᲁᛵᛱ r13 = ᛶᲁᛵᛱ.ᲁᲈᲁᛶ;
                ᲇᲀᛶᛲ r19 = new ᲇᲀᛶᛲ(r13, r18.ᛲᛲᛸᲈ);
                ᲇᲀᛶᛲ r110 = new ᲇᲀᛶᛲ(ᛶᲁᛵᛱ.ᛸᛳᛱᛷ, r18.ᲁᲈᲁᛶ);
                ᛶᲁᛵᛱ r20 = ᛶᲁᛵᛱ.ᲀᛵᛵᲁ;
                final Map map = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(r19, r110, new ᲇᲀᛶᛲ(r20, r18.ᛸᛳᛱᛷ));
                Button button3 = r18.ᲁᛱᲇᛳ;
                TextView textView19 = r18.ᛲᛴᲁᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-391937785335808L);
                LinearLayout linearLayout4 = r18.ᛶᛲᲁᲀ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392010799779840L);
                TypedArray typedArrayObtainStyledAttributes = context9.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorPrimary});
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392259907883008L);
                try {
                    int color = typedArrayObtainStyledAttributes.getColor(0, context9.getColor(1711669495));
                    typedArrayObtainStyledAttributes.recycle();
                    boolean z = aweme.awemeType == 68;
                    LinearLayout linearLayout5 = linearLayout4;
                    ᛶᲀᛳᛲ r111 = new ᛶᲀᛳᛲ();
                    if (z) {
                        r13 = r20;
                    }
                    r111.ᛴᛱᛲᛵ = r13;
                    ᛶᲀᛳᛲ r21 = new ᛶᲀᛳᛲ();
                    r21.ᛴᛱᛲᛵ = ᲀᛸᲀᛶ.ᲁᲈᲁᛶ;
                    final ᛶᲀᛳᛲ r22 = new ᛶᲀᛳᛲ();
                    ᛴᛱᛳᲁ r23 = ᲀᛸᲀᛶ.ᲀᛵᛵᲁ;
                    int i15 = ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(r23, 10));
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(i15 >= 16 ? i15 : 16);
                    for (Object obj8 : r23) {
                        TextView textView20 = new TextView(context9);
                        textView20.setText(((ᲀᛸᲀᛶ) obj8).ᛴᛱᛲᛵ);
                        textView20.setGravity(17);
                        textView20.setTextSize(13.0f);
                        textView20.setMinimumWidth(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(48));
                        textView20.setPadding(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(6), i3, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(6), i3);
                        r18.ᛷᲈᛸᲀ.addView(textView20, new LinearLayout.LayoutParams(-2, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(44), 1.0f));
                        linkedHashMap3.put(obj8, textView20);
                        r21 = r21;
                        button3 = button3;
                        context9 = context9;
                        i3 = 0;
                    }
                    Context context10 = context9;
                    ᛶᲀᛳᛲ r32 = r21;
                    final Button button4 = button3;
                    for (Map.Entry entry : map.entrySet()) {
                        ᛶᲁᛵᛱ r24 = (ᛶᲁᛵᛱ) entry.getKey();
                        TextView textView21 = (TextView) entry.getValue();
                        textView21.setText(r24.ᛴᛱᛲᛵ);
                        if (z && r24 != ᛶᲁᛵᛱ.ᲀᛵᛵᲁ) {
                            textView21.setVisibility(8);
                        }
                        TextView textView22 = textView19;
                        ᛶᲀᛳᛲ r26 = r32;
                        LinearLayout linearLayout6 = linearLayout5;
                        int i16 = color;
                        ᛱᲀᲀᲇ r112 = r18;
                        boolean z2 = z;
                        LinkedHashMap linkedHashMap4 = linkedHashMap3;
                        ᛶᲇᲀ r113 = new ᛶᲇᲀ(r111, r24, map, linkedHashMap4, r112, z2, linearLayout6, textView22, context10, i16, r26);
                        z = z2;
                        color = i16;
                        textView21.setOnClickListener(r113);
                        r32 = r26;
                        r18 = r112;
                        textView19 = textView22;
                        linearLayout5 = linearLayout6;
                        linkedHashMap3 = linkedHashMap4;
                    }
                    LinkedHashMap linkedHashMap5 = linkedHashMap3;
                    TextView textView23 = textView19;
                    LinearLayout linearLayout7 = linearLayout5;
                    final ᛱᲀᲀᲇ r114 = r18;
                    final ᛶᲀᛳᛲ r115 = r32;
                    for (Map.Entry entry2 : linkedHashMap5.entrySet()) {
                        ᲀᛸᲀᛶ r27 = (ᲀᛸᲀᛶ) entry2.getKey();
                        TextView textView24 = (TextView) entry2.getValue();
                        LinearLayout linearLayout8 = linearLayout7;
                        boolean z3 = z;
                        LinkedHashMap linkedHashMap6 = linkedHashMap5;
                        int i17 = color;
                        Context context11 = context10;
                        TextView textView25 = textView23;
                        ᛶᲀᛳᛲ r116 = r111;
                        ᛶᲇᲀ r117 = new ᛶᲇᲀ(r27, r115, map, linkedHashMap6, r114, r116, z3, linearLayout8, textView25, context11, i17);
                        linkedHashMap5 = linkedHashMap6;
                        z = z3;
                        linearLayout7 = linearLayout8;
                        color = i17;
                        r111 = r116;
                        textView23 = textView25;
                        context10 = context11;
                        textView24.setOnClickListener(r117);
                    }
                    final Context context12 = context10;
                    final LinearLayout linearLayout9 = linearLayout7;
                    final ᛶᲀᛳᛲ r118 = r111;
                    final LinkedHashMap linkedHashMap7 = linkedHashMap5;
                    ᛸᛴᛷᛷ.ᲇᛸᛵᛶ(map, linkedHashMap7, r114, r118, z, linearLayout9, textView23, context12, color, r115);
                    LinearLayout linearLayout10 = r114.ᛴᛱᛲᛵ;
                    if (linearLayout10.isAttachedToWindow()) {
                        linearLayout10.addOnAttachStateChangeListener(new ᲁᛸᛳᲁ((View) linearLayout10, (Object) r22, (byte) 3));
                    } else {
                        ᛸᛸᲇᛴ r28 = (ᛸᛸᲇᛴ) r22.ᛴᛱᛲᛵ;
                        if (r28 != null) {
                            r28.ᲇᛲᛲᛳ();
                        }
                        r22.ᛴᛱᛲᛵ = null;
                    }
                    final TextView textView26 = textView23;
                    button4.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲀᛸᛸᛷ
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            ᛶᲀᛳᛲ r29 = r22;
                            if (r29.ᛴᛱᛲᛵ != null) {
                                return;
                            }
                            ᛶᲁᛵᛱ r30 = (ᛶᲁᛵᛱ) r118.ᛴᛱᛲᛵ;
                            ᛶᲁᛵᛱ r31 = ᛶᲁᛵᛱ.ᲀᛵᛵᲁ;
                            Aweme aweme2 = aweme;
                            List list3 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                            if (r30 == r31) {
                                List list4 = aweme2.images;
                                if (list4 != null) {
                                    list3 = list4;
                                }
                                ArrayList arrayList4 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list3, 10));
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    arrayList4.add(Boolean.valueOf(((ImageUrlStruct) it.next()).video != null));
                                }
                                list3 = arrayList4;
                            }
                            ᲀᛸᲀᛶ r34 = (ᲀᛸᲀᛶ) r115.ᛴᛱᛲᛵ;
                            ᲁᛳᲇ r36 = r30.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ();
                            int iOrdinal = r30.ordinal();
                            if (iOrdinal == 0) {
                                r36.ᛶᛴᛵᲁ("token", "dyyy");
                            } else if (iOrdinal == 1) {
                                r36.ᛶᛴᛵᲁ("apikey", "DYYY");
                            } else if (iOrdinal != 2) {
                                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                                return;
                            } else {
                                String str4 = r34.ᛲᛲᛸᲈ;
                                if (str4 != null) {
                                    r36.ᛶᛴᛵᲁ("quality", str4);
                                }
                            }
                            r36.ᛶᛴᛵᲁ("url", r12.ᲁᲈᲁᛶ);
                            ᲀᛳᛱᲈ r37 = r36.ᲈᛵᲇᛶ();
                            ᲇᲈᲀᛸ r38 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                            ᛷᛳᛱᲁ r39 = ᲇᲈᲀᛸ.ᛴᛱᛲᛵ();
                            ᛲᛷᛷᲈ r40 = new ᛲᛷᛷᲈ((byte) 8);
                            r40.ᛲᛲᛸᲈ = r37;
                            ᛵᛳᛴᛳ r41 = new ᛵᛳᛴᛳ(r40);
                            r39.getClass();
                            ᛸᛸᲇᛴ r42 = new ᛸᛸᲇᛴ(r39, r41);
                            r29.ᛴᛱᛲᛵ = r42;
                            LinearLayout linearLayout11 = linearLayout9;
                            linearLayout11.removeAllViews();
                            String str5 = "正在请求 " + r30.ᛴᛱᛲᛵ + (char) 8230;
                            TextView textView27 = textView26;
                            textView27.setText(str5);
                            ᛱᲀᲀᲇ r43 = r114;
                            Button button5 = button4;
                            Map map2 = map;
                            LinkedHashMap linkedHashMap8 = linkedHashMap7;
                            ᛸᛴᛷᛷ.ᛸᛲᛵᲁ(r43, button5, map2, linkedHashMap8, true);
                            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛲᲈᲇᛶ(r42, r30, list3, r29, textView27, r43, button5, map2, linkedHashMap8, context12, linearLayout11, r25, aweme2, null));
                        }
                    });
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }
}
