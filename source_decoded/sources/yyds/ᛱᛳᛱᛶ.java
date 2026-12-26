package yyds;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛱᛶ extends AbstractMap implements Serializable {
    public static final ᲁᛶᛳᲈ ᲁᛱᲇᛳ = new ᲁᛶᛳᲈ(24);
    public final boolean ᛲᛲᛸᲈ;
    public ᲈᛷᛱᛲ ᛶᛲᲁᲀ;
    public final ᲀᛲᛲᛷ ᛷᲈᛸᲀ;
    public ᲈᛷᛱᛲ ᲁᲈᛳᛸ;
    public ᲀᛲᛲᛷ ᲁᲈᲁᛶ;
    public int ᛸᛳᛱᛷ = 0;
    public int ᲀᛵᛵᲁ = 0;
    public final ᲁᛶᛳᲈ ᛴᛱᛲᛵ = ᲁᛱᲇᛳ;

    public ᛱᛳᛱᛶ(boolean z) {
        this.ᛲᛲᛸᲈ = z;
        this.ᛷᲈᛸᲀ = new ᲀᛲᛲᛷ(z);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.ᲁᲈᲁᛶ = null;
        this.ᛸᛳᛱᛷ = 0;
        this.ᲀᛵᛵᲁ++;
        ᲀᛲᛲᛷ r1 = this.ᛷᲈᛸᲀ;
        r1.ᲀᛵᛵᲁ = r1;
        r1.ᛸᛳᛱᛷ = r1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        ᲀᛲᛲᛷ r1 = null;
        if (obj != null) {
            try {
                r1 = ᛶᛴᛵᲁ(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return r1 != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        ᲈᛷᛱᛲ r0 = this.ᲁᲈᛳᛸ;
        if (r0 != null) {
            return r0;
        }
        ᲈᛷᛱᛲ r1 = new ᲈᛷᛱᛲ(this, (byte) 0);
        this.ᲁᲈᛳᛸ = r1;
        return r1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        ᲀᛲᛲᛷ r2;
        if (obj != null) {
            try {
                r2 = ᛶᛴᛵᲁ(obj, false);
            } catch (ClassCastException unused) {
                r2 = null;
            }
        } else {
            r2 = null;
        }
        if (r2 != null) {
            return r2.ᛶᛲᲁᲀ;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        ᲈᛷᛱᛲ r0 = this.ᛶᛲᲁᲀ;
        if (r0 != null) {
            return r0;
        }
        ᲈᛷᛱᛲ r1 = new ᲈᛷᛱᛲ(this, (byte) 1);
        this.ᛶᛲᲁᲀ = r1;
        return r1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("key == null");
            return null;
        }
        if (obj2 == null && !this.ᛲᛲᛸᲈ) {
            ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("value == null");
            return null;
        }
        ᲀᛲᛲᛷ r2 = ᛶᛴᛵᲁ(obj, true);
        Object obj3 = r2.ᛶᛲᲁᲀ;
        r2.ᛶᛲᲁᲀ = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        ᲀᛲᛲᛷ r3;
        if (obj != null) {
            try {
                r3 = ᛶᛴᛵᲁ(obj, false);
            } catch (ClassCastException unused) {
                r3 = null;
            }
        } else {
            r3 = null;
        }
        if (r3 != null) {
            ᲇᛲᛲᛳ(r3, true);
        }
        if (r3 != null) {
            return r3.ᛶᛲᲁᲀ;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.ᛸᛳᛱᛷ;
    }

    public final void ᛴᛱᛲᛵ(ᲀᛲᛲᛷ r5) {
        ᲀᛲᛲᛷ r0 = r5.ᛲᛲᛸᲈ;
        ᲀᛲᛲᛷ r1 = r5.ᲁᲈᲁᛶ;
        ᲀᛲᛲᛷ r2 = r0.ᛲᛲᛸᲈ;
        ᲀᛲᛲᛷ r3 = r0.ᲁᲈᲁᛶ;
        r5.ᛲᛲᛸᲈ = r3;
        if (r3 != null) {
            r3.ᛴᛱᛲᛵ = r5;
        }
        ᛸᛲᛵᲁ(r5, r0);
        r0.ᲁᲈᲁᛶ = r5;
        r5.ᛴᛱᛲᛵ = r0;
        int iMax = Math.max(r1 != null ? r1.ᲁᛱᲇᛳ : 0, r3 != null ? r3.ᲁᛱᲇᛳ : 0) + 1;
        r5.ᲁᛱᲇᛳ = iMax;
        r0.ᲁᛱᲇᛳ = Math.max(iMax, r2 != null ? r2.ᲁᛱᲇᛳ : 0) + 1;
    }

    public final ᲀᛲᛲᛷ ᛶᛴᛵᲁ(Object obj, boolean z) {
        int iCompareTo;
        ᲀᛲᛲᛷ r6;
        ᲀᛲᛲᛷ r0 = this.ᲁᲈᲁᛶ;
        ᲁᛶᛳᲈ r2 = ᲁᛱᲇᛳ;
        ᲁᛶᛳᲈ r3 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            Comparable comparable = r3 == r2 ? (Comparable) obj : null;
            while (true) {
                Object obj2 = r0.ᛷᲈᛸᲀ;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : r3.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return r0;
                }
                ᲀᛲᛲᛷ r7 = iCompareTo < 0 ? r0.ᛲᛲᛸᲈ : r0.ᲁᲈᲁᛶ;
                if (r7 == null) {
                    break;
                }
                r0 = r7;
            }
        } else {
            iCompareTo = 0;
        }
        ᲀᛲᛲᛷ r8 = r0;
        if (!z) {
            return null;
        }
        ᲀᛲᛲᛷ r10 = this.ᛷᲈᛸᲀ;
        if (r8 != null) {
            r6 = new ᲀᛲᛲᛷ(this.ᛲᛲᛸᲈ, r8, obj, r10, r10.ᲀᛵᛵᲁ);
            if (iCompareTo < 0) {
                r8.ᛲᛲᛸᲈ = r6;
            } else {
                r8.ᲁᲈᲁᛶ = r6;
            }
            ᲈᛵᲇᛶ(r8, true);
        } else {
            if (r3 == r2 && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            r6 = new ᲀᛲᛲᛷ(this.ᛲᛲᛸᲈ, r8, obj, r10, r10.ᲀᛵᛵᲁ);
            this.ᲁᲈᲁᛶ = r6;
        }
        this.ᛸᛳᛱᛷ++;
        this.ᲀᛵᛵᲁ++;
        return r6;
    }

    public final void ᛸᛲᛵᲁ(ᲀᛲᛲᛷ r3, ᲀᛲᛲᛷ r4) {
        ᲀᛲᛲᛷ r0 = r3.ᛴᛱᛲᛵ;
        r3.ᛴᛱᛲᛵ = null;
        if (r4 != null) {
            r4.ᛴᛱᛲᛵ = r0;
        }
        if (r0 == null) {
            this.ᲁᲈᲁᛶ = r4;
        } else if (r0.ᛲᛲᛸᲈ == r3) {
            r0.ᛲᛲᛸᲈ = r4;
        } else {
            r0.ᲁᲈᲁᛶ = r4;
        }
    }

    public final void ᲇᛲᛲᛳ(ᲀᛲᛲᛷ r6, boolean z) {
        int i;
        if (z) {
            ᲀᛲᛲᛷ r7 = r6.ᲀᛵᛵᲁ;
            r7.ᛸᛳᛱᛷ = r6.ᛸᛳᛱᛷ;
            r6.ᛸᛳᛱᛷ.ᲀᛵᛵᲁ = r7;
        }
        ᲀᛲᛲᛷ r8 = r6.ᛲᛲᛸᲈ;
        ᲀᛲᛲᛷ r0 = r6.ᲁᲈᲁᛶ;
        ᲀᛲᛲᛷ r1 = r6.ᛴᛱᛲᛵ;
        int i2 = 0;
        if (r8 != null) {
            if (r0 != null) {
                if (r8.ᲁᛱᲇᛳ > r0.ᲁᛱᲇᛳ) {
                    ᲀᛲᛲᛷ r2 = r8;
                    while (true) {
                        r2 = r2.ᲁᲈᲁᛶ;
                        if (r2 == null) {
                            break;
                        } else {
                            r8 = r2;
                        }
                    }
                } else {
                    ᲀᛲᛲᛷ r9 = r0;
                    while (true) {
                        r9 = r9.ᛲᛲᛸᲈ;
                        if (r9 == null) {
                            break;
                        } else {
                            r0 = r9;
                        }
                    }
                    r8 = r0;
                }
                ᲇᛲᛲᛳ(r8, false);
                ᲀᛲᛲᛷ r3 = r6.ᛲᛲᛸᲈ;
                if (r3 != null) {
                    i = r3.ᲁᛱᲇᛳ;
                    r8.ᛲᛲᛸᲈ = r3;
                    r3.ᛴᛱᛲᛵ = r8;
                    r6.ᛲᛲᛸᲈ = null;
                } else {
                    i = 0;
                }
                ᲀᛲᛲᛷ r4 = r6.ᲁᲈᲁᛶ;
                if (r4 != null) {
                    i2 = r4.ᲁᛱᲇᛳ;
                    r8.ᲁᲈᲁᛶ = r4;
                    r4.ᛴᛱᛲᛵ = r8;
                    r6.ᲁᲈᲁᛶ = null;
                }
                r8.ᲁᛱᲇᛳ = Math.max(i, i2) + 1;
                ᛸᛲᛵᲁ(r6, r8);
                return;
            }
            ᛸᛲᛵᲁ(r6, r8);
            r6.ᛲᛲᛸᲈ = null;
        } else if (r0 != null) {
            ᛸᛲᛵᲁ(r6, r0);
            r6.ᲁᲈᲁᛶ = null;
        } else {
            ᛸᛲᛵᲁ(r6, null);
        }
        ᲈᛵᲇᛶ(r1, false);
        this.ᛸᛳᛱᛷ--;
        this.ᲀᛵᛵᲁ++;
    }

    public final void ᲇᛸᛵᛶ(ᲀᛲᛲᛷ r5) {
        ᲀᛲᛲᛷ r0 = r5.ᛲᛲᛸᲈ;
        ᲀᛲᛲᛷ r1 = r5.ᲁᲈᲁᛶ;
        ᲀᛲᛲᛷ r2 = r1.ᛲᛲᛸᲈ;
        ᲀᛲᛲᛷ r3 = r1.ᲁᲈᲁᛶ;
        r5.ᲁᲈᲁᛶ = r2;
        if (r2 != null) {
            r2.ᛴᛱᛲᛵ = r5;
        }
        ᛸᛲᛵᲁ(r5, r1);
        r1.ᛲᛲᛸᲈ = r5;
        r5.ᛴᛱᛲᛵ = r1;
        int iMax = Math.max(r0 != null ? r0.ᲁᛱᲇᛳ : 0, r2 != null ? r2.ᲁᛱᲇᛳ : 0) + 1;
        r5.ᲁᛱᲇᛳ = iMax;
        r1.ᲁᛱᲇᛳ = Math.max(iMax, r3 != null ? r3.ᲁᛱᲇᛳ : 0) + 1;
    }

    public final void ᲈᛵᲇᛶ(ᲀᛲᛲᛷ r8, boolean z) {
        while (r8 != null) {
            ᲀᛲᛲᛷ r0 = r8.ᛲᛲᛸᲈ;
            ᲀᛲᛲᛷ r1 = r8.ᲁᲈᲁᛶ;
            int i = r0 != null ? r0.ᲁᛱᲇᛳ : 0;
            int i2 = r1 != null ? r1.ᲁᛱᲇᛳ : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                ᲀᛲᛲᛷ r2 = r1.ᛲᛲᛸᲈ;
                ᲀᛲᛲᛷ r3 = r1.ᲁᲈᲁᛶ;
                int i4 = (r2 != null ? r2.ᲁᛱᲇᛳ : 0) - (r3 != null ? r3.ᲁᛱᲇᛳ : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    ᲇᛸᛵᛶ(r8);
                } else {
                    ᛴᛱᛲᛵ(r1);
                    ᲇᛸᛵᛶ(r8);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                ᲀᛲᛲᛷ r4 = r0.ᛲᛲᛸᲈ;
                ᲀᛲᛲᛷ r5 = r0.ᲁᲈᲁᛶ;
                int i5 = (r4 != null ? r4.ᲁᛱᲇᛳ : 0) - (r5 != null ? r5.ᲁᛱᲇᛳ : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    ᛴᛱᛲᛵ(r8);
                } else {
                    ᲇᛸᛵᛶ(r0);
                    ᛴᛱᛲᛵ(r8);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                r8.ᲁᛱᲇᛳ = i + 1;
                if (z) {
                    return;
                }
            } else {
                r8.ᲁᛱᲇᛳ = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            r8 = r8.ᛴᛱᛲᛵ;
        }
    }
}
