package com.bytedance.adsdk.ugeno.dZO;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes.dex */
public abstract class NP {
    private final DataSetObservable EW = new DataSetObservable();
    private DataSetObserver NP;

    public float EW(int i) {
        return 1.0f;
    }

    public abstract int EW();

    public abstract boolean EW(View view, Object obj);

    public Parcelable NP() {
        return null;
    }

    public void lc() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.NP;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.EW.notifyChanged();
    }

    public int EW(Object obj) {
        return -1;
    }

    public Object EW(ViewGroup viewGroup, int i) {
        return EW((View) viewGroup, i);
    }

    public void EW(ViewGroup viewGroup, int i, Object obj) {
        EW((View) viewGroup, i, obj);
    }

    @Deprecated
    public Object EW(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void EW(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void EW(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.NP = dataSetObserver;
        }
    }
}
