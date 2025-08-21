package com.bytedance.sdk.component.adexpress.NP;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.NP.AJB;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class ypP implements AJB.EW {
    Jjt EW;
    @NonNull
    private List<AJB> NP;
    private AtomicBoolean Zd = new AtomicBoolean(false);
    private seu lc;

    public ypP(List<AJB> list, seu seuVar) {
        this.NP = list;
        this.lc = seuVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB.EW
    public void EW() {
        this.lc.Zd();
        Iterator<AJB> it2 = this.NP.iterator();
        while (it2.hasNext() && !it2.next().EW(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB.EW
    public boolean NP(AJB ajb) {
        int indexOf = this.NP.indexOf(ajb);
        return indexOf < this.NP.size() - 1 && indexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB.EW
    public boolean lc() {
        return this.Zd.get();
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB.EW
    public Jjt NP() {
        return this.EW;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB.EW
    public void EW(AJB ajb) {
        int indexOf = this.NP.indexOf(ajb);
        if (indexOf < 0) {
            return;
        }
        do {
            indexOf++;
            if (indexOf >= this.NP.size()) {
                return;
            }
        } while (!this.NP.get(indexOf).EW(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB.EW
    public void EW(Jjt jjt) {
        this.EW = jjt;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB.EW
    public void EW(boolean z) {
        this.Zd.getAndSet(z);
    }
}
