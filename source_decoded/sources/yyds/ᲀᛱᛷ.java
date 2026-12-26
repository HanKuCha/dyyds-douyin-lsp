package yyds;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.app.CustomCardView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᛷ extends ᛱᛶᛴᛷ {
    public final ᲁᲈᛳᛸ ᲈᛵᲇᛶ;
    public final ArrayList ᲇᛲᛲᛳ = new ArrayList();
    public final LinkedHashSet ᛸᛲᛵᲁ = new LinkedHashSet();
    public final LinkedHashMap ᲇᛸᛵᛶ = new LinkedHashMap();

    public static String ᲀᛵᛵᲁ(Aweme aweme) {
        String str = aweme.aid;
        if (str != null) {
            return str;
        }
        return "@" + System.identityHashCode(aweme);
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲇᛲᛲᛳ.size();
    }

    public final void ᛷᲈᛸᲀ(int i, ArrayList arrayList) {
        if (arrayList.isEmpty() || i <= 0) {
            return;
        }
        ArrayList<ᲁᛴᛲᲇ> arrayList2 = new ArrayList();
        int iIntValue = ((Number) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(arrayList)).intValue();
        Iterator it = ᲈᛴᛱᛵ.ᛷᲀᛸᛶ(1, arrayList).iterator();
        int i2 = iIntValue;
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (iIntValue2 != i2 + 1) {
                arrayList2.add(new ᲁᛴᛲᲇ(iIntValue, i2, 1));
                iIntValue = iIntValue2;
            }
            i2 = iIntValue2;
        }
        arrayList2.add(new ᲁᛴᛲᲇ(iIntValue, i2, 1));
        int size = arrayList2.size();
        ᲀᛷᛵᛸ r6 = this.ᛶᛴᛵᲁ;
        if (size > 12) {
            r6.ᲇᛲᛲᛳ(0, i);
            return;
        }
        for (ᲁᛴᛲᲇ r8 : arrayList2) {
            int i3 = r8.ᛴᛱᛲᛵ;
            r6.ᲇᛲᛲᛳ(i3, (r8.ᛲᛲᛸᲈ - i3) + 1);
        }
    }

    public final void ᛸᛳᛱᛷ() {
        ᲈᛶᛴᲁ r11 = ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛵᛴᛲᛷ(this.ᲇᛲᛲᛳ, (byte) 1), new ᛶᛴᛱᛳ(1, this, ᲀᛱᛷ.class, "canDownload", "canDownload(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", 0, (byte) 4));
        HashSet hashSet = new HashSet();
        ᛵᛱᲇᲇ r1 = new ᛵᛱᲇᲇ(r11);
        while (r1.hasNext()) {
            hashSet.add(ᲀᛵᛵᲁ((Aweme) r1.next()));
        }
        LinkedHashSet linkedHashSet = this.ᛸᛲᛵᲁ;
        linkedHashSet.retainAll(hashSet);
        this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ(Integer.valueOf(linkedHashSet.size()), Integer.valueOf(hashSet.size()));
    }

    public final boolean ᲁᲈᲁᛶ(Aweme aweme) {
        String str = ᲀᛵᛵᲁ(aweme);
        LinkedHashMap linkedHashMap = this.ᲇᛸᛵᛶ;
        Object objValueOf = linkedHashMap.get(str);
        if (objValueOf == null) {
            Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
            String str2 = ᛷᛱᛱ.ᲁᲈᲁᛶ(aweme);
            objValueOf = Boolean.valueOf(!(str2 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)));
            linkedHashMap.put(str, objValueOf);
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r13, int i) {
        String str;
        ImageUrlStruct imageUrlStruct;
        List list;
        String str2;
        UrlModel urlModel;
        List list2;
        ᲇᲇᛸᛷ r14 = (ᲇᲇᛸᛷ) r13;
        Aweme aweme = (Aweme) this.ᲇᛲᛲᛳ.get(i);
        ᲁᲁᲁᛷ r0 = r14.ᲈᛶᛱᛳ;
        ᲀᛱᛷ r1 = r14.ᛵᲇᛴᲇ;
        String str3 = ᲀᛵᛵᲁ(aweme);
        boolean z = r1.ᲁᲈᲁᛶ(aweme);
        boolean z2 = z && r1.ᛸᛲᛵᲁ.contains(str3);
        Video video = aweme.video;
        if (video == null || (urlModel = video.cover) == null || (list2 = urlModel.urlList) == null || (str = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list2)) == null) {
            List list3 = aweme.images;
            str = (list3 == null || (imageUrlStruct = (ImageUrlStruct) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list3)) == null || (list = imageUrlStruct.urlList) == null) ? null : (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list);
        }
        TextView textView = (TextView) r0.ᲀᛵᛵᲁ;
        ImageView imageView = (ImageView) r0.ᲁᲈᲁᛶ;
        CustomCardView customCardView = (CustomCardView) r0.ᛲᛲᛸᲈ;
        int i2 = i + 1;
        textView.setText(String.valueOf(i2));
        customCardView.setAlpha(z ? 1.0f : 0.58f);
        customCardView.setClickable(z);
        if (!z) {
            str2 = "第 " + i2 + " 个作品暂无视频源";
        } else if (z2) {
            str2 = "第 " + i2 + " 个作品已选择，点击取消";
        } else {
            str2 = "第 " + i2 + " 个作品未选择，点击选择";
        }
        customCardView.setContentDescription(str2);
        ((View) r0.ᛸᛳᛱᛷ).setVisibility(z2 ? 0 : 8);
        ((TextView) r0.ᛷᲈᛸᲀ).setVisibility(z2 ? 0 : 8);
        ((TextView) r0.ᛶᛲᲁᲀ).setVisibility(z ? 8 : 0);
        TextView textView2 = (TextView) r0.ᲁᲈᛳᛸ;
        List list4 = aweme.images;
        textView2.setVisibility((list4 == null || list4.isEmpty()) ? 8 : 0);
        customCardView.setOnClickListener(new ᲁᛴᲈᛵ(z, r14, r1));
        ᛱᲁᛸᲇ r12 = (ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(imageView.getContext()).ᲇᛲᛲᛳ(str).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ);
        r12.getClass();
        ((ᛱᲁᛸᲇ) r12.ᛸᛳᛶᲁ(ᲁᛲᛷᲇ.ᛸᛲᛵᲁ, new ᛲᛳᲇᛷ())).ᛳᲈᲁᛲ(imageView);
    }

    public ᲀᛱᛷ(ᲁᲈᛳᛸ r3) {
        this.ᲈᛵᲇᛶ = r3;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(viewGroup.getContext()).inflate(1712062595, viewGroup, false);
        int i2 = 1711866570;
        ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866570);
        if (imageView != null) {
            i2 = 1711866953;
            View view = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866953);
            if (view != null) {
                i2 = 1711867284;
                TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867284);
                if (textView != null) {
                    i2 = 1711867324;
                    TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867324);
                    if (textView2 != null) {
                        i2 = 1711867334;
                        TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867334);
                        if (textView3 != null) {
                            i2 = 1711867336;
                            TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867336);
                            if (textView4 != null) {
                                return new ᲇᲇᛸᛷ(this, new ᲁᲁᲁᛷ((CustomCardView) viewInflate, imageView, view, textView, textView2, textView3, textView4));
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
