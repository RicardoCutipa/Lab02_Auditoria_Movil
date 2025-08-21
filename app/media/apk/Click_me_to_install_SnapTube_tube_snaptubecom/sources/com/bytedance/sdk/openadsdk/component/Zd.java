package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.NP;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.XiW;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.MsH;
import com.bytedance.sdk.openadsdk.utils.rHn;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class Zd extends PAGAppOpenAd {
    private final Context EW;
    private final UtC NP;
    private com.bytedance.sdk.openadsdk.EW.Zd.NP Zd;
    private boolean dZO;
    private final AdSlot lc;
    private final boolean oIF;
    private boolean seu;
    private final AtomicBoolean oA = new AtomicBoolean(false);
    private final String bTk = rHn.EW();

    public Zd(Context context, @NonNull UtC utC, boolean z, AdSlot adSlot) {
        this.EW = context;
        this.NP = utC;
        this.oIF = z;
        this.lc = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        UtC utC = this.NP;
        if (utC != null && utC.Fs() != null) {
            try {
                return this.NP.Fs().get(str);
            } catch (Throwable th) {
                ypP.EW("TTAppOpenAdImpl", th.getMessage());
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        UtC utC = this.NP;
        if (utC != null) {
            Map<String, Object> Fs = utC.Fs();
            if (Fs == null) {
                Fs = new HashMap<>();
            }
            Fs.put("is_cache", Boolean.valueOf(this.oIF));
            return Fs;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (!this.seu) {
            MsH.EW(this.NP, d, str, str2);
            this.seu = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.Zd = new oA(pAGAppOpenAdInteractionCallback);
        EW();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.Zd = new oA(pAGAppOpenAdInteractionListener);
        EW();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity activity) {
        Context context;
        int i;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        int i2 = 1;
        if (this.oA.getAndSet(true)) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            IPMiBroadcastReceiver.EW(this.EW, this.NP);
            if (activity != null) {
                context = activity;
            } else {
                context = this.EW;
            }
            if (context == null) {
                context = PS.EW();
            }
            try {
                i = activity.getWindowManager().getDefaultDisplay().getRotation();
            } catch (Exception unused) {
                i = 0;
            }
            Intent intent = new Intent(context, TTAppOpenAdActivity.class);
            intent.putExtra("orientation_angle", i);
            if (!this.oIF) {
                i2 = 2;
            }
            intent.putExtra("ad_source", i2);
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.NP.Xlf().toString());
                intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.bTk);
            } else {
                XiW.EW().bTk();
                XiW.EW().EW(this.NP);
                XiW.EW().EW(this.Zd);
                this.Zd = null;
            }
            intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
            com.bytedance.sdk.component.utils.NP.EW(context, intent, new NP.InterfaceC0127NP() { // from class: com.bytedance.sdk.openadsdk.component.Zd.2
                @Override // com.bytedance.sdk.component.utils.NP.InterfaceC0127NP
                public void EW() {
                }

                @Override // com.bytedance.sdk.component.utils.NP.InterfaceC0127NP
                public void EW(Throwable th) {
                }
            });
            Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.Zd.3
                @Override // java.lang.Runnable
                public void run() {
                    if (Zd.this.lc != null) {
                        try {
                            if (dms.YeO().rkJ(Zd.this.lc.getCodeId()) == 1 && !UtC.bTk(Zd.this.NP)) {
                                bTk EW = bTk.EW(Zd.this.EW);
                                EW.oIF(Integer.parseInt(Zd.this.lc.getCodeId()));
                                EW.EW(Zd.this.lc);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                }
            });
            return;
        }
        ypP.EW("TTAppOpenAdImpl", "showTTAppOpenAd error: not main looper");
        throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (!this.dZO) {
            MsH.EW(this.NP, d);
            this.dZO = true;
        }
    }

    private void EW() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            MP.lc(new dZO("AppOpenAd_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.Zd.1
                @Override // java.lang.Runnable
                public void run() {
                    IListenerManager asInterface;
                    com.bytedance.sdk.openadsdk.multipro.aidl.EW EW = com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW();
                    if (Zd.this.Zd != null && (asInterface = IListenerManager.Stub.asInterface(EW.EW(7))) != null) {
                        try {
                            asInterface.registerAppOpenAdListener(Zd.this.bTk, new com.bytedance.sdk.openadsdk.multipro.aidl.NP.EW(Zd.this.Zd));
                            Zd.this.Zd = null;
                        } catch (RemoteException e) {
                            ypP.EW("TTAppOpenAdImpl", e.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }
}
