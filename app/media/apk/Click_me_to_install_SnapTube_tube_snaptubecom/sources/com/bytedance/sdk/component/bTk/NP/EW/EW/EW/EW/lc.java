package com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public abstract class lc {
    private final Context EW;
    protected final List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> NP = new ArrayList();
    private boolean lc = false;
    private final Runnable Zd = new Runnable() { // from class: com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.lc.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (lc.this) {
                try {
                    if (lc.this.NP.isEmpty()) {
                        lc.this.lc = false;
                        return;
                    }
                    ArrayList arrayList = new ArrayList(lc.this.NP);
                    lc.this.NP.clear();
                    lc.this.lc = false;
                    lc.this.Zd(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public lc(Context context) {
        this.EW = context;
    }

    public abstract String NP();

    public void Zd(List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list) {
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), NP(), list);
    }

    public void lc(List<String> list) {
        if (list != null && !list.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> it2 = this.NP.iterator();
                while (it2.hasNext()) {
                    com.bytedance.sdk.component.bTk.NP.EW.Zd.EW next = it2.next();
                    if (next != null) {
                        String lc = next.lc();
                        if (!TextUtils.isEmpty(lc) && list.contains(lc)) {
                            it2.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("DBInsertMemRepo", NP() + "deleteMemList: " + th.getMessage());
            }
        }
    }

    public Context oA() {
        return this.EW;
    }

    private void EW() {
        if (this.lc) {
            return;
        }
        com.bytedance.sdk.component.bTk.NP.EW.oIF.EW.EW().postDelayed(this.Zd, com.bytedance.sdk.component.bTk.NP.EW.oIF.EW.NP());
        this.lc = true;
    }

    public synchronized void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew) {
        if (ew.oIF() != null && !TextUtils.isEmpty(ew.lc())) {
            this.NP.add(ew);
            EW();
        }
    }
}
