package yyds;

import android.util.Log;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛵᲁᲈ {
    public static final List ᲁᛵᲀᛵ = Collections.EMPTY_LIST;
    public ᛶᲇᛸᛵ ᛵᛷᛶ;
    public final View ᛶᛴᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public ᛱᛶᛴᛷ ᛸᛳᛶᲁ;
    public WeakReference ᲈᛵᲇᛶ;
    public int ᲇᛲᛲᛳ = -1;
    public int ᛸᛲᛵᲁ = -1;
    public int ᲇᛸᛵᛶ = -1;
    public int ᛴᛱᛲᛵ = -1;
    public ᛳᛵᲁᲈ ᛲᛲᛸᲈ = null;
    public ᛳᛵᲁᲈ ᲁᲈᲁᛶ = null;
    public ArrayList ᲀᛵᛵᲁ = null;
    public List ᛷᲈᛸᲀ = null;
    public int ᲁᲈᛳᛸ = 0;
    public ᛴᲁᛲᛱ ᛶᛲᲁᲀ = null;
    public boolean ᲁᛱᲇᛳ = false;
    public int ᛲᛴᲁᛷ = 0;
    public int ᲇᲈᛱᛵ = -1;

    public ᛳᛵᲁᲈ(View view) {
        if (view != null) {
            this.ᛶᛴᛵᲁ = view;
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("itemView may not be null");
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.ᲇᛲᛲᛳ + " id=-1, oldPos=" + this.ᛸᛲᛵᲁ + ", pLpos:" + this.ᛴᛱᛲᛵ);
        if (ᲀᛵᛵᲁ()) {
            sb.append(" scrap ");
            sb.append(this.ᲁᛱᲇᛳ ? "[changeScrap]" : "[attachedScrap]");
        }
        if (ᛲᛲᛸᲈ()) {
            sb.append(" invalid");
        }
        if (!ᛴᛱᛲᛵ()) {
            sb.append(" unbound");
        }
        if ((this.ᛸᛳᛱᛷ & 2) != 0) {
            sb.append(" update");
        }
        if (ᛸᛳᛱᛷ()) {
            sb.append(" removed");
        }
        if (ᲇᲈᛱᛵ()) {
            sb.append(" ignored");
        }
        if (ᛷᲈᛸᲀ()) {
            sb.append(" tmpDetached");
        }
        if (!ᲁᲈᲁᛶ()) {
            sb.append(" not recyclable(" + this.ᲁᲈᛳᛸ + ")");
        }
        if ((this.ᛸᛳᛱᛷ & 512) != 0 || ᛲᛲᛸᲈ()) {
            sb.append(" undefined adapter position");
        }
        if (this.ᛶᛴᛵᲁ.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }

    public final boolean ᛲᛲᛸᲈ() {
        return (this.ᛸᛳᛱᛷ & 4) != 0;
    }

    public final void ᛲᛴᲁᛷ(boolean z) {
        int i = this.ᲁᲈᛳᛸ;
        int i2 = z ? i - 1 : i + 1;
        this.ᲁᲈᛳᛸ = i2;
        if (i2 < 0) {
            this.ᲁᲈᛳᛸ = 0;
            if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            }
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
        } else if (z) {
            if (i2 == 0) {
                this.ᛸᛳᛱᛷ &= -17;
            }
        } else if (i2 == 1) {
            this.ᛸᛳᛱᛷ |= 16;
        }
        if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
            Log.d("RecyclerView", "setIsRecyclable val:" + z + ":" + this);
        }
    }

    public final boolean ᛴᛱᛲᛵ() {
        return (this.ᛸᛳᛱᛷ & 1) != 0;
    }

    public final boolean ᛵᛷᛶ() {
        return (this.ᛸᛳᛱᛷ & 32) != 0;
    }

    public final void ᛶᛲᲁᲀ(int i, boolean z) {
        if (this.ᛸᛲᛵᲁ == -1) {
            this.ᛸᛲᛵᲁ = this.ᲇᛲᛲᛳ;
        }
        int i2 = this.ᛴᛱᛲᛵ;
        if (i2 == -1) {
            i2 = this.ᲇᛲᛲᛳ;
            this.ᛴᛱᛲᛵ = i2;
        }
        if (z) {
            this.ᛴᛱᛲᛵ = i2 + i;
        }
        this.ᲇᛲᛲᛳ += i;
        View view = this.ᛶᛴᛵᲁ;
        if (view.getLayoutParams() != null) {
            ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᲇᛲᛲᛳ = true;
        }
    }

    public final void ᛶᛴᛵᲁ(int i) {
        this.ᛸᛳᛱᛷ |= i;
    }

    public final boolean ᛷᲈᛸᲀ() {
        return (this.ᛸᛳᛱᛷ & 256) != 0;
    }

    public final int ᛸᛲᛵᲁ() {
        int i = this.ᛴᛱᛲᛵ;
        return i == -1 ? this.ᲇᛲᛲᛳ : i;
    }

    public final boolean ᛸᛳᛱᛷ() {
        return (this.ᛸᛳᛱᛷ & 8) != 0;
    }

    public final boolean ᲀᛵᛵᲁ() {
        return this.ᛶᛲᲁᲀ != null;
    }

    public final void ᲁᛱᲇᛳ() {
        if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ && ᛷᲈᛸᲀ()) {
            ᛶᲀᲁᛲ.ᛸᛳᛱᛷ(this, "Attempting to reset temp-detached ViewHolder: ", ". ViewHolders should be fully detached before resetting.");
            return;
        }
        this.ᛸᛳᛱᛷ = 0;
        this.ᲇᛲᛲᛳ = -1;
        this.ᛸᛲᛵᲁ = -1;
        this.ᛴᛱᛲᛵ = -1;
        this.ᲁᲈᛳᛸ = 0;
        this.ᛲᛲᛸᲈ = null;
        this.ᲁᲈᲁᛶ = null;
        ArrayList arrayList = this.ᲀᛵᛵᲁ;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.ᛸᛳᛱᛷ &= -1025;
        this.ᛲᛴᲁᛷ = 0;
        this.ᲇᲈᛱᛵ = -1;
        ᛶᲇᛸᛵ.ᛷᲈᛸᲀ(this);
    }

    public final boolean ᲁᲈᛳᛸ() {
        return (this.ᛸᛳᛱᛷ & 2) != 0;
    }

    public final boolean ᲁᲈᲁᛶ() {
        if ((this.ᛸᛳᛱᛷ & 16) != 0) {
            return false;
        }
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        return !this.ᛶᛴᛵᲁ.hasTransientState();
    }

    public final int ᲇᛲᛲᛳ() {
        ᛶᲇᛸᛵ r0;
        ᛱᛶᛴᛷ adapter;
        int i;
        if (this.ᛸᛳᛶᲁ == null || (r0 = this.ᛵᛷᛶ) == null || (adapter = r0.getAdapter()) == null || (i = this.ᛵᛷᛶ.ᛷᲀᛴᛱ(this)) == -1 || this.ᛸᛳᛶᲁ != adapter) {
            return -1;
        }
        return i;
    }

    public final List ᲇᛸᛵᛶ() {
        ArrayList arrayList;
        return ((this.ᛸᛳᛱᛷ & 1024) != 0 || (arrayList = this.ᲀᛵᛵᲁ) == null || arrayList.size() == 0) ? ᲁᛵᲀᛵ : this.ᛷᲈᛸᲀ;
    }

    public final boolean ᲇᲈᛱᛵ() {
        return (this.ᛸᛳᛱᛷ & 128) != 0;
    }

    public final int ᲈᛵᲇᛶ() {
        ᛶᲇᛸᛵ r0 = this.ᛵᛷᛶ;
        if (r0 == null) {
            return -1;
        }
        return r0.ᛷᲀᛴᛱ(this);
    }
}
