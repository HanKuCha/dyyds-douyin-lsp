package yyds;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛴᲀᲁ {
    public static final Map ᛶᛴᛵᲁ;
    public static final ᲇᲀᛶᛲ[] ᲈᛵᲇᛶ;

    static {
        ᲇᛴᲀᲁ r2 = new ᲇᛴᲀᲁ();
        ᛶᛴᛵᲁ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ("LPPFamiliarRecommendModule", "推荐"), new ᲇᲀᛶᛲ("LPPForward2StoryModule", "转发到日常"), new ᲇᲀᛶᛲ("LPPShootDuetModule", "合拍"), new ᲇᲀᛶᛲ("LPPListenAwemeModule", "听抖音"), new ᲇᲀᛶᛲ("LPPControlSpeedModule", "倍速"), new ᲇᲀᛶᛲ("LppDownloadModule", "保存至相册"), new ᲇᲀᛶᛲ("LPPAddCacheVideoModule", "缓存视频"), new ᲇᲀᛶᛲ("LPPAutoPlayModule", "自动连播"), new ᲇᲀᛶᛲ("LPPCleanModeSettingModule", "清屏播放"), new ᲇᲀᛶᛲ("LPPDanmakuSwitchModule", "弹幕"), new ᲇᲀᛶᛲ("LPPCastIconModule", "投屏"), new ᲇᲀᛶᛲ("LPPMultiDeviceResumeModule", "电脑/Pad打开"), new ᲇᲀᛶᛲ("LongPressPanelPIPModule", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-716645902848000L)), new ᲇᲀᛶᛲ("LPPKeepBGPlayModule", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-716761866964992L)), new ᲇᲀᛶᛲ("LPPTimingCloseModule", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-716882126049280L)), new ᲇᲀᛶᛲ("LPPSpeechControlModule", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-717002385133568L)), new ᲇᲀᛶᛲ("LPPSearchPictureModule", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-717122644217856L)), new ᲇᲀᛶᛲ("LPPSearchVideoSnapshotModule", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-717268673105920L)), new ᲇᲀᛶᛲ("LPPAddWatchLaterModule", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-717388932190208L)), new ᲇᲀᛶᛲ("LPPDislikeVideoModule", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-717517781209088L)), new ᲇᲀᛶᛲ("LPPReportModule", ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-717607975522304L)));
        Class<ᲇᛴᲀᲁ> cls = ᲇᛴᲀᲁ.class;
        ᲈᛵᲇᛶ = new ᲇᲀᛶᛲ[]{new ᲇᲀᛶᛲ("默认", new ᛸᲀᲀᲈ(4, r2, cls, "callOriginal", "callOriginal(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 20)), new ᲇᲀᛶᛲ("忽略", new ᛸᲀᲀᲈ(4, r2, cls, "ignore", "ignore(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 23)), new ᲇᲀᛶᛲ("打开视频信息", new ᛸᲀᲀᲈ(4, r2, cls, "showVideoInfoDialog", "showVideoInfoDialog(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 24)), new ᲇᲀᛶᛲ("打开模块设置", new ᛸᲀᲀᲈ(4, r2, cls, "showSettingDialog", "showSettingDialog(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 25)), new ᲇᲀᛶᛲ("拍摄", new ᛸᲀᲀᲈ(4, r2, cls, "showPush", "showPush(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 26)), new ᲇᲀᛶᛲ("收藏", new ᛸᲀᲀᲈ(4, r2, cls, "collect", "collect(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 27)), new ᲇᲀᛶᛲ("打开分享", new ᛸᲀᲀᲈ(4, r2, cls, "showShareDialog", "showShareDialog(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 28)), new ᲇᲀᛶᛲ("打开评论", new ᛸᲀᲀᲈ(4, r2, cls, "showCommentDialog", "showCommentDialog(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 29)), new ᲇᲀᛶᛲ("打开侧边栏", new ᛴᛲᛴᛲ(4, r2, cls, "openTopCornerLeft", "openTopCornerLeft(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 0)), new ᲇᲀᛶᛲ("打开搜索", new ᛸᲀᲀᲈ(4, r2, cls, "openTopCornerRight", "openTopCornerRight(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 10)), new ᲇᲀᛶᛲ("清爽模式", new ᛸᲀᲀᲈ(4, r2, cls, "changeRefreshingMode", "changeRefreshingMode(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 11)), new ᲇᲀᛶᛲ("下载视频", new ᛸᲀᲀᲈ(4, r2, cls, "downloadVideo", "downloadVideo(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 12)), new ᲇᲀᛶᛲ("下载音乐", new ᛸᲀᲀᲈ(4, r2, cls, "downloadMusic", "downloadMusic(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 13)), new ᲇᲀᛶᛲ("打开/关闭 自动连播", new ᛸᲀᲀᲈ(4, r2, cls, "changeAutoPlay", "changeAutoPlay(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 14)), new ᲇᲀᛶᛲ("插眼", new ᛸᲀᲀᲈ(4, r2, cls, "showWard", "showWard(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 15)), new ᲇᲀᛶᛲ("下载当前图片", new ᛸᲀᲀᲈ(4, r2, cls, "downloadCurrentImage", "downloadCurrentImage(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 16)), new ᲇᲀᛶᛲ("打开图片信息", new ᛸᲀᲀᲈ(4, r2, cls, "openImageInfo", "openImageInfo(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 17)), new ᲇᲀᛶᛲ("插眼列表", new ᛸᲀᲀᲈ(4, r2, cls, "showWardList", "showWardList(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 18)), new ᲇᲀᛶᛲ("切换倍速", new ᛸᲀᲀᲈ(4, r2, cls, "updateSpeed", "updateSpeed(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 19)), new ᲇᲀᛶᛲ("听抖音", new ᛸᲀᲀᲈ(4, r2, cls, "listenAweme", "listenAweme(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 21)), new ᲇᲀᛶᛲ("解析下载", new ᛸᲀᲀᲈ(4, r2, cls, "parseDownload", "parseDownload(Lcom/ss/android/ugc/awemes/callback/BeforeHookCallback;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/content/Context;Ljava/lang/Object;)V", 0, (byte) 22))};
    }

    public static boolean ᛶᛴᛵᲁ(Aweme aweme) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        Object[] objArr;
        Method method = ᲈᛵᛵᲇ.ᲇᛸᛵᛶ;
        if (method != null) {
            if (Modifier.isStatic(method.getModifiers())) {
                obj = null;
            } else {
                obj = ᲈᛵᛵᲇ.ᛸᛲᛵᲁ;
                if (obj != null) {
                }
            }
            int length = method.getParameterTypes().length;
            if (length != 1) {
                if (length == 3) {
                    objArr = new Object[]{aweme, "HOME", "homepage_hot"};
                }
            } else {
                objArr = new Object[1];
            }
            method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
            return true;
        }
        return false;
    }
}
