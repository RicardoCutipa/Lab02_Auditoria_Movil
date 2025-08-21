package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.common.Jjt;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.seu.dZO;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.XiW;
import com.bytedance.sdk.openadsdk.core.fH;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.fg;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.bytedance.sdk.openadsdk.utils.xW;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements rkJ.EW {
    private static com.bytedance.sdk.openadsdk.EW.Zd.NP dZO;
    private com.bytedance.sdk.openadsdk.component.bTk.NP AJB;
    private oIF Jjt;
    private com.bytedance.sdk.openadsdk.component.lc KW;
    private boolean MsH;
    private float Mw;
    private float PS;
    private FrameLayout PVN;
    private IListenerManager Ps;
    private boolean UtC;
    private int XiW;
    private Jjt YB;
    private int du;
    private String fg;
    private AdSlot nY;
    private UtC phC;
    private com.bytedance.sdk.openadsdk.EW.Zd.NP rHn;
    private int rkJ;
    private TTAdDislikeToast ypP;
    protected final AtomicBoolean EW = new AtomicBoolean(false);
    protected final rkJ NP = new rkJ(Looper.getMainLooper(), this);
    final AtomicBoolean lc = new AtomicBoolean(false);
    final AtomicBoolean Zd = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.dZO.EW seu = new com.bytedance.sdk.openadsdk.component.dZO.EW();
    protected boolean oA = false;
    private final AtomicBoolean dms = new AtomicBoolean(false);
    private xW Wd = xW.NP();
    private final AtomicBoolean fH = new AtomicBoolean(false);
    long bTk = 0;
    private volatile boolean DF = false;
    private final com.bytedance.sdk.openadsdk.component.EW MP = new com.bytedance.sdk.openadsdk.component.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.1
        @Override // com.bytedance.sdk.openadsdk.component.EW, o.ui9.a
        public void EW() {
            TTAppOpenAdActivity.this.fg();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.EW, o.ui9.a
        public void NP(long j, int i) {
            com.bytedance.sdk.openadsdk.component.dZO.lc oIF;
            StringBuilder sb = new StringBuilder("onError() called with: totalPlayTime = [");
            sb.append(j);
            sb.append("], percent = [");
            sb.append(i);
            sb.append("]");
            if (TTAppOpenAdActivity.this.KW != null && (oIF = TTAppOpenAdActivity.this.KW.oIF()) != null) {
                oIF.EW(true);
            }
            TTAppOpenAdActivity.this.fg();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.EW
        public void Zd() {
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.EW
        public void lc() {
            TTAppOpenAdActivity.this.bTk();
            TTAppOpenAdActivity.this.Wd.Zd();
            TTAppOpenAdActivity.this.PS();
            if (TTAppOpenAdActivity.this.UtC) {
                TTAppOpenAdActivity.this.ypP();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.EW
        public void oA() {
            TTAppOpenAdActivity.this.du();
        }

        @Override // com.bytedance.sdk.openadsdk.component.EW, o.ui9.a
        public void EW(long j, long j2) {
            TTAppOpenAdActivity.this.seu.EW(j);
            TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
            if (!tTAppOpenAdActivity.oA && tTAppOpenAdActivity.KW != null && TTAppOpenAdActivity.this.KW.oIF() != null && TTAppOpenAdActivity.this.KW.oIF().Zd()) {
                TTAppOpenAdActivity.this.KW.oIF().oIF();
            }
            TTAppOpenAdActivity.this.dms();
        }

        @Override // com.bytedance.sdk.openadsdk.component.EW, com.bytedance.sdk.openadsdk.component.bTk.EW
        public void NP(View view) {
            TTAppOpenAdActivity.this.EW();
        }

        @Override // com.bytedance.sdk.openadsdk.component.EW, com.bytedance.sdk.openadsdk.component.bTk.EW
        public void NP() {
            TTAppOpenAdActivity.this.DF = true;
            if (com.bytedance.sdk.openadsdk.fg.EW.EW("splash_auto_close_switch", 0) == 0) {
                TTAppOpenAdActivity.this.oIF();
                TTAppOpenAdActivity.this.finish();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.EW, com.bytedance.sdk.openadsdk.component.bTk.EW
        public void EW(View view) {
            TTAppOpenAdActivity.this.phC();
        }

        @Override // com.bytedance.sdk.openadsdk.component.EW, com.bytedance.sdk.openadsdk.component.bTk.EW
        public void EW(int i, int i2, boolean z) {
            if (TTAppOpenAdActivity.this.KW != null) {
                TTAppOpenAdActivity.this.KW.EW(i, i2, z || i == 0);
            }
        }
    };
    private final Runnable xW = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.5
        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (TTAppOpenAdActivity.this.dms.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.phC != null && TTAppOpenAdActivity.this.phC.ZdT() && TTAppOpenAdActivity.this.phC.Pfm() != null && TTAppOpenAdActivity.this.phC.Pfm().EW() != null) {
                TTAppOpenAdActivity.this.phC.Pfm().EW().EW(0L);
            }
            TTAppOpenAdActivity.this.Jjt = new oIF();
            TTAppOpenAdActivity.this.Jjt.EW(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.Wd.Zd();
            if (TTAppOpenAdActivity.this.AJB != null) {
                TTAppOpenAdActivity.this.AJB.NP();
            }
            if (TTAppOpenAdActivity.this.KW != null) {
                TTAppOpenAdActivity.this.KW.oA();
            }
            TTAppOpenAdActivity.this.UtC();
            View findViewById = TTAppOpenAdActivity.this.findViewById(16908290);
            JSONObject jSONObject = new JSONObject();
            if (findViewById != null) {
                try {
                    jSONObject.put("width", findViewById.getWidth());
                    jSONObject.put("height", findViewById.getHeight());
                    jSONObject.put("alpha", findViewById.getAlpha());
                } catch (JSONException e) {
                    Log.e("TTAppOpenAdActivity", "run: ", e);
                    TTAppOpenAdActivity.this.finish();
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("root_view", jSONObject.toString());
            jSONObject2.put("ad_root", TTAppOpenAdActivity.this.rkJ);
            if (TTAppOpenAdActivity.this.UtC) {
                str = "video_normal_ad";
            } else {
                str = "image_normal_ad";
            }
            jSONObject2.put("openad_creative_type", str);
            if (dZO.lc() == null) {
                jSONObject2.put("appicon_acquirefail", "1");
            }
            if (TTAppOpenAdActivity.this.MsH || TTAppOpenAdActivity.this.phC.TgP()) {
                jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.Mw());
                TTAppOpenAdActivity.this.EW(jSONObject2);
            }
            jSONObject2.put("is_icon_only", TTAppOpenAdActivity.this.phC.nt() ? 1 : 0);
            com.bytedance.sdk.openadsdk.Zd.lc.EW(TTAppOpenAdActivity.this.phC, "open_ad", jSONObject2);
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(TTAppOpenAdActivity.this.findViewById(16908290), TTAppOpenAdActivity.this.phC, new oA.EW(TTAppOpenAdActivity.this.Mw()));
            TTAppOpenAdActivity.this.dms.set(true);
        }
    };

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        jio.EW((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                jio.EW((Activity) TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        ypP.EW("TTAppOpenAdActivity", e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (PS.Zd().phC(String.valueOf(this.du)) == 1) {
            if (this.seu.NP() >= PS.Zd().Ps(String.valueOf(this.du)) * 1000) {
                phC();
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PS.NP(getApplicationContext());
        if (!NP(bundle)) {
            finish();
        } else if (!Wd.oA()) {
            finish();
        } else {
            if (bundle != null) {
                com.bytedance.sdk.openadsdk.Zd.lc.oA(this.phC, "open_ad", (JSONObject) null);
            }
            this.UtC = UtC.oA(this.phC);
            new StringBuilder("onCreate: isVideo is ").append(this.UtC);
            if (this.UtC) {
                this.seu.EW((float) this.phC.kso().u());
            } else {
                this.seu.EW(PS.Zd().rHn(String.valueOf(this.du)));
            }
            com.bytedance.sdk.openadsdk.component.bTk.NP np = new com.bytedance.sdk.openadsdk.component.bTk.NP(this.seu);
            this.AJB = np;
            np.EW(this.MP);
            dZO();
            FrameLayout frameLayout = new FrameLayout(this);
            this.PVN = frameLayout;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            try {
                setContentView(this.PVN);
                this.PVN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.2
                    /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:2:0x0000, B:4:0x0012, B:12:0x0027, B:14:0x0032, B:16:0x00aa, B:15:0x0067), top: B:20:0x0000 }] */
                    /* JADX WARN: Removed duplicated region for block: B:15:0x0067 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:2:0x0000, B:4:0x0012, B:12:0x0027, B:14:0x0032, B:16:0x00aa, B:15:0x0067), top: B:20:0x0000 }] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void run() {
                        /*
                            r11 = this;
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.core.model.UtC r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.dms(r0)     // Catch: java.lang.Throwable -> L23
                            int r0 = r0.rkJ()     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.core.model.UtC r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.dms(r1)     // Catch: java.lang.Throwable -> L23
                            if (r2 == 0) goto L26
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.core.model.UtC r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.dms(r2)     // Catch: java.lang.Throwable -> L23
                            int r2 = r2.Ps()     // Catch: java.lang.Throwable -> L23
                            r3 = 2
                            if (r2 != r3) goto L26
                            r2 = 1
                            if (r0 == r2) goto L26
                            goto L27
                        L23:
                            r0 = move-exception
                            goto Lcc
                        L26:
                            r2 = 0
                        L27:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.NP(r1, r2)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            boolean r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Wd(r0)     // Catch: java.lang.Throwable -> L23
                            if (r0 == 0) goto L67
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.NP r10 = new com.bytedance.sdk.openadsdk.component.NP     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.core.model.UtC r3 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.dms(r0)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            android.widget.FrameLayout r4 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Jjt(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.EW r5 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Mw(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            int r6 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.PS(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            boolean r7 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AJB(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.dZO.EW r8 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.lc(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.bTk.NP r9 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.UtC(r1)     // Catch: java.lang.Throwable -> L23
                            r1 = r10
                            r2 = r0
                            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.EW(r0, r10)     // Catch: java.lang.Throwable -> L23
                            goto Laa
                        L67:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.lc r9 = new com.bytedance.sdk.openadsdk.component.lc     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.core.model.UtC r3 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.dms(r0)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            android.widget.FrameLayout r4 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Jjt(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.EW r5 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Mw(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            int r6 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.PS(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            boolean r7 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AJB(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.dZO.EW r8 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.lc(r1)     // Catch: java.lang.Throwable -> L23
                            r1 = r9
                            r2 = r0
                            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.EW(r0, r9)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.lc r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.EW(r0)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            float r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.du(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            float r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.fg(r2)     // Catch: java.lang.Throwable -> L23
                            r0.EW(r1, r2)     // Catch: java.lang.Throwable -> L23
                        Laa:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.lc r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.EW(r0)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            android.widget.FrameLayout r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Jjt(r1)     // Catch: java.lang.Throwable -> L23
                            r0.EW(r1)     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.lc r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.EW(r0)     // Catch: java.lang.Throwable -> L23
                            r0.EW()     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                            com.bytedance.sdk.openadsdk.component.lc r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.EW(r0)     // Catch: java.lang.Throwable -> L23
                            r0.NP()     // Catch: java.lang.Throwable -> L23
                            return
                        Lcc:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this
                            r1.finish()
                            java.lang.String r1 = "TTAppOpenAdActivity"
                            java.lang.String r0 = r0.getMessage()
                            com.bytedance.sdk.component.utils.ypP.EW(r1, r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AnonymousClass2.run():void");
                    }
                });
                try {
                    final View decorView = getWindow().getDecorView();
                    if (Build.VERSION.SDK_INT >= 35) {
                        decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.3
                            /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
                                r0 = r5.getBoundingRects();
                             */
                            @Override // android.view.View.OnApplyWindowInsetsListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public android.view.WindowInsets onApplyWindowInsets(android.view.View r5, android.view.WindowInsets r6) {
                                /*
                                    r4 = this;
                                    android.view.DisplayCutout r5 = o.a39.a(r6)     // Catch: java.lang.Throwable -> L27
                                    if (r5 == 0) goto L27
                                    java.util.List r0 = o.aw7.a(r5)     // Catch: java.lang.Throwable -> L27
                                    if (r0 == 0) goto L27
                                    boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L27
                                    if (r0 != 0) goto L27
                                    android.view.View r0 = r2     // Catch: java.lang.Throwable -> L27
                                    int r1 = o.rn1.a(r5)     // Catch: java.lang.Throwable -> L27
                                    int r2 = o.sn1.a(r5)     // Catch: java.lang.Throwable -> L27
                                    int r3 = o.pn1.a(r5)     // Catch: java.lang.Throwable -> L27
                                    int r5 = o.qn1.a(r5)     // Catch: java.lang.Throwable -> L27
                                    r0.setPadding(r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L27
                                L27:
                                    return r6
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AnonymousClass3.onApplyWindowInsets(android.view.View, android.view.WindowInsets):android.view.WindowInsets");
                            }
                        });
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                com.bytedance.sdk.openadsdk.Wd.lc.NP();
                finish();
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.phC != null) {
            com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("videoForceBreak", this.phC);
        }
        this.NP.removeCallbacksAndMessages(null);
        com.bytedance.sdk.openadsdk.component.bTk.NP np = this.AJB;
        if (np != null) {
            np.oA();
        }
        com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(this.phC);
        if (this.UtC) {
            com.bytedance.sdk.openadsdk.component.Zd.EW.EW(this.phC, this.seu.NP(), this.seu.EW(), true);
        } else {
            com.bytedance.sdk.openadsdk.component.Zd.EW.EW(this.phC, -1L, this.seu.EW(), false);
        }
        if (this.Wd.oA() && this.dms.get()) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(String.valueOf(this.Wd.lc()), this.phC, "open_ad", this.Jjt);
            this.Wd = xW.NP();
        }
        com.bytedance.sdk.openadsdk.component.lc lcVar = this.KW;
        if (lcVar != null) {
            lcVar.lc();
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("recycleRes");
        }
        oIF();
        dZO = null;
        this.rHn = null;
        Jjt jjt = this.YB;
        if (jjt != null) {
            jjt.setCallback(null);
        }
        if (dms.YeO().rkJ(String.valueOf(this.du)) == 1 && !UtC.bTk(this.phC)) {
            com.bytedance.sdk.openadsdk.component.bTk.EW(PS.EW()).EW(this.nY);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.oA = false;
        lc();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.lc lcVar;
        super.onResume();
        this.oA = true;
        if (this.EW.getAndSet(true)) {
            if (this.fH.get()) {
                fg();
                if (this.UtC && (lcVar = this.KW) != null && lcVar.oIF() != null) {
                    this.KW.oIF().EW(3);
                }
                finish();
                return;
            }
            NP();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            UtC utC = this.phC;
            if (utC != null) {
                str = utC.Xlf().toString();
            } else {
                str = null;
            }
            bundle.putString("material_meta", str);
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, this.fg);
            bundle.putInt("ad_source", this.rkJ);
            bundle.putLong("start_show_time", this.bTk);
        } catch (Throwable th) {
            ypP.EW("TTAppOpenAdActivity", th.getMessage());
        }
        dZO = this.rHn;
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.lc.EW(this, this.phC);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        int i;
        super.onWindowFocusChanged(z);
        if (z) {
            if (!this.MsH) {
                this.Wd.Zd();
            }
            UtC utC = this.phC;
            if (utC != null && utC.bG() && !this.phC.Fm()) {
                this.phC.oIF(true);
                UtC utC2 = this.phC;
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC2, "open_ad", utC2.GQq());
            }
        } else if (this.dms.get()) {
            if (this.Wd.oA()) {
                com.bytedance.sdk.openadsdk.Zd.lc.EW(String.valueOf(this.Wd.lc()), this.phC, "open_ad", this.Jjt);
            }
            this.Wd = xW.NP();
        }
        UtC utC3 = this.phC;
        if (z) {
            i = 4;
        } else {
            i = 8;
        }
        com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(utC3, i);
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void AJB() {
        if (this.XiW == 2) {
            if (oA()) {
                setRequestedOrientation(8);
            } else {
                setRequestedOrientation(0);
            }
        } else {
            setRequestedOrientation(1);
        }
        if (this.XiW == 2 || !jio.lc((Activity) this)) {
            getWindow().addFlags(1024);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jjt() {
        this.ypP.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Mw() {
        if (this.phC.TgP()) {
            return 5;
        }
        if (this.MsH) {
            return this.KW.Zd();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void PS() {
        if (this.dms.get()) {
            return;
        }
        try {
            getWindow().getDecorView().post(this.xW);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void UtC() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdShow");
            return;
        }
        com.bytedance.sdk.openadsdk.EW.Zd.NP np = this.rHn;
        if (np != null) {
            np.EW();
        }
    }

    private void Wd() {
        this.ypP.show(TTAdDislikeToast.getDislikeTip());
    }

    private void YB() {
        if (this.YB == null) {
            Jjt jjt = new Jjt(this, this.phC);
            this.YB = jjt;
            jjt.setDislikeSource("video_player");
            this.YB.setCallback(new Jjt.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.4
                @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                public void EW(View view) {
                    TTAppOpenAdActivity.this.lc.set(true);
                    TTAppOpenAdActivity.this.lc();
                }

                @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                public void NP(View view) {
                    TTAppOpenAdActivity.this.lc.set(false);
                    TTAppOpenAdActivity.this.NP();
                }

                @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                public void EW(FilterWord filterWord) {
                    if (TTAppOpenAdActivity.this.Zd.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTAppOpenAdActivity.this.Zd.set(true);
                    TTAppOpenAdActivity.this.Jjt();
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(16908290);
        frameLayout.addView(this.YB);
        if (this.ypP == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.ypP = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bTk() {
        Log.d("TTAppOpenAdActivity", "startCountDownTimer() called");
        this.AJB.NP(PS.Zd().Ps(String.valueOf(this.du)));
        this.AJB.EW(this.seu.EW());
    }

    private void dZO() {
        if (26 == Build.VERSION.SDK_INT) {
            if (getResources().getConfiguration().orientation == 1) {
                this.XiW = 1;
            } else {
                this.XiW = 2;
            }
        } else {
            this.XiW = this.phC.Prr();
        }
        seu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dms() {
        if (!this.UtC || this.phC.nt()) {
            return;
        }
        this.NP.removeMessages(100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void du() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdClicked");
        } else {
            com.bytedance.sdk.openadsdk.EW.Zd.NP np = this.rHn;
            if (np != null) {
                np.onAdClicked();
            }
        }
        if (dms.YeO().fH(String.valueOf(this.du))) {
            this.fH.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fg() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdSkip");
            return;
        }
        com.bytedance.sdk.openadsdk.EW.Zd.NP np = this.rHn;
        if (np != null) {
            np.NP();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oIF() {
        fg.EW("TTAppOpenAdActivity", "invoke callback onAdDismiss, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdTimeOver");
            return;
        }
        com.bytedance.sdk.openadsdk.EW.Zd.NP np = this.rHn;
        if (np != null) {
            np.lc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void phC() {
        com.bytedance.sdk.openadsdk.component.lc lcVar;
        fH.lc(this.du);
        fg();
        if (this.UtC && (lcVar = this.KW) != null && lcVar.oIF() != null) {
            this.KW.oIF().EW(4);
        }
        com.bytedance.sdk.openadsdk.component.Zd.EW.EW(this.phC, (int) this.seu.NP(), this.AJB.EW(), this.seu.EW());
        UtC utC = this.phC;
        if (utC != null && utC.ZdT() && this.phC.Pfm() != null && this.phC.Pfm().EW() != null) {
            com.bytedance.sdk.openadsdk.core.dms.Zd EW = this.phC.Pfm().EW();
            com.bytedance.sdk.openadsdk.component.lc lcVar2 = this.KW;
            long ypP = (lcVar2 == null || lcVar2.oIF() == null) ? 0L : this.KW.oIF().ypP();
            EW.bTk(ypP);
            EW.oA(ypP);
        }
        finish();
    }

    private void seu() {
        int min;
        int max;
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.XiW);
        int i = Build.VERSION.SDK_INT;
        if (i != 26) {
            if (i == 27) {
                try {
                    AJB();
                } catch (Throwable th) {
                    ypP.EW("TTAppOpenAdActivity", th.getMessage());
                    return;
                }
            } else {
                AJB();
            }
        }
        Pair<Integer, Integer> dZO2 = jio.dZO(getApplicationContext());
        if (this.XiW == 2) {
            min = Math.max(((Integer) dZO2.first).intValue(), ((Integer) dZO2.second).intValue());
            max = Math.min(((Integer) dZO2.first).intValue(), ((Integer) dZO2.second).intValue());
        } else {
            min = Math.min(((Integer) dZO2.first).intValue(), ((Integer) dZO2.second).intValue());
            max = Math.max(((Integer) dZO2.first).intValue(), ((Integer) dZO2.second).intValue());
        }
        this.Mw = max;
        this.PS = min;
        float EW = jio.EW();
        if (jio.lc((Activity) this)) {
            int i2 = this.XiW;
            if (i2 == 1) {
                this.Mw -= EW;
            } else if (i2 == 2) {
                this.PS -= EW;
            }
        }
        com.bytedance.sdk.openadsdk.component.lc lcVar = this.KW;
        if (lcVar != null) {
            lcVar.EW(this.PS, this.Mw);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ypP() {
        if (!this.UtC || this.phC.nt() || this.DF) {
            return;
        }
        this.NP.sendEmptyMessageDelayed(100, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public IListenerManager Zd() {
        if (this.Ps == null) {
            this.Ps = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW().EW(7));
        }
        return this.Ps;
    }

    public void lc() {
        if (this.UtC) {
            com.bytedance.sdk.openadsdk.component.lc lcVar = this.KW;
            if (lcVar != null && lcVar.oIF() != null && this.KW.oIF().Zd()) {
                this.KW.oIF().oIF();
            }
            dms();
        }
        com.bytedance.sdk.openadsdk.component.bTk.NP np = this.AJB;
        if (np != null) {
            np.Zd();
        }
    }

    public boolean oA() {
        try {
            return getIntent().getIntExtra("orientation_angle", 0) == 3;
        } catch (Exception e) {
            ypP.EW("TTAppOpenAdActivity", e.getMessage());
            return false;
        }
    }

    public void NP() {
        if (this.lc.get()) {
            return;
        }
        if (this.UtC) {
            com.bytedance.sdk.openadsdk.component.lc lcVar = this.KW;
            if (lcVar != null && lcVar.oIF() != null && this.KW.oIF().oA()) {
                this.KW.oIF().AJB();
            }
            ypP();
        }
        com.bytedance.sdk.openadsdk.component.bTk.NP np = this.AJB;
        if (np != null) {
            np.lc();
        }
    }

    public void EW() {
        if (isFinishing()) {
            return;
        }
        if (this.Zd.get()) {
            Wd();
            return;
        }
        if (this.YB == null) {
            try {
                YB();
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th);
            }
        }
        Jjt jjt = this.YB;
        if (jjt != null) {
            jjt.EW();
        }
    }

    private boolean NP(Bundle bundle) {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.phC = com.bytedance.sdk.openadsdk.core.NP.EW(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        ypP.EW("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e);
                    }
                }
                this.fg = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
            }
        } else {
            this.phC = XiW.EW().NP();
            this.rHn = XiW.EW().oA();
            XiW.EW().bTk();
        }
        EW(getIntent());
        EW(bundle);
        UtC utC = this.phC;
        if (utC == null) {
            finish();
            return false;
        }
        this.nY = utC.DF();
        this.phC.EW(this.bTk);
        this.du = this.phC.KO();
        com.bytedance.sdk.openadsdk.utils.NP.EW(this.phC);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject EW(JSONObject jSONObject) {
        if (Mw() == 0) {
            return this.KW.EW(jSONObject);
        }
        return null;
    }

    private void EW(final String str) {
        MP.lc(new com.bytedance.sdk.component.dZO.dZO("AppOpenAd_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTAppOpenAdActivity.this.Zd().executeAppOpenAdCallback(TTAppOpenAdActivity.this.fg, str);
                } catch (Throwable th) {
                    ypP.EW("TTAppOpenAdActivity", "open_ad", "executeAppOpenAdCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void EW(Intent intent) {
        if (intent != null) {
            this.rkJ = intent.getIntExtra("ad_source", 0);
            this.bTk = intent.getLongExtra("start_show_time", 0L);
        }
    }

    public void EW(Bundle bundle) {
        if (bundle != null) {
            if (this.rHn == null) {
                this.rHn = dZO;
                dZO = null;
            }
            try {
                String string = bundle.getString("material_meta");
                this.fg = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
                this.rkJ = bundle.getInt("ad_source", 0);
                this.bTk = bundle.getLong("start_show_time", 0L);
                this.phC = com.bytedance.sdk.openadsdk.core.NP.EW(new JSONObject(string));
            } catch (Throwable th) {
                ypP.EW("TTAppOpenAdActivity", th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        com.bytedance.sdk.openadsdk.component.lc lcVar;
        if (message.what == 100) {
            if (this.UtC && (lcVar = this.KW) != null && lcVar.oIF() != null) {
                this.KW.oIF().EW(1);
            }
            fg();
            finish();
        }
    }
}
