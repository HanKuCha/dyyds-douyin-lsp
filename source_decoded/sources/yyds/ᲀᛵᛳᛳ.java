package yyds;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᛳᛳ extends ᛲᲁᛵᲈ {
    public final /* synthetic */ ᛱᲁᛳᲇ ᛴᛱᛲᛵ;
    public volatile ᛲᲁᛵᲈ ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛷᛷᛶᛶ ᛸᛲᛵᲁ;
    public final /* synthetic */ boolean ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛳᛶᲀᛲ ᲇᛸᛵᛶ;
    public final /* synthetic */ boolean ᲈᛵᲇᛶ;

    public ᲀᛵᛳᛳ(ᛱᲁᛳᲇ r1, boolean z, boolean z2, ᛷᛷᛶᛶ r4, ᛳᛶᲀᛲ r5) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᲈᛵᲇᛶ = z;
        this.ᲇᛲᛲᛳ = z2;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[EDGE_INSN: B:35:0x0084->B:36:0x0088 BREAK  A[LOOP:0: B:25:0x0068->B:46:0x0068]] */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0068 A[SYNTHETIC] */
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r10, Object obj) {
        Iterator it;
        boolean z;
        ᛴᛴᲇᲈ r6;
        ᛲᲁᛵᲈ r7;
        if (this.ᲇᛲᛲᛳ) {
            r10.ᲇᲈᛱᛵ();
            return;
        }
        ᛲᲁᛵᲈ r0 = this.ᛶᛴᛵᲁ;
        if (r0 == null) {
            ᛷᛷᛶᛶ r1 = this.ᛸᛲᛵᲁ;
            ᛴᛴᲇᲈ r2 = this.ᛴᛱᛲᛵ;
            ᛳᛶᲀᛲ r3 = this.ᲇᛸᛵᛶ;
            ᲇᛲᛲᲇ r4 = r1.ᛸᛲᛵᲁ;
            if (r2 == ᲇᛲᛲᲇ.ᲁᲈᲁᛶ) {
                r4.getClass();
            } else {
                Class cls = r3.ᛶᛴᛵᲁ;
                ᛴᛴᲇᲈ r8 = (ᛴᛴᲇᲈ) r4.ᛲᛲᛸᲈ.get(cls);
                if (r8 == null) {
                    ᛱᛴᲈᛷ r9 = (ᛱᛴᲈᛷ) cls.getAnnotation(ᛱᛴᲈᛷ.class);
                    if (r9 != null) {
                        Class clsValue = r9.value();
                        if (ᛴᛴᲇᲈ.class.isAssignableFrom(clsValue)) {
                            ᛴᛴᲇᲈ r11 = (ᛴᛴᲇᲈ) r4.ᛴᛱᛲᛵ.ᛵᲇᛴᲇ(new ᛳᛶᲀᛲ(clsValue), true).ᲈᛵᲇᛶ();
                            ᛴᛴᲇᲈ r5 = (ᛴᛴᲇᲈ) r4.ᛲᛲᛸᲈ.putIfAbsent(cls, r11);
                            if (r5 != null) {
                                r11 = r5;
                            }
                            if (r11 == r2) {
                            }
                        }
                    }
                } else if (r8 == r2) {
                }
                it = r1.ᲇᛸᛵᛶ.iterator();
                z = false;
                while (true) {
                    if (it.hasNext()) {
                        if (!z) {
                            r0 = r1.ᲇᛸᛵᛶ(r3);
                            break;
                        } else {
                            ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(r3, "GSON cannot serialize or deserialize ");
                            return;
                        }
                    }
                    r6 = (ᛴᛴᲇᲈ) it.next();
                    if (!z) {
                        r7 = r6.ᛶᛴᛵᲁ(r1, r3);
                        if (r7 != null) {
                            r0 = r7;
                            break;
                        }
                    } else if (r6 == r2) {
                        z = true;
                    }
                }
                this.ᛶᛴᛵᲁ = r0;
            }
            r2 = r4;
            it = r1.ᲇᛸᛵᛶ.iterator();
            z = false;
            while (true) {
                if (it.hasNext()) {
                    if (!z) {
                        r0 = r1.ᲇᛸᛵᛶ(r3);
                        break;
                    } else {
                        ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(r3, "GSON cannot serialize or deserialize ");
                        return;
                    }
                }
                r6 = (ᛴᛴᲇᲈ) it.next();
                if (!z) {
                    r7 = r6.ᛶᛴᛵᲁ(r1, r3);
                    if (r7 != null) {
                        r0 = r7;
                        break;
                    }
                } else if (r6 == r2) {
                    z = true;
                }
            }
            this.ᛶᛴᛵᲁ = r0;
        }
        r0.ᲇᛲᛲᛳ(r10, obj);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085 A[EDGE_INSN: B:35:0x0085->B:36:0x0089 BREAK  A[LOOP:0: B:25:0x0069->B:46:0x0069]] */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0069 A[SYNTHETIC] */
    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r11) throws IOException {
        Iterator it;
        boolean z;
        ᛴᛴᲇᲈ r7;
        ᛲᲁᛵᲈ r8;
        if (this.ᲈᛵᲇᛶ) {
            r11.ᛴᛸᲁᛷ();
            return null;
        }
        ᛲᲁᛵᲈ r0 = this.ᛶᛴᛵᲁ;
        if (r0 == null) {
            ᛷᛷᛶᛶ r1 = this.ᛸᛲᛵᲁ;
            ᛴᛴᲇᲈ r2 = this.ᛴᛱᛲᛵ;
            ᛳᛶᲀᛲ r3 = this.ᲇᛸᛵᛶ;
            ᲇᛲᛲᲇ r4 = r1.ᛸᛲᛵᲁ;
            if (r2 == ᲇᛲᛲᲇ.ᲁᲈᲁᛶ) {
                r4.getClass();
            } else {
                Class cls = r3.ᛶᛴᛵᲁ;
                ᛴᛴᲇᲈ r9 = (ᛴᛴᲇᲈ) r4.ᛲᛲᛸᲈ.get(cls);
                if (r9 == null) {
                    ᛱᛴᲈᛷ r10 = (ᛱᛴᲈᛷ) cls.getAnnotation(ᛱᛴᲈᛷ.class);
                    if (r10 != null) {
                        Class clsValue = r10.value();
                        if (ᛴᛴᲇᲈ.class.isAssignableFrom(clsValue)) {
                            ᛴᛴᲇᲈ r12 = (ᛴᛴᲇᲈ) r4.ᛴᛱᛲᛵ.ᛵᲇᛴᲇ(new ᛳᛶᲀᛲ(clsValue), true).ᲈᛵᲇᛶ();
                            ᛴᛴᲇᲈ r5 = (ᛴᛴᲇᲈ) r4.ᛲᛲᛸᲈ.putIfAbsent(cls, r12);
                            if (r5 != null) {
                                r12 = r5;
                            }
                            if (r12 == r2) {
                            }
                        }
                    }
                } else if (r9 == r2) {
                }
                it = r1.ᲇᛸᛵᛶ.iterator();
                z = false;
                while (true) {
                    if (it.hasNext()) {
                        if (!z) {
                            r0 = r1.ᲇᛸᛵᛶ(r3);
                            break;
                        }
                        ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(r3, "GSON cannot serialize or deserialize ");
                        return null;
                    }
                    r7 = (ᛴᛴᲇᲈ) it.next();
                    if (!z) {
                        r8 = r7.ᛶᛴᛵᲁ(r1, r3);
                        if (r8 != null) {
                            r0 = r8;
                            break;
                        }
                    } else if (r7 == r2) {
                        z = true;
                    }
                }
                this.ᛶᛴᛵᲁ = r0;
            }
            r2 = r4;
            it = r1.ᲇᛸᛵᛶ.iterator();
            z = false;
            while (true) {
                if (it.hasNext()) {
                    if (!z) {
                        r0 = r1.ᲇᛸᛵᛶ(r3);
                        break;
                    }
                    ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(r3, "GSON cannot serialize or deserialize ");
                    return null;
                }
                r7 = (ᛴᛴᲇᲈ) it.next();
                if (!z) {
                    r8 = r7.ᛶᛴᛵᲁ(r1, r3);
                    if (r8 != null) {
                        r0 = r8;
                        break;
                    }
                } else if (r7 == r2) {
                    z = true;
                }
            }
            this.ᛶᛴᛵᲁ = r0;
        }
        return r0.ᲈᛵᲇᛶ(r11);
    }
}
