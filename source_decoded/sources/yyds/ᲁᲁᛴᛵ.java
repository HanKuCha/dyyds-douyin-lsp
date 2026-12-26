package yyds;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᛴᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public Comparable ᛲᛴᲁᛷ;
    public final /* synthetic */ Object ᛵᛷᛶ;
    public Object ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public Object ᛸᛳᛶᲁ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ = 1;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᲁᛴᛵ(ContentResolver contentResolver, Uri uri, ᛳᲁᛴᛳ r4, ᲁᲁᛴ r5, Context context, ᛲᛲᛷ r7) {
        super(2, r7);
        this.ᲁᛱᲇᛳ = contentResolver;
        this.ᛲᛴᲁᛷ = uri;
        this.ᲇᲈᛱᛵ = r4;
        this.ᛵᛷᛶ = r5;
        this.ᛸᛳᛶᲁ = context;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #0 {all -> 0x0098, blocks: (B:9:0x0026, B:17:0x0053, B:20:0x0062, B:22:0x006a, B:13:0x0039, B:16:0x004c), top: B:47:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
    
        if (r2.ᛸᛲᛵᲁ(r3, r11) == r4) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008e -> B:25:0x0092). Please report as a decompilation issue!!! */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        ᛷᲁᲈᲈ r12;
        ᛸᲇᛶᛸ r0;
        ᛷᲁᲈᲈ r2;
        Object obj2;
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj3 = this.ᛵᛷᛶ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        Object obj4 = this.ᲁᛱᲇᛳ;
        Object obj5 = this.ᲇᲈᛱᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                String str = (String) obj3;
                String str2 = (String) obj5;
                ᲇᛱᛳᛶ r5 = (ᲇᛱᛳᛶ) obj4;
                byte b2 = this.ᛷᲈᛸᲀ;
                if (b2 != 0) {
                    if (b2 == 1) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        return r1;
                    }
                    if (b2 != 2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Iterator it = (Iterator) this.ᛸᛳᛶᲁ;
                    String str3 = (String) this.ᛲᛴᲁᛷ;
                    ᲇᛱᛳᛶ r3 = (ᲇᛱᛳᛶ) this.ᛶᛲᲁᲀ;
                    ᛶᲀᛳᛲ r6 = (ᛶᲀᛳᛲ) this.ᲁᲈᛳᛸ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    while (it.hasNext()) {
                        String str4 = ((String) r6.ᛴᛱᛲᛵ) + '/' + ((String) it.next());
                        r6.ᛴᛱᛲᛵ = str4;
                        this.ᲁᲈᛳᛸ = r6;
                        this.ᛶᛲᲁᲀ = r3;
                        this.ᛲᛴᲁᛷ = str3;
                        this.ᛸᛳᛶᲁ = it;
                        this.ᛷᲈᛸᲀ = (byte) 2;
                        if (r3.ᛵᛷᛶ(str4, str3, this) == r4) {
                        }
                    }
                    return r1;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                this.ᛷᲈᛸᲀ = (byte) 1;
                if (r5.ᛵᛷᛶ(str2, str, this) != r4) {
                    return r1;
                }
                return r4;
            default:
                ᛳᲁᛴᛳ r7 = (ᛳᲁᛴᛳ) obj5;
                ContentResolver contentResolver = (ContentResolver) obj4;
                byte b3 = this.ᛷᲈᛸᲀ;
                try {
                    if (b3 == 0) {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        r12 = (ᛷᲁᲈᲈ) this.ᛶᛲᲁᲀ;
                        contentResolver.registerContentObserver((Uri) this.ᛲᛴᲁᛷ, false, r7);
                        r0 = new ᛸᲇᛶᛸ((ᲁᲁᛴ) obj3);
                        this.ᛶᛲᲁᲀ = r12;
                        this.ᲁᲈᛳᛸ = r0;
                        this.ᛷᲈᛸᲀ = (byte) 1;
                        obj2 = r0.ᛶᛴᛵᲁ(this);
                        if (obj2 != r4) {
                            r2 = r12;
                            obj = obj2;
                            if (!((Boolean) obj).booleanValue()) {
                                contentResolver.unregisterContentObserver(r7);
                                return r1;
                            }
                            r0.ᲇᛲᛲᛳ();
                            Context context = (Context) this.ᛸᛳᛶᲁ;
                            ᛴᲀᛶᛷ r8 = ᛱᛷᲇᛱ.ᛶᛴᛵᲁ;
                            Float f = new Float(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f));
                            this.ᛶᛲᲁᲀ = r2;
                            this.ᲁᲈᛳᛸ = r0;
                            this.ᛷᲈᛸᲀ = (byte) 2;
                            break;
                        }
                        return r4;
                    }
                    if (b3 == 1) {
                        r0 = (ᛸᲇᛶᛸ) this.ᲁᲈᛳᛸ;
                        r2 = (ᛷᲁᲈᲈ) this.ᛶᛲᲁᲀ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            contentResolver.unregisterContentObserver(r7);
                            return r1;
                        }
                        r0.ᲇᛲᛲᛳ();
                        Context context2 = (Context) this.ᛸᛳᛶᲁ;
                        ᛴᲀᛶᛷ r9 = ᛱᛷᲇᛱ.ᛶᛴᛵᲁ;
                        Float f2 = new Float(Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f));
                        this.ᛶᛲᲁᲀ = r2;
                        this.ᲁᲈᛳᛸ = r0;
                        this.ᛷᲈᛸᲀ = (byte) 2;
                    } else {
                        if (b3 != 2) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        r0 = (ᛸᲇᛶᛸ) this.ᲁᲈᛳᛸ;
                        r2 = (ᛷᲁᲈᲈ) this.ᛶᛲᲁᲀ;
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    }
                    break;
                    r12 = r2;
                    this.ᛶᛲᲁᲀ = r12;
                    this.ᲁᲈᛳᛸ = r0;
                    this.ᛷᲈᛸᲀ = (byte) 1;
                    obj2 = r0.ᛶᛴᛵᲁ(this);
                    if (obj2 != r4) {
                        r2 = r12;
                        obj = obj2;
                        if (!((Boolean) obj).booleanValue()) {
                            contentResolver.unregisterContentObserver(r7);
                            return r1;
                        }
                        r0.ᲇᛲᛲᛳ();
                        Context context3 = (Context) this.ᛸᛳᛶᲁ;
                        ᛴᲀᛶᛷ r10 = ᛱᛷᲇᛱ.ᛶᛴᛵᲁ;
                        Float f3 = new Float(Settings.Global.getFloat(context3.getContentResolver(), "animator_duration_scale", 1.0f));
                        this.ᛶᛲᲁᲀ = r2;
                        this.ᲁᲈᛳᛸ = r0;
                        this.ᛷᲈᛸᲀ = (byte) 2;
                        break;
                    }
                    return r4;
                } catch (Throwable th) {
                    contentResolver.unregisterContentObserver(r7);
                    throw th;
                }
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᲁᲁᛴᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            default:
                return ((ᲁᲁᛴᛵ) ᲁᲈᛳᛸ((ᛷᲁᲈᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r13) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛵᛷᛶ;
        Object obj3 = this.ᲇᲈᛱᛵ;
        Object obj4 = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲁᲁᛴᛵ((ᲇᛱᛳᛶ) obj4, (String) obj3, (String) obj2, r13);
            default:
                ᲁᲁᛴᛵ r4 = new ᲁᲁᛴᛵ((ContentResolver) obj4, (Uri) this.ᛲᛴᲁᛷ, (ᛳᲁᛴᛳ) obj3, (ᲁᲁᛴ) obj2, (Context) this.ᛸᛳᛶᲁ, r13);
                r4.ᛶᛲᲁᲀ = obj;
                return r4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᲁᛴᛵ(ᲇᛱᛳᛶ r2, String str, String str2, ᛲᛲᛷ r5) {
        super(2, r5);
        this.ᲁᛱᲇᛳ = r2;
        this.ᲇᲈᛱᛵ = str;
        this.ᛵᛷᛶ = str2;
    }
}
