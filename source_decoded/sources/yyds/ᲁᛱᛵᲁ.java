package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᛱᛵᲁ implements ᛳᲈᲀᛳ {
    public ᛲᲁᲇᛱ ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public boolean ᛵᛷᛶ;
    public ᛴᛶᛴᲀ ᛶᛲᲁᲀ;
    public ᲁᛱᛵᲁ ᛷᲈᛸᲀ;
    public ᲁᲁᛷᛶ ᛸᛳᛶᲁ;
    public ᲁᛱᛵᲁ ᲀᛵᛵᲁ;
    public boolean ᲁᛱᲇᛳ;
    public boolean ᲁᛵᲀᛵ;
    public ᛷᛲᛶᛶ ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public boolean ᲇᲈᛱᛵ;
    public ᲁᛱᛵᲁ ᛴᛱᛲᛵ = this;
    public int ᛸᛳᛱᛷ = -1;

    public void ᛱᲀᛲᲀ() {
    }

    public void ᛲᛲᛱᲀ() {
        if (!this.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Cannot detach a node that is not attached");
        }
        if (this.ᲇᲈᛱᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.ᛵᛷᛶ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.ᲁᛵᲀᛵ = false;
        ᛲᲁᲇᛱ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            ᲀᛷᛷᛱ.ᛷᲈᛸᲀ(r0, new ᛱᲀᛸ("The Modifier.Node was detached", (byte) 1));
            this.ᛲᛲᛸᲈ = null;
        }
    }

    public void ᛳᛵᲀᛶ() {
    }

    public void ᛳᛶᲇᛵ(ᛴᛶᛴᲀ r1) {
        this.ᛶᛲᲁᲀ = r1;
    }

    public void ᛵᛵᛴ() {
        if (!this.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("reset() called on an unattached node");
        }
        ᛱᲀᛲᲀ();
    }

    public void ᛶᛱᲇᛶ() {
        if (!this.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("node detached multiple times");
        }
        if (this.ᛶᛲᲁᲀ == null) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("detach invoked on a node without a coordinator");
        }
        if (!this.ᛵᛷᛶ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.ᛵᛷᛶ = false;
        ᲁᲁᛷᛶ r0 = this.ᛸᛳᛶᲁ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
        ᛳᛵᲀᛶ();
    }

    public void ᛶᛵᛵᛷ() {
    }

    public final ᛷᲈᛱᲈ ᛸᛲᛱᲀ() {
        ᛲᲁᲇᛱ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            return r0;
        }
        ᛲᲁᲇᛱ r1 = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getCoroutineContext().ᲇᲀᛴᛸ(new ᛶᛸᛳ((ᛵᛳᛵᛶ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getCoroutineContext().ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ))));
        this.ᛲᛲᛸᲈ = r1;
        return r1;
    }

    public void ᛸᛷᛶᛳ(ᲁᛱᛵᲁ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    public boolean ᛸᲀᲇᛲ() {
        return !(this instanceof ᛵᛷᛲᛱ);
    }

    public void ᲇᛴᲈᲈ() {
        if (this.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("node attached multiple times");
        }
        if (this.ᛶᛲᲁᲀ == null) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("attach invoked on a node without a coordinator");
        }
        this.ᲁᛵᲀᛵ = true;
        this.ᲇᲈᛱᛵ = true;
    }

    public void ᲈᛵᛷᛶ() {
        if (!this.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.ᲇᲈᛱᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.ᲇᲈᛱᛵ = false;
        ᛶᛵᛵᛷ();
        this.ᛵᛷᛶ = true;
    }
}
