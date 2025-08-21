package com.bytedance.sdk.openadsdk.core.NP;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu.dZO;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.dms;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class EW extends NP {
    private boolean EW;
    private boolean NP;
    private WeakReference<InterfaceC0146EW> WDI;
    private int jio;
    private boolean lc;

    /* renamed from: com.bytedance.sdk.openadsdk.core.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0146EW {
        long getVideoProgress();
    }

    public EW(@NonNull Context context, @NonNull UtC utC, @NonNull String str, int i) {
        super(context, utC, str, i);
        this.EW = true;
        this.NP = false;
        this.lc = false;
    }

    private boolean AJB() {
        if (((NP) this).bTk == null || seu()) {
            return false;
        }
        if (((NP) this).bTk.Gx() != 5 && ((NP) this).bTk.Gx() != 15) {
            return false;
        }
        if (this.jio == 0) {
            this.jio = ((NP) this).bTk.Kps();
        }
        NP();
        EW();
        lc();
        if (this.jio == 5 && dZO() && EW() && !NP() && !lc()) {
            return false;
        }
        int i = this.jio;
        if (i != 1 && i != 2 && i != 5) {
            return false;
        }
        return true;
    }

    private boolean Zd(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.Wd.NP.bTk) || view.getId() == dms.Ig || view.getId() == dms.qcH || view.getId() == dms.kso || view.getId() == dms.pi || view.getId() == dms.ktR || view.getId() == 520093726 || view.getId() == dms.av) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return false;
            }
            if (Zd(viewGroup.getChildAt(i))) {
                return true;
            }
            i++;
        }
    }

    private boolean dZO() {
        if (UtC.oA(((NP) this).bTk) && ((NP) this).bTk.fH() == 1) {
            return true;
        }
        return false;
    }

    private boolean seu() {
        return this instanceof dZO;
    }

    public void EW(boolean z) {
        this.EW = z;
    }

    public boolean NP() {
        return false;
    }

    public boolean lc() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x03b2, code lost:
        if (((java.lang.Boolean) r4.getTag(520093762)).booleanValue() != false) goto L182;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.content.Context] */
    @Override // com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(android.view.View r31, float r32, float r33, float r34, float r35, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.NP.lc.EW> r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.NP.EW.EW(android.view.View, float, float, float, float, android.util.SparseArray, boolean):void");
    }

    public void NP(boolean z) {
        this.NP = z;
    }

    public void lc(boolean z) {
        this.lc = z;
    }

    private String NP(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c = 0;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c = 1;
                    break;
                }
                break;
            case -712491894:
                if (str.equals("embeded_ad")) {
                    c = 2;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c = 3;
                    break;
                }
                break;
            case 2091589896:
                if (str.equals("slide_banner_ad")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "banner_call";
            case 1:
                return "open_ad";
            case 2:
                return "feed_call";
            case 3:
                return "interaction_call";
            case 4:
                return "banner_call";
            default:
                return "";
        }
    }

    public boolean EW() {
        UtC utC = ((NP) this).bTk;
        if (utC == null) {
            return true;
        }
        int NP = PS.Zd().NP(utC.KO());
        int lc = Jjt.lc(PS.EW());
        if (NP != 1) {
            if (NP == 2) {
                return WDI.oA(lc) || WDI.Zd(lc) || WDI.bTk(lc);
            } else if (NP != 3) {
                return NP != 5 || WDI.Zd(lc) || WDI.bTk(lc);
            } else {
                return false;
            }
        }
        return WDI.Zd(lc);
    }

    public void EW(InterfaceC0146EW interfaceC0146EW) {
        this.WDI = new WeakReference<>(interfaceC0146EW);
    }
}
