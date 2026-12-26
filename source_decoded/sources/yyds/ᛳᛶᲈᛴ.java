package yyds;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᲈᛴ {
    public long ᛶᛴᛵᲁ;
    public boolean ᛸᛳᛱᛷ;
    public ᛳᛵᛸᛲ ᲀᛵᛵᲁ;
    public boolean ᲁᲈᲁᛶ;
    public final SparseLongArray ᲈᛵᲇᛶ = new SparseLongArray();
    public final SparseBooleanArray ᲇᛲᛲᛳ = new SparseBooleanArray();
    public final ArrayList ᛸᛲᛵᲁ = new ArrayList();
    public final ᛴᛳᛵᛵ ᲇᛸᛵᛶ = new ᛴᛳᛵᛵ((Object) null);
    public int ᛴᛱᛲᛵ = -1;
    public int ᛲᛲᛸᲈ = -1;

    public final void ᛶᛴᛵᲁ(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.ᲈᛵᲇᛶ;
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked == 9) {
                int pointerId = motionEvent.getPointerId(0);
                if (sparseLongArray.indexOfKey(pointerId) < 0) {
                    long j = this.ᛶᛴᛵᲁ;
                    this.ᛶᛴᛵᲁ = 1 + j;
                    sparseLongArray.put(pointerId, j);
                    return;
                }
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (sparseLongArray.indexOfKey(pointerId2) < 0) {
            long j2 = this.ᛶᛴᛵᲁ;
            this.ᛶᛴᛵᲁ = 1 + j2;
            sparseLongArray.put(pointerId2, j2);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.ᲇᛲᛲᛳ.put(pointerId2, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    public final ᛴᲀᛸᲁ ᛸᛲᛵᲁ(ᲈᛲᛵᛷ r46, MotionEvent motionEvent, ᛳᛵᛸᛲ r48, int i, boolean z) {
        long jValueAt;
        long jFloatToRawIntBits;
        long j;
        int i2;
        char c;
        long jFloatToRawIntBits2;
        float fFloatValue;
        long jFloatToRawIntBits3;
        int pointerId = motionEvent.getPointerId(i);
        SparseLongArray sparseLongArray = this.ᲈᛵᲇᛶ;
        int iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
        if (iIndexOfKey >= 0) {
            jValueAt = sparseLongArray.valueAt(iIndexOfKey);
        } else {
            long j2 = this.ᛶᛴᛵᲁ;
            this.ᛶᛴᛵᲁ = 1 + j2;
            sparseLongArray.put(pointerId, j2);
            jValueAt = j2;
        }
        float pressure = motionEvent.getPressure(i);
        char c2 = ' ';
        long j3 = 4294967295L;
        long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(motionEvent.getX(i))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY(i))) & 4294967295L);
        if (i == 0) {
            if (r48 != null) {
                jFloatToRawIntBits = r48.ᛶᛴᛵᲁ;
            } else {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getRawX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY())) & 4294967295L);
            }
            j = r46.ᲇᲀᛴᛸ(jFloatToRawIntBits);
        } else {
            if (r48 != null) {
                jFloatToRawIntBits = r48.ᛶᛴᛵᲁ;
            } else {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getRawX(i))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY(i))) & 4294967295L);
            }
            j = r46.ᲇᲀᛴᛸ(jFloatToRawIntBits);
        }
        long j4 = jFloatToRawIntBits;
        long j5 = j;
        int toolType = motionEvent.getToolType(i);
        if (toolType != 0) {
            int i3 = 2;
            if (toolType == 1) {
                i2 = ((motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584)) && (!this.ᲁᲈᲁᛶ || this.ᛸᛳᛱᛷ)) ? i3 : 1;
            } else if (toolType != 2) {
                if (toolType != 3) {
                    i3 = 4;
                    if (toolType != 4) {
                        i2 = 0;
                    }
                }
            } else {
                i2 = 3;
            }
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
        int historySize = motionEvent.getHistorySize();
        int i4 = 0;
        while (true) {
            c = c2;
            jFloatToRawIntBits2 = 0;
            fFloatValue = 1.0f;
            if (i4 >= historySize) {
                break;
            }
            float historicalX = motionEvent.getHistoricalX(i, i4);
            float historicalY = motionEvent.getHistoricalY(i, i4);
            long j6 = j3;
            if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) < 2139095040) {
                long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(historicalX)) << c) | (((long) Float.floatToRawIntBits(historicalY)) & j6);
                long historicalEventTime = motionEvent.getHistoricalEventTime(i4);
                float historicalAxisValue = motionEvent.getHistoricalAxisValue(52, i, i4);
                Float fValueOf = historicalAxisValue > 0.0f ? Float.valueOf(historicalAxisValue) : null;
                float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 1.0f;
                if (motionEvent.getClassification() == 3) {
                    jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(50, i, i4))) << c) | (((long) Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(51, i, i4))) & j6);
                }
                arrayList.add(new ᛷᲈᛳᛱ(historicalEventTime, jFloatToRawIntBits5, fFloatValue2, jFloatToRawIntBits2, jFloatToRawIntBits5));
            }
            i4++;
            c2 = c;
            j3 = j6;
        }
        long j7 = j3;
        if (motionEvent.getActionMasked() == 8) {
            jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(10))) << c) | (((long) Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f)) & j7);
        } else {
            jFloatToRawIntBits3 = 0;
        }
        if (motionEvent.getClassification() == 5) {
            float axisValue = motionEvent.getAxisValue(52, i);
            Float fValueOf2 = axisValue > 0.0f ? Float.valueOf(axisValue) : null;
            if (fValueOf2 != null) {
                fFloatValue = fValueOf2.floatValue();
            }
        }
        float f = fFloatValue;
        if (motionEvent.getClassification() == 3) {
            jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(50, i))) << c) | (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(51, i))) & j7);
        }
        return new ᛴᲀᛸᲁ(jValueAt, motionEvent.getEventTime(), j4, j5, z, pressure, i2, this.ᲇᛲᛲᛳ.get(motionEvent.getPointerId(i), false), arrayList, jFloatToRawIntBits3, f, jFloatToRawIntBits2, jFloatToRawIntBits4);
    }

    public final ᲇᛱᛳᛶ ᲇᛲᛲᛳ(MotionEvent motionEvent, ᲈᛲᛵᛷ r18) {
        int actionIndex;
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.ᲇᛲᛲᛳ;
        if (actionMasked == 3 || actionMasked == 4) {
            this.ᲈᛵᲇᛶ.clear();
            sparseBooleanArray.clear();
            this.ᲁᲈᲁᛶ = false;
            this.ᛸᛳᛱᛷ = false;
            this.ᲀᛵᛵᲁ = null;
            return null;
        }
        ᲈᛵᲇᛶ(motionEvent);
        ᛶᛴᛵᲁ(motionEvent);
        boolean z = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z2 = actionMasked == 8;
        if (z) {
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        ArrayList arrayList = this.ᛸᛲᛵᲁ;
        arrayList.clear();
        if (motionEvent.getActionMasked() == 0) {
            boolean z3 = Build.VERSION.SDK_INT >= 34 && (motionEvent.getClassification() == 3 || motionEvent.getClassification() == 5);
            boolean z4 = motionEvent.getButtonState() == 0 && (motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584));
            if (z3 || z4) {
                this.ᲁᲈᲁᛶ = true;
            }
        }
        if (Build.VERSION.SDK_INT < 34 || motionEvent.getClassification() != 3) {
            this.ᛸᛳᛱᛷ = false;
            int pointerCount = motionEvent.getPointerCount();
            int i = 0;
            while (i < pointerCount) {
                arrayList.add(ᛸᛲᛵᲁ(r18, motionEvent, null, i, (z || i == actionIndex || (z2 && motionEvent.getButtonState() == 0)) ? false : true));
                i++;
            }
        } else {
            this.ᛸᛳᛱᛷ = true;
            if (motionEvent.getActionMasked() == 0) {
                this.ᲀᛵᛵᲁ = new ᛳᛵᛸᛲ((((long) Float.floatToRawIntBits(motionEvent.getRawX(0))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY(0))) & 4294967295L));
            }
            arrayList.add(ᛸᛲᛵᲁ(r18, motionEvent, this.ᲀᛵᛵᲁ, 0, false));
        }
        if (motionEvent.getActionMasked() == 1) {
            this.ᲁᲈᲁᛶ = false;
            this.ᛸᛳᛱᛷ = false;
            this.ᲀᛵᛵᲁ = null;
        }
        ᲇᛸᛵᛶ(motionEvent);
        motionEvent.getEventTime();
        return new ᲇᛱᛳᛶ(arrayList, motionEvent, (byte) 9);
    }

    public final void ᲇᛸᛵᛶ(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.ᲇᛲᛲᛳ;
        SparseLongArray sparseLongArray = this.ᲈᛵᲇᛶ;
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!sparseBooleanArray.get(pointerId, false)) {
                sparseLongArray.delete(pointerId);
                sparseBooleanArray.delete(pointerId);
            }
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount = motionEvent.getPointerCount();
                int i = 0;
                while (true) {
                    if (i >= pointerCount) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    } else if (motionEvent.getPointerId(i) == iKeyAt) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }

    public final void ᲈᛵᲇᛶ(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            int toolType = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType == this.ᛴᛱᛲᛵ && source == this.ᛲᛲᛸᲈ) {
                return;
            }
            this.ᛴᛱᛲᛵ = toolType;
            this.ᛲᛲᛸᲈ = source;
            this.ᲇᛲᛲᛳ.clear();
            this.ᲈᛵᲇᛶ.clear();
        }
    }
}
