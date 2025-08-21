package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.NP.NP;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.oIF;
import com.bytedance.sdk.openadsdk.utils.Uo;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import o.ui9;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Mw {
    private final com.bytedance.sdk.openadsdk.EW.NP.EW AJB;
    private final com.bytedance.sdk.openadsdk.core.model.UtC EW;
    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk NP;
    private com.bytedance.sdk.openadsdk.core.NP.EW Wd;
    private ui9 YB;
    private final PAGNativeAd Zd;
    private final String bTk;
    private long dZO;
    private com.bytedance.sdk.openadsdk.core.NP.NP dms;
    private final Context lc;
    private com.bytedance.sdk.openadsdk.EW.NP.bTk oIF;
    private List<View> oA = new ArrayList();
    private final com.bytedance.sdk.openadsdk.Zd.oIF seu = new com.bytedance.sdk.openadsdk.Zd.oIF();
    private final AtomicBoolean ypP = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public static class EW implements View.OnLayoutChangeListener {
        private final com.bytedance.sdk.openadsdk.Zd.oIF EW;
        private final ViewGroup NP;

        public EW(com.bytedance.sdk.openadsdk.Zd.oIF oif, ViewGroup viewGroup) {
            this.EW = oif;
            this.NP = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.EW.EW(System.currentTimeMillis(), MP.EW(this.NP));
        }
    }

    public Mw(Context context, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.model.UtC utC, String str, com.bytedance.sdk.openadsdk.EW.NP.EW ew) {
        this.Zd = pAGNativeAd;
        this.EW = utC;
        this.lc = context;
        this.bTk = str;
        this.AJB = ew;
        if (utC.ktR() == 4) {
            this.NP = com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(context, utC, str);
        }
    }

    private oIF NP(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.EW.NP.bTk btk) {
        this.oIF = btk;
        viewGroup.addOnLayoutChangeListener(new EW(this.seu, viewGroup));
        this.oA = list;
        oIF Zd = Zd(viewGroup);
        if (Zd == null) {
            Zd = new oIF(this.lc, viewGroup);
            viewGroup.addView(Zd);
        }
        Zd.EW();
        Zd.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.oA) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        Zd.setRefCreativeViews(list3);
        return Zd;
    }

    private oIF Zd(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof oIF) {
                return (oIF) childAt;
            }
        }
        return null;
    }

    private void lc(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.core.model.UtC utC;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.oA != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.oA) {
                    if (view != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("width", view.getWidth());
                            jSONObject2.put("height", view.getHeight());
                            jSONObject2.put("alpha", view.getAlpha());
                        } catch (Throwable unused) {
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("image_view", jSONArray.toString());
            }
            if (viewGroup != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("width", viewGroup.getWidth());
                    jSONObject3.put("height", viewGroup.getHeight());
                    jSONObject3.put("alpha", viewGroup.getAlpha());
                } catch (Throwable unused2) {
                }
                jSONObject.put("root_view", jSONObject3.toString());
            }
            PAGMediaView dZO = this.AJB.dZO();
            if (dZO != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("width", jio.Zd(this.lc, dZO.getWidth()) * 1.0f);
                    jSONObject4.put("height", jio.Zd(this.lc, dZO.getHeight()) * 1.0f);
                } catch (Throwable unused3) {
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            com.bytedance.sdk.openadsdk.core.seu.du NP = this.AJB.NP();
            if (NP != null && (utC = this.EW) != null) {
                jSONObject.put("dynamic_show_type", utC.rkJ());
                NP.EW(jSONObject, this.EW);
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(this.EW, this.bTk, jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("InteractionManager", "onShowFun json error", e);
        }
    }

    public com.bytedance.sdk.openadsdk.Zd.oIF EW() {
        return this.seu;
    }

    public void EW(View view, int i) {
        com.bytedance.sdk.openadsdk.EW.NP.bTk btk = this.oIF;
        if (btk != null) {
            btk.onAdClicked();
        }
    }

    public void EW(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, @Nullable View view, com.bytedance.sdk.openadsdk.EW.NP.bTk btk) {
        EW(viewGroup, list, list2, list3, btk);
        EW(viewGroup, view);
        EW(viewGroup, list2, list3);
    }

    private void EW(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.EW.NP.bTk btk) {
        this.oIF = btk;
        viewGroup.addOnLayoutChangeListener(new EW(this.seu, viewGroup));
        this.oA = list;
        EW(list2, (com.bytedance.sdk.openadsdk.core.NP.lc) null);
        if (list != null) {
            for (View view : this.oA) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        EW(list3, (com.bytedance.sdk.openadsdk.core.NP.lc) null);
    }

    private void NP(com.bytedance.sdk.openadsdk.core.NP.NP np, com.bytedance.sdk.openadsdk.core.NP.EW ew) {
        com.bytedance.sdk.openadsdk.EW.NP.EW ew2 = this.AJB;
        if (ew2 != null && ew2.NP() != null) {
            com.bytedance.sdk.openadsdk.core.seu.du NP = this.AJB.NP();
            if ((np instanceof com.bytedance.sdk.openadsdk.core.seu.seu) && (ew instanceof com.bytedance.sdk.openadsdk.core.seu.dZO)) {
                NP.setClickListener((com.bytedance.sdk.openadsdk.core.seu.seu) np);
                NP.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.seu.dZO) ew);
            }
            NP.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.bTk() { // from class: com.bytedance.sdk.openadsdk.core.Mw.3
                @Override // com.bytedance.sdk.openadsdk.core.widget.bTk
                public void EW() {
                    if (Mw.this.oIF != null) {
                        Mw.this.oIF.onAdClicked();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.EW.NP.EW ew3 = this.AJB;
        if (ew3 != null && ew3.EW() != null) {
            this.AJB.EW().setOnClickListener(ew);
            this.AJB.EW().setOnTouchListener(ew);
        }
        com.bytedance.sdk.openadsdk.EW.NP.EW ew4 = this.AJB;
        if (ew4 != null) {
            ew4.EW(ew);
            this.AJB.EW(np);
        }
    }

    private void EW(List<View> list, com.bytedance.sdk.openadsdk.core.NP.lc lcVar) {
        if (com.bytedance.sdk.component.utils.AJB.NP(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(lcVar);
                    view.setOnTouchListener(lcVar);
                }
            }
        }
    }

    public void EW(ui9 ui9Var) {
        this.YB = ui9Var;
        com.bytedance.sdk.openadsdk.core.NP.NP np = this.dms;
        if (np != null) {
            np.EW(ui9Var);
        }
        com.bytedance.sdk.openadsdk.core.NP.EW ew = this.Wd;
        if (ew != null) {
            ew.EW(ui9Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(ViewGroup viewGroup) {
        this.seu.EW(System.currentTimeMillis(), MP.EW(viewGroup));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP() {
        if (this.dZO > 0) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(String.valueOf(SystemClock.elapsedRealtime() - this.dZO), this.EW, this.bTk, this.seu);
            this.dZO = 0L;
        }
    }

    private void EW(@NonNull ViewGroup viewGroup, @Nullable View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 1);
        Context EW2 = viewGroup != null ? com.bytedance.sdk.component.utils.NP.EW(viewGroup) : null;
        if (EW2 == null) {
            EW2 = this.lc;
        }
        if (this.EW.Ps() == 2) {
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW;
            String str = this.bTk;
            this.dms = new com.bytedance.sdk.openadsdk.core.seu.seu(EW2, utC, str, com.bytedance.sdk.openadsdk.utils.WDI.EW(str));
        } else {
            com.bytedance.sdk.openadsdk.core.model.UtC utC2 = this.EW;
            String str2 = this.bTk;
            this.dms = new com.bytedance.sdk.openadsdk.core.NP.NP(EW2, utC2, str2, com.bytedance.sdk.openadsdk.utils.WDI.EW(str2));
        }
        this.dms.EW(viewGroup);
        this.dms.EW(this.YB);
        this.dms.NP(view);
        this.dms.EW(this.NP);
        this.dms.EW(this.Zd);
        this.dms.EW(hashMap);
        this.dms.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.core.Mw.1
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view2, int i) {
                if (Mw.this.oIF != null) {
                    Mw.this.oIF.onAdClicked();
                }
            }
        });
        if (this.EW.Ps() == 2) {
            Context context = this.lc;
            com.bytedance.sdk.openadsdk.core.model.UtC utC3 = this.EW;
            String str3 = this.bTk;
            this.Wd = new com.bytedance.sdk.openadsdk.core.seu.dZO(context, utC3, str3, com.bytedance.sdk.openadsdk.utils.WDI.EW(str3));
        } else {
            Context context2 = this.lc;
            com.bytedance.sdk.openadsdk.core.model.UtC utC4 = this.EW;
            String str4 = this.bTk;
            this.Wd = new com.bytedance.sdk.openadsdk.core.NP.EW(context2, utC4, str4, com.bytedance.sdk.openadsdk.utils.WDI.EW(str4));
        }
        this.Wd.EW(viewGroup);
        this.Wd.EW(this.YB);
        this.Wd.NP(view);
        this.Wd.EW(this.NP);
        this.Wd.EW(this.Zd);
        this.Wd.EW(hashMap);
        this.Wd.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.core.Mw.2
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view2, int i) {
                if (Mw.this.oIF != null) {
                    Mw.this.oIF.onAdClicked();
                }
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(Mw.this.EW, 9);
                Mw.this.AJB.dms();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(ViewGroup viewGroup, View view) {
        if (this.ypP.get()) {
            return;
        }
        this.ypP.set(true);
        if (this.Zd instanceof com.bytedance.sdk.openadsdk.EW.NP.EW.lc) {
            com.bytedance.sdk.openadsdk.core.seu.du NP = this.AJB.NP();
            if (NP != null) {
                NP.dZO();
            }
            ((com.bytedance.sdk.openadsdk.EW.NP.EW.lc) this.Zd).EW(true);
        }
        this.seu.EW(System.currentTimeMillis(), MP.EW(viewGroup));
        this.dZO = SystemClock.elapsedRealtime();
        lc(viewGroup);
        com.bytedance.sdk.openadsdk.EW.NP.bTk btk = this.oIF;
        if (btk != null) {
            btk.EW(this.Zd);
        }
        if (this.EW.ds()) {
            com.bytedance.sdk.openadsdk.utils.WDI.EW(this.EW, view);
        }
        if (this.EW.Pfm() != null) {
            this.EW.Pfm().EW().EW(0L);
        }
    }

    private void EW(@NonNull ViewGroup viewGroup, oIF oif, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.NP.NP np = this.dms;
        if (np == null || this.Wd == null) {
            return;
        }
        oif.EW(list, np);
        oif.EW(list2, this.Wd);
        EW(this.dms, this.Wd);
        EW(oif, viewGroup);
    }

    private void EW(@NonNull ViewGroup viewGroup, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.NP.NP np = this.dms;
        if (np == null || this.Wd == null) {
            return;
        }
        EW(list, np);
        EW(list2, this.Wd);
        EW(this.dms, this.Wd);
        EW(viewGroup);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void EW(com.bytedance.sdk.openadsdk.core.NP.NP np, com.bytedance.sdk.openadsdk.core.NP.EW ew) {
        if (this.EW.Ps() == 2) {
            NP(np, ew);
        } else {
            EW(ew);
        }
    }

    private void EW(com.bytedance.sdk.openadsdk.core.NP.EW ew) {
        if (com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Zd(String.valueOf(this.EW.KO()))) {
            com.bytedance.sdk.openadsdk.EW.NP.EW ew2 = this.AJB;
            if (ew2 != null && ew2.EW() != null) {
                this.AJB.EW().setOnClickListener(ew);
                this.AJB.EW().setOnTouchListener(ew);
            }
            com.bytedance.sdk.openadsdk.EW.NP.EW ew3 = this.AJB;
            if (ew3 != null) {
                ew3.EW(ew);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.EW.NP.EW ew4 = this.AJB;
        if (ew4 != null && ew4.EW() != null) {
            PAGMediaView EW2 = this.AJB.EW();
            com.bytedance.sdk.openadsdk.core.NP.lc lcVar = new com.bytedance.sdk.openadsdk.core.NP.lc() { // from class: com.bytedance.sdk.openadsdk.core.Mw.4
                @Override // com.bytedance.sdk.openadsdk.core.NP.lc
                public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            EW2.setOnClickListener(lcVar);
            EW2.setOnTouchListener(lcVar);
        }
        com.bytedance.sdk.openadsdk.EW.NP.EW ew5 = this.AJB;
        if (ew5 != null) {
            ew5.EW((com.bytedance.sdk.openadsdk.core.NP.EW) null);
        }
    }

    private void EW(oIF oif, final ViewGroup viewGroup) {
        oif.setCallback(new oIF.EW() { // from class: com.bytedance.sdk.openadsdk.core.Mw.5
            @Override // com.bytedance.sdk.openadsdk.core.oIF.EW
            public void EW(boolean z) {
                Mw.this.EW(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.oIF.EW
            public void NP() {
                Mw.this.NP();
            }

            @Override // com.bytedance.sdk.openadsdk.core.oIF.EW
            public void EW() {
                Mw.this.NP(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.oIF.EW
            @JProtect
            public void EW(View view) {
                Mw.this.NP(viewGroup, view);
            }
        });
    }

    private void EW(final ViewGroup viewGroup) {
        Uo.EW(viewGroup, true, 5, new Uo.NP() { // from class: com.bytedance.sdk.openadsdk.core.Mw.6
            @Override // com.bytedance.sdk.openadsdk.utils.Uo.NP
            public void EW(boolean z) {
                Mw.this.EW(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Uo.NP
            public void NP() {
                Mw.this.NP();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Uo.NP
            public void EW() {
                Mw.this.NP(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Uo.NP
            public void EW(View view, boolean z) {
                if (z) {
                    Mw.this.NP(viewGroup, view);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(boolean z, ViewGroup viewGroup) {
        if (z && this.EW.bG() && !this.EW.Fm()) {
            this.EW.oIF(true);
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW;
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, this.bTk, utC.GQq());
        }
        if (!z && this.dZO > 0) {
            String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.dZO);
            this.seu.EW(System.currentTimeMillis(), MP.EW(viewGroup));
            com.bytedance.sdk.openadsdk.Zd.lc.EW(valueOf, this.EW, this.bTk, this.seu);
            this.dZO = 0L;
            return;
        }
        this.seu.EW(System.currentTimeMillis(), MP.EW(viewGroup));
        this.dZO = SystemClock.elapsedRealtime();
    }
}
