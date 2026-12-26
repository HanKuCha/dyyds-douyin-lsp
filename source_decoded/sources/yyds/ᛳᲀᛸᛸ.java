package yyds;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᛸᛸ {
    public ViewParent ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public final ViewGroup ᲇᛲᛲᛳ;
    public int[] ᲇᛸᛵᛶ;
    public ViewParent ᲈᛵᲇᛶ;

    public ᛳᲀᛸᛸ(ViewGroup viewGroup) {
        this.ᲇᛲᛲᛳ = viewGroup;
    }

    public final boolean ᛲᛲᛸᲈ(int i, int i2) {
        boolean zOnStartNestedScroll;
        if (!ᛴᛱᛲᛵ(i2)) {
            if (this.ᛸᛲᛵᲁ) {
                View view = this.ᲇᛲᛲᛳ;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z = parent instanceof ᛸᛵᲈ;
                    if (z) {
                        zOnStartNestedScroll = ((ᛸᛵᲈ) parent).ᛴᛱᛲᛵ(view2, view, i, i2);
                    } else if (i2 == 0) {
                        try {
                            zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                            zOnStartNestedScroll = false;
                        }
                    } else {
                        zOnStartNestedScroll = false;
                    }
                    if (zOnStartNestedScroll) {
                        if (i2 == 0) {
                            this.ᛶᛴᛵᲁ = parent;
                        } else if (i2 == 1) {
                            this.ᲈᛵᲇᛶ = parent;
                        }
                        if (z) {
                            ((ᛸᛵᲈ) parent).ᛶᛴᛵᲁ(view2, view, i, i2);
                        } else if (i2 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i);
                            } catch (AbstractMethodError e2) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e2);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean ᛴᛱᛲᛵ(int i) {
        return ᲇᛸᛵᛶ(i) != null;
    }

    public final boolean ᛶᛴᛵᲁ(float f, float f2, boolean z) {
        ViewParent viewParent;
        if (this.ᛸᛲᛵᲁ && (viewParent = ᲇᛸᛵᛶ(0)) != null) {
            try {
                return viewParent.onNestedFling(this.ᲇᛲᛲᛳ, f, f2, z);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e);
            }
        }
        return false;
    }

    public final boolean ᛸᛲᛵᲁ(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParent;
        int i6;
        int i7;
        int[] iArr3;
        if (this.ᛸᛲᛵᲁ && (viewParent = ᲇᛸᛵᛶ(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                ViewGroup viewGroup = this.ᲇᛲᛲᛳ;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    int[] iArr4 = this.ᲇᛸᛵᛶ;
                    if (iArr4 == null) {
                        iArr4 = new int[2];
                        this.ᲇᛸᛵᛶ = iArr4;
                    }
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParent instanceof ᲇᛸᲈ) {
                    ((ᲇᛸᲈ) viewParent).ᲇᛸᛵᛶ(viewGroup, i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (viewParent instanceof ᛸᛵᲈ) {
                        ((ᛸᛵᲈ) viewParent).ᲈᛵᲇᛶ(viewGroup, i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            viewParent.onNestedScroll(viewGroup, i, i2, i3, i4);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final void ᲁᲈᲁᛶ(int i) {
        ViewParent viewParent = ᲇᛸᛵᛶ(i);
        if (viewParent != null) {
            boolean z = viewParent instanceof ᛸᛵᲈ;
            ViewGroup viewGroup = this.ᲇᛲᛲᛳ;
            if (z) {
                ((ᛸᛵᲈ) viewParent).ᲇᛲᛲᛳ(viewGroup, i);
            } else if (i == 0) {
                try {
                    viewParent.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e);
                }
            }
            if (i == 0) {
                this.ᛶᛴᛵᲁ = null;
            } else if (i == 1) {
                this.ᲈᛵᲇᛶ = null;
            }
        }
    }

    public final boolean ᲇᛲᛲᛳ(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        ViewParent viewParent;
        int i4;
        int i5;
        if (!this.ᛸᛲᛵᲁ || (viewParent = ᲇᛸᛵᛶ(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.ᲇᛲᛲᛳ;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null && (iArr = this.ᲇᛸᛵᛶ) == null) {
            iArr = new int[2];
            this.ᲇᛸᛵᛶ = iArr;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (viewParent instanceof ᛸᛵᲈ) {
            ((ᛸᛵᲈ) viewParent).ᛸᛲᛵᲁ(i, i2, iArr, i3);
        } else if (i3 == 0) {
            try {
                viewParent.onNestedPreScroll(viewGroup, i, i2, iArr);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public final ViewParent ᲇᛸᛵᛶ(int i) {
        if (i == 0) {
            return this.ᛶᛴᛵᲁ;
        }
        if (i != 1) {
            return null;
        }
        return this.ᲈᛵᲇᛶ;
    }

    public final boolean ᲈᛵᲇᛶ(float f, float f2) {
        ViewParent viewParent;
        if (this.ᛸᛲᛵᲁ && (viewParent = ᲇᛸᛵᛶ(0)) != null) {
            try {
                return viewParent.onNestedPreFling(this.ᲇᛲᛲᛳ, f, f2);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e);
            }
        }
        return false;
    }
}
