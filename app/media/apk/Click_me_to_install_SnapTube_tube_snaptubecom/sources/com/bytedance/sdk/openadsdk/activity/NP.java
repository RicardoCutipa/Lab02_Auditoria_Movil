package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.reward.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.du;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.oA.dZO;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.utils.YB;
import com.bytedance.sdk.openadsdk.utils.bTk;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.ArrayList;
import java.util.List;
import o.e05;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private static com.bytedance.sdk.openadsdk.EW.oA.EW NP;
    private static com.bytedance.sdk.openadsdk.EW.lc.NP lc;
    private boolean AJB;
    public YB EW;
    private com.bytedance.sdk.openadsdk.activity.lc Jjt;
    private com.bytedance.sdk.openadsdk.core.oA.lc Mw;
    private dZO PS;
    private AbstractC0140NP Ps;
    private int UtC;
    private com.bytedance.sdk.openadsdk.core.oA.lc Wd;
    private Runnable XiW;
    private Activity YB;
    private final List<bTk> Zd = new ArrayList();
    private final Bundle bTk = new Bundle();
    private com.bytedance.sdk.openadsdk.EW.oA.EW dZO;
    private int dms;
    private Bundle du;
    private boolean fH;
    private com.bytedance.sdk.openadsdk.dms.YB fg;
    private final UtC oA;
    private final com.bytedance.sdk.openadsdk.ypP.dZO oIF;
    private com.bytedance.sdk.openadsdk.component.reward.top.lc phC;
    private boolean rHn;
    private int rkJ;
    private com.bytedance.sdk.openadsdk.EW.lc.NP seu;
    private bTk ypP;

    /* loaded from: classes.dex */
    public static class EW extends AbstractC0140NP {
        public EW(NP np, UtC utC, com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar) {
            super(np, utC, lcVar);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.NP.AbstractC0140NP
        public int EW(UtC utC) {
            return PS.Zd().du(String.valueOf(utC.KO()));
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.NP$NP  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0140NP implements Handler.Callback {
        private boolean AJB;
        protected final NP EW;
        protected final UtC NP;
        protected int Zd;
        private final Handler bTk = new Handler(Looper.getMainLooper(), this);
        private final Context dZO;
        protected float lc;
        protected int oA;
        private final com.bytedance.sdk.openadsdk.component.reward.top.lc oIF;
        private boolean seu;

        public AbstractC0140NP(NP np, UtC utC, com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar) {
            this.EW = np;
            this.NP = utC;
            this.oIF = lcVar;
            this.dZO = lcVar.getContext();
            this.Zd = EW(utC);
        }

        private void Zd() {
            if (this.EW.fg()) {
                this.oIF.showSkipButton();
                this.seu = true;
                return;
            }
            this.AJB = true;
            this.oIF.showCloseButton();
        }

        public abstract int EW(UtC utC);

        public void EW() {
            this.bTk.removeMessages(this.oA);
        }

        public void NP() {
            if (this.Zd >= 0 && !this.seu && !this.AJB) {
                this.bTk.removeMessages(this.oA);
                this.bTk.sendEmptyMessage(this.oA);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i == 1) {
                if (this.Zd > 0) {
                    com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar = this.oIF;
                    lcVar.setSkipText(this.Zd + "s");
                    int i2 = this.Zd - 1;
                    this.Zd = i2;
                    if (i2 >= 0) {
                        this.bTk.removeMessages(message.what);
                        this.bTk.sendEmptyMessageDelayed(message.what, 1000L);
                    }
                } else {
                    Zd();
                }
            } else if (i == 2) {
                if (this.Zd > 0) {
                    com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar2 = this.oIF;
                    lcVar2.setSkipText(this.Zd + "s");
                    int i3 = this.Zd - 1;
                    this.Zd = i3;
                    if (i3 >= 0) {
                        this.bTk.removeMessages(message.what);
                        this.bTk.sendEmptyMessageDelayed(message.what, 1000L);
                    }
                } else {
                    Zd();
                }
            }
            return true;
        }

        public void lc() {
            this.bTk.removeMessages(this.oA);
        }

        public void EW(int i) {
            if (this.seu || this.AJB) {
                return;
            }
            float f = i;
            this.lc = f;
            if (f > this.Zd) {
                if (this.oA == 0) {
                    this.oA = 1;
                }
            } else {
                this.oA = 2;
                this.Zd = (int) f;
            }
            this.bTk.removeCallbacksAndMessages(null);
            this.bTk.sendEmptyMessage(this.oA);
        }
    }

    /* loaded from: classes.dex */
    public static class Zd extends AbstractC0140NP {
        private final int bTk;
        private boolean dZO;
        private int oIF;

        public Zd(NP np, UtC utC, com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar) {
            super(np, utC, lcVar);
            this.bTk = PS.Zd().PVN(String.valueOf(utC.KO())).bTk;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.NP.AbstractC0140NP
        public int EW(UtC utC) {
            return PS.Zd().YB(String.valueOf(utC.KO()));
        }

        @Override // com.bytedance.sdk.openadsdk.activity.NP.AbstractC0140NP, android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (!this.dZO && this.Zd <= this.oIF) {
                this.dZO = true;
                bTk du = this.EW.du();
                if (du instanceof com.bytedance.sdk.openadsdk.activity.oA) {
                    ((com.bytedance.sdk.openadsdk.activity.oA) du).rHn();
                }
            }
            super.handleMessage(message);
            return true;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.NP.AbstractC0140NP
        public void EW(int i) {
            boolean z = this.oA == 0;
            int i2 = this.Zd;
            super.EW(i);
            if (z) {
                if (this.oA == 1) {
                    this.oIF = 3;
                } else {
                    this.oIF = (int) ((1.0f - (this.bTk / 100.0f)) * this.lc);
                }
            } else if (this.lc < i2) {
                this.oIF = (int) ((1.0f - (this.bTk / 100.0f)) * this.Zd);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class lc implements Runnable {
        private final UtC EW;

        public lc(UtC utC) {
            this.EW = utC;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.EW.oO()) {
                ypP.EW(PS.EW()).EW(this.EW.DF());
            } else {
                com.bytedance.sdk.openadsdk.component.reward.oA.EW(PS.EW()).EW(this.EW.DF());
            }
        }
    }

    /* loaded from: classes.dex */
    public static class oA {
        public final Bundle EW = new Bundle();
        public final int NP;
        public boolean Zd;
        public final com.bytedance.sdk.openadsdk.component.reward.EW.EW lc;
        public boolean oA;

        public oA(int i, com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
            this.NP = i;
            this.lc = ew;
        }
    }

    public NP(Activity activity, UtC utC) {
        com.bytedance.sdk.openadsdk.core.model.EW Ax;
        List<UtC> lc2;
        this.oA = utC;
        this.YB = activity;
        this.oIF = new com.bytedance.sdk.openadsdk.ypP.dZO(activity.getApplicationContext());
        int i = 0;
        if ((utC instanceof du) && (Ax = ((du) utC).Ax()) != null) {
            boolean YB = Ax.YB();
            this.AJB = YB;
            if (YB) {
                if (!dms.YeO().TTc()) {
                    this.AJB = false;
                }
                if (this.AJB && (lc2 = Ax.lc()) != null) {
                    for (UtC utC2 : lc2) {
                        this.Zd.add(EW(this, utC2, i));
                        this.rkJ++;
                        i++;
                    }
                }
            }
        }
        if (this.Zd.isEmpty() && !rHn.lc(utC)) {
            this.Zd.add(EW(this, utC, i));
            i++;
        }
        if (!dms.YeO().Wd(String.valueOf(utC.KO())) && !rHn.lc(utC)) {
            if (EW()) {
                this.EW = com.bytedance.sdk.openadsdk.utils.bTk.EW(activity, new bTk.EW() { // from class: com.bytedance.sdk.openadsdk.activity.NP.1
                    @Override // com.bytedance.sdk.openadsdk.utils.bTk.EW
                    public View EW() {
                        if (NP.this.phC != null) {
                            return NP.this.phC.getCloseButton();
                        }
                        return null;
                    }

                    @Override // com.bytedance.sdk.openadsdk.utils.bTk.EW
                    public void NP() {
                        if (NP.this.phC != null) {
                            NP.this.phC.setSkipInvisiable();
                        }
                    }
                });
                return;
            }
            return;
        }
        this.Zd.add(new com.bytedance.sdk.openadsdk.activity.lc(this, utC, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public bTk du() {
        return this.ypP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fg() {
        if (this.Zd.isEmpty()) {
            return false;
        }
        List<bTk> list = this.Zd;
        return list.get(list.size() - 1) instanceof com.bytedance.sdk.openadsdk.activity.lc;
    }

    public Bundle AJB() {
        return this.bTk;
    }

    public void Jjt() {
        this.fH = true;
    }

    public boolean Mw() {
        return this.rHn;
    }

    public void PS() {
        this.rHn = true;
    }

    public com.bytedance.sdk.openadsdk.ypP.dZO UtC() {
        return this.oIF;
    }

    public boolean Wd() {
        return this.fH;
    }

    public void YB() {
        com.bytedance.sdk.openadsdk.EW.oA.EW ew = this.dZO;
        if (ew != null) {
            ew.onAdClicked();
            return;
        }
        com.bytedance.sdk.openadsdk.EW.lc.NP np = this.seu;
        if (np != null) {
            np.onAdClicked();
        }
    }

    public com.bytedance.sdk.openadsdk.activity.EW bTk() {
        bTk btk;
        bTk btk2 = this.ypP;
        if (btk2 == null) {
            return null;
        }
        int i = btk2.seu;
        do {
            i++;
            if (i >= this.Zd.size()) {
                return null;
            }
            btk = this.Zd.get(i);
        } while (!(btk instanceof com.bytedance.sdk.openadsdk.activity.EW));
        return (com.bytedance.sdk.openadsdk.activity.EW) btk;
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.lc dZO() {
        return this.phC;
    }

    public void dms() {
        if (Mw()) {
            return;
        }
        PS();
        com.bytedance.sdk.openadsdk.EW.oA.EW ew = this.dZO;
        if (ew != null) {
            ew.EW();
        } else {
            com.bytedance.sdk.openadsdk.EW.lc.NP np = this.seu;
            if (np != null) {
                np.EW();
            }
        }
        Runnable runnable = this.XiW;
        if (runnable != null) {
            runnable.run();
            this.XiW = null;
        }
    }

    public void oA(TTAdActivity tTAdActivity) {
        this.UtC = 6;
        int NP2 = NP();
        for (bTk btk : this.Zd) {
            if (btk.seu >= NP2) {
                btk.Jjt();
            }
        }
        bTk btk2 = this.ypP;
        if (btk2 != null) {
            btk2.PVN();
        }
        bTk btk3 = this.ypP;
        if (btk3 != null && !btk3.du()) {
            Wd.NP().post(new lc(this.oA));
        }
        AbstractC0140NP abstractC0140NP = this.Ps;
        if (abstractC0140NP != null) {
            abstractC0140NP.lc();
        }
        YB yb = this.EW;
        if (yb != null) {
            yb.lc();
        }
        this.ypP = null;
        this.YB = null;
    }

    public int oIF() {
        return this.dms;
    }

    @Nullable
    public bTk seu() {
        int i;
        bTk btk = this.ypP;
        if (btk == null || (i = btk.seu + 1) < 0 || i >= this.Zd.size()) {
            return null;
        }
        return this.Zd.get(i);
    }

    public void ypP() {
        com.bytedance.sdk.openadsdk.EW.oA.EW ew = this.dZO;
        if (ew != null) {
            ew.NP();
            return;
        }
        com.bytedance.sdk.openadsdk.EW.lc.NP np = this.seu;
        if (np != null) {
            np.NP();
        }
    }

    private static bTk EW(NP np, UtC utC, int i) {
        boolean oO = utC.oO();
        AdSlot DF = utC.DF();
        if (DF != null) {
            oO = DF.getDurationSlotType() == 7;
        }
        if (oO) {
            return new com.bytedance.sdk.openadsdk.activity.oA(np, utC, i);
        }
        return new com.bytedance.sdk.openadsdk.activity.Zd(np, utC, i);
    }

    private void lc(bTk btk, oA oAVar) {
        if (this.YB == null) {
            return;
        }
        NP();
        if (btk == null) {
            bTk btk2 = this.ypP;
            int i = btk2 != null ? btk2.seu + 1 : 0;
            if (i < this.Zd.size()) {
                btk = this.Zd.get(i);
            }
            if (btk == null) {
                EW(this.ypP);
                return;
            }
        }
        bTk btk3 = this.ypP;
        if (btk3 != null) {
            if (btk3 == btk) {
                return;
            }
            btk3.oA(this.YB);
            this.ypP.lc(this.YB);
            View EW2 = this.ypP.EW();
            if (EW2 != null) {
                this.Mw.removeView(EW2);
            }
            this.ypP.Jjt();
            this.ypP.AJB = false;
        }
        btk.AJB = true;
        btk.EW(this.YB, oAVar);
        View EW3 = btk.EW();
        if (EW3 != null) {
            ViewParent parent = EW3.getParent();
            if (parent != null) {
                if (parent == this.Mw) {
                    EW3.setVisibility(0);
                } else if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(EW3);
                }
            }
            if (EW3.getParent() == null) {
                this.Mw.addView(EW3, new ViewGroup.LayoutParams(-1, -1));
            }
            if (this.YB.getWindow().getContainer() == null) {
                this.YB.setContentView(this.Wd);
            }
        }
        bTk btk4 = this.ypP;
        this.ypP = btk;
        EW(btk4, btk, oAVar);
    }

    public void NP(TTAdActivity tTAdActivity) {
        this.UtC = 3;
        bTk btk = this.ypP;
        if (btk != null) {
            btk.NP(tTAdActivity);
        }
        AbstractC0140NP abstractC0140NP = this.Ps;
        if (abstractC0140NP != null) {
            abstractC0140NP.NP();
        }
        YB yb = this.EW;
        if (yb != null) {
            yb.EW();
        }
    }

    public void Zd(TTAdActivity tTAdActivity) {
        this.UtC = 5;
        bTk btk = this.ypP;
        if (btk != null) {
            btk.lc(tTAdActivity);
        }
    }

    public void Zd() {
        bTk btk = this.ypP;
        if (btk != null) {
            btk.PS();
        }
    }

    public boolean EW() {
        return this.AJB;
    }

    public void EW(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.EW.oA.EW ew, com.bytedance.sdk.openadsdk.EW.lc.NP np) {
        this.du = bundle;
        this.UtC = 1;
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(tTAdActivity);
        this.Wd = lcVar;
        if (Build.VERSION.SDK_INT >= 35) {
            lcVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar2 = new com.bytedance.sdk.openadsdk.core.oA.lc(tTAdActivity);
        this.Mw = lcVar2;
        this.Wd.addView(lcVar2, new FrameLayout.LayoutParams(-1, -1));
        if (this.AJB) {
            this.fg = new com.bytedance.sdk.openadsdk.dms.YB(tTAdActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, jio.lc(tTAdActivity, 2.0f));
            layoutParams.gravity = 80;
            this.Wd.addView(this.fg, layoutParams);
            dZO dzo = new dZO(tTAdActivity);
            this.PS = dzo;
            dzo.setTextColor(-1);
            this.PS.setTextSize(15.0f);
            this.PS.setShadowLayer(1.0f, 0.0f, 1.0f, ViewCompat.MEASURED_STATE_MASK);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = jio.lc(tTAdActivity, 60.0f);
            layoutParams2.rightMargin = jio.lc(tTAdActivity, 16.0f);
            layoutParams2.gravity = 8388661;
            this.Wd.addView(this.PS, layoutParams2);
            com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar3 = new com.bytedance.sdk.openadsdk.component.reward.top.lc(tTAdActivity);
            this.phC = lcVar3;
            this.Wd.addView(lcVar3, new FrameLayout.LayoutParams(-1, -2));
            this.phC.EW(this.oA);
            this.phC.setShowDislike(true);
        }
        this.dZO = ew;
        this.seu = np;
        if (ew == null && bundle != null) {
            this.dZO = NP;
            NP = null;
        }
        if (np == null && bundle != null) {
            this.seu = lc;
            lc = null;
        }
        lc(null, new oA(1, null));
    }

    public int NP() {
        bTk btk = this.ypP;
        if (btk != null) {
            return btk.seu;
        }
        return -1;
    }

    public void NP(bTk btk, oA oAVar) {
        bTk btk2 = this.ypP;
        if (btk2 == null || btk2 == btk) {
            if (btk2 != null && (btk2 instanceof com.bytedance.sdk.openadsdk.activity.EW)) {
                final long dZO = (btk2.Ps() == null || this.ypP.Ps().rHn == null) ? 0L : this.ypP.Ps().rHn.dZO();
                final int i = this.ypP.seu + 1;
                long currentTimeMillis = System.currentTimeMillis();
                bTk btk3 = this.ypP;
                com.bytedance.sdk.openadsdk.Zd.lc.EW(currentTimeMillis, btk3.dZO, btk3.b_(), "dislike_skip", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.activity.NP.2
                    @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                    public JSONObject EW() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ad_show_order", i);
                            jSONObject2.put("pag_json_data", jSONObject3.toString());
                            jSONObject.put(IntentUtil.DURATION, dZO);
                            jSONObject.put("ad_extra_data", jSONObject2);
                        } catch (Throwable unused) {
                        }
                        return jSONObject;
                    }
                });
            }
            lc(bTk(), oAVar);
        }
    }

    public com.bytedance.sdk.openadsdk.activity.lc oA() {
        com.bytedance.sdk.openadsdk.activity.lc lcVar = this.Jjt;
        if (lcVar != null) {
            return lcVar;
        }
        bTk btk = this.ypP;
        int i = btk != null ? btk.seu : -1;
        int size = this.Zd.size() - 1;
        while (true) {
            if (size <= i) {
                break;
            }
            bTk btk2 = this.Zd.get(size);
            if (btk2 instanceof com.bytedance.sdk.openadsdk.activity.lc) {
                this.Jjt = (com.bytedance.sdk.openadsdk.activity.lc) btk2;
                break;
            }
            size--;
        }
        return this.Jjt;
    }

    public void lc(TTAdActivity tTAdActivity) {
        this.UtC = 4;
        bTk btk = this.ypP;
        if (btk != null) {
            btk.oA(tTAdActivity);
        }
        AbstractC0140NP abstractC0140NP = this.Ps;
        if (abstractC0140NP != null) {
            abstractC0140NP.EW();
        }
        YB yb = this.EW;
        if (yb != null) {
            yb.NP();
        }
    }

    public Activity lc() {
        return this.YB;
    }

    private void EW(bTk btk, bTk btk2, oA oAVar) {
        if (this.AJB) {
            boolean z = btk2 instanceof com.bytedance.sdk.openadsdk.activity.EW;
            if (z) {
                this.dms++;
                EW(0.0f);
                if (this.Ps == null) {
                    if (btk2 instanceof com.bytedance.sdk.openadsdk.activity.Zd) {
                        this.Ps = new EW(this, this.oA, this.phC);
                    } else {
                        this.Ps = new Zd(this, this.oA, this.phC);
                    }
                }
                int i = 0;
                for (int i2 = btk2.seu; i2 < this.Zd.size(); i2++) {
                    bTk btk3 = this.Zd.get(i2);
                    if (btk3 instanceof com.bytedance.sdk.openadsdk.activity.lc) {
                        break;
                    }
                    e05 kso = btk3.dZO.kso();
                    i = kso != null ? (int) (i + kso.u()) : (int) (i + 10);
                }
                this.Ps.EW(i);
                YB yb = this.EW;
                if (yb != null && btk == null) {
                    yb.EW(i * 1000);
                }
            } else if (btk2 instanceof com.bytedance.sdk.openadsdk.activity.lc) {
                com.bytedance.sdk.openadsdk.dms.YB yb2 = this.fg;
                if (yb2 != null) {
                    jio.oIF(yb2);
                    this.fg = null;
                }
                com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar = this.phC;
                if (lcVar != null) {
                    jio.oIF(lcVar);
                    jio.oIF(this.phC.getITopLayout());
                    this.phC = null;
                }
                AbstractC0140NP abstractC0140NP = this.Ps;
                if (abstractC0140NP != null) {
                    abstractC0140NP.lc();
                }
                if (btk instanceof com.bytedance.sdk.openadsdk.activity.oA) {
                    ((com.bytedance.sdk.openadsdk.activity.oA) btk).rHn();
                }
                YB yb3 = this.EW;
                if (yb3 != null) {
                    yb3.lc();
                }
            }
            if (z) {
                this.PS.setText(this.YB.getString(com.bytedance.sdk.component.utils.du.NP(PS.EW(), "tt_multiple_ad_indicator"), Integer.valueOf(btk2.seu + 1), Integer.valueOf(this.rkJ)));
            } else {
                this.PS.setVisibility(8);
            }
        }
        for (int i3 = btk != null ? btk.seu : 0; i3 < this.Zd.size(); i3++) {
            this.Zd.get(i3).EW(btk, btk2, oAVar);
        }
        btk2.EW(this.YB, this.du);
        int i4 = this.UtC;
        if (i4 == 2) {
            btk2.Zd(this.YB);
        } else if (i4 == 3) {
            btk2.Zd(this.YB);
            btk2.NP(this.YB);
            btk2.NP(true);
        } else if (i4 == 4) {
            btk2.NP(false);
            btk2.oA(this.YB);
        } else if (i4 == 5) {
            btk2.lc(this.YB);
        }
    }

    public void EW(TTAdActivity tTAdActivity) {
        this.UtC = 2;
        bTk btk = this.ypP;
        if (btk != null) {
            btk.Zd(tTAdActivity);
        }
    }

    public void EW(boolean z) {
        bTk btk = this.ypP;
        if (btk != null) {
            btk.NP(z);
        }
    }

    public void EW(TTAdActivity tTAdActivity, Bundle bundle) {
        com.bytedance.sdk.openadsdk.EW.oA.EW ew = this.dZO;
        if (ew != null) {
            NP = ew;
            return;
        }
        com.bytedance.sdk.openadsdk.EW.lc.NP np = this.seu;
        if (np != null) {
            lc = np;
        }
    }

    public void EW(bTk btk, oA oAVar) {
        bTk btk2 = this.ypP;
        if (btk2 == null || btk2 == btk) {
            lc(null, oAVar);
        }
    }

    public void EW(bTk btk) {
        Activity activity = this.YB;
        if (activity != null) {
            activity.finish();
        }
    }

    public void EW(bTk btk, boolean z, boolean z2, boolean z3, int i) {
        com.bytedance.sdk.openadsdk.activity.lc oA2;
        bTk btk2 = this.ypP;
        if ((btk2 == null || btk2 == btk) && (oA2 = oA()) != null) {
            oA oAVar = new oA(i, btk != null ? btk.Ps() : null);
            oAVar.EW.putBoolean("isSkip", z);
            oAVar.EW.putBoolean("force", z2);
            oAVar.EW.putBoolean("isFromLandingPage", z3);
            lc(oA2, oAVar);
        }
    }

    public void EW(Activity activity) {
        bTk btk = this.ypP;
        if (btk != null) {
            btk.EW(activity);
        }
    }

    public void EW(float f) {
        com.bytedance.sdk.openadsdk.dms.YB yb = this.fg;
        if (yb == null) {
            return;
        }
        yb.setProgress(f);
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i == 0 && this.fg.getVisibility() == 0) {
            this.fg.setVisibility(4);
        } else if (i <= 0 || this.fg.getVisibility() == 0) {
        } else {
            this.fg.setVisibility(0);
        }
    }

    public void EW(int i) {
        AbstractC0140NP abstractC0140NP = this.Ps;
        if (abstractC0140NP == null) {
            return;
        }
        if (i == 2) {
            abstractC0140NP.EW();
            YB yb = this.EW;
            if (yb != null) {
                yb.NP();
            }
        } else if (i == 1) {
            abstractC0140NP.NP();
            YB yb2 = this.EW;
            if (yb2 != null) {
                yb2.EW();
            }
        }
    }

    public void EW(final bTk btk, final boolean z, final int i, final String str, final int i2, final String str2) {
        Activity activity;
        if (!this.rHn) {
            this.XiW = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.NP.3
                @Override // java.lang.Runnable
                public void run() {
                    NP.this.EW(btk, z, i, str, i2, str2);
                }
            };
        } else if (Wd()) {
        } else {
            Jjt();
            if (this.dZO == null || (activity = this.YB) == null) {
                return;
            }
            activity.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.NP.4
                @Override // java.lang.Runnable
                public void run() {
                    NP.this.dZO.EW(z, i, str, i2, str2);
                }
            });
            if (EW()) {
                com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), btk.dZO, btk.b_(), z ? "reward_success" : "reward_fail");
            }
        }
    }

    public void EW(View view) {
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.Mw.addView(view, 0);
    }
}
