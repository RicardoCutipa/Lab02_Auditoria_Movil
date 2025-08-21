package com.bytedance.sdk.openadsdk.core.NP;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.AJB;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.Wd;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.xW;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import o.ui9;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends lc {
    private static int WDI = Integer.MIN_VALUE;
    protected WeakReference<View> AJB;
    private String EW;
    protected boolean Jjt;
    protected com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk Mw;
    private WeakReference<Activity> NP;
    protected Map<String, Object> PS;
    protected PangleAd UtC;
    protected ui9 Wd;
    protected AJB YB;
    protected Context Zd;
    protected final UtC bTk;
    protected final int dZO;
    protected PAGNativeAd dms;
    protected com.bytedance.sdk.openadsdk.core.seu.NP du;
    protected int fg;
    private boolean lc;
    public Wd oA;
    protected final String oIF;
    protected WeakReference<View> seu;
    protected EW ypP;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(View view, int i);
    }

    public NP(@NonNull Context context, @NonNull UtC utC, @NonNull String str, int i) {
        this.Jjt = false;
        this.fg = 0;
        this.lc = false;
        this.Zd = context;
        this.bTk = utC;
        this.oIF = str;
        this.dZO = i;
    }

    public boolean EW(AJB ajb, Map<String, Object> map) {
        return false;
    }

    public void NP(View view) {
        if (view == null) {
            return;
        }
        this.AJB = new WeakReference<>(view);
    }

    public void Zd(boolean z) {
        this.Jjt = z;
    }

    public String bTk() {
        return this.EW;
    }

    public void lc(int i) {
        this.PVN = i;
    }

    public View oA() {
        WeakReference<Activity> weakReference = this.NP;
        if (weakReference != null && weakReference.get() != null) {
            View findViewById = this.NP.get().findViewById(520093713);
            View findViewById2 = this.NP.get().findViewById(520093713);
            if (findViewById == null) {
                return findViewById2;
            }
            return findViewById;
        }
        return null;
    }

    public static boolean lc(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || EW(view.getContext()) == view.getId() || dms.Do == view.getId() || dms.xU == view.getId();
    }

    public void EW(com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk btk) {
        this.Mw = btk;
    }

    public void NP(int i) {
        this.MsH = i;
    }

    public View Zd() {
        WeakReference<Activity> weakReference = this.NP;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.NP.get().findViewById(16908290);
    }

    public void EW(com.bytedance.sdk.openadsdk.core.seu.NP np) {
        this.du = np;
    }

    public void EW(PAGNativeAd pAGNativeAd) {
        this.dms = pAGNativeAd;
    }

    public void Zd(int i) {
        this.fg = i;
    }

    public void EW(PangleAd pangleAd) {
        this.UtC = pangleAd;
    }

    public void EW(ui9 ui9Var) {
        this.Wd = ui9Var;
    }

    public void EW(EW ew) {
        this.ypP = ew;
    }

    public void EW(Activity activity) {
        if (activity == null) {
            return;
        }
        this.NP = new WeakReference<>(activity);
    }

    public NP(@NonNull Context context, @NonNull UtC utC, @NonNull String str, int i, boolean z) {
        this(context, utC, str, i);
        this.lc = z;
    }

    public void EW(View view) {
        if (view == null) {
            return;
        }
        this.seu = new WeakReference<>(view);
    }

    public void EW(Map<String, Object> map) {
        Map<String, Object> map2 = this.PS;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.PS);
        }
        this.PS = map;
    }

    public void EW(int i) {
        this.KW = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.content.Context] */
    @Override // com.bytedance.sdk.openadsdk.core.NP.lc
    public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i;
        boolean z2;
        UtC utC;
        if (this.Zd == null) {
            this.Zd = PS.EW();
        }
        if ((this.lc || !EW(view, 1, f, f2, f3, f4, sparseArray, z)) && this.Zd != null) {
            Wd wd = this.oA;
            if (wd != null) {
                int i2 = wd.ypP;
                JSONObject jSONObject3 = wd.dms;
                JSONObject jSONObject4 = wd.PS;
                z2 = wd.UtC;
                i = i2;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                jSONObject = null;
                jSONObject2 = null;
                i = -1;
                z2 = false;
            }
            long j = this.rkJ;
            long j2 = this.XiW;
            WeakReference<View> weakReference = this.seu;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.AJB;
            AJB EW2 = EW(f, f2, f3, f4, sparseArray, j, j2, view2, weakReference2 == null ? null : weakReference2.get(), bTk(), jio.oA(this.Zd), jio.oIF(this.Zd), jio.bTk(this.Zd), i, jSONObject, jSONObject2);
            this.YB = EW2;
            if (EW(EW2, this.PS)) {
                return;
            }
            if (this.Wd != null) {
                if (this.PS == null) {
                    this.PS = new HashMap();
                }
                this.PS.put(IntentUtil.DURATION, Long.valueOf(this.Wd.oA()));
            }
            if (!this.lc && !z2) {
                EW ew = this.ypP;
                if (ew != null) {
                    ew.EW(view, -1);
                }
                if (EW(view, z)) {
                    boolean NP = rHn.NP(this.bTk);
                    String EW3 = NP ? this.oIF : WDI.EW(this.dZO);
                    if (view != null) {
                        try {
                            if (((Boolean) view.getTag(520093762)).booleanValue()) {
                                xW.EW(true);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    Activity EW4 = view != null ? com.bytedance.sdk.component.utils.NP.EW(view) : null;
                    boolean EW5 = xW.EW(EW4 == null ? this.Zd : EW4, this.bTk, this.dZO, this.dms, this.UtC, EW3, this.Mw, NP, 0);
                    xW.EW(false);
                    if (EW5 || (utC = this.bTk) == null || utC.XS() == null || this.bTk.XS().lc() != 2) {
                        UtC utC2 = this.bTk;
                        if (utC2 != null && !EW5 && TextUtils.isEmpty(utC2.eZ()) && com.bytedance.sdk.openadsdk.Zd.NP.EW(this.oIF)) {
                            com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(this.Zd, this.bTk, this.oIF).Zd();
                        }
                        com.bytedance.sdk.openadsdk.Zd.lc.EW("click", this.bTk, this.YB, this.oIF, EW5, this.PS, z ? 1 : 2);
                        return;
                    }
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW("click", this.bTk, this.YB, this.oIF, true, this.PS, z ? 1 : 2);
        }
    }

    public boolean EW(View view, boolean z) {
        return EW(view, this.bTk, z);
    }

    public static boolean EW(View view, UtC utC, boolean z) {
        if (view != null && utC != null) {
            try {
                int i = com.bytedance.sdk.component.adexpress.dynamic.EW.fg;
                String valueOf = String.valueOf(view.getTag(i));
                if (view.getTag(i) != null && !TextUtils.isEmpty(valueOf)) {
                    if ("click".equals(valueOf)) {
                        return z;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (lc(view)) {
                return utC.du() != 1 || z;
            } else if (utC.UtC() == 1 && !z) {
                return false;
            }
        }
        return true;
    }

    public AJB EW(float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, long j, long j2, View view, View view2, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        return new AJB.EW().bTk(f).oA(f2).Zd(f3).lc(f4).NP(j).EW(j2).NP(jio.EW(view)).EW(jio.EW(view2)).lc(jio.lc(view)).Zd(jio.lc(view2)).Zd(this.PVN).oA(this.MsH).bTk(this.KW).EW(sparseArray).NP(seu.NP().EW() ? 1 : 2).EW(str).EW(f5).lc(i).NP(f6).EW(i2).EW(jSONObject).NP(jSONObject2).EW();
    }

    public boolean EW(View view, int i, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
        if (this.du != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.AJB;
            if (weakReference != null) {
                iArr = jio.EW(weakReference.get());
                iArr2 = jio.lc(this.AJB.get());
            }
            this.du.EW(view, i, new Wd.EW().Zd(f).lc(f2).NP(f3).EW(f4).NP(this.rkJ).EW(this.XiW).lc(iArr[0]).Zd(iArr[1]).oA(iArr2[0]).bTk(iArr2[1]).EW(sparseArray).EW(z).EW());
            return true;
        }
        return false;
    }

    private static int EW(Context context) {
        if (WDI == Integer.MIN_VALUE) {
            WDI = du.oA(context, "btn_native_creative");
        }
        return WDI;
    }

    public void EW(String str) {
        this.EW = str;
    }
}
