package yyds;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛴᛷᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public Object ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public Object ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛴᛷᲀ(Object obj, Object obj2, Object obj3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᲈᛳᛸ = obj;
        this.ᛶᛲᲁᲀ = obj2;
        this.ᲁᛱᲇᛳ = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:181:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:282:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:31:0x0108 A[Catch: Exception -> 0x0151, TryCatch #11 {Exception -> 0x0151, blocks: (B:10:0x002f, B:35:0x0110, B:13:0x0042, B:29:0x00e7, B:31:0x0108, B:16:0x004d, B:24:0x0097, B:26:0x009f, B:27:0x00b9, B:19:0x0056, B:21:0x0061, B:22:0x007b), top: B:320:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x010f  */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x035f, code lost:
    
        if (r0 != r2) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x038d, code lost:
    
        if (r0 == r2) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0404, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r3, r5) == r0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0458, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r3, r5) == r0) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x056e, code lost:
    
        if (r2.ᛴᛱᛲᛵ(r1, r5) == r0) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0606, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r0, r1, r5) == r8) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0690, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r0, r1, r5) == r8) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0705, code lost:
    
        if (yyds.ᛸᛵᛳᛳ.ᛶᛴᛵᲁ(r0, r2, r1, r5) == r3) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x076a, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r3, r5) == r0) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0202, code lost:
    
        if (r0 != r8) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0230, code lost:
    
        if (r0 == r8) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02b3, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r3, r5) == r8) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02e3, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r0, r2, r5) == r8) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        Object obj2;
        ᛷᲈᛱᲈ r1;
        ᛶᛲᲈᲁ r2;
        Object obj3;
        ᛲᛳᲁᲈ r6;
        ReentrantLock reentrantLock;
        ᛳᲀᛴᛷ[] r15;
        ᛲᛳᲁᲈ r3;
        ReentrantLock reentrantLock2;
        ᛳᲀᛴᛷ r4;
        Object obj4;
        String str;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        long j;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        ᲇᛱᛳᛶ r0;
        Object obj14;
        Object obj15;
        JSONObject jSONObject;
        Object obj16;
        JSONObject jSONObject2;
        ᛶᛴᛷᲀ r5 = this;
        byte b = 3;
        byte b2 = 0;
        byte b3 = 1;
        ᛲᛲᛷ r13 = null;
        switch (r5.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᲇᛶ r7 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b4 = r5.ᛷᲈᛸᲀ;
                if (b4 != 0) {
                    if (b4 == 1) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        obj2 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                    } else {
                        if (b4 != 2) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-327027944591360L));
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛷᛷᛵᛶ r8 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                Context applicationContext = ((Activity) r5.ᲁᲈᛳᛸ).getApplicationContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-326911980474368L);
                Uri uri = (Uri) r5.ᛶᛲᲁᲀ;
                ᛵᲈᲈᛷ r9 = (ᛵᲈᲈᛷ) r5.ᲁᛱᲇᛳ;
                r5.ᛷᲈᛸᲀ = (byte) 1;
                obj2 = r8.ᛶᛲᲁᲀ(applicationContext, uri, r9, r5);
                if (obj2 != r7) {
                }
                return r7;
                ᛳᛶᲈᲇ r10 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r11 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛱᛷᲀᛶ r12 = new ᛱᛷᲀᛶ(obj2, r13, (byte) 0);
                r5.ᛷᲈᛸᲀ = (byte) 2;
                break;
            case 1:
                ᛳᛸᛸᛸ r14 = (ᛳᛸᛸᛸ) r5.ᛶᛲᲁᲀ;
                ᛷᲈᛱᲈ r16 = (ᛷᲈᛱᲈ) r5.ᲁᲈᛳᛸ;
                ᛱᲇᛶ r17 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b5 = r5.ᛷᲈᛸᲀ;
                if (b5 != 0) {
                    if (b5 == 1) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        ᛸᛵᛳᛳ r18 = r14.ᲇᲈᛷᲈ;
                        Float f = new Float(((ᲁᛱᛲ) r5.ᲁᛱᲇᛳ).ᛴᛱᛲᛵ);
                        ᲈᛸᛸᛵ r19 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(120, ᛴᲈᛲᛱ.ᲈᛵᲇᛶ, 2);
                        r5.ᲁᲈᛳᛸ = null;
                        r5.ᛷᲈᛸᲀ = (byte) 2;
                        break;
                    } else {
                        if (b5 != 2) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (ᛳᛲᛵᲁ.ᛵᛷᛶ(r16.ᛸᛳᛱᛷ())) {
                    ᛲᛶᛵᛴ r20 = r14.ᛳᲈᲁᛲ;
                    if (r20 != null) {
                        r5.ᲁᲈᛳᛸ = null;
                        r5.ᛷᲈᛸᲀ = (byte) 1;
                        if (r20.ᛶᛱᛳᛸ(r5) != r17) {
                            ᛸᛵᛳᛳ r110 = r14.ᲇᲈᛷᲈ;
                            Float f2 = new Float(((ᲁᛱᛲ) r5.ᲁᛱᲇᛳ).ᛴᛱᛲᛵ);
                            ᲈᛸᛸᛵ r111 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(120, ᛴᲈᛲᛱ.ᲈᛵᲇᛶ, 2);
                            r5.ᲁᲈᛳᛸ = null;
                            r5.ᛷᲈᛸᲀ = (byte) 2;
                        }
                        break;
                    } else {
                        ᛸᛵᛳᛳ r112 = r14.ᲇᲈᛷᲈ;
                        Float f3 = new Float(((ᲁᛱᛲ) r5.ᲁᛱᲇᛳ).ᛴᛱᛲᛵ);
                        ᲈᛸᛸᛵ r113 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(120, ᛴᲈᛲᛱ.ᲈᛵᲇᛶ, 2);
                        r5.ᲁᲈᛳᛸ = null;
                        r5.ᛷᲈᛸᲀ = (byte) 2;
                        break;
                    }
                    return r17;
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                ᛲᛱᛴᲀ r21 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛱᲇᛶ r22 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b6 = r5.ᛷᲈᛸᲀ;
                byte b7 = 13;
                try {
                    try {
                        if (b6 != 0) {
                            if (b6 == 1) {
                                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            } else {
                                if (b6 != 2 && b6 != 3) {
                                    if (b6 != 4) {
                                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1211718193123328L));
                                        return null;
                                    }
                                    Throwable th = (Throwable) r5.ᲁᲈᛳᛸ;
                                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                                    throw th;
                                }
                                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            }
                            return r21;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        Emoji emoji = (Emoji) r5.ᛶᛲᲁᲀ;
                        UrlModel urlModel = emoji.animateUrl;
                        if (urlModel == null) {
                            urlModel = emoji.staticUrl;
                        }
                        ᛵᲀᛲᲀ.ᲀᛱᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1211563574300672L));
                        List list = urlModel.urlList;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1211585049137152L);
                        String str2 = (String) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(list);
                        Context context = (Context) r5.ᲁᛱᲇᛳ;
                        r5.ᲁᲈᛳᛸ = null;
                        r5.ᛷᲈᛸᲀ = (byte) 1;
                        ᲇᲈᲀᛸ r23 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                        Object obj17 = ᲇᲈᲀᛸ.ᛸᛳᛱᛷ(context, str2, null, null, null, r5, 124);
                        if (obj17 != r22) {
                            obj17 = r21;
                        }
                        if (obj17 != r22) {
                        }
                        return r22;
                        ᛳᛶᲈᲇ r24 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        ᛶᛴᛴᲇ r25 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                        ᛵᲁᛵᲈ r26 = new ᛵᲁᛵᲈ(2, r13, b7);
                        r5.ᲁᲈᛳᛸ = null;
                        r5.ᛷᲈᛸᲀ = (byte) 2;
                    } catch (Throwable th2) {
                        ᛳᛶᲈᲇ r27 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        ᛶᛴᛴᲇ r28 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                        ᛵᲁᛵᲈ r29 = new ᛵᲁᛵᲈ(2, r13, b7);
                        r5.ᲁᲈᛳᛸ = th2;
                        r5.ᛷᲈᛸᲀ = (byte) 4;
                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r28, r29, r5) != r22) {
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1211619408875520L) + e.getMessage();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (str3.length() != 0) {
                        int length = str3.length();
                        int i = 0;
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = str3.substring(i, i2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1211688128352256L) + e.getMessage());
                    ᛳᛶᲈᲇ r30 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r31 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛵᲁᛵᲈ r32 = new ᛵᲁᛵᲈ(2, r13, b7);
                    r5.ᲁᲈᛳᛸ = null;
                    r5.ᛷᲈᛸᲀ = (byte) 3;
                }
                break;
            case 3:
                ᛱᲇᛶ r33 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b8 = r5.ᛷᲈᛸᲀ;
                if (b8 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    r1 = (ᛷᲈᛱᲈ) r5.ᲁᲈᛳᛸ;
                    ᛵᛳᛵᛶ r34 = (ᛵᛳᛵᛶ) r5.ᛶᛲᲁᲀ;
                    r5.ᲁᲈᛳᛸ = r1;
                    r5.ᛷᲈᛸᲀ = (byte) 1;
                    if (r34.ᛶᛱᛳᛸ(r5) != r33) {
                    }
                    return r33;
                }
                if (b8 == 1) {
                    r1 = (ᛷᲈᛱᲈ) r5.ᲁᲈᛳᛸ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                } else {
                    if (b8 != 2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛶᲀᲇᲁ r35 = (ᛶᲀᲇᲁ) r5.ᲁᛱᲇᛳ;
                r5.ᲁᲈᛳᛸ = null;
                r5.ᛷᲈᛸᲀ = (byte) 2;
                break;
            case 4:
                ᛲᛱᛴᲀ r36 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛱᲇᛶ r37 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b9 = r5.ᛷᲈᛸᲀ;
                if (b9 == 0) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    r2 = (ᛶᛲᲈᲁ) r5.ᛶᛲᲁᲀ;
                    r5.ᛶᛲᲁᲀ = r2;
                    r5.ᛷᲈᛸᲀ = (byte) 1;
                    obj3 = r2.ᲇᛲᛲᛳ(r5);
                    if (obj3 != r37) {
                    }
                    return r37;
                }
                if (b9 != 1) {
                    if (b9 != 2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    reentrantLock2 = (ReentrantLock) r5.ᲁᲈᛳᛸ;
                    r3 = (ᛲᛳᲁᲈ) r5.ᛶᛲᲁᲀ;
                    try {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        reentrantLock = reentrantLock2;
                        r6 = r3;
                        r6.getClass();
                        reentrantLock.unlock();
                        return r36;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            r3.getClass();
                            throw th;
                        } catch (Throwable th4) {
                            th = th4;
                            reentrantLock = reentrantLock2;
                            reentrantLock.unlock();
                            throw th;
                        }
                    }
                }
                r2 = (ᛶᛲᲈᲁ) r5.ᛶᛲᲁᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj3 = obj;
                if (!((Boolean) obj3).booleanValue()) {
                    ᛸᲀᲁᛳ r38 = (ᛸᲀᲁᛳ) r5.ᲁᛱᲇᛳ;
                    r6 = (ᛲᛳᲁᲈ) r38.ᛲᛲᛸᲈ;
                    reentrantLock = r6.ᲇᛸᛵᛶ;
                    reentrantLock.lock();
                    try {
                        ReentrantLock reentrantLock3 = r6.ᛶᛴᛵᲁ;
                        reentrantLock3.lock();
                        try {
                            if (r6.ᛸᛲᛵᲁ) {
                                r6.ᛸᛲᛵᲁ = false;
                                int length2 = r6.ᲈᛵᲇᛶ.length;
                                r15 = new ᛳᲀᛴᛷ[length2];
                                int i3 = 0;
                                boolean z = false;
                                while (i3 < length2) {
                                    boolean z2 = r6.ᲈᛵᲇᛶ[i3] > 0 ? b3 : false;
                                    boolean[] zArr = r6.ᲇᛲᛲᛳ;
                                    if (z2 != zArr[i3]) {
                                        zArr[i3] = z2;
                                        r4 = z2 != 0 ? ᛳᲀᛴᛷ.ᛲᛲᛸᲈ : ᛳᲀᛴᛷ.ᲁᲈᲁᛶ;
                                        z = true;
                                    } else {
                                        r4 = ᛳᲀᛴᛷ.ᛴᛱᛲᛵ;
                                    }
                                    r15[i3] = r4;
                                    i3++;
                                    b3 = 1;
                                }
                                if (!z) {
                                    r15 = null;
                                }
                            } else {
                                r15 = null;
                            }
                            reentrantLock3.unlock();
                            if (r15 != null) {
                                try {
                                    if (r15.length != 0) {
                                        ᛴᲀᛳᛷ r39 = ᛴᲀᛳᛷ.ᛲᛲᛸᲈ;
                                        ᛴᲈᛳᛸ r40 = new ᛴᲈᛳᛸ(r15, r38, r2, null);
                                        r5.ᛶᛲᲁᲀ = r6;
                                        r5.ᲁᲈᛳᛸ = reentrantLock;
                                        r5.ᛷᲈᛸᲀ = (byte) 2;
                                        if (r2.ᲇᛸᛵᛶ(r39, r40, r5) != r37) {
                                            r3 = r6;
                                            reentrantLock2 = reentrantLock;
                                            reentrantLock = reentrantLock2;
                                            r6 = r3;
                                        }
                                        return r37;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    r3 = r6;
                                    reentrantLock2 = reentrantLock;
                                    r3.getClass();
                                    throw th;
                                }
                            }
                            r6.getClass();
                            reentrantLock.unlock();
                        } catch (Throwable th6) {
                            reentrantLock3.unlock();
                            throw th6;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                return r36;
            case 5:
                ᛱᲇᛶ r41 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b10 = r5.ᛷᲈᛸᲀ;
                if (b10 != 0) {
                    if (b10 == 1) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        obj4 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
                    } else {
                        if (b10 != 2) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-124365617762304L));
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛲᛱᲈᲁ r42 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
                Context context2 = (Context) r5.ᲁᲈᛳᛸ;
                Uri uri2 = (Uri) r5.ᛶᛲᲁᲀ;
                ᛱᛴᛳᛴ r43 = (ᛱᛴᛳᛴ) r5.ᲁᛱᲇᛳ;
                r5.ᛷᲈᛸᲀ = (byte) 1;
                obj4 = r42.ᛸᛲᛵᲁ(context2, uri2, r43, r5);
                if (obj4 != r41) {
                }
                return r41;
                ᛳᛶᲈᲇ r44 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r45 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛱᛷᲀᛶ r46 = new ᛱᛷᲀᛶ(obj4, r13, b);
                r5.ᛷᲈᛸᲀ = (byte) 2;
                break;
            case 6:
                Aweme aweme = (Aweme) r5.ᛶᛲᲁᲀ;
                ᛱᲇᛶ r47 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b11 = r5.ᛷᲈᛸᲀ;
                ᛲᛲᛷ r114 = null;
                if (b11 != 0) {
                    if (b11 == 1) {
                        String str4 = (String) r5.ᲁᲈᛳᛸ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        str = str4;
                        obj5 = obj;
                    } else {
                        if (b11 != 2) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-310934702133248L));
                            return null;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                str = ᛴᛳᛳᛵ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-310913227296768L), aweme, null, null, 12);
                ᛳᛶᲈᲇ r48 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛷᲀᛸᛱ r49 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                ᛶᛵᛱᛶ r50 = new ᛶᛵᛱᛶ((Context) r5.ᲁᛱᲇᛳ, str, aweme, r114, (byte) 6);
                r5.ᲁᲈᛳᛸ = str;
                r5.ᛷᲈᛸᲀ = (byte) 1;
                obj5 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r49, r50, r5);
                if (obj5 != r47) {
                }
                return r47;
                boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                ᛳᛶᲈᲇ r51 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r52 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛴᛷᛵᛶ r53 = new ᛴᛷᛵᛶ(zBooleanValue, str, null, (byte) 2);
                r5.ᲁᲈᛳᛸ = null;
                r5.ᛷᲈᛸᲀ = (byte) 2;
                break;
            case 7:
                ᛲᛳᛱ r54 = (ᛲᛳᛱ) r5.ᲁᛱᲇᛳ;
                ᛱᲇᛶ r55 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b12 = r5.ᛷᲈᛸᲀ;
                try {
                    if (b12 == 0) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        ᲈᲀᲇᛳ r56 = (ᲈᲀᲇᛳ) ((ᛸᛴᲇ) r5.ᲁᲈᛳᛸ).ᛲᛲᛸᲈ;
                        String str5 = (String) r5.ᛶᛲᲁᲀ;
                        r5.ᛷᲈᛸᲀ = (byte) 1;
                        r56.getClass();
                        obj7 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r56.ᛶᛴᛵᲁ, r5, new ᛳᲁᛷᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1375283432656896L), str5, (byte) 21), false, true);
                        if (obj7 != r55) {
                        }
                        return r55;
                    }
                    if (b12 == 1) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        obj7 = obj;
                    } else {
                        if (b12 != 2) {
                            if (b12 != 3) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419842187857920L));
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj6 = obj;
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        obj8 = obj;
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    int iIntValue = ((Number) obj7).intValue();
                    ᛳᛶᲈᲇ r57 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r58 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᲈᲀᛲᛷ r59 = new ᲈᲀᛲᛷ(r54, iIntValue, r13, b2);
                    r5.ᛷᲈᛸᲀ = (byte) 2;
                    obj8 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r58, r59, r5);
                } catch (Exception e2) {
                    String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419820713021440L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, e2);
                    ᛳᛶᲈᲇ r60 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r61 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᲇᛱ r62 = new ᛷᲁᲇᛱ(r54, r13, (byte) 10);
                    r5.ᛷᲈᛸᲀ = (byte) 3;
                    obj6 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r61, r62, r5);
                }
                break;
            case 8:
                ᲁᛲᲁᲀ r63 = (ᲁᛲᲁᲀ) r5.ᲁᛱᲇᛳ;
                ᛱᲇᛶ r64 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b13 = r5.ᛷᲈᛸᲀ;
                try {
                    if (b13 != 0) {
                        if (b13 == 1) {
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj9 = obj;
                            j = -940804540993536L;
                        } else {
                            if (b13 != 2 && b13 != 3) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-423939586658304L));
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        }
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    ᲈᲀᲇᛳ r65 = (ᲈᲀᲇᛳ) ((ᛸᛴᲇ) r5.ᲁᲈᛳᛸ).ᛲᛲᛸᲈ;
                    String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) r5.ᛶᛲᲁᲀ).toString();
                    r5.ᛷᲈᛸᲀ = (byte) 1;
                    r65.getClass();
                    j = -940804540993536L;
                    try {
                        obj9 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r65.ᛶᛴᛵᲁ, r5, new ᛳᲁᛷᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1365160194740224L), string, (byte) 18), true, false);
                        if (obj9 != r64) {
                        }
                    } catch (Exception e3) {
                        e = e3;
                        String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-423918111821824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, e);
                        ᛳᛶᲈᲇ r66 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        ᛶᛴᛴᲇ r67 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                        ᛷᲁᲇᛱ r68 = new ᛷᲁᲇᛱ(r63, r13, (byte) 16);
                        r5.ᛷᲈᛸᲀ = (byte) 3;
                        break;
                    }
                    return r64;
                    ᛳᛶᲈᲇ r69 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r70 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r71 = new ᛷᲁᛷᛷ(r63, (ᲈᛶᲈᲇ) obj9, null, (byte) 22);
                    r5.ᛷᲈᛸᲀ = (byte) 2;
                } catch (Exception e4) {
                    e = e4;
                    j = -940804540993536L;
                }
                break;
            case 9:
                ᛳᲈᲁᛲ r72 = (ᛳᲈᲁᛲ) r5.ᲁᛱᲇᛳ;
                ᛱᲇᛶ r73 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b14 = r5.ᛷᲈᛸᲀ;
                try {
                    if (b14 == 0) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        ᲈᲀᲇᛳ r74 = (ᲈᲀᲇᛳ) ((ᛸᛴᲇ) r5.ᲁᲈᛳᛸ).ᛲᛲᛸᲈ;
                        ᛲᲁᛶᛱ r75 = (ᛲᲁᛶᛱ) r5.ᛶᛲᲁᲀ;
                        r5.ᛷᲈᛸᲀ = (byte) 1;
                        obj11 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r74.ᛶᛴᛵᲁ, r5, new ᲀᲇᲀᛸ(r74, r75, b3), false, true);
                        if (obj11 != r73) {
                        }
                        return r73;
                    }
                    if (b14 == 1) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        obj11 = obj;
                    } else {
                        if (b14 != 2) {
                            if (b14 != 3) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1334451178573824L));
                                return null;
                            }
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj10 = obj;
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        obj12 = obj;
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    int iIntValue2 = ((Number) obj11).intValue();
                    ᛳᛶᲈᲇ r76 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r77 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᲈᲀᛲᛷ r78 = new ᲈᲀᛲᛷ(r72, iIntValue2, r13, (byte) 5);
                    r5.ᛷᲈᛸᲀ = (byte) 2;
                    obj12 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r77, r78, r5);
                } catch (Exception e5) {
                    String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1334429703737344L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str8, e5);
                    ᛳᛶᲈᲇ r79 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r80 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᲇᛱ r81 = new ᛷᲁᲇᛱ(r72, r13, (byte) 20);
                    r5.ᛷᲈᛸᲀ = (byte) 3;
                    obj10 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r80, r81, r5);
                }
                break;
            default:
                Context context3 = (Context) r5.ᲁᛱᲇᛳ;
                ᛱᲇᛶ r115 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                byte b15 = r5.ᛷᲈᛸᲀ;
                try {
                    if (b15 == 0) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        ᲈᛴ.ᛶᛴᛵᲁ.getClass();
                        r0 = ᲈᛴ.ᛶᛲᲁᲀ(context3);
                        if (r0 == null) {
                            return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-926953271463936L))));
                        }
                        String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-926996221136896L);
                        String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927090710417408L);
                        r5.ᲁᲈᛳᛸ = r0;
                        r5.ᛷᲈᛸᲀ = (byte) 1;
                        obj14 = r0.ᛵᲇᛴᲇ(str9, str10, false, r5);
                        if (obj14 != r115) {
                        }
                        return r115;
                    }
                    if (b15 == 1) {
                        r0 = (ᲇᛱᛳᛶ) r5.ᲁᲈᛳᛸ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        obj14 = obj;
                    } else {
                        if (b15 == 2) {
                            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                            obj15 = obj;
                            jSONObject = new JSONObject((String) obj15);
                            ᲈᛴ r82 = ᲈᛴ.ᛶᛴᛵᲁ;
                            r5.ᲁᲈᛳᛸ = null;
                            r5.ᛶᛲᲁᲀ = jSONObject;
                            r5.ᛷᲈᛸᲀ = (byte) 3;
                            r82.getClass();
                            ᛳᛶᲈᲇ r83 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            obj16 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᲈᲀᛳᛱ(jSONObject, context3, null), r5);
                            if (obj16 != r115) {
                                obj16 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                            }
                            if (obj16 != r115) {
                                jSONObject2 = jSONObject;
                            }
                            return r115;
                        }
                        if (b15 != 3) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927700595773440L));
                            return null;
                        }
                        jSONObject2 = (JSONObject) r5.ᛶᛲᲁᲀ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    obj13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927520207147008L) + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927434307801088L), Locale.getDefault()).format(new Date(jSONObject2.optLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927387063160832L), 0L)));
                    return new ᲈᲈᲇᛲ(obj13);
                    if (!((Boolean) obj14).booleanValue()) {
                        return new ᲈᲈᲇᛲ(new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927150839959552L))));
                    }
                    ᲇᛱᛳᛶ r84 = r0;
                    ᲈᛴ r85 = ᲈᛴ.ᛶᛴᛵᲁ;
                    String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927202379567104L);
                    String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927296868847616L);
                    String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927356998389760L);
                    r5.ᲁᲈᛳᛸ = null;
                    r5.ᛷᲈᛸᲀ = (byte) 2;
                    obj15 = r85.ᲀᛵᛵᲁ(r84, str11, str12, 67108864L, str13, this);
                    r5 = this;
                    if (obj15 != r115) {
                        jSONObject = new JSONObject((String) obj15);
                        ᲈᛴ r86 = ᲈᛴ.ᛶᛴᛵᲁ;
                        r5.ᲁᲈᛳᛸ = null;
                        r5.ᛶᛲᲁᲀ = jSONObject;
                        r5.ᛷᲈᛸᲀ = (byte) 3;
                        r86.getClass();
                        ᛳᛶᲈᲇ r87 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        obj16 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᲈᲀᛳᛱ(jSONObject, context3, null), r5);
                        if (obj16 != r115) {
                            obj16 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                        if (obj16 != r115) {
                            jSONObject2 = jSONObject;
                            obj13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927520207147008L) + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927434307801088L), Locale.getDefault()).format(new Date(jSONObject2.optLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927387063160832L), 0L)));
                            return new ᲈᲈᲇᛲ(obj13);
                        }
                    }
                    return r115;
                } catch (Exception e6) {
                    String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927588926623744L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str14, e6);
                    obj13 = new ᛴᲇᛴᛶ(new Exception(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-927653351133184L) + e6.getMessage()));
                }
                break;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 1:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 2:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 3:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 4:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛶᛲᲈᲁ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 5:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 6:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 7:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 8:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 9:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            default:
                return ((ᛶᛴᛷᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r11) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛶᛴᛷᲀ((Activity) this.ᲁᲈᛳᛸ, (Uri) this.ᛶᛲᲁᲀ, (ᛵᲈᲈᛷ) obj2, r11, (byte) 0);
            case 1:
                ᛶᛴᛷᲀ r12 = new ᛶᛴᛷᲀ((ᛳᛸᛸᛸ) this.ᛶᛲᲁᲀ, (ᲁᛱᛲ) obj2, r11, (byte) 1);
                r12.ᲁᲈᛳᛸ = obj;
                return r12;
            case 2:
                return new ᛶᛴᛷᲀ((Emoji) this.ᛶᛲᲁᲀ, (Context) obj2, r11, (byte) 2);
            case 3:
                ᛶᛴᛷᲀ r13 = new ᛶᛴᛷᲀ((ᛵᛳᛵᛶ) this.ᛶᛲᲁᲀ, (ᛶᲀᲇᲁ) obj2, r11, (byte) 3);
                r13.ᲁᲈᛳᛸ = obj;
                return r13;
            case 4:
                ᛶᛴᛷᲀ r9 = new ᛶᛴᛷᲀ((ᛸᲀᲁᛳ) obj2, r11, (byte) 4);
                r9.ᛶᛲᲁᲀ = obj;
                return r9;
            case 5:
                return new ᛶᛴᛷᲀ((Context) this.ᲁᲈᛳᛸ, (Uri) this.ᛶᛲᲁᲀ, (ᛱᛴᛳᛴ) obj2, r11, (byte) 5);
            case 6:
                return new ᛶᛴᛷᲀ((Aweme) this.ᛶᛲᲁᲀ, (Context) obj2, r11, (byte) 6);
            case 7:
                return new ᛶᛴᛷᲀ((ᛸᛴᲇ) this.ᲁᲈᛳᛸ, (String) this.ᛶᛲᲁᲀ, (ᛲᛳᛱ) obj2, r11, (byte) 7);
            case 8:
                return new ᛶᛴᛷᲀ((ᛸᛴᲇ) this.ᲁᲈᛳᛸ, (String) this.ᛶᛲᲁᲀ, (ᲁᛲᲁᲀ) obj2, r11, (byte) 8);
            case 9:
                return new ᛶᛴᛷᲀ((ᛸᛴᲇ) this.ᲁᲈᛳᛸ, (ᛲᲁᛶᛱ) this.ᛶᛲᲁᲀ, (ᛳᲈᲁᛲ) obj2, r11, (byte) 9);
            default:
                return new ᛶᛴᛷᲀ((Context) obj2, r11, (byte) 10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛴᛷᲀ(Object obj, Object obj2, ᛲᛲᛷ r3, byte b) {
        super(2, r3);
        this.ᲀᛵᛵᲁ = b;
        this.ᛶᛲᲁᲀ = obj;
        this.ᲁᛱᲇᛳ = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛶᛴᛷᲀ(Object obj, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᛱᲇᛳ = obj;
    }
}
