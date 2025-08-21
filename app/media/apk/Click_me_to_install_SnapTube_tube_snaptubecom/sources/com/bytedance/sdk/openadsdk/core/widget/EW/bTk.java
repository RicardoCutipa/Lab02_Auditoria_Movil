package com.bytedance.sdk.openadsdk.core.widget.EW;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.Wd.EW.EW;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class bTk implements rkJ.EW {
    int AJB;
    Context EW;
    float Jjt;
    private long KW;
    long Mw;
    UtC NP;
    boolean PS;
    boolean UtC;
    float Wd;
    float YB;
    WebView Zd;
    boolean dZO;
    float dms;
    long du;
    private boolean nY;
    boolean oIF;
    String seu;
    float ypP;
    private final Handler XiW = new rkJ(Wd.NP().getLooper(), this);
    String lc = "landingpage";
    int bTk = 0;
    private final String PVN = ".*\\/serp\\?sc=.*&clkt=\\d+$";
    private final String MsH = ".*\\/\\?caf_results=.*&clkt=\\d+$";
    EW fH = new EW() { // from class: com.bytedance.sdk.openadsdk.core.widget.EW.bTk.1
        @Override // com.bytedance.sdk.openadsdk.core.widget.EW.bTk.EW
        public void EW() {
            bTk btk = bTk.this;
            btk.dZO = true;
            btk.bTk();
            bTk btk2 = bTk.this;
            btk2.EW(2, btk2.seu, btk2.AJB);
        }
    };
    GestureDetector rkJ = new GestureDetector(PS.EW(), new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.EW.bTk.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            bTk.this.PS = true;
            return false;
        }
    });
    int oA = PS.Zd().ds();
    Map<Integer, Long> fg = new HashMap();
    Map<Integer, Float> phC = new HashMap();
    Map<Integer, Long> Ps = new HashMap();
    List<Integer> rHn = new ArrayList();

    /* loaded from: classes.dex */
    public interface EW {
        void EW();
    }

    public bTk(WebView webView, UtC utC, Context context) {
        this.NP = utC;
        this.Zd = webView;
        this.EW = context;
    }

    private void Zd(String str) {
        if (oIF()) {
            return;
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(this.NP, new EW.C0134EW().EW(this.seu).NP(Uri.decode(str)).EW(), this.lc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void bTk() {
        if (this.phC.get(Integer.valueOf(this.AJB)) != null) {
            return;
        }
        float height = this.Zd.getHeight() / jio.lc(this.EW, this.Zd.getContentHeight());
        this.phC.put(Integer.valueOf(this.AJB), Float.valueOf((height < 0.0f || height > 1.0f) ? 0.0f : 0.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dZO() {
        WebBackForwardList copyBackForwardList = this.Zd.copyBackForwardList();
        if (copyBackForwardList != null) {
            this.AJB = copyBackForwardList.getCurrentIndex() + 1;
        }
    }

    private boolean oA() {
        try {
            int i = this.AJB;
            if (i == 2 || i == 3) {
                if (!Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.seu)) {
                    if (Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.seu)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            ypP.EW("WebArbitrageBehavior", th.toString());
            return false;
        }
    }

    private boolean oIF() {
        int i = this.bTk + 1;
        this.bTk = i;
        if (i > this.oA) {
            return true;
        }
        if (!"landingpage".equals(this.lc) && !"landingpage_endcard".equals(this.lc) && !"landingpage_split_screen".equals(this.lc) && !"landingpage_direct".equals(this.lc)) {
            return true;
        }
        return false;
    }

    public void NP(String str) {
        this.seu = str;
        dZO();
        this.fg.put(Integer.valueOf(this.AJB), Long.valueOf(SystemClock.elapsedRealtime()));
        this.Ps.put(Integer.valueOf(this.AJB), Long.valueOf(SystemClock.elapsedRealtime()));
        this.nY = oA();
    }

    public void lc(String str) {
        if (this.oIF) {
            this.UtC = true;
        }
        if (this.AJB == 1 && !TextUtils.isEmpty(str) && str.contains("query=")) {
            int indexOf = str.indexOf("query=") + 6;
            int indexOf2 = str.indexOf("&", indexOf);
            if (indexOf < 0 || indexOf2 >= str.length() || indexOf2 <= indexOf) {
                return;
            }
            Zd(str.substring(indexOf, indexOf2));
        }
    }

    public void EW(String str) {
        this.lc = str;
    }

    public void EW() {
        NP(this.AJB);
    }

    public void EW(int i) {
        float height = (i + this.Zd.getHeight()) / jio.lc(this.EW, this.Zd.getContentHeight());
        Float f = this.phC.get(Integer.valueOf(this.AJB));
        if (height > (f == null ? 0.0f : f.floatValue())) {
            this.phC.put(Integer.valueOf(this.AJB), Float.valueOf(height));
        }
    }

    public void NP() {
        this.Zd.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.EW.bTk.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z) {
                if (!z) {
                    bTk btk = bTk.this;
                    if (!btk.dZO) {
                        btk.bTk();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - bTk.this.KW >= 50) {
                            bTk btk2 = bTk.this;
                            btk2.EW(3, btk2.seu, btk2.AJB);
                            bTk.this.KW = elapsedRealtime;
                            return;
                        }
                        return;
                    }
                    btk.dZO = false;
                }
                if (z) {
                    bTk.this.dZO();
                    bTk btk3 = bTk.this;
                    btk3.fg.put(Integer.valueOf(btk3.AJB), Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
        });
    }

    private void Zd() {
        if (oIF()) {
            return;
        }
        com.bytedance.sdk.openadsdk.Wd.EW.EW EW2 = new EW.C0134EW().EW(this.seu).EW(this.AJB).Zd(this.YB).oA(this.ypP).bTk(this.Jjt).oIF((float) this.du).EW();
        Message obtain = Message.obtain();
        obtain.what = 100;
        obtain.obj = EW2;
        this.XiW.sendMessageDelayed(obtain, 20L);
    }

    private void NP(int i) {
        if (oIF() || this.rHn.contains(Integer.valueOf(i))) {
            return;
        }
        this.rHn.add(Integer.valueOf(i));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.Ps.get(Integer.valueOf(i));
        com.bytedance.sdk.openadsdk.Zd.lc.NP(this.NP, new EW.C0134EW().EW(this.seu).EW(this.AJB).AJB((float) (elapsedRealtime - (l != null ? l.longValue() : elapsedRealtime))).EW(), this.lc);
    }

    public EW lc() {
        return this.fH;
    }

    private void lc(int i) {
        if (oIF()) {
            return;
        }
        bTk();
        this.oIF = true;
        com.bytedance.sdk.openadsdk.Wd.EW.EW EW2 = new EW.C0134EW().EW(this.seu).EW(this.AJB).EW(this.YB).NP(this.ypP).lc((float) this.du).lc(i).EW();
        try {
            if (this.nY) {
                WebView.HitTestResult hitTestResult = this.Zd.getHitTestResult();
                EW2.EW(hitTestResult.getExtra());
                EW2.EW(hitTestResult.getType());
            }
        } catch (Throwable unused) {
        }
        Message obtain = Message.obtain();
        obtain.what = 200;
        obtain.obj = EW2;
        this.XiW.sendMessageDelayed(obtain, 100L);
    }

    public void EW(MotionEvent motionEvent) {
        this.rkJ.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.YB = motionEvent.getX();
            this.ypP = motionEvent.getY();
            this.Mw = SystemClock.elapsedRealtime();
        } else if (action != 1) {
            if (action != 3) {
                return;
            }
            lc(2);
        } else {
            this.du = SystemClock.elapsedRealtime() - this.Mw;
            if (NP(motionEvent)) {
                Zd();
            } else {
                lc(1);
            }
        }
    }

    private boolean NP(MotionEvent motionEvent) {
        this.dms = motionEvent.getX();
        float y = motionEvent.getY();
        this.Wd = y;
        float f = this.ypP;
        if (y - f != 0.0f) {
            this.Jjt = y - f;
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(int i, String str, int i2) {
        if (oIF()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.fg.get(Integer.valueOf(i2));
        long longValue = l != null ? l.longValue() : elapsedRealtime;
        Float f = this.phC.get(Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.Zd.lc.lc(this.NP, new EW.C0134EW().EW(str).EW(i2).dZO((float) (elapsedRealtime - longValue)).seu(f == null ? 0.0f : f.floatValue()).NP(i).EW(), this.lc);
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        int i = message.what;
        com.bytedance.sdk.openadsdk.Wd.EW.EW ew = (com.bytedance.sdk.openadsdk.Wd.EW.EW) message.obj;
        if (i == 100) {
            ew.Zd(this.PS ? 2 : 1);
            com.bytedance.sdk.openadsdk.Zd.lc.Zd(this.NP, ew, this.lc);
            this.PS = false;
        } else if (i == 200) {
            if (this.UtC) {
                EW(1, ew.lc(), ew.Zd());
            }
            ew.lc(this.UtC ? 1 : 0);
            com.bytedance.sdk.openadsdk.Zd.lc.oA(this.NP, ew, this.lc);
            this.oIF = false;
            this.UtC = false;
        }
    }
}
