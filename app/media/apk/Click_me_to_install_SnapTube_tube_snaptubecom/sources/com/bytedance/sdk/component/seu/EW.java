package com.bytedance.sdk.component.seu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.XiW;
import com.bytedance.sdk.component.utils.oIF;
import com.bytedance.sdk.component.utils.rkJ;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements View.OnTouchListener, rkJ.EW {
    private boolean Mw;
    private final int NP;
    private float PS;
    private float UtC;
    private long YB;
    private final List<Integer> Zd;
    private final Context bTk;
    private volatile float dZO;
    private int dms;
    private String du;
    private View.OnTouchListener fg;
    private final int lc;
    private final int oA;
    private volatile float oIF;
    private ViewConfiguration phC;
    private long ypP;
    private float seu = -1.0f;
    private float AJB = -1.0f;
    private final Handler Jjt = new rkJ(oIF.EW().getLooper(), this);
    InterfaceC0124EW EW = new InterfaceC0124EW() { // from class: com.bytedance.sdk.component.seu.EW.1
        @Override // com.bytedance.sdk.component.seu.EW.InterfaceC0124EW
        public void EW() {
            if (EW.this.seu == -1.0f && EW.this.AJB == -1.0f && EW.this.ypP == -1) {
                float unused = EW.this.seu;
                float unused2 = EW.this.AJB;
                EW ew = EW.this;
                ew.seu = ew.oIF;
                EW ew2 = EW.this;
                ew2.AJB = ew2.dZO;
                EW ew3 = EW.this;
                ew3.ypP = ew3.YB;
                EW.this.Mw = true;
            }
            float unused3 = EW.this.seu;
            float unused4 = EW.this.AJB;
        }

        @Override // com.bytedance.sdk.component.seu.EW.InterfaceC0124EW
        public void EW(int i) {
            EW.this.dms = i;
            EW.this.NP();
        }
    };
    private int Ps = -1;
    private final List<Integer> Wd = new ArrayList();

    /* renamed from: com.bytedance.sdk.component.seu.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0124EW {
        void EW();

        void EW(int i);
    }

    public EW(Context context, int i, int i2, List<Integer> list, int i3) {
        this.bTk = context;
        if (i == -1) {
            this.NP = XiW.EW(context);
        } else {
            this.NP = XiW.EW(context, i);
        }
        this.lc = XiW.EW(context, i2);
        this.Zd = list;
        this.oA = i3;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.YB = SystemClock.elapsedRealtime();
        this.oIF = x;
        this.dZO = y;
        if (action != 0) {
            if (action == 1 && EW(x, y)) {
                int EW = EW(this.oIF, this.dZO, this.YB);
                boolean z = !this.Wd.contains(Integer.valueOf(this.dms));
                EW(view, motionEvent, EW, z);
                if (z) {
                    this.Wd.add(Integer.valueOf(this.dms));
                }
                if (EW == 0) {
                    motionEvent.setAction(3);
                }
            }
        } else {
            this.PS = x;
            this.UtC = y;
        }
        View.OnTouchListener onTouchListener = this.fg;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP() {
        this.seu = -1.0f;
        this.AJB = -1.0f;
        this.ypP = -1L;
    }

    public void EW(View.OnTouchListener onTouchListener) {
        this.fg = onTouchListener;
    }

    public InterfaceC0124EW EW() {
        return this.EW;
    }

    private void EW(View view, MotionEvent motionEvent, int i, boolean z) {
        String url;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                url = webView.getUrl();
            } catch (Throwable unused) {
            }
        } else {
            url = "";
        }
        jSONObject.put("arbi_current_url", url);
        jSONObject.put("click_x", motionEvent.getX());
        jSONObject.put("click_y", motionEvent.getY());
        jSONObject.put("is_interceptor", i == 0 ? 1 : 0);
        jSONObject.put("is_first_click", z ? 1 : 0);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i);
        jSONObject.put("current_url_index", this.dms);
        Message obtain = Message.obtain();
        obtain.what = 100;
        obtain.obj = jSONObject;
        this.Jjt.sendMessageDelayed(obtain, 200L);
    }

    private boolean EW(float f, float f2) {
        if (this.phC == null) {
            this.phC = ViewConfiguration.get(this.bTk);
        }
        if (this.Ps == -1) {
            this.Ps = this.phC.getScaledTouchSlop();
        }
        return Math.abs(f - this.PS) <= ((float) this.Ps) && Math.abs(f2 - this.UtC) <= ((float) this.Ps);
    }

    public void EW(String str) {
        this.du = str;
    }

    private int EW(float f, float f2, long j) {
        if (this.seu == -1.0f && this.AJB == -1.0f && this.ypP == -1) {
            return 1;
        }
        if (this.Zd.contains(Integer.valueOf(this.dms))) {
            if (j - this.ypP > this.oA) {
                NP();
                return 3;
            }
            float abs = Math.abs(f - this.seu);
            float abs2 = Math.abs(f2 - this.AJB);
            if (abs > this.NP / 2.0f || abs2 > this.lc / 2.0f) {
                NP();
                return 4;
            }
            return 0;
        }
        return 2;
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        int i = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.Mw ? 1 : 0);
                    this.Mw = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.seu.EW.EW.EW().NP() != null) {
                com.bytedance.sdk.component.seu.EW.EW.EW().NP().EW(this.du, "arbitrage_click_event", jSONObject);
            }
        }
    }
}
