package yyds;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛳᲇᛵ {
    public static final ᲇᲀᛶᛲ[] ᛶᛴᛵᲁ;

    static {
        ᛶᛳᲇᛵ r2 = new ᛶᛳᲇᛵ();
        ᛶᛴᛵᲁ = new ᲇᲀᛶᛲ[]{new ᲇᲀᛶᛲ("忽略", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "ignore", "ignore(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 11)), new ᲇᲀᛶᛲ("默认", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "digg", "digg(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 14)), new ᲇᲀᛶᛲ("打开分享", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "showShareDialog", "showShareDialog(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 15)), new ᲇᲀᛶᛲ("打开评论", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "showCommentDialog", "showCommentDialog(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 16)), new ᲇᲀᛶᛲ("打开视频信息", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "showVideoInfoDialog", "showVideoInfoDialog(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 17)), new ᲇᲀᛶᛲ("打开模块设置", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "showSettingDialog", "showSettingDialog(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 18)), new ᲇᲀᛶᛲ("拍摄", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "showPush", "showPush(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 19)), new ᲇᲀᛶᛲ("收藏", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "collect", "collect(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 20)), new ᲇᲀᛶᛲ("打开侧边栏", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "openTopCornerLeft", "openTopCornerLeft(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 21)), new ᲇᲀᛶᛲ("打开搜索", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "openTopCornerRight", "openTopCornerRight(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 1)), new ᲇᲀᛶᛲ("清爽模式", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "changeRefreshingMode", "changeRefreshingMode(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 2)), new ᲇᲀᛶᛲ("下载视频", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "downloadVideo", "downloadVideo(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 3)), new ᲇᲀᛶᛲ("下载音乐", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "downloadMusic", "downloadMusic(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 4)), new ᲇᲀᛶᛲ("打开/关闭 自动连播", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "changeAutoPlay", "changeAutoPlay(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 5)), new ᲇᲀᛶᛲ("插眼", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "showWard", "showWard(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 6)), new ᲇᲀᛶᛲ("下载当前图片", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "downloadCurrentImage", "downloadCurrentImage(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 7)), new ᲇᲀᛶᛲ("打开图片信息", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "openImageInfo", "openImageInfo(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 8)), new ᲇᲀᛶᛲ("插眼列表", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "showWardList", "showWardList(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 9)), new ᲇᲀᛶᛲ("切换倍速", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "updateSpeed", "updateSpeed(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 10)), new ᲇᲀᛶᛲ("听抖音", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "listenAweme", "listenAweme(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 12)), new ᲇᲀᛶᛲ("解析下载", new ᛱᛸᛱᛲ(3, r2, ᛶᛳᲇᛵ.class, "parseDownload", "parseDownload(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", 0, (byte) 13))};
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0035  */
    public static Context ᛶᛴᛵᲁ(Object obj) {
        Object obj2;
        Context context;
        try {
            ᛴᲇᛷᛵ r1 = ᛴᲇᛷᛵ.ᛲᛲᛸᲈ;
            Object[] objArr = new Object[0];
            if (obj != null) {
                try {
                    int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                    ᛷᛲᛴᛵ r6 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
                    ((ᛷᛵᲁᛶ) r6.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                    ᛱᛱᛷᛲ r7 = r6.ᛳᲈᲁᛲ();
                    r7.ᛸᛲᛵᲁ();
                    r7.ᲈᛵᲇᛶ = "getContext";
                    ᛴᛳᲁᛳ r8 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r7.ᛶᛴᛵᲁ());
                    if (r8 != null) {
                        obj2 = r8.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                    } else {
                        obj2 = null;
                    }
                    if (!(obj2 instanceof Context)) {
                        obj2 = null;
                    }
                    context = (Context) obj2;
                } catch (Exception e) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-942771636015104L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
                    context = null;
                }
            } else {
                obj2 = null;
                if (!(obj2 instanceof Context)) {
                    obj2 = null;
                }
                context = (Context) obj2;
            }
            if (context != null) {
                return context;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
