package yyds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲇᲇᛴ {
    public static final List ᛶᛴᛵᲁ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new ᲀᛲᲇᛸ("music", 1711866737, "下载音乐"), new ᲀᛲᲇᛸ("music_link", 1711866736, "复制音乐链接"), new ᲀᛲᲇᛸ("video", 1711867424, "下载视频"), new ᲀᛲᲇᛸ("video_parse", 1711867417, "解析下载"), new ᲀᛲᲇᛸ("info", 1711866532, "视频信息"), new ᲀᛲᲇᛸ("image", 1711866512, "图片信息"), new ᲀᛲᲇᛸ("article_image", 1711865973, "文章图片"), new ᲀᛲᲇᛸ("setting", 1711866963, "模块设置"), new ᲀᛲᲇᛸ("ward", 1711867453, "视频插眼"), new ᲀᛲᲇᛸ("ward_list", 1711867451, "插眼列表"), new ᲀᛲᲇᛸ("video_play", 1711867418, "复制视频链接"), new ᲀᛲᲇᛸ("share", 1711866975, "复制分享链接"), new ᲀᛲᲇᛸ("kouling", 1711866603, "分享口令"));

    public static ArrayList ᛶᛴᛵᲁ() {
        List<ᲀᛲᲇᛸ> list = ᛶᛴᛵᲁ;
        int i = ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        if (i < 16) {
            i = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(i);
        for (Object obj : list) {
            linkedHashMap.put(((ᲀᛲᲇᛸ) obj).ᛶᛴᛵᲁ, obj);
        }
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛲᛸᲇᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[132]), new String[]{"|"}, 6);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ᲀᛲᲇᛸ r4 = (ᲀᛲᲇᛸ) linkedHashMap.get((String) it2.next());
            if (r4 != null) {
                arrayList3.add(r4);
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList3);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            linkedHashSet.add(((ᲀᛲᲇᛸ) it3.next()).ᛶᛴᛵᲁ);
        }
        for (ᲀᛲᲇᛸ r3 : list) {
            if (linkedHashSet.add(r3.ᛶᛴᛵᲁ)) {
                arrayList4.add(r3);
            }
        }
        return arrayList4;
    }
}
