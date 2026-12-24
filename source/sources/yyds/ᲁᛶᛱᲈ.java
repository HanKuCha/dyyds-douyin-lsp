package yyds;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛶᛱᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public Object ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲁᛶᛱᲈ(Object obj, Object obj2, Object obj3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᲁᛱᲇᛳ = obj;
        this.ᛲᛴᲁᛷ = obj2;
        this.ᲇᲈᛱᛵ = obj3;
    }

    private final Object ᛵᛷᛶ(Object obj) {
        Object obj2;
        Object obj3;
        ᲁᛸ r9;
        ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        boolean z = this.ᛷᲈᛸᲀ;
        try {
            if (!z) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲁᛸ r10 = (ᲁᛸ) this.ᲁᛱᲇᛳ;
                Context context = (Context) this.ᛲᛴᲁᛷ;
                Uri uri = (Uri) this.ᲇᲈᛱᛵ;
                synchronized (ᲈᛱᛱᛱ.ᛶᛴᛵᲁ) {
                    ᲈᛱᛱᛱ.ᲇᛸᛵᛶ(r10);
                }
                ᛷᛷᛵᛶ r5 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                this.ᲁᲈᛳᛸ = null;
                this.ᛶᛲᲁᲀ = r10;
                this.ᛷᲈᛸᲀ = true;
                Object obj4 = r5.ᲁᛱᲇᛳ(context, uri, this);
                if (obj4 == r0) {
                    return r0;
                }
                obj3 = obj4;
                r9 = r10;
            } else {
                if (!z) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432688435040256L));
                    return null;
                }
                r9 = (ᲁᛸ) this.ᛶᛲᲁᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                obj3 = ((ᲈᲈᲇᛲ) obj).ᛴᛱᛲᛵ;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
            String str = (String) obj3;
            ᲈᛱᛱᛱ r1 = ᲈᛱᛱᛱ.ᛶᛴᛵᲁ;
            synchronized (r1) {
                ᲈᛱᛱᛱ.ᲇᛸᛵᛶ(r9);
            }
            synchronized (r1) {
                ᲈᛱᛱᛱ.ᲇᛸᛵᛶ(r9);
                ᛸᛱᛳᛱ r2 = (ᛸᛱᛳᛱ) r1.ᲈᛵᲇᛶ().get(r9.ᛶᛴᛵᲁ);
                if (r2 == null) {
                    r2 = new ᛸᛱᛳᛱ();
                }
                LinkedHashMap linkedHashMap = r1.ᲈᛵᲇᛶ();
                linkedHashMap.put(r9.ᛶᛴᛵᲁ, r9.ᲈᛵᲇᛶ ? ᛸᛱᛳᛱ.ᛶᛴᛵᲁ(r2, str, null, 2) : ᛸᛱᛳᛱ.ᛶᛴᛵᲁ(r2, null, str, 1));
                ᛷᛸᛵᛴ r3 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                String str2 = ᲈᛱᛱᛱ.ᛸᛲᛵᲁ(linkedHashMap);
                r3.getClass();
                ᛷᛸᛵᛴ.ᲈᲇᛳᛴ(str2);
                ᲈᛱᛱᛱ.ᲁᲈᲁᛶ = linkedHashMap;
                ᲈᛱᛱᛱ.ᛲᛲᛸᲈ = ᛷᛸᛵᛴ.ᲇᛳᛸᛱ();
                ᛶᛲᛸᲀ r4 = new ᛶᛲᛸᲀ(r9.ᛶᛴᛵᲁ, r9.ᲈᛵᲇᛶ);
                LinkedHashMap linkedHashMap2 = ᲈᛱᛱᛱ.ᲈᛵᲇᛶ;
                ᛷᛷᛵᛶ r6 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630282700460032L);
                linkedHashMap2.put(r4, new ᛵᛶᛶᲇ(str, ᛷᛷᛵᛶ.ᲁᲈᲁᛶ(str)));
                ᲈᛱᛱᛱ.ᲇᛲᛲᛳ.remove(r4);
            }
            ᛷᲀᛴᛱ r11 = new ᛷᲀᛴᛱ(r9.ᛶᛴᛵᲁ, (byte) 11);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
                r11.ᲈᛵᲇᛶ();
            } else {
                ᲈᛱᛱᛱ.ᛴᛱᛲᛵ.post(new ᛵᲈᛸᛱ(r11, (byte) 2));
            }
            obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        } catch (Throwable th) {
            obj2 = new ᛴᲇᛴᛶ(th);
        }
        return new ᲈᲈᲇᛲ(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x017d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb A[Catch: all -> 0x016b, TryCatch #3 {all -> 0x016b, blocks: (B:43:0x00e7, B:44:0x00ed, B:46:0x00f2, B:47:0x00f3, B:49:0x00fb, B:51:0x0109, B:53:0x010f, B:56:0x0115, B:58:0x0119, B:59:0x011c, B:60:0x011f, B:61:0x0122, B:80:0x0171, B:81:0x0172, B:45:0x00ee), top: B:116:0x00e7, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0109 A[Catch: all -> 0x016b, TryCatch #3 {all -> 0x016b, blocks: (B:43:0x00e7, B:44:0x00ed, B:46:0x00f2, B:47:0x00f3, B:49:0x00fb, B:51:0x0109, B:53:0x010f, B:56:0x0115, B:58:0x0119, B:59:0x011c, B:60:0x011f, B:61:0x0122, B:80:0x0171, B:81:0x0172, B:45:0x00ee), top: B:116:0x00e7, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x010f A[Catch: all -> 0x016b, TryCatch #3 {all -> 0x016b, blocks: (B:43:0x00e7, B:44:0x00ed, B:46:0x00f2, B:47:0x00f3, B:49:0x00fb, B:51:0x0109, B:53:0x010f, B:56:0x0115, B:58:0x0119, B:59:0x011c, B:60:0x011f, B:61:0x0122, B:80:0x0171, B:81:0x0172, B:45:0x00ee), top: B:116:0x00e7, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0112  */
    /* JADX WARN: Code duplicated, block: B:63:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x014c A[Catch: all -> 0x0168, TryCatch #2 {, blocks: (B:66:0x0148, B:68:0x014c, B:69:0x014e, B:71:0x0154), top: B:114:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0154 A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #2 {, blocks: (B:66:0x0148, B:68:0x014c, B:69:0x014e, B:71:0x0154), top: B:114:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0181 A[Catch: all -> 0x019b, TryCatch #4 {, blocks: (B:84:0x017d, B:86:0x0181, B:87:0x0183, B:89:0x0189), top: B:117:0x017d }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0189 A[Catch: all -> 0x019b, TRY_LEAVE, TryCatch #4 {, blocks: (B:84:0x017d, B:86:0x0181, B:87:0x0183, B:89:0x0189), top: B:117:0x017d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00fb, please report this as an issue */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) throws Throwable {
        ᛵᛳᛵᛶ r1;
        ᛶᛵᲇᛴ r5;
        ᛷᛸᛲᛲ r6;
        ᛷᛸᛲᛲ r8;
        ᛵᛱᛵ r0;
        Throwable th;
        ᛴᛸᛸᛱ r4;
        List list;
        int size;
        int i;
        ᲇᛱᲈᛵ r7;
        int i2;
        ᛸᛳᲇᲇ r11;
        ᲇᛸᲇᛶ r12;
        ᛴᛸᛸᛱ r2;
        ᛴᛸᛸᛱ r15;
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛵᛷᛶ(obj);
            default:
                ᛱᲇᛶ r3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                boolean z = this.ᛷᲈᛸᲀ;
                ᛲᛲᛷ r9 = null;
                if (z) {
                    if (!z) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r0 = (ᛵᛱᛵ) this.ᛶᛲᲁᲀ;
                    r1 = (ᛵᛳᛵᛶ) this.ᲁᲈᛳᛸ;
                    try {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                        r0.ᲇᛲᛲᛳ();
                        r15 = (ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ;
                        synchronized (r15.ᲇᛲᛲᛳ) {
                            if (r15.ᛸᛲᛵᲁ == r1) {
                                r15.ᛸᛲᛵᲁ = null;
                            }
                            if (r15.ᛸᛴᲈᛳ() != null) {
                                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("called outside of runRecomposeAndApplyChanges");
                            }
                            break;
                        }
                        ᛶᛵᲇᛴ r16 = ᛴᛸᛸᛱ.ᲇᲈᛷᲈ;
                        ᛳᲁᛲᲁ.ᲈᛴᛱᲇ(((ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ).ᛶᛱᛳᛸ);
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    } catch (Throwable th2) {
                        th = th2;
                        r0.ᲇᛲᛲᛳ();
                        r2 = (ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ;
                        synchronized (r2.ᲇᛲᛲᛳ) {
                            if (r2.ᛸᛲᛵᲁ == r1) {
                                r2.ᛸᛲᛵᲁ = null;
                            }
                            if (r2.ᛸᛴᲈᛳ() != null) {
                                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("called outside of runRecomposeAndApplyChanges");
                                break;
                            }
                            ᛶᛵᲇᛴ r10 = ᛴᛸᛸᛱ.ᲇᲈᛷᲈ;
                            ᛳᲁᛲᲁ.ᲈᛴᛱᲇ(((ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ).ᛶᛱᛳᛸ);
                            throw th;
                        }
                    }
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᲁᲇᛷᛱ r17 = ((ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ).ᛸᛳᛱᛷ();
                r1 = (ᛵᛳᛵᛶ) r17.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
                if (r1 == null) {
                    ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r17, "Current context doesn't contain Job in it: ");
                    return null;
                }
                ᛴᛸᛸᛱ r18 = (ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ;
                ᛶᛵᲇᛴ r13 = ᛴᛸᛸᛱ.ᲇᲈᛷᲈ;
                synchronized (r18.ᲇᛲᛲᛳ) {
                    Throwable th3 = r18.ᲇᛸᛵᛶ;
                    if (th3 != null) {
                        throw th3;
                    }
                    if (((ᛵᛱᲀᛱ) r18.ᛵᲇᛴᲇ.getValue()).compareTo(ᛵᛱᲀᛱ.ᛲᛲᛸᲈ) <= 0) {
                        throw new IllegalStateException("Recomposer shut down");
                    }
                    if (r18.ᛸᛲᛵᲁ != null) {
                        throw new IllegalStateException("Recomposer already running");
                    }
                    r18.ᛸᛲᛵᲁ = r1;
                    if (r18.ᛸᛴᲈᛳ() != null) {
                        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("called outside of runRecomposeAndApplyChanges");
                    }
                }
                ᲁᲈᛳᛸ r14 = new ᲁᲈᛳᛸ((ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ, (byte) 9);
                ᛲᲁᲈᲇ.ᲈᛵᲇᛶ(ᛲᲁᲈᲇ.ᛶᛴᛵᲁ);
                synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                    ᛲᲁᲈᲇ.ᲁᲈᲁᛶ = ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(ᛲᲁᲈᲇ.ᲁᲈᲁᛶ, r14);
                }
                ᛵᛱᛵ r19 = new ᛵᛱᛵ(r14, (byte) 7);
                ᲀᛷᲇᛵ r20 = ((ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ).ᛶᛱᛳᛸ;
                try {
                    do {
                        r5 = ᛴᛸᛸᛱ.ᲇᲈᛷᲈ;
                        r6 = (ᛷᛸᛲᛲ) r5.getValue();
                        ᛱᲇᛵ r21 = ᛱᲇᛵ.ᛷᲈᛸᲀ;
                        ᲇᲀᲀᲇ r22 = r6.ᲁᲈᲁᛶ;
                        if (r22.containsKey(r20)) {
                            r8 = r6;
                        } else if (r6.isEmpty()) {
                            r8 = new ᛷᛸᛲᛲ(r20, r20, r22.ᛶᛴᛵᲁ(r20, new ᛳᛸᛷᛲ(r21, r21)));
                        } else {
                            Object obj2 = r6.ᛲᛲᛸᲈ;
                            r8 = new ᛷᛸᛲᛲ(r6.ᛴᛱᛲᛵ, r20, r22.ᛶᛴᛵᲁ(obj2, new ᛳᛸᛷᛲ(((ᛳᛸᛷᛲ) r22.get(obj2)).ᛶᛴᛵᲁ, r20)).ᛶᛴᛵᲁ(r20, new ᛳᛸᛷᛲ(obj2, r21)));
                        }
                        if (r6 != r8) {
                        }
                        r4 = (ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ;
                        synchronized (r4.ᲇᛲᛲᛳ) {
                            list = r4.ᛲᲀᛳᛶ();
                        }
                        size = list.size();
                        for (i = 0; i < size; i++) {
                            for (Object obj3 : ((ᲇᛸᲇᛶ) list.get(i)).ᛷᲈᛸᲀ.ᲁᲈᲁᛶ) {
                                if (obj3 instanceof ᛸᛳᲇᲇ) {
                                    r11 = (ᛸᛳᲇᲇ) obj3;
                                } else {
                                    r11 = null;
                                }
                                if (r11 == null && (r12 = r11.ᛶᛴᛵᲁ) != null) {
                                    r12.ᛸᛳᛶᲁ(r11, null);
                                }
                            }
                        }
                        r7 = new ᲇᛱᲈᛵ((ᛴᛴᛱᛷ) this.ᛲᛴᲁᛷ, (ᛵᛸᛶᲁ) this.ᲇᲈᛱᛵ, r9, (byte) 13);
                        this.ᲁᲈᛳᛸ = r1;
                        this.ᛶᛲᲁᲀ = r19;
                        this.ᛷᲈᛸᲀ = true;
                        if (ᲀᛷᛷᛱ.ᲁᛱᲇᛳ(r7, this) != r3) {
                            return r3;
                        }
                        r0 = r19;
                        r0.ᲇᛲᛲᛳ();
                        r15 = (ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ;
                        synchronized (r15.ᲇᛲᛲᛳ) {
                            if (r15.ᛸᛲᛵᲁ == r1) {
                                r15.ᛸᛲᛵᲁ = null;
                            }
                            if (r15.ᛸᛴᲈᛳ() != null) {
                                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("called outside of runRecomposeAndApplyChanges");
                                break;
                            }
                            ᛶᛵᲇᛴ r110 = ᛴᛸᛸᛱ.ᲇᲈᛷᲈ;
                            ᛳᲁᛲᲁ.ᲈᛴᛱᲇ(((ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ).ᛶᛱᛳᛸ);
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    } while (!r5.ᛷᲈᛸᲀ(r6, r8));
                    r4 = (ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ;
                    synchronized (r4.ᲇᛲᛲᛳ) {
                        list = r4.ᛲᲀᛳᛶ();
                        size = list.size();
                        while (i < size) {
                            while (i2 < r9) {
                                if (obj3 instanceof ᛸᛳᲇᲇ) {
                                    r11 = (ᛸᛳᲇᲇ) obj3;
                                } else {
                                    r11 = null;
                                }
                                if (r11 == null) {
                                }
                            }
                        }
                        r7 = new ᲇᛱᲈᛵ((ᛴᛴᛱᛷ) this.ᛲᛴᲁᛷ, (ᛵᛸᛶᲁ) this.ᲇᲈᛱᛵ, r9, (byte) 13);
                        this.ᲁᲈᛳᛸ = r1;
                        this.ᛶᛲᲁᲀ = r19;
                        this.ᛷᲈᛸᲀ = true;
                        if (ᲀᛷᛷᛱ.ᲁᛱᲇᛳ(r7, this) != r3) {
                            return r3;
                        }
                        r0 = r19;
                        r0.ᲇᛲᛲᛳ();
                        r15 = (ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ;
                        synchronized (r15.ᲇᛲᛲᛳ) {
                            if (r15.ᛸᛲᛵᲁ == r1) {
                                r15.ᛸᛲᛵᲁ = null;
                            }
                            if (r15.ᛸᛴᲈᛳ() != null) {
                                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("called outside of runRecomposeAndApplyChanges");
                                break;
                            }
                            ᛶᛵᲇᛴ r111 = ᛴᛸᛸᛱ.ᲇᲈᛷᲈ;
                            ᛳᲁᛲᲁ.ᲈᛴᛱᲇ(((ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ).ᛶᛱᛳᛸ);
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    }
                } catch (Throwable th4) {
                    r0 = r19;
                    th = th4;
                    r0.ᲇᛲᛲᛳ();
                    r2 = (ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ;
                    synchronized (r2.ᲇᛲᛲᛳ) {
                        if (r2.ᛸᛲᛵᲁ == r1) {
                            r2.ᛸᛲᛵᲁ = null;
                        }
                        if (r2.ᛸᛴᲈᛳ() != null) {
                            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("called outside of runRecomposeAndApplyChanges");
                        }
                        break;
                    }
                    ᛶᛵᲇᛴ r112 = ᛴᛸᛸᛱ.ᲇᲈᛷᲈ;
                    ᛳᲁᛲᲁ.ᲈᛴᛱᲇ(((ᛴᛸᛸᛱ) this.ᲁᛱᲇᛳ).ᛶᛱᛳᛸ);
                    throw th;
                }
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return ((ᲁᛶᛱᲈ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r12) {
        byte b = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᲇᲈᛱᛵ;
        Object obj3 = this.ᛲᛴᲁᛷ;
        Object obj4 = this.ᲁᛱᲇᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛶᛱᲈ r4 = new ᲁᛶᛱᲈ((ᲁᛸ) obj4, (Context) obj3, (Uri) obj2, r12, (byte) 0);
                r4.ᲁᲈᛳᛸ = obj;
                return r4;
            default:
                ᲁᛶᛱᲈ r3 = new ᲁᛶᛱᲈ((ᛴᛸᛸᛱ) obj4, (ᛴᛴᛱᛷ) obj3, (ᛵᛸᛶᲁ) obj2, r12, (byte) 1);
                r3.ᲁᲈᛳᛸ = obj;
                return r3;
        }
    }
}
