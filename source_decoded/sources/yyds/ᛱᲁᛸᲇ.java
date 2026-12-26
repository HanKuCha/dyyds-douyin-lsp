package yyds;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛸᲇ extends ᲇᛶᲀᲈ {
    public ᛱᲁᛸᲇ ᛱᛸᛷᛸ;
    public ᛸᛷᛸᲈ ᛲᲀᛳᛶ;
    public final ᛱᲁᲀᲈ ᛳᲈᲁᛲ;
    public boolean ᛵᛸᛵᛴ;
    public final ᛵᛵᛱᲈ ᛶᛱᛳᛸ;
    public boolean ᛶᲈᛸ;
    public final boolean ᲀᲈᛳᲁ = true;
    public Object ᲁᛵᛵᛶ;
    public ᛱᲁᛸᲇ ᲇᛵᲀᛷ;
    public ArrayList ᲇᲀᛴᛸ;
    public final Class ᲇᲈᛷᲈ;
    public final Context ᲈᛴᛱᲇ;

    static {
    }

    public ᛱᲁᛸᲇ(com.bumptech.glide.ᛶᛴᛵᲁ r4, ᛵᛵᛱᲈ r5, Class cls, Context context) {
        ᲁᛸᲁᛳ r6;
        this.ᛶᛱᛳᛸ = r5;
        this.ᲇᲈᛷᲈ = cls;
        this.ᲈᛴᛱᲇ = context;
        ᛷᛲᛴᛲ r7 = r5.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ;
        ᛸᛷᛸᲈ r0 = (ᛸᛷᛸᲈ) r7.get(cls);
        if (r0 == null) {
            for (Map.Entry entry : (ᲈᛷᛱᛲ) r7.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    r0 = (ᛸᛷᛸᲈ) entry.getValue();
                }
            }
        }
        this.ᛲᲀᛳᛶ = r0 == null ? ᛱᲁᲀᲈ.ᛷᲈᛸᲀ : r0;
        this.ᛳᲈᲁᛲ = r4.ᲁᲈᲁᛶ;
        Iterator it = r5.ᲁᲈᛳᛸ.iterator();
        while (it.hasNext()) {
            ᛵᲇᛴᲇ((ᛴᛵᛳᛸ) it.next());
        }
        synchronized (r5) {
            r6 = r5.ᛶᛲᲁᲀ;
        }
        ᛶᛴᛵᲁ(r6);
    }

    @Override // yyds.ᲇᛶᲀᲈ
    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛱᲁᛸᲇ)) {
            return false;
        }
        ᛱᲁᛸᲇ r3 = (ᛱᲁᛸᲇ) obj;
        return super.equals(r3) && Objects.equals(this.ᲇᲈᛷᲈ, r3.ᲇᲈᛷᲈ) && this.ᛲᲀᛳᛶ.equals(r3.ᛲᲀᛳᛶ) && Objects.equals(this.ᲁᛵᛵᛶ, r3.ᲁᛵᛵᛶ) && Objects.equals(this.ᲇᲀᛴᛸ, r3.ᲇᲀᛴᛸ) && Objects.equals(this.ᛱᛸᛷᛸ, r3.ᛱᛸᛷᛸ) && Objects.equals(this.ᲇᛵᲀᛷ, r3.ᲇᛵᲀᛷ) && this.ᲀᲈᛳᲁ == r3.ᲀᲈᛳᲁ && this.ᛶᲈᛸ == r3.ᛶᲈᛸ;
    }

    @Override // yyds.ᲇᛶᲀᲈ
    public final int hashCode() {
        return ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(this.ᛶᲈᛸ ? 1 : 0, ᲀᛵᛴᛶ.ᛵᲇᛴᲇ(this.ᲀᲈᛳᲁ ? 1 : 0, ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(ᲀᛵᛴᛶ.ᛸᛴᲈᛳ(super.hashCode(), this.ᲇᲈᛷᲈ), this.ᛲᲀᛳᛶ), this.ᲁᛵᛵᛶ), this.ᲇᲀᛴᛸ), this.ᛱᛸᛷᛸ), this.ᲇᛵᲀᛷ), null)));
    }

    public final void ᛲᲀᛳᛶ(ᛶᲈᲁᛱ r11, ᲇᛶᲀᲈ r12) {
        ᲀᛵᛴᛶ.ᛸᛳᛱᛷ(r11);
        if (!this.ᛶᲈᛸ) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You must call #load() before calling #into()");
            return;
        }
        ᛸᛴᲁ r10 = ᲈᛴᛱᲇ(new Object(), r11, null, this.ᛲᲀᛳᛶ, r12.ᲁᲈᲁᛶ, r12.ᛶᛲᲁᲀ, r12.ᲁᲈᛳᛸ, r12);
        ᛸᛴᲁ r13 = r11.ᛸᛳᛶᲁ();
        if (r10.ᛲᛲᛸᲈ(r13) && (r12.ᛷᲈᛸᲀ || !r13.ᲁᲈᲁᛶ())) {
            ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r13, "Argument must not be null");
            if (r13.isRunning()) {
                return;
            }
            r13.ᛴᛱᛲᛵ();
            return;
        }
        this.ᛶᛱᛳᛸ.ᛶᛴᛵᲁ(r11);
        r11.ᲈᛴᛱᲇ(r10);
        ᛵᛵᛱᲈ r14 = this.ᛶᛱᛳᛸ;
        synchronized (r14) {
            ((Set) r14.ᛷᲈᛸᲀ.ᛴᛱᛲᛵ).add(r11);
            ᛶᛲᛲᛶ r15 = r14.ᛸᛳᛱᛷ;
            ((Set) r15.ᲁᲈᲁᛶ).add(r10);
            if (r15.ᛲᛲᛸᲈ) {
                r10.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                ((HashSet) r15.ᛸᛳᛱᛷ).add(r10);
            } else {
                r10.ᛴᛱᛲᛵ();
            }
        }
    }

    public final void ᛳᲈᲁᛲ(ImageView imageView) {
        ᲇᛶᲀᲈ r0;
        ᛶᲈᲁᛱ r1;
        ᲀᛵᛴᛶ.ᛴᛱᛲᛵ();
        ᲀᛵᛴᛶ.ᛸᛳᛱᛷ(imageView);
        if (!ᲇᛶᲀᲈ.ᲁᲈᲁᛶ(this.ᛴᛱᛲᛵ, 2048) && imageView.getScaleType() != null) {
            switch (ᲀᲈᛲᛷ.ᛶᛴᛵᲁ[imageView.getScaleType().ordinal()]) {
                case 1:
                    r0 = clone().ᛸᛳᛱᛷ(ᲁᛲᛷᲇ.ᛸᛲᛵᲁ, new ᛲᛳᲇᛷ());
                    break;
                case 2:
                    r0 = clone().ᛸᛳᛱᛷ(ᲁᛲᛷᲇ.ᲇᛲᛲᛳ, new ᲇᛷᛱᛳ());
                    r0.ᛵᲇᛴᲇ = true;
                    break;
                case 3:
                case 4:
                case 5:
                    r0 = clone().ᛸᛳᛱᛷ(ᲁᛲᛷᲇ.ᲈᛵᲇᛶ, new ᛸᲀᛵᛶ());
                    r0.ᛵᲇᛴᲇ = true;
                    break;
                case 6:
                    r0 = clone().ᛸᛳᛱᛷ(ᲁᛲᛷᲇ.ᲇᛲᛲᛳ, new ᲇᛷᛱᛳ());
                    r0.ᛵᲇᛴᲇ = true;
                    break;
                default:
                    r0 = this;
                    break;
            }
        } else {
            r0 = this;
        }
        this.ᛳᲈᲁᛲ.ᲇᛲᛲᛳ.getClass();
        Class cls = this.ᲇᲈᛷᲈ;
        if (Bitmap.class.equals(cls)) {
            r1 = new ᛱᲀᲀᛸ(imageView, (byte) 0);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                ᛶᲀᲁᛲ.ᛸᛳᛶᲁ(cls, "Unhandled class: ", ", try .as*(Class).transcode(ResourceTranscoder)");
                return;
            }
            r1 = new ᛱᲀᲀᛸ(imageView, (byte) 1);
        }
        ᛲᲀᛳᛶ(r1, r0);
    }

    public final ᛱᲁᛸᲇ ᛵᲇᛴᲇ(ᛴᛵᛳᛸ r2) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᛵᲇᛴᲇ(r2);
        }
        if (r2 != null) {
            ArrayList arrayList = this.ᲇᲀᛴᛸ;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.ᲇᲀᛴᛸ = arrayList;
            }
            arrayList.add(r2);
        }
        ᛶᛲᲁᲀ();
        return this;
    }

    @Override // yyds.ᲇᛶᲀᲈ
    /* JADX INFO: renamed from: ᛶᛱᛳᛸ, reason: merged with bridge method [inline-methods] */
    public final ᛱᲁᛸᲇ clone() {
        ᛱᲁᛸᲇ r2 = (ᛱᲁᛸᲇ) super.clone();
        r2.ᛲᲀᛳᛶ = r2.ᛲᲀᛳᛶ.clone();
        if (r2.ᲇᲀᛴᛸ != null) {
            r2.ᲇᲀᛴᛸ = new ArrayList(r2.ᲇᲀᛴᛸ);
        }
        ᛱᲁᛸᲇ r0 = r2.ᛱᛸᛷᛸ;
        if (r0 != null) {
            r2.ᛱᛸᛷᛸ = r0.clone();
        }
        ᛱᲁᛸᲇ r1 = r2.ᲇᛵᲀᛷ;
        if (r1 != null) {
            r2.ᲇᛵᲀᛷ = r1.clone();
        }
        return r2;
    }

    @Override // yyds.ᲇᛶᲀᲈ
    /* JADX INFO: renamed from: ᛸᛴᲈᛳ, reason: merged with bridge method [inline-methods] */
    public final ᛱᲁᛸᲇ ᛶᛴᛵᲁ(ᲇᛶᲀᲈ r1) {
        ᲀᛵᛴᛶ.ᛸᛳᛱᛷ(r1);
        return (ᛱᲁᛸᲇ) super.ᛶᛴᛵᲁ(r1);
    }

    public final ᛱᲁᛸᲇ ᲁᛵᛵᛶ(ᛴᛵᛳᛸ r2) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲁᛵᛵᛶ(r2);
        }
        this.ᲇᲀᛴᛸ = null;
        return ᛵᲇᛴᲇ(r2);
    }

    public final ᛱᲁᛸᲇ ᲇᲀᛴᛸ(Object obj) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲇᲀᛴᛸ(obj);
        }
        this.ᲁᛵᛵᛶ = obj;
        this.ᛶᲈᛸ = true;
        ᛶᛲᲁᲀ();
        return this;
    }

    public final ᛱᲁᛸᲇ ᲇᲈᛷᲈ(ᛱᲁᛸᲇ r2) {
        if (this.ᲈᛶᛱᛳ) {
            return clone().ᲇᲈᛷᲈ(r2);
        }
        this.ᲇᛵᲀᛷ = r2;
        ᛶᛲᲁᲀ();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ᛸᛴᲁ ᲈᛴᛱᲇ(Object obj, ᛶᲈᲁᛱ r22, ᛷᲈᛱᛴ r23, ᛸᛷᛸᲈ r24, ᲁᛱᲀᛳ r25, int i, int i2, ᲇᛶᲀᲈ r28) {
        ᛷᲈᛱᛴ r15;
        ᛷᲈᛱᛴ r13;
        ᲇᛶᲀᲈ r7;
        ᛸᛴᲁ r14;
        ᲁᛱᲀᛳ r1;
        if (this.ᲇᛵᲀᛷ != null) {
            r13 = new ᲀᛷᲀᛵ(obj, r23);
            r15 = r13;
        } else {
            r15 = null;
            r13 = r23;
        }
        ᛱᲁᛸᲇ r2 = this.ᛱᛸᛷᛸ;
        if (r2 == null) {
            Context context = this.ᲈᛴᛱᲇ;
            ᛱᲁᲀᲈ r3 = this.ᛳᲈᲁᛲ;
            Object obj2 = this.ᲁᛵᛵᛶ;
            Class cls = this.ᲇᲈᛷᲈ;
            ArrayList arrayList = this.ᲇᲀᛴᛸ;
            ᛱᛸᲈ r16 = r3.ᛲᛲᛸᲈ;
            r24.getClass();
            r7 = r28;
            r14 = new ᛲᛴᲈᛸ(context, r3, obj, obj2, cls, r7, i, i2, r25, r22, arrayList, r13, r16);
        } else {
            if (this.ᛵᛸᛵᛴ) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
                return null;
            }
            ᛸᛷᛸᲈ r17 = r2.ᲀᲈᛳᲁ ? r24 : r2.ᛲᲀᛳᛶ;
            if (ᲇᛶᲀᲈ.ᲁᲈᲁᛶ(r2.ᛴᛱᛲᛵ, 8)) {
                r1 = this.ᛱᛸᛷᛸ.ᲁᲈᲁᛶ;
            } else {
                int iOrdinal = r25.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    r1 = ᲁᛱᲀᛳ.ᛴᛱᛲᛵ;
                } else if (iOrdinal == 2) {
                    r1 = ᲁᛱᲀᛳ.ᛲᛲᛸᲈ;
                } else {
                    if (iOrdinal != 3) {
                        ᛶᲀᲁᛲ.ᲇᲈᛷᲈ(this.ᲁᲈᲁᛶ, "unknown priority: ");
                        return null;
                    }
                    r1 = ᲁᛱᲀᛳ.ᲁᲈᲁᛶ;
                }
            }
            ᲁᛱᲀᛳ r18 = r1;
            ᛱᲁᛸᲇ r4 = this.ᛱᛸᛷᛸ;
            int i3 = r4.ᛶᛲᲁᲀ;
            int i4 = r4.ᲁᲈᛳᛸ;
            if (ᲀᛵᛴᛶ.ᛶᛱᛳᛸ(i, i2)) {
                ᛱᲁᛸᲇ r5 = this.ᛱᛸᛷᛸ;
                if (!ᲀᛵᛴᛶ.ᛶᛱᛳᛸ(r5.ᛶᛲᲁᲀ, r5.ᲁᲈᛳᛸ)) {
                    i3 = r28.ᛶᛲᲁᲀ;
                    i4 = r28.ᲁᲈᛳᛸ;
                }
            }
            int i5 = i4;
            int i6 = i3;
            ᲈᛸᲈ r6 = new ᲈᛸᲈ(obj, r13);
            Context context2 = this.ᲈᛴᛱᲇ;
            ᛱᲁᲀᲈ r8 = this.ᛳᲈᲁᛲ;
            Object obj3 = this.ᲁᛵᛵᛶ;
            Class cls2 = this.ᲇᲈᛷᲈ;
            ArrayList arrayList2 = this.ᲇᲀᛴᛸ;
            ᛱᛸᲈ r19 = r8.ᛲᛲᛸᲈ;
            r24.getClass();
            ᲈᛸᲈ r110 = r6;
            ᛲᛴᲈᛸ r9 = new ᛲᛴᲈᛸ(context2, r8, obj, obj3, cls2, r28, i, i2, r25, r22, arrayList2, r110, r19);
            this.ᛵᛸᛵᛴ = true;
            ᛱᲁᛸᲇ r10 = this.ᛱᛸᛷᛸ;
            ᛸᛴᲁ r11 = r10.ᲈᛴᛱᲇ(obj, r22, r110, r17, r18, i6, i5, r10);
            this.ᛵᛸᛵᛴ = false;
            r110.ᲇᛲᛲᛳ = r9;
            r110.ᛸᛲᛵᲁ = r11;
            r7 = r28;
            r14 = r110;
        }
        if (r15 == 0) {
            return r14;
        }
        ᛱᲁᛸᲇ r12 = this.ᲇᛵᲀᛷ;
        int i7 = r12.ᛶᛲᲁᲀ;
        int i8 = r12.ᲁᲈᛳᛸ;
        if (ᲀᛵᛴᛶ.ᛶᛱᛳᛸ(i, i2)) {
            ᛱᲁᛸᲇ r20 = this.ᲇᛵᲀᛷ;
            if (!ᲀᛵᛴᛶ.ᛶᛱᛳᛸ(r20.ᛶᛲᲁᲀ, r20.ᲁᲈᛳᛸ)) {
                i7 = r7.ᛶᛲᲁᲀ;
                i8 = r7.ᲁᲈᛳᛸ;
            }
        }
        ᛱᲁᛸᲇ r0 = this.ᲇᛵᲀᛷ;
        ᲀᛷᲀᛵ r21 = r15;
        ᛸᛴᲁ r26 = r0.ᲈᛴᛱᲇ(obj, r22, r21, r0.ᛲᲀᛳᛶ, r0.ᲁᲈᲁᛶ, i7, i8, r0);
        r21.ᲇᛲᛲᛳ = r14;
        r21.ᛸᛲᛵᲁ = r26;
        return r21;
    }
}
