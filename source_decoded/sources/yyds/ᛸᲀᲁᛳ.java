package yyds;

import com.ss.android.ugc.awemes.WardDatabase_Impl;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᲁᛳ {
    public static final String[] ᛷᲈᛸᲀ = {"INSERT", "UPDATE", "DELETE"};
    public Object ᛲᛲᛸᲈ;
    public Object ᛴᛱᛲᛵ;
    public boolean ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public Object ᛸᛳᛱᛷ;
    public ᛵᛲᛱᛴ ᲀᛵᛵᲁ;
    public Object ᲁᲈᲁᛶ;
    public Object ᲇᛲᛲᛳ;
    public ᲀᛸᲁᛱ ᲇᛸᛵᛶ;
    public Object ᲈᛵᲇᛶ;

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x008b -> B:19:0x008e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object ᛲᛲᛸᲈ(yyds.ᛲᛲᛶᛱ r8, int r9, yyds.ᲀᛶᛲᲀ r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof yyds.ᛴᛷᛸ
            if (r0 == 0) goto L13
            r0 = r10
            yyds.ᛴᛷᛸ r0 = (yyds.ᛴᛷᛸ) r0
            int r1 = r0.ᲇᲈᛱᛵ
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.ᲇᲈᛱᛵ = r1
            goto L18
        L13:
            yyds.ᛴᛷᛸ r0 = new yyds.ᛴᛷᛸ
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.ᲁᛱᲇᛳ
            int r1 = r0.ᲇᲈᛱᛵ
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            byte r7 = r0.ᛶᛲᲁᲀ
            int r8 = r0.ᲁᲈᛳᛸ
            java.lang.String[] r9 = r0.ᛷᲈᛸᲀ
            java.lang.String r1 = r0.ᲀᛵᛵᲁ
            yyds.ᛲᛲᛶᛱ r3 = r0.ᛸᛳᛱᛷ
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r10)
            r10 = r9
            r9 = r3
            goto L8e
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            yyds.ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(r7)
            r7 = 0
            return r7
        L38:
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r10)
            java.lang.Object r7 = r7.ᛴᛱᛲᛵ
            java.lang.String[] r7 = (java.lang.String[]) r7
            r7 = r7[r9]
            java.lang.String[] r9 = yyds.ᛸᲀᲁᛳ.ᛷᲈᛸᲀ
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4c:
            if (r8 >= r7) goto L90
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r4.<init>(r5)
            r4.append(r3)
            r3 = 96
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.ᛸᛳᛱᛷ = r9
            r0.ᲀᛵᛵᲁ = r1
            r0.ᛷᲈᛸᲀ = r10
            r0.ᲁᲈᛳᛸ = r8
            r0.ᛶᛲᲁᲀ = r7
            r0.ᲇᲈᛱᛵ = r2
            java.lang.Object r3 = yyds.ᛲᛸᛸᛲ.ᲁᲈᛳᛸ(r9, r3, r0)
            yyds.ᛱᲇᛶ r4 = yyds.ᛱᲇᛶ.ᛴᛱᛲᛵ
            if (r3 != r4) goto L8e
            return r4
        L8e:
            int r8 = r8 + r2
            goto L4c
        L90:
            yyds.ᛲᛱᛴᲀ r7 = yyds.ᛲᛱᛴᲀ.ᛶᛴᛵᲁ
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛸᲀᲁᛳ.ᛲᛲᛸᲈ(yyds.ᛲᛲᛶᛱ, int, yyds.ᲀᛶᛲᲀ):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0081  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        if (yyds.ᛲᛸᛸᛲ.ᲁᲈᛳᛸ(r13, r15, r0) != r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e1, code lost:
    
        if (yyds.ᛲᛸᛸᛲ.ᲁᲈᛳᛸ(r7, r15, r0) == r4) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e3, code lost:
    
        return r4;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00e1 -> B:27:0x00e4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛴᛱᛲᛵ(ᛲᛲᛶᛱ r13, int i, ᲀᛶᛲᲀ r15) {
        ᛳᲇᛵᲈ r0;
        int i2;
        int i3;
        String[] strArr;
        ᛲᛲᛶᛱ r7;
        byte b;
        String str;
        String str2;
        if (r15 instanceof ᛳᲇᛵᲈ) {
            r0 = (ᛳᲇᛵᲈ) r15;
            int i4 = r0.ᛵᛷᛶ;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r0.ᛵᛷᛶ = i4 - Integer.MIN_VALUE;
            } else {
                r0 = new ᛳᲇᛵᲈ(this, r15);
            }
        } else {
            r0 = new ᛳᲇᛵᲈ(this, r15);
        }
        Object obj = r0.ᛲᛴᲁᛷ;
        int i5 = r0.ᛵᛷᛶ;
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i5 != 0) {
            if (i5 == 1) {
                i = r0.ᲁᲈᛳᛸ;
                r13 = r0.ᛸᛳᛱᛷ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } else {
                if (i5 != 2) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b = r0.ᲁᛱᲇᛳ;
                i3 = r0.ᛶᛲᲁᲀ;
                i2 = r0.ᲁᲈᛳᛸ;
                strArr = r0.ᛷᲈᛸᲀ;
                str = r0.ᲀᛵᛵᲁ;
                r7 = r0.ᛸᛳᛱᛷ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            i3++;
            if (i3 < b) {
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            String str3 = strArr[i3];
            if (this.ᛶᛴᛵᲁ) {
                str2 = "TEMP";
            } else {
                str2 = "";
            }
            String str4 = "CREATE " + str2 + " TRIGGER IF NOT EXISTS `" + ("room_table_modification_trigger_" + str + '_' + str3) + "` AFTER " + str3 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i2 + " AND invalidated = 0; END";
            r0.ᛸᛳᛱᛷ = r7;
            r0.ᲀᛵᛵᲁ = str;
            r0.ᛷᲈᛸᲀ = strArr;
            r0.ᲁᲈᛳᛸ = i2;
            r0.ᛶᛲᲁᲀ = i3;
            r0.ᲁᛱᲇᛳ = b;
            r0.ᛵᛷᛶ = 2;
        } else {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            String str5 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)";
            r0.ᛸᛳᛱᛷ = r13;
            r0.ᲁᲈᛳᛸ = i;
            r0.ᛵᛷᛶ = 1;
        }
        String str6 = ((String[]) this.ᛴᛱᛲᛵ)[i];
        i2 = i;
        i3 = 0;
        strArr = ᛷᲈᛸᲀ;
        r7 = r13;
        b = 3;
        str = str6;
        if (i3 < b) {
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        String str7 = strArr[i3];
        if (this.ᛶᛴᛵᲁ) {
            str2 = "TEMP";
        } else {
            str2 = "";
        }
        String str8 = "CREATE " + str2 + " TRIGGER IF NOT EXISTS `" + ("room_table_modification_trigger_" + str + '_' + str7) + "` AFTER " + str7 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i2 + " AND invalidated = 0; END";
        r0.ᛸᛳᛱᛷ = r7;
        r0.ᲀᛵᛵᲁ = str;
        r0.ᛷᲈᛸᲀ = strArr;
        r0.ᲁᲈᛳᛸ = i2;
        r0.ᛶᛲᲁᲀ = i3;
        r0.ᲁᛱᲇᛳ = b;
        r0.ᛵᛷᛶ = 2;
    }

    public final ᛵᛶᛲᛵ ᛶᛴᛵᲁ() {
        ᲀᛸᲁᛱ r2;
        ᲀᛸᲁᛱ r7 = (ᲀᛸᲁᛱ) this.ᛴᛱᛲᛵ;
        if (r7 != null) {
            r2 = (ᲀᛸᲁᛱ) this.ᲁᲈᲁᛶ;
            if (r2 == null) {
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Color ", (String) this.ᲈᛵᲇᛶ, " has background defined, but contrastCurve is not defined."));
                return null;
            }
        } else {
            if (((ᲀᛸᲁᛱ) this.ᛲᛲᛸᲈ) != null) {
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Color ", (String) this.ᲈᛵᲇᛶ, " has secondBackground defined, but background is not defined."));
                return null;
            }
            r2 = (ᲀᛸᲁᛱ) this.ᲁᲈᲁᛶ;
            if (r2 != null) {
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Color ", (String) this.ᲈᛵᲇᛶ, " has contrastCurve defined, but background is not defined."));
                return null;
            }
        }
        ᲀᛸᲁᛱ r9 = r2;
        ᲀᛸᲁᛱ r0 = (ᲀᛸᲁᛱ) this.ᛸᛲᛵᲁ;
        if (r0 == null) {
            r0 = r7 == null ? new ᲀᛴᲀᲀ((byte) 15) : new ᲇᲁᲁᲀ(r7, (byte) 2);
        }
        return new ᛵᛶᛲᛵ((String) this.ᲈᛵᲇᛶ, (ᲀᛸᲁᛱ) this.ᲇᛲᛲᛳ, r0, this.ᛶᛴᛵᲁ, this.ᲇᛸᛵᛶ, r7, (ᲀᛸᲁᛱ) this.ᛲᛲᛸᲈ, r9, (ᲀᛸᲁᛱ) this.ᛸᛳᛱᛷ, (ᛵᲈᲁᛷ) this.ᲀᛵᛵᲁ);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object ᛸᛲᛵᲁ(ᲀᛶᛲᲀ r12) throws Throwable {
        ᛶᛱᛴᲇ r1;
        ᛸᲀᲈᛷ r0;
        Object value;
        int[] iArr;
        WardDatabase_Impl wardDatabase_Impl = (WardDatabase_Impl) this.ᲈᛵᲇᛶ;
        if (r12 instanceof ᛶᛱᛴᲇ) {
            r1 = (ᛶᛱᛴᲇ) r12;
            int i = r1.ᲁᲈᛳᛸ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᲁᲈᛳᛸ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᛶᛱᛴᲇ(this, r12);
            }
        } else {
            r1 = new ᛶᛱᛴᲇ(this, r12);
        }
        Object obj = r1.ᲀᛵᛵᲁ;
        int i2 = r1.ᲁᲈᛳᛸ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛸᲀᲈᛷ r13 = wardDatabase_Impl.ᛲᛲᛸᲈ;
            boolean z = r13.ᲇᛸᛵᛶ();
            ᛳᛳᛸᛴ r6 = ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;
            if (!z) {
                return r6;
            }
            try {
                if (!((AtomicBoolean) this.ᛸᛳᛱᛷ).compareAndSet(true, false) || !((Boolean) ((ᛷᛲᲁᛶ) this.ᲀᛵᛵᲁ).ᲈᛵᲇᛶ()).booleanValue()) {
                    r13.ᲁᛳᛵᲀ();
                    return r6;
                }
                ᛳᲁᛱᲀ r2 = new ᛳᲁᛱᲀ(this, null);
                r1.ᛸᛳᛱᛷ = r13;
                r1.ᲁᲈᛳᛸ = 1;
                Object obj2 = wardDatabase_Impl.ᛶᛲᲁᲀ(false, r2, r1);
                ᛱᲇᛶ r3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj2 == r3) {
                    return r3;
                }
                r0 = r13;
                obj = obj2;
            } catch (Throwable th) {
                th = th;
                r0 = r13;
                r0.ᲁᛳᛵᲀ();
                throw th;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r0 = r1.ᛸᛳᛱᛷ;
            try {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            } catch (Throwable th2) {
                th = th2;
                r0.ᲁᛳᛵᲀ();
                throw th;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            ᛷᛲᛴᛵ r4 = (ᛷᛲᛴᛵ) this.ᲁᲈᲁᛶ;
            if (!set.isEmpty()) {
                ᛶᛵᲇᛴ r5 = (ᛶᛵᲇᛴ) r4.ᛲᛲᛸᲈ;
                do {
                    value = r5.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                    ᛸᛲᲈᛴ r7 = ᛳᛲᛵᲁ.ᲇᛸᛵᛶ;
                    if (value == null) {
                        value = r7;
                    }
                } while (!r5.ᛷᲈᛸᲀ(value, iArr));
            }
            ((ᛶᛲᲈᲈ) this.ᲇᛸᛵᛶ).ᲁᲈᲁᛶ(set);
        }
        r0.ᲁᛳᛵᲀ();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object ᲁᲈᲁᛶ(ᲀᛶᛲᲀ r8) throws Throwable {
        ᲁᲀᛸᛵ r1;
        Throwable th;
        ᛸᲀᲈᛷ r7;
        WardDatabase_Impl wardDatabase_Impl = (WardDatabase_Impl) this.ᲈᛵᲇᛶ;
        if (r8 instanceof ᲁᲀᛸᛵ) {
            r1 = (ᲁᲀᛸᛵ) r8;
            int i = r1.ᲁᲈᛳᛸ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᲁᲈᛳᛸ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᲁᲀᛸᛵ(this, r8);
            }
        } else {
            r1 = new ᲁᲀᛸᛵ(this, r8);
        }
        Object obj = r1.ᲀᛵᛵᲁ;
        int i2 = r1.ᲁᲈᛳᛸ;
        ᛲᛲᛷ r3 = null;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛸᲀᲈᛷ r9 = wardDatabase_Impl.ᛲᛲᛸᲈ;
            if (r9.ᲇᛸᛵᛶ()) {
                try {
                    ᛶᛴᛷᲀ r2 = new ᛶᛴᛷᲀ(this, r3, (byte) 4);
                    r1.ᛸᛳᛱᛷ = r9;
                    r1.ᲁᲈᛳᛸ = 1;
                    Object obj2 = wardDatabase_Impl.ᛶᛲᲁᲀ(false, r2, r1);
                    ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                    if (obj2 == r0) {
                        return r0;
                    }
                    r7 = r9;
                    r7.ᲁᛳᛵᲀ();
                } catch (Throwable th2) {
                    th = th2;
                    r7 = r9;
                    r7.ᲁᛳᛵᲀ();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r7 = r1.ᛸᛳᛱᛷ;
            try {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r7.ᲁᛳᛵᲀ();
            } catch (Throwable th3) {
                th = th3;
                r7.ᲁᛳᛵᲀ();
                throw th;
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public final ᛸᲀᲁᛳ ᲇᛲᛲᛳ(ᛵᛶᛲᛵ r7) {
        String str = (String) this.ᲈᛵᲇᛶ;
        String str2 = r7.ᛶᛴᛵᲁ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, str2)) {
            ᛶᲀᲁᛲ.ᲁᲈᛳᛸ("Attempting to extend color ", (String) this.ᲈᛵᲇᛶ, " with color ", str2, " of different name for spec version SPEC_2025.");
            return null;
        }
        boolean z = this.ᛶᛴᛵᲁ;
        boolean z2 = r7.ᛸᛲᛵᲁ;
        String str3 = (String) this.ᲈᛵᲇᛶ;
        if (z == z2) {
            ᛸᲀᲁᛳ r1 = new ᛸᲀᲁᛳ();
            r1.ᲈᛵᲇᛶ = str3;
            r1.ᛶᛴᛵᲁ = z;
            r1.ᲇᛲᛲᛳ = new ᛵᲈᲁᛷ(r7, this, (byte) 0);
            r1.ᛸᛲᛵᲁ = new ᛵᲈᲁᛷ(r7, this, (byte) 1);
            r1.ᲇᛸᛵᛶ = new ᛵᲈᲁᛷ(r7, this, (byte) 2);
            r1.ᛴᛱᛲᛵ = new ᛵᲈᲁᛷ(r7, this, (byte) 3);
            r1.ᛲᛲᛸᲈ = new ᛵᲈᲁᛷ(r7, this, (byte) 4);
            r1.ᲁᲈᲁᛶ = new ᛵᲈᲁᛷ(r7, this, (byte) 5);
            r1.ᛸᛳᛱᛷ = new ᛵᲈᲁᛷ(r7, this, (byte) 6);
            r1.ᲀᛵᛵᲁ = new ᛵᲈᲁᛷ(r7, this, (byte) 7);
            return r1;
        }
        throw new IllegalArgumentException(("Attempting to extend color " + str3 + " as a " + (z ? "background" : "foreground") + " with color " + str2 + " as a " + (z2 ? "background" : "foreground") + " for spec version SPEC_2025.").toString());
    }

    public final void ᲇᛸᛵᛶ(ᛸᛴᛴᲁ r5, ᛸᛴᛴᲁ r6) {
        if (((AtomicBoolean) this.ᛸᛳᛱᛷ).compareAndSet(false, true)) {
            ᛲᲁᲇᛱ r7 = ((WardDatabase_Impl) this.ᲈᛵᲇᛶ).ᛶᛴᛵᲁ;
            ᛲᛲᛷ r0 = null;
            if (r7 == null) {
                r7 = null;
            }
            ᛸᲁᲇᛱ.ᛵᛷᛶ(2, new ᛷᲁᛶᛷ(ᛷᲁᛶᛷ.ᛲᛲᛸᲈ), r7, new ᛵᛱᛲᛴ(this, r6, r0, (byte) 15));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲈᛵᲇᛶ(ᛲᛲᛶᛱ r5, ᲀᛶᛲᲀ r6) {
        ᛳᛳᛸᛷ r0;
        if (r6 instanceof ᛳᛳᛸᛷ) {
            r0 = (ᛳᛳᛸᛷ) r6;
            int i = r0.ᲁᲈᛳᛸ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᲁᲈᛳᛸ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛳᛳᛸᛷ(this, r6);
            }
        } else {
            r0 = new ᛳᛳᛸᛷ(this, r6);
        }
        Object obj = r0.ᲀᛵᛵᲁ;
        int i2 = r0.ᲁᲈᛳᛸ;
        ᛱᲇᛶ r3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛳᛵᲀᛸ r4 = new ᛳᛵᲀᛸ((byte) 10);
            r0.ᛸᛳᛱᛷ = r5;
            r0.ᲁᲈᛳᛸ = 1;
            obj = r5.ᲈᛵᲇᛶ("SELECT * FROM room_table_modification_log WHERE invalidated = 1", r4, r0);
            if (obj != r3) {
            }
            return r3;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) r0.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            return set;
        }
        r5 = (ᛲᛲᛶᛱ) r0.ᛸᛳᛱᛷ;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        Set set2 = (Set) obj;
        if (!set2.isEmpty()) {
            r0.ᛸᛳᛱᛷ = set2;
            r0.ᲁᲈᛳᛸ = 2;
            if (ᛲᛸᛸᛲ.ᲁᲈᛳᛸ(r5, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", r0) == r3) {
                return r3;
            }
        }
        return set2;
    }
}
