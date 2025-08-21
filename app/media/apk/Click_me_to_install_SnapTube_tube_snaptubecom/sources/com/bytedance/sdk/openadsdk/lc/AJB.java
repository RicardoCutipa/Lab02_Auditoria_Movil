package com.bytedance.sdk.openadsdk.lc;

import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.core.lc.Zd;
import com.bytedance.sdk.openadsdk.utils.MP;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class AJB {
    private String Jjt;
    private int Mw;
    private int PS;
    private FilterWord UtC;
    private String Wd;
    private String YB;
    protected IListenerManager bTk;
    private String dms;
    private String ypP;
    public static FilterWord EW = new FilterWord("", "");
    public static int NP = 1;
    public static int lc = 2;
    public static int Zd = 3;
    public static int oA = 4;
    private final Set<lc> oIF = new HashSet();
    private final Set<NP> dZO = new HashSet();
    private final Set<Zd> seu = new HashSet();
    private final Set<EW> AJB = new HashSet();

    /* loaded from: classes.dex */
    public interface EW {
        void EW(List<FilterWord> list);
    }

    /* loaded from: classes.dex */
    public interface NP {
        void EW(int i);
    }

    /* loaded from: classes.dex */
    public interface Zd {
        void EW(String str);
    }

    /* loaded from: classes.dex */
    public interface lc {
        void EW(FilterWord filterWord);
    }

    private void AJB() {
        for (lc lcVar : this.oIF) {
            lcVar.EW(this.UtC);
        }
    }

    public void NP(String str) {
        this.ypP = str;
    }

    public void Zd() {
        if (!lc() && !TextUtils.isEmpty(this.Wd)) {
            this.UtC = new FilterWord("0:00", this.Wd);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.UtC);
        if (!TextUtils.isEmpty(this.YB)) {
            if (TextUtils.isEmpty(this.Wd)) {
                com.bytedance.sdk.openadsdk.lc.NP.EW().EW(this.YB, arrayList, this.ypP);
            } else {
                com.bytedance.sdk.openadsdk.lc.NP.EW().EW(this.YB, arrayList, this.Jjt, this.Wd, this.ypP);
            }
        }
        if (!TextUtils.isEmpty(this.dms)) {
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                oA("onItemClickClosed");
            } else {
                Zd.EW oA2 = com.bytedance.sdk.openadsdk.core.seu.NP().oA(this.dms);
                if (oA2 != null) {
                    oA2.EW();
                    com.bytedance.sdk.openadsdk.core.seu.NP().bTk(this.dms);
                }
            }
        }
        for (NP np : this.dZO) {
            np.EW(NP);
        }
        EW(EW);
        lc("");
    }

    public void bTk() {
        for (NP np : this.dZO) {
            np.EW(oA);
        }
    }

    public int dZO() {
        return this.Mw;
    }

    public boolean lc() {
        FilterWord filterWord = this.UtC;
        return (filterWord == null || filterWord.equals(EW)) ? false : true;
    }

    public void oA() {
        for (NP np : this.dZO) {
            np.EW(lc);
        }
    }

    public String oIF() {
        return this.Wd;
    }

    public boolean seu() {
        if (this.Mw < this.PS) {
            return true;
        }
        return false;
    }

    public void EW() {
        this.oIF.clear();
        this.dZO.clear();
        this.seu.clear();
        this.AJB.clear();
    }

    public FilterWord NP() {
        return this.UtC;
    }

    public void lc(String str) {
        this.Wd = str;
        for (Zd zd : this.seu) {
            zd.EW(this.Wd);
        }
    }

    private void oA(final String str) {
        MP.lc(new com.bytedance.sdk.component.dZO.dZO("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.lc.AJB.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!TextUtils.isEmpty(AJB.this.dms)) {
                        AJB.this.EW(6).executeDisLikeClosedCallback(AJB.this.dms, str);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("TTDislikeManager", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void EW(String str) {
        this.YB = str;
    }

    public void EW(FilterWord filterWord) {
        this.UtC = filterWord;
        AJB();
    }

    public void EW(lc lcVar) {
        this.oIF.add(lcVar);
    }

    public void EW(NP np) {
        this.dZO.add(np);
    }

    public void EW(Zd zd) {
        this.seu.add(zd);
    }

    public void EW(EW ew) {
        this.AJB.add(ew);
    }

    public void EW(List<FilterWord> list) {
        for (EW ew : this.AJB) {
            ew.EW(list);
        }
    }

    public IListenerManager EW(int i) {
        if (this.bTk == null) {
            this.bTk = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW().EW(i));
        }
        return this.bTk;
    }

    public void Zd(String str) {
        this.Jjt = str;
    }

    public static void EW(final int i, final String str, final Zd.EW ew) {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            MP.lc(new com.bytedance.sdk.component.dZO.dZO("DislikeClosed_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.lc.AJB.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.EW EW2 = com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW();
                    if (i == 6 && ew != null) {
                        try {
                            com.bytedance.sdk.openadsdk.multipro.aidl.NP.NP np = new com.bytedance.sdk.openadsdk.multipro.aidl.NP.NP(str, ew);
                            IListenerManager asInterface = IListenerManager.Stub.asInterface(EW2.EW(6));
                            if (asInterface != null) {
                                asInterface.registerDisLikeClosedListener(str, np);
                            }
                        } catch (RemoteException e) {
                            com.bytedance.sdk.component.utils.ypP.EW("TTDislikeManager", e.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    public static void EW(final int i, final String str) {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            MP.lc(new com.bytedance.sdk.component.dZO.dZO("DislikeClosed_unregisterMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.lc.AJB.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.EW EW2 = com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW();
                    if (i == 6) {
                        try {
                            IListenerManager asInterface = IListenerManager.Stub.asInterface(EW2.EW(6));
                            if (asInterface != null) {
                                asInterface.unregisterDisLikeClosedListener(str);
                            }
                        } catch (RemoteException unused) {
                        }
                    }
                }
            }, 5);
        }
    }

    public void EW(int i, int i2) {
        this.Mw = i;
        this.PS = i2;
    }
}
