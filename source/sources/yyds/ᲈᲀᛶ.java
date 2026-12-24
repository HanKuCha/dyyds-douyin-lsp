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
/* JADX INFO: loaded from: classes.dex */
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
        List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(editText.getText().toString(), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130606205243392L)}, 6);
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
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130614795177984L) + arrayList2.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130636270014464L));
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130357097140224L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130387161911296L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130395751845888L);
                EditText editText = r1.ᛸᛳᛱᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130430111584256L);
                TextView textView = r1.ᛲᛲᛸᲈ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130528895832064L);
                r1.ᲁᲈᲁᛶ.setText((String) obj3);
                editText.setText(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ((Set) obj2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-130597615308800L), null, null, null, 62));
                ᲀᛵᛵᲁ(editText, textView);
                editText.addTextChangedListener(new ᛷᛲᛶᛳ((ᛶᲀᛳᛲ) obj, editText, textView));
                return;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109698304446464L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109728369217536L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109749844054016L);
                Comment comment = (Comment) obj3;
                List list = comment.imageList;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109784203792384L);
                Context context = (Context) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                int i4 = 0;
                for (Object obj4 : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                        throw null;
                    }
                    CommentImageStruct commentImageStruct = (CommentImageStruct) obj4;
                    Integer numValueOf = comment.imageList.size() > 1 ? Integer.valueOf(i5) : null;
                    ᛴᲁᲀᛱ r7 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347742571859968L);
                    r7.getClass();
                    Object obj5 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(commentImageStruct, str), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347789816500224L));
                    List list2 = obj5 instanceof List ? (List) obj5 : null;
                    String str2 = list2 != null ? (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list2) : null;
                    View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062499, (ViewGroup) linearLayout, false);
                    ImageView imageView = (ImageView) viewInflate.findViewById(1711866577);
                    Button button = (Button) viewInflate.findViewById(1711866141);
                    Button button2 = (Button) viewInflate.findViewById(1711866143);
                    ((Button) viewInflate.findViewById(1711866142)).setOnClickListener(new ᛷᲇᛱᲁ(context, str2, comment, numValueOf));
                    ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(context).ᲈᛵᲇᛶ(context).ᲇᛲᛲᛳ(str2).ᲇᛸᛵᛶ(r2)).ᛳᲈᲁᛲ(imageView);
                    linearLayout.addView(viewInflate);
                    Object obj6 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(commentImageStruct, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347828471205888L));
                    Object obj7 = ᛴᲁᲀᛱ.ᲁᛵᲀᛵ(obj6, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347875715846144L));
                    List list3 = obj7 instanceof List ? (List) obj7 : null;
                    if (obj6 != null && list3 != null && !list3.isEmpty()) {
                        button.setVisibility(0);
                        button2.setVisibility(0);
                        String str3 = (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list3);
                        button.setOnClickListener(new ᲇᲈᛷᲈ((Object) context, (Object) str2, (Object) str3, (Object) comment, (Object) numValueOf, (byte) 3));
                        button2.setOnClickListener(new ᛷᲇᛱᲁ(comment, numValueOf, context, str3));
                    }
                    i4 = i5;
                }
                return;
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-100429765021696L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-100459829792768L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-100468419727360L);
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
                                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-131512443342848L) + e.getMessage();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (str4.length() != 0) {
                                    int length = str4.length();
                                    int i12 = 0;
                                    while (i12 < length) {
                                        int i13 = i12 + 2000;
                                        if (i13 > length) {
                                            i13 = length;
                                        }
                                        String strSubstring = str4.substring(i12, i13);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82210513752064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82240578523136L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82262053359616L);
                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82296413097984L);
                ᛶᛲᛴᲁ r6 = ᛶᛲᛴᲁ.ᛶᛴᛵᲁ;
                Context context4 = (Context) obj3;
                EditText editText2 = r5.ᛶᛲᲁᲀ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82317887934464L);
                TextView textView2 = r5.ᛷᲈᛸᲀ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82360837607424L);
                TextView textView3 = r5.ᲀᛵᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82425262116864L);
                TextView textView4 = r5.ᛸᛳᛱᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82476801724416L);
                TextView textView5 = r5.ᲁᲈᛳᛸ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82519751397376L);
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj2;
                ᛸᲀᛱᛶ r15 = (ᛸᲀᛱᛶ) linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82558406103040L));
                if (r15 == null) {
                    r15 = new ᛸᲀᛱᛶ();
                }
                r6.getClass();
                ᲇᲀᛶᛲ r8 = new ᲇᲀᛶᛲ(str5, ᛶᛲᛴᲁ.ᛶᛴᛵᲁ(context4, editText2, textView2, textView3, textView4, textView5, r15));
                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82579880939520L);
                Context context5 = (Context) obj3;
                EditText editText3 = r5.ᲁᛵᛵᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82609945710592L);
                TextView textView6 = r5.ᛳᲈᲁᛲ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82661485318144L);
                TextView textView7 = r5.ᲇᲈᛷᲈ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82734499762176L);
                TextView textView8 = r5.ᛶᛱᛳᛸ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82794629304320L);
                TextView textView9 = r5.ᛲᲀᛳᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82846168911872L);
                ᛸᲀᛱᛶ r16 = (ᛸᲀᛱᛶ) linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82893413552128L));
                if (r16 == null) {
                    r16 = new ᛸᲀᛱᛶ();
                }
                ᲇᲀᛶᛲ r10 = new ᲇᲀᛶᛲ(str6, ᛶᛲᛴᲁ.ᛶᛴᛵᲁ(context5, editText3, textView6, textView7, textView8, textView9, r16));
                String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82923478323200L);
                Context context6 = (Context) obj3;
                EditText editText4 = r5.ᲈᛴᛱᲇ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-82966427996160L);
                TextView textView10 = r5.ᛵᲇᛴᲇ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83030852505600L);
                TextView textView11 = r5.ᲈᛶᛱᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83116751851520L);
                TextView textView12 = r5.ᲁᛵᲀᛵ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83189766295552L);
                TextView textView13 = r5.ᛸᛴᲈᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83254190804992L);
                ᛸᲀᛱᛶ r17 = (ᛸᲀᛱᛶ) linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83314320347136L));
                if (r17 == null) {
                    r17 = new ᛸᲀᛱᛶ();
                }
                ᲇᲀᛶᛲ r11 = new ᲇᲀᛶᛲ(str7, ᛶᛲᛴᲁ.ᛶᛴᛵᲁ(context6, editText4, textView10, textView11, textView12, textView13, r17));
                String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83357270020096L);
                Context context7 = (Context) obj3;
                EditText editText5 = r5.ᛸᛳᛶᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83378744856576L);
                TextView textView14 = r5.ᲇᲈᛱᛵ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83421694529536L);
                TextView textView15 = r5.ᛲᛴᲁᛷ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83486119038976L);
                TextView textView16 = r5.ᲁᛱᲇᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83537658646528L);
                TextView textView17 = r5.ᛵᛷᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83580608319488L);
                ᛸᲀᛱᛶ r12 = (ᛸᲀᛱᛶ) linkedHashMap.get(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-83619263025152L));
                if (r12 == null) {
                    r12 = new ᛸᲀᛱᛶ();
                }
                ᲇᲀᛶᛲ[] r0 = {r8, r10, r11, new ᲇᲀᛶᛲ(str8, ᛶᛲᛴᲁ.ᛶᛴᛵᲁ(context7, editText5, textView14, textView15, textView16, textView17, r12))};
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(4));
                ᛲᲈᛴᛵ.ᛸᛳᛶᲁ(linkedHashMap2, r0);
                r5.ᛲᛲᛸᲈ.setOnClickListener(new ᲀᲈᛳᲀ(r4, (byte) 1));
                r5.ᲁᲈᲁᛶ.setOnClickListener(new ᲈᛶᛱᛳ(obj, (Object) r4, (Object) linkedHashMap2, (byte) c));
                return;
            case 4:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390198323580928L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390254158155776L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-390262748090368L);
                Context context8 = (Context) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                frameLayout.animate().alpha(0.0f).setDuration(200L).withEndAction(new ᲈᲈᲁᲀ(frameLayout, context8, (byte) 19)).start();
                TextView textView18 = (TextView) obj;
                textView18.setOnClickListener(new ᲈᛶᛱᛳ((Object) context8, (Object) textView18, (Object) frameLayout, (byte) 18));
                return;
            default:
                final ᛱᛷᲇᛸ r25 = (ᛱᛷᲇᛸ) r33;
                ᛱᲀᲀᲇ r18 = (ᛱᲀᲀᲇ) r35;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103689645199360L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103719709970432L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103741184806912L);
                Context context9 = (Context) obj3;
                final Aweme aweme = (Aweme) obj2;
                final ᲀᛳᛱᲈ r13 = (ᲀᛳᛱᲈ) obj;
                ᛶᲁᛵᛱ r19 = ᛶᲁᛵᛱ.ᲁᲈᲁᛶ;
                ᲇᲀᛶᛲ r20 = new ᲇᲀᛶᛲ(r19, r18.ᛲᛲᛸᲈ);
                ᲇᲀᛶᛲ r110 = new ᲇᲀᛶᛲ(ᛶᲁᛵᛱ.ᛸᛳᛱᛷ, r18.ᲁᲈᲁᛶ);
                ᛶᲁᛵᛱ r21 = ᛶᲁᛵᛱ.ᲀᛵᛵᲁ;
                final Map map = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(r20, r110, new ᲇᲀᛶᛲ(r21, r18.ᛸᛳᛱᛷ));
                Button button3 = r18.ᲁᛱᲇᛳ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-391869065859072L);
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
                        r19 = r21;
                    }
                    r111.ᛴᛱᛲᛵ = r19;
                    ᛶᲀᛳᛲ r22 = new ᛶᲀᛳᛲ();
                    r22.ᛴᛱᛲᛵ = ᲀᛸᲀᛶ.ᲁᲈᲁᛶ;
                    final ᛶᲀᛳᛲ r23 = new ᛶᲀᛳᛲ();
                    ᛴᛱᛳᲁ r24 = ᲀᛸᲀᛶ.ᲀᛵᛵᲁ;
                    int i15 = ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(r24, 10));
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(i15 >= 16 ? i15 : 16);
                    for (Object obj8 : r24) {
                        TextView textView20 = new TextView(context9);
                        textView20.setText(((ᲀᛸᲀᛶ) obj8).ᛴᛱᛲᛵ);
                        textView20.setGravity(17);
                        textView20.setTextSize(13.0f);
                        textView20.setMinimumWidth(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(48));
                        textView20.setPadding(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(6), i3, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(6), i3);
                        r18.ᛷᲈᛸᲀ.addView(textView20, new LinearLayout.LayoutParams(-2, ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(44), 1.0f));
                        linkedHashMap3.put(obj8, textView20);
                        r22 = r22;
                        button3 = button3;
                        context9 = context9;
                        i3 = 0;
                    }
                    Context context10 = context9;
                    ᛶᲀᛳᛲ r32 = r22;
                    final Button button4 = button3;
                    for (Map.Entry entry : map.entrySet()) {
                        ᛶᲁᛵᛱ r26 = (ᛶᲁᛵᛱ) entry.getKey();
                        Object value = entry.getValue();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392088109191168L);
                        TextView textView21 = (TextView) value;
                        textView21.setText(r26.ᛴᛱᛲᛵ);
                        if (z && r26 != ᛶᲁᛵᛱ.ᲀᛵᛵᲁ) {
                            textView21.setVisibility(8);
                        }
                        TextView textView22 = textView19;
                        ᛶᲀᛳᛲ r27 = r32;
                        LinearLayout linearLayout6 = linearLayout5;
                        int i16 = color;
                        ᛱᲀᲀᲇ r112 = r18;
                        boolean z2 = z;
                        LinkedHashMap linkedHashMap4 = linkedHashMap3;
                        ᛶᲇᲀ r113 = new ᛶᲇᲀ(r111, r26, map, linkedHashMap4, r112, z2, linearLayout6, textView22, context10, i16, r27);
                        z = z2;
                        color = i16;
                        textView21.setOnClickListener(r113);
                        r32 = r27;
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
                        ᲀᛸᲀᛶ r28 = (ᲀᛸᲀᛶ) entry2.getKey();
                        TextView textView24 = (TextView) entry2.getValue();
                        LinearLayout linearLayout8 = linearLayout7;
                        boolean z3 = z;
                        LinkedHashMap linkedHashMap6 = linkedHashMap5;
                        int i17 = color;
                        Context context11 = context10;
                        TextView textView25 = textView23;
                        ᛶᲀᛳᛲ r116 = r111;
                        ᛶᲇᲀ r117 = new ᛶᲇᲀ(r28, r115, map, linkedHashMap6, r114, r116, z3, linearLayout8, textView25, context11, i17);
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
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392156828667904L);
                    if (linearLayout10.isAttachedToWindow()) {
                        linearLayout10.addOnAttachStateChangeListener(new ᲁᛸᛳᲁ((View) linearLayout10, (Object) r23, (byte) 3));
                    } else {
                        ᛸᛸᲇᛴ r29 = (ᛸᛸᲇᛴ) r23.ᛴᛱᛲᛵ;
                        if (r29 != null) {
                            r29.ᲇᛲᛲᛳ();
                        }
                        r23.ᛴᛱᛲᛵ = null;
                    }
                    final TextView textView26 = textView23;
                    button4.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲀᛸᛸᛷ
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            ᛶᲀᛳᛲ r30 = r23;
                            if (r30.ᛴᛱᛲᛵ != null) {
                                return;
                            }
                            ᛶᲁᛵᛱ r31 = (ᛶᲁᛵᛱ) r118.ᛴᛱᛲᛵ;
                            ᛶᲁᛵᛱ r34 = ᛶᲁᛵᛱ.ᲀᛵᛵᲁ;
                            Aweme aweme2 = aweme;
                            List list4 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                            if (r31 == r34) {
                                List list5 = aweme2.images;
                                if (list5 != null) {
                                    list4 = list5;
                                }
                                ArrayList arrayList4 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list4, 10));
                                Iterator it = list4.iterator();
                                while (it.hasNext()) {
                                    arrayList4.add(Boolean.valueOf(((ImageUrlStruct) it.next()).video != null));
                                }
                                list4 = arrayList4;
                            }
                            ᲀᛸᲀᛶ r36 = (ᲀᛸᲀᛶ) r115.ᛴᛱᛲᛵ;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604641745702912L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604663220539392L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604701875245056L);
                            ᲁᛳᲇ r37 = r31.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ();
                            int iOrdinal = r31.ordinal();
                            if (iOrdinal == 0) {
                                r37.ᛶᛴᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604736234983424L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604762004787200L));
                            } else if (iOrdinal == 1) {
                                r37.ᛶᛴᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604783479623680L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604813544394752L));
                            } else if (iOrdinal != 2) {
                                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                                return;
                            } else {
                                String str9 = r36.ᛲᛲᛸᲈ;
                                if (str9 != null) {
                                    r37.ᛶᛴᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604835019231232L), str9);
                                }
                            }
                            r37.ᛶᛴᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-604869378969600L), r13.ᲁᲈᲁᛶ);
                            ᲀᛳᛱᲈ r38 = r37.ᲈᛵᲇᛶ();
                            ᲇᲈᲀᛸ r39 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                            ᛷᛳᛱᲁ r40 = ᲇᲈᲀᛸ.ᛴᛱᛲᛵ();
                            ᛲᛷᛷᲈ r41 = new ᛲᛷᛷᲈ((byte) 8);
                            r41.ᛲᛲᛸᲈ = r38;
                            ᛵᛳᛴᛳ r42 = new ᛵᛳᛴᛳ(r41);
                            r40.getClass();
                            ᛸᛸᲇᛴ r43 = new ᛸᛸᲇᛴ(r40, r42);
                            r30.ᛴᛱᛲᛵ = r43;
                            LinearLayout linearLayout11 = linearLayout9;
                            linearLayout11.removeAllViews();
                            String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-392590620364800L) + r31.ᛴᛱᛲᛵ + (char) 8230;
                            TextView textView27 = textView26;
                            textView27.setText(str10);
                            ᛱᲀᲀᲇ r44 = r114;
                            Button button5 = button4;
                            Map map2 = map;
                            LinkedHashMap linkedHashMap8 = linkedHashMap7;
                            ᛸᛴᛷᛷ.ᛸᛲᛵᲁ(r44, button5, map2, linkedHashMap8, true);
                            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛲᲈᲇᛶ(r43, r31, list4, r30, textView27, r44, button5, map2, linkedHashMap8, context12, linearLayout11, r25, aweme2, null));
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
