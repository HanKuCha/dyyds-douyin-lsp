package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛳᛶᲁ {
    public final ᛱᲀᛳᛱ ᛶᛴᛵᲁ;
    public final ᛳᛷᲀᛴ ᛷᲈᛸᲀ;
    public final ᛱᲀᲀᲈ ᛸᛳᛱᛷ;
    public final ᛱᲀᲀᲈ ᲀᛵᛵᲁ;
    public final ᛳᛷᲀᛴ ᲁᲈᲁᛶ;
    public final String ᲇᛲᛲᛳ;
    public final ᲀᛳᛶᲁ ᲈᛵᲇᛶ;
    public final ᛳᛷᲀᛴ ᛸᛲᛵᲁ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(ᲇᛲᛲᛳ());
    public final ᛳᛷᲀᛴ ᲇᛸᛵᛶ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(new ᛸᲁᲇᛸ(ᲇᛲᛲᛳ(), ᲇᛲᛲᛳ()));
    public final ᲁᛶᛴᲀ ᛴᛱᛲᛵ = new ᲁᛶᛴᲀ(0);
    public final ᲁᛶᛴᲀ ᛲᛲᛸᲈ = new ᲁᛶᛴᲀ(Long.MIN_VALUE);

    public ᲀᛳᛶᲁ(ᛱᲀᛳᛱ r1, ᲀᛳᛶᲁ r2, String str) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = str;
        Boolean bool = Boolean.FALSE;
        this.ᲁᲈᲁᛶ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(bool);
        this.ᛸᛳᛱᛷ = new ᛱᲀᲀᲈ();
        this.ᲀᛵᛵᲁ = new ᛱᲀᲀᲈ();
        this.ᛷᲈᛸᲀ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(bool);
        ᲈᛲᛴᛸ.ᲈᛵᲇᛶ(new ᲈᛱᛷᛷ(this, (byte) 1));
    }

    public final String toString() {
        ᛱᲀᲀᲈ r5 = this.ᛸᛳᛱᛷ;
        int size = r5.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((ᲈᲈᲁᛲ) r5.get(i)) + ", ";
        }
        return str;
    }

    public final boolean ᛲᛲᛸᲈ() {
        return ((Boolean) this.ᛷᲈᛸᲀ.getValue()).booleanValue();
    }

    public final ᛸᲁᲇᛸ ᛴᛱᛲᛵ() {
        return (ᛸᲁᲇᛸ) this.ᲇᛸᛵᛶ.getValue();
    }

    public final void ᛶᛴᛵᲁ(Object obj, ᛶᲁᲀᲁ r9, int i) {
        r9.ᲇᛳᛸᛱ(-1493585151);
        int i2 = (r9.ᛴᛱᛲᛵ(obj) ? 4 : 2) | i | (r9.ᛴᛱᛲᛵ(this) ? 32 : 16);
        byte b = 0;
        if (!r9.ᛶᛵ(i2 & 1, (i2 & 19) != 18)) {
            r9.ᛶᛱᛸᛲ();
        } else if (ᛲᛲᛸᲈ()) {
            r9.ᛷᲀᛸᛶ(467722849);
            r9.ᲇᲈᛱᛵ(false);
        } else {
            r9.ᛷᲀᛸᛶ(466062241);
            ᛷᲈᛸᲀ(obj);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object obj2 = r9.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r6 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (z || obj2 == r6) {
                ᲈᛱᛷᛷ r1 = new ᲈᛱᛷᛷ(this, b);
                ᲁᛴᛱᛵ r3 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ;
                obj2 = new ᛱᛸᲇᛱ(r1);
                r9.ᲇᛴᲈᲈ(obj2);
            }
            if (((Boolean) ((ᛷᲇᛸᛸ) obj2).getValue()).booleanValue()) {
                r9.ᛷᲀᛸᛶ(466470356);
                Object obj3 = r9.ᛶᛲᲈᲈ();
                if (obj3 == r6) {
                    obj3 = ᛱᛵᲀᛸ.ᛲᛴᲁᛷ(r9);
                    r9.ᲇᛴᲈᲈ(obj3);
                }
                ᛷᲈᛱᲈ r2 = (ᛷᲈᛱᲈ) obj3;
                boolean z2 = r9.ᲁᲈᲁᛶ(r2) | (i3 == 32);
                Object obj4 = r9.ᛶᛲᲈᲈ();
                if (z2 || obj4 == r6) {
                    obj4 = new ᛲᛳᛱ((Object) r2, (Object) this, (byte) 8);
                    r9.ᲇᛴᲈᲈ(obj4);
                }
                ᲀᛸᲁᛱ r0 = (ᲀᛸᲁᛱ) obj4;
                boolean z3 = r9.ᛴᛱᛲᛵ(r2) | r9.ᛴᛱᛲᛵ(this);
                Object obj5 = r9.ᛶᛲᲈᲈ();
                if (z3 || obj5 == r6) {
                    obj5 = new ᛱᛶᛸᛴ(r0);
                    r9.ᲇᛴᲈᲈ(obj5);
                }
                r9.ᲇᲈᛱᛵ(false);
            } else {
                r9.ᛷᲀᛸᛶ(467712929);
                r9.ᲇᲈᛱᛵ(false);
            }
            r9.ᲇᲈᛱᛵ(false);
        }
        ᛸᛳᲇᲇ r10 = r9.ᛸᛳᛶᲁ();
        if (r10 != null) {
            r10.ᛸᛲᛵᲁ = new ᛲᲀᛳᛶ((byte) 12, i, this, obj);
        }
    }

    public final void ᛷᲈᛸᲀ(Object obj) {
        ᛳᛷᲀᛴ r0 = this.ᛸᛲᛵᲁ;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0.getValue(), obj)) {
            return;
        }
        this.ᲇᛸᛵᛶ.setValue(new ᛸᲁᲇᛸ(r0.getValue(), obj));
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᛲᛲᛳ(), r0.getValue())) {
            this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ.setValue(r0.getValue());
        }
        r0.setValue(obj);
        if (this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ() == Long.MIN_VALUE) {
            this.ᲁᲈᲁᛶ.setValue(Boolean.TRUE);
        }
        ᛱᲀᲀᲈ r4 = this.ᛸᛳᛱᛷ;
        int size = r4.size();
        for (int i = 0; i < size; i++) {
            ((ᲈᲈᲁᛲ) r4.get(i)).ᛷᲈᛸᲀ.ᲁᲈᲁᛶ(-2.0f);
        }
    }

    public final boolean ᛸᛲᛵᲁ() {
        ᛱᲀᲀᲈ r0 = this.ᛸᛳᛱᛷ;
        int size = r0.size();
        for (int i = 0; i < size; i++) {
            ((ᲈᲈᲁᛲ) r0.get(i)).getClass();
        }
        ᛱᲀᲀᲈ r5 = this.ᲀᛵᛵᲁ;
        int size2 = r5.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((ᲀᛳᛶᲁ) r5.get(i2)).ᛸᛲᛵᲁ()) {
                return true;
            }
        }
        return false;
    }

    public final void ᛸᛳᛱᛷ() {
        this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(Long.MIN_VALUE);
        Object value = this.ᛸᛲᛵᲁ.getValue();
        ᛱᲀᛳᛱ r1 = this.ᛶᛴᛵᲁ;
        r1.ᲈᛵᲇᛶ.setValue(value);
        if (this.ᲈᛵᲇᛶ == null) {
            this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(0L);
        }
        r1.ᛶᛴᛵᲁ.setValue(Boolean.FALSE);
        ᛱᲀᲀᲈ r4 = this.ᲀᛵᛵᲁ;
        int size = r4.size();
        for (int i = 0; i < size; i++) {
            ((ᲀᛳᛶᲁ) r4.get(i)).ᛸᛳᛱᛷ();
        }
    }

    public final void ᲀᛵᛵᲁ(Object obj, Object obj2) {
        this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(Long.MIN_VALUE);
        ᛱᲀᛳᛱ r0 = this.ᛶᛴᛵᲁ;
        r0.ᛶᛴᛵᲁ.setValue(Boolean.FALSE);
        boolean z = ᛲᛲᛸᲈ();
        ᛳᛷᲀᛴ r2 = this.ᛸᛲᛵᲁ;
        if (!z || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᛲᛲᛳ(), obj) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.getValue(), obj2)) {
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᛲᛲᛳ(), obj)) {
                r0.ᲈᛵᲇᛶ.setValue(obj);
            }
            r2.setValue(obj2);
            this.ᛷᲈᛸᲀ.setValue(Boolean.TRUE);
            this.ᲇᛸᛵᛶ.setValue(new ᛸᲁᲇᛸ(obj, obj2));
        }
        ᛱᲀᲀᲈ r6 = this.ᲀᛵᛵᲁ;
        int size = r6.size();
        for (int i = 0; i < size; i++) {
            ᲀᛳᛶᲁ r3 = (ᲀᛳᛶᲁ) r6.get(i);
            if (r3.ᛲᛲᛸᲈ()) {
                r3.ᲀᛵᛵᲁ(r3.ᲇᛲᛲᛳ(), r3.ᛸᛲᛵᲁ.getValue());
            }
        }
        ᛱᲀᲀᲈ r5 = this.ᛸᛳᛱᛷ;
        int size2 = r5.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ᲈᲈᲁᛲ) r5.get(i2)).ᲇᛲᛲᛳ();
        }
    }

    public final void ᲁᲈᲁᛶ(long j, boolean z) {
        ᛱᲀᛳᛱ r0 = this.ᛶᛴᛵᲁ;
        ᛳᛷᲀᛴ r1 = r0.ᛶᛴᛵᲁ;
        ᲁᛶᛴᲀ r2 = this.ᛲᛲᛸᲈ;
        if (r2.ᛲᛲᛸᲈ() == Long.MIN_VALUE) {
            r2.ᲁᲈᲁᛶ(j);
            r0.ᛶᛴᛵᲁ.setValue(Boolean.TRUE);
        } else if (!((Boolean) r1.getValue()).booleanValue()) {
            r1.setValue(Boolean.TRUE);
        }
        this.ᲁᲈᲁᛶ.setValue(Boolean.FALSE);
        ᛱᲀᲀᲈ r3 = this.ᛸᛳᛱᛷ;
        int size = r3.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            ᲈᲈᲁᛲ r5 = (ᲈᲈᲁᛲ) r3.get(i);
            ᛳᛷᲀᛴ r6 = r5.ᲀᛵᛵᲁ;
            ᛳᛷᲀᛴ r7 = r5.ᲀᛵᛵᲁ;
            if (!((Boolean) r6.getValue()).booleanValue()) {
                long j2 = z ? r5.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ() : j;
                r5.ᛶᛲᲁᲀ.setValue(r5.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ(j2));
                r5.ᲁᛱᲇᛳ = r5.ᛶᛴᛵᲁ().ᲇᛲᛲᛳ(j2);
                if (j2 >= r5.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ()) {
                    r7.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) r7.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        ᛱᲀᲀᲈ r4 = this.ᲀᛵᛵᲁ;
        int size2 = r4.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ᲀᛳᛶᲁ r8 = (ᲀᛳᛶᲁ) r4.get(i2);
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r8.ᛸᛲᛵᲁ.getValue(), r8.ᲇᛲᛲᛳ())) {
                r8.ᲁᲈᲁᛶ(j, z);
            }
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r8.ᛸᛲᛵᲁ.getValue(), r8.ᲇᛲᛲᛳ())) {
                z2 = false;
            }
        }
        if (z2) {
            ᛸᛳᛱᛷ();
        }
    }

    public final Object ᲇᛲᛲᛳ() {
        return this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ.getValue();
    }

    public final long ᲇᛸᛵᛶ() {
        ᲀᛳᛶᲁ r0 = this.ᲈᛵᲇᛶ;
        return r0 != null ? r0.ᲇᛸᛵᛶ() : this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ();
    }

    public final long ᲈᛵᲇᛶ() {
        ᛱᲀᲀᲈ r0 = this.ᛸᛳᛱᛷ;
        int size = r0.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((ᲈᲈᲁᛲ) r0.get(i)).ᛲᛴᲁᛷ.ᛲᛲᛸᲈ());
        }
        ᛱᲀᲀᲈ r8 = this.ᲀᛵᛵᲁ;
        int size2 = r8.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((ᲀᛳᛶᲁ) r8.get(i2)).ᲈᛵᲇᛶ());
        }
        return jMax;
    }
}
