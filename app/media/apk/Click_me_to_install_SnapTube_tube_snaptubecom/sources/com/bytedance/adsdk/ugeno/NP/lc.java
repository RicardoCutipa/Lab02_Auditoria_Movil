package com.bytedance.adsdk.ugeno.NP;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.EW;
import com.bytedance.adsdk.ugeno.NP.EW;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.Jjt;
import com.bytedance.adsdk.ugeno.core.NP.Zd;
import com.bytedance.adsdk.ugeno.core.NP.lc;
import com.bytedance.adsdk.ugeno.core.NP.oA;
import com.bytedance.adsdk.ugeno.core.YB;
import com.bytedance.adsdk.ugeno.core.bTk;
import com.bytedance.adsdk.ugeno.core.dZO;
import com.bytedance.adsdk.ugeno.core.dms;
import com.bytedance.adsdk.ugeno.core.oA;
import com.bytedance.adsdk.ugeno.core.oIF;
import com.bytedance.adsdk.ugeno.core.ypP;
import com.bytedance.adsdk.ugeno.oIF.EW;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class lc<T extends View> implements View.OnTouchListener, ypP.EW, ypP.NP, com.bytedance.adsdk.ugeno.lc {
    protected dZO AJB;
    protected ViewGroup.LayoutParams AVU;
    private boolean BNu;
    private JSONObject Bp;
    protected boolean DF;
    private boolean Do;
    protected float Dz;
    private boolean EW;
    protected boolean FEW;
    protected float Fs;
    protected float Gx;
    @Deprecated
    private Zd HYR;
    @Deprecated
    private oA Ig;
    private boolean JWZ;
    protected float Jd;
    protected float Jjt;
    private com.bytedance.adsdk.ugeno.Zd.oA Jr;
    protected float KW;
    private boolean Kps;
    protected boolean MP;
    private com.bytedance.adsdk.ugeno.core.EW Me;
    protected float MsH;
    protected float Mw;
    private boolean NP;
    protected boolean OfG;
    protected float PS;
    protected float PVN;
    private boolean Pfm;
    protected ypP Prr;
    protected boolean Ps;
    protected float QK;
    private boolean QXx;
    @Deprecated
    private com.bytedance.adsdk.ugeno.core.NP.NP Qz;
    private boolean TTc;
    private GradientDrawable TgP;
    protected String Uo;
    protected float UtC;
    protected Map<Integer, AJB> VS;
    protected boolean WDI;
    protected float Wd;
    private boolean Ws;
    protected float XDO;
    protected float XN;
    protected float XS;
    protected float XiW;
    protected EW.C0096EW Xlf;
    protected boolean YB;
    protected boolean YG;
    @Deprecated
    private com.bytedance.adsdk.ugeno.core.NP.EW YeO;
    protected float Yx;
    protected JSONObject Zd;
    private boolean ZdT;
    protected boolean Zw;
    private boolean aKF;
    private oIF av;
    protected T bTk;
    private boolean bfb;
    protected float chG;
    protected EW<ViewGroup> dZO;
    protected String dms;
    protected float ds;
    protected float du;
    protected float eUA;
    protected boolean eZ;
    private Jjt eg;
    protected boolean fH;
    protected bTk fYV;
    protected float fg;
    protected float gJT;
    protected int jio;
    @Deprecated
    private lc.EW ke;
    protected boolean kso;
    protected float ktR;
    protected Context lc;
    protected int ltG;
    private boolean ly;
    protected boolean nY;
    private boolean nv;
    protected JSONObject oA;
    protected EW<ViewGroup> oIF;
    protected float oKG;
    protected float oKp;
    private float oO;
    protected int ob;
    protected boolean phC;
    protected float pi;
    protected boolean qcH;
    protected boolean rHn;
    protected float rkJ;
    protected dms sZ;
    protected oA.EW seu;
    protected com.bytedance.adsdk.ugeno.EW.EW sq;
    private String tKy;
    protected float uZU;
    protected ImageView.ScaleType vWG;
    private boolean vn;
    protected boolean vx;
    private boolean xPu;
    private String xQO;
    private boolean xS;
    protected boolean xW;
    private boolean yf;
    protected float yh;
    protected String ypP;
    private com.bytedance.adsdk.ugeno.Zd.EW.EW zLM;

    public lc(Context context) {
        this(context, null);
    }

    private void XDO() {
        float f;
        float f2;
        float f3;
        float f4;
        if (this.vx) {
            f = this.ktR;
        } else {
            f = this.pi;
        }
        if (this.Zw) {
            f2 = this.oKp;
        } else {
            f2 = this.pi;
        }
        if (this.eZ) {
            f3 = this.Yx;
        } else {
            f3 = this.pi;
        }
        if (this.FEW) {
            f4 = this.XDO;
        } else {
            f4 = this.pi;
        }
        this.TgP.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
    }

    private void Yx() {
        AJB ajb;
        if (this.Prr == null || !NP(18) || (ajb = this.VS.get(18)) == null) {
            return;
        }
        JSONObject lc = ajb.lc();
        if (lc != null) {
            try {
                lc.put("rotateZ", com.bytedance.adsdk.ugeno.lc.NP.EW(lc.optString("rotateZ"), this.oA));
            } catch (JSONException unused) {
            }
        }
        this.Prr.EW(ajb, this, this);
    }

    private void oKp() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ypP);
        this.bTk.setContentDescription(sb);
    }

    public JSONObject AJB() {
        return this.oA;
    }

    public String DF() {
        return this.dms;
    }

    public void EW(JSONObject jSONObject) {
        this.oA = jSONObject;
        JSONObject jSONObject2 = this.Zd;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> keys = jSONObject2.keys();
        EW<ViewGroup> ew = this.oIF;
        EW.C0088EW lc = ew instanceof EW ? ew.lc() : null;
        while (keys.hasNext()) {
            String next = keys.next();
            String EW = com.bytedance.adsdk.ugeno.lc.NP.EW(this.Zd.optString(next), jSONObject);
            EW(next, EW);
            if (lc != null) {
                lc.EW(this.lc, next, EW);
            }
        }
        if (lc != null) {
            EW(lc.EW());
        }
        if (this.Bp == null || this.oA == null) {
            return;
        }
        try {
            if (MsH()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("i18n", this.Bp);
                this.oA.put("xNode", jSONObject3);
                return;
            }
            this.oA.put("i18n", this.Bp);
        } catch (JSONException unused) {
        }
    }

    public float Jjt() {
        return this.Gx;
    }

    public EW KW() {
        return this.oIF;
    }

    public int MP() {
        return (int) this.Wd;
    }

    public boolean MsH() {
        return this.YB;
    }

    public float Mw() {
        return this.Dz;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void NP() {
        rHn();
        YB();
        lc(this.ob);
        EW();
        lc();
        com.bytedance.adsdk.ugeno.Zd.oA oAVar = this.Jr;
        if (oAVar != null) {
            oAVar.EW();
            this.Jr.NP();
            this.Jr.lc();
        }
        this.bTk.setOnTouchListener(this);
        oKp();
        ViewGroup viewGroup = (ViewGroup) this.bTk.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.ZdT);
        }
        com.bytedance.adsdk.ugeno.EW.EW ew = this.sq;
        if (ew != null) {
            ew.lc();
        }
    }

    public float PS() {
        return this.oKG;
    }

    public oA.EW PVN() {
        return this.seu;
    }

    public JSONObject Ps() {
        return this.Zd;
    }

    public com.bytedance.adsdk.ugeno.Zd.EW.EW Uo() {
        return this.zLM;
    }

    public float UtC() {
        return this.ds;
    }

    public boolean WDI() {
        return this.OfG;
    }

    public float Wd() {
        return this.yh;
    }

    public void XiW() {
        if (this.bTk != null) {
            EW(this.AVU);
            oA((int) this.Wd);
            bTk((int) this.Jjt);
        }
    }

    public void YB() {
        float f;
        float f2;
        float f3;
        float f4;
        if (this.DF) {
            f = this.XiW;
        } else {
            f = this.rkJ;
        }
        if (this.MP) {
            f2 = this.PVN;
        } else {
            f2 = this.rkJ;
        }
        if (this.xW) {
            f3 = this.MsH;
        } else {
            f3 = this.rkJ;
        }
        if (this.WDI) {
            f4 = this.KW;
        } else {
            f4 = this.rkJ;
        }
        this.bTk.setPadding((int) f, (int) f3, (int) f2, (int) f4);
    }

    public T Zd() {
        return null;
    }

    public void bTk(String str) {
        this.dms = str;
    }

    @Override // com.bytedance.adsdk.ugeno.lc
    public void dZO() {
        oIF oif = this.av;
        if (oif != null) {
            oif.NP();
        }
        com.bytedance.adsdk.ugeno.EW.EW ew = this.sq;
        if (ew != null) {
            ew.NP();
        }
    }

    public float dms() {
        return this.XN;
    }

    public float du() {
        return this.Fs;
    }

    public void fH() {
        com.bytedance.adsdk.ugeno.Zd.EW().NP().EW(this.AJB, this.Uo, new EW.InterfaceC0086EW() { // from class: com.bytedance.adsdk.ugeno.NP.lc.4
            @Override // com.bytedance.adsdk.ugeno.EW.InterfaceC0086EW
            public void EW(final Bitmap bitmap) {
                if (bitmap != null) {
                    lc lcVar = lc.this;
                    if (lcVar.qcH) {
                        final Bitmap EW = com.bytedance.adsdk.ugeno.oIF.dZO.EW(lcVar.lc, bitmap, (int) lcVar.uZU);
                        if (EW != null) {
                            com.bytedance.adsdk.ugeno.oIF.dZO.EW(new Runnable() { // from class: com.bytedance.adsdk.ugeno.NP.lc.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    lc.this.EW(new BitmapDrawable(EW));
                                }
                            });
                            return;
                        }
                        return;
                    }
                    com.bytedance.adsdk.ugeno.oIF.dZO.EW(new Runnable() { // from class: com.bytedance.adsdk.ugeno.NP.lc.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            lc.this.EW(new BitmapDrawable(bitmap));
                        }
                    });
                }
            }
        });
    }

    public float fg() {
        return this.pi;
    }

    public int jio() {
        return this.jio;
    }

    public float kso() {
        T t = this.bTk;
        if (t instanceof com.bytedance.adsdk.ugeno.EW.oA) {
            return ((com.bytedance.adsdk.ugeno.EW.oA) t).getShine();
        }
        return 0.0f;
    }

    public float ktR() {
        T t = this.bTk;
        if (t instanceof com.bytedance.adsdk.ugeno.EW.oA) {
            return ((com.bytedance.adsdk.ugeno.EW.oA) t).getRubIn();
        }
        return 0.0f;
    }

    public String nY() {
        return this.ypP;
    }

    public void oA(String str) {
        this.ypP = str;
    }

    @Override // com.bytedance.adsdk.ugeno.lc
    public void oIF() {
        com.bytedance.adsdk.ugeno.core.EW ew = this.Me;
        if (ew != null) {
            oIF oif = new oIF(this.bTk, ew);
            this.av = oif;
            oif.EW();
        }
        com.bytedance.adsdk.ugeno.EW.EW ew2 = this.sq;
        if (ew2 != null) {
            ew2.EW();
        }
        com.bytedance.adsdk.ugeno.Zd.oA oAVar = this.Jr;
        if (oAVar != null) {
            oAVar.Zd();
        }
        if (this.YeO != null && NP(10)) {
            this.YeO.EW();
        }
        if (this.Ig == null || !NP(9)) {
            return;
        }
        this.Ig.EW();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Zd zd;
        ypP ypp;
        com.bytedance.adsdk.ugeno.core.NP.NP np;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                uZU();
            }
        } else {
            vWG();
        }
        dms dmsVar = this.sZ;
        if (dmsVar != null) {
            dmsVar.EW(this, motionEvent);
        }
        if (NP(17) && motionEvent.getAction() == 0) {
            this.Prr.EW(this.VS.get(17), this, this);
        }
        if (NP(1) && this.xS && (ypp = this.Prr) != null && (np = this.Qz) != null) {
            return np.EW(ypp, this, motionEvent);
        }
        ypP ypp2 = this.Prr;
        if (ypp2 != null && (zd = this.HYR) != null) {
            return zd.EW(ypp2, this, motionEvent);
        }
        com.bytedance.adsdk.ugeno.Zd.oA oAVar = this.Jr;
        if (oAVar != null) {
            return oAVar.EW(motionEvent);
        }
        return false;
    }

    public ypP phC() {
        return this.Prr;
    }

    public float pi() {
        T t = this.bTk;
        if (t instanceof com.bytedance.adsdk.ugeno.EW.oA) {
            return ((com.bytedance.adsdk.ugeno.EW.oA) t).getStretch();
        }
        return 0.0f;
    }

    public float qcH() {
        T t = this.bTk;
        if (t instanceof com.bytedance.adsdk.ugeno.EW.oA) {
            return ((com.bytedance.adsdk.ugeno.EW.oA) t).getRipple();
        }
        return 0.0f;
    }

    public void rHn() {
        Bitmap.Config config;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        if (TextUtils.isEmpty(this.Uo)) {
            if (this.YG) {
                EW(this.Xlf);
                return;
            }
            this.TgP.setColor(this.jio);
            Zd(this.jio);
        } else if (this.Uo.startsWith("local://")) {
            String replace = this.Uo.replace("local://", "");
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (this.qcH) {
                    config = Bitmap.Config.ARGB_4444;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                options.inPreferredConfig = config;
                options.inPurgeable = true;
                options.inInputShareable = true;
                Bitmap decodeStream = BitmapFactory.decodeStream(this.lc.getResources().openRawResource(com.bytedance.adsdk.ugeno.oIF.Zd.EW(this.lc, replace)), null, options);
                if (this.qcH) {
                    Bitmap EW = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, decodeStream, (int) this.uZU);
                    if (EW != null) {
                        bitmapDrawable2 = new BitmapDrawable(this.lc.getResources(), EW);
                        EW(bitmapDrawable2);
                    }
                    bitmapDrawable = new BitmapDrawable(this.lc.getResources(), decodeStream);
                } else {
                    bitmapDrawable = new BitmapDrawable(this.lc.getResources(), decodeStream);
                }
                bitmapDrawable2 = bitmapDrawable;
                EW(bitmapDrawable2);
            } catch (Throwable unused) {
            }
        } else {
            fH();
        }
    }

    public ViewGroup.LayoutParams rkJ() {
        return this.AVU;
    }

    public T seu() {
        return this.bTk;
    }

    public void uZU() {
    }

    public void vWG() {
    }

    public int xW() {
        return (int) this.Jjt;
    }

    public float ypP() {
        return this.gJT;
    }

    public lc(Context context, EW<ViewGroup> ew) {
        this.Wd = -2.0f;
        this.Jjt = -2.0f;
        this.ob = 0;
        this.OfG = true;
        this.QK = 0.0f;
        this.gJT = 0.0f;
        this.XN = 0.0f;
        this.XS = 1.0f;
        this.yh = 1.0f;
        this.Gx = 1.0f;
        this.chG = 0.0f;
        this.Dz = 0.0f;
        this.oKG = 0.0f;
        this.ds = 0.0f;
        this.Fs = 1.0f;
        this.ZdT = true;
        this.vn = true;
        this.BNu = false;
        this.Kps = false;
        this.oO = 12.0f;
        this.lc = context;
        this.oIF = ew;
        this.VS = new HashMap();
        this.TgP = new GradientDrawable();
        this.bTk = Zd();
    }

    @Deprecated
    private void lc() {
        com.bytedance.adsdk.ugeno.core.NP.lc Zd;
        this.bTk.setVisibility(this.ob);
        float f = this.ds;
        if (f != 0.0f) {
            this.bTk.setRotation(f);
        }
        oA.EW ew = this.seu;
        if (ew != null && TextUtils.isEmpty(ew.NP())) {
            this.bTk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.NP.lc.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    lc lcVar = lc.this;
                    if (lcVar.fYV != null) {
                        boolean unused = lcVar.vn;
                    }
                }
            });
        } else if (NP(1) && !this.xS) {
            this.bTk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.NP.lc.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    lc lcVar = lc.this;
                    if (lcVar.Prr != null && lcVar.vn) {
                        lc lcVar2 = lc.this;
                        lc lcVar3 = lc.this;
                        lcVar2.Prr.EW(lcVar2.VS.get(1), lcVar3, lcVar3);
                    }
                }
            });
        }
        if (this.Prr != null && NP(4)) {
            if (NP(1)) {
                this.yf = true;
                this.HYR = new Zd(this.lc, this.VS.get(4), this.VS.get(1), this.yf);
            } else {
                this.HYR = new Zd(this.lc, this.VS.get(4), this.yf);
            }
        }
        if (this.Prr != null && NP(1) && this.xS) {
            this.Qz = new com.bytedance.adsdk.ugeno.core.NP.NP(this.lc, this.VS.get(1));
        }
        Yx();
        if (this.Prr != null && NP(3) && (Zd = com.bytedance.adsdk.ugeno.Zd.EW().Zd()) != null) {
            this.ke = Zd.EW(this.lc);
            new Object() { // from class: com.bytedance.adsdk.ugeno.NP.lc.3
            };
        }
        if (this.Prr != null && NP(9)) {
            com.bytedance.adsdk.ugeno.core.NP.oA oAVar = new com.bytedance.adsdk.ugeno.core.NP.oA(this.lc, this.VS.get(9), this);
            this.Ig = oAVar;
            oAVar.EW(this.Prr);
        }
        if (NP(10)) {
            com.bytedance.adsdk.ugeno.core.NP.EW ew2 = new com.bytedance.adsdk.ugeno.core.NP.EW(this.lc, this.VS.get(10), this);
            this.YeO = ew2;
            ew2.EW(this.Prr);
        }
    }

    public void Zd(int i) {
        this.TgP.setShape(0);
        this.TgP.setColor(i);
        XDO();
        this.TgP.setStroke((int) this.Jd, this.ltG);
        this.bTk.setBackground(this.TgP);
    }

    @Override // com.bytedance.adsdk.ugeno.lc
    public void bTk() {
        if (this.eg == null || this.bfb) {
            return;
        }
        this.bfb = true;
    }

    @Override // com.bytedance.adsdk.ugeno.lc
    public void oA() {
        if (this.eg == null || this.QXx) {
            return;
        }
        this.QXx = true;
    }

    private boolean dZO(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN);
    }

    public void bTk(int i) {
        if (MsH()) {
            T t = this.bTk;
            if (t instanceof NP) {
                ((NP) t).NP(i);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) t.getParent();
            if (viewGroup instanceof NP) {
                ((NP) viewGroup).NP(this.bTk, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.bTk.getLayoutParams();
        layoutParams.height = i;
        this.bTk.setLayoutParams(layoutParams);
    }

    public void oA(int i) {
        if (MsH()) {
            T t = this.bTk;
            if (t instanceof NP) {
                ((NP) t).EW(i);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) t.getParent();
            if (viewGroup instanceof NP) {
                ((NP) viewGroup).EW(this.bTk, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.bTk.getLayoutParams();
        layoutParams.width = i;
        this.bTk.setLayoutParams(layoutParams);
    }

    public lc<T> Zd(String str) {
        return NP(str);
    }

    private ImageView.ScaleType oIF(String str) {
        str.hashCode();
        if (str.equals("fit")) {
            this.vWG = ImageView.ScaleType.FIT_CENTER;
        } else if (!str.equals("crop")) {
            this.vWG = ImageView.ScaleType.FIT_XY;
        } else {
            this.vWG = ImageView.ScaleType.CENTER_CROP;
        }
        return this.vWG;
    }

    public boolean NP(int i) {
        Map<Integer, AJB> map = this.VS;
        return map != null && map.containsKey(Integer.valueOf(i));
    }

    public void NP(JSONObject jSONObject) {
        this.Zd = jSONObject;
    }

    private void EW() {
        if (this.EW) {
            this.bTk.setTranslationX(this.gJT);
        }
        if (this.NP) {
            this.bTk.setTranslationY(this.XN);
        }
        if (this.Do) {
            this.bTk.setScaleX(this.yh);
        }
        if (this.aKF) {
            this.bTk.setScaleY(this.Gx);
        }
        if (this.TTc) {
            this.bTk.setRotation(this.chG);
        }
        if (this.JWZ) {
            this.bTk.setRotationX(this.Dz);
        }
        if (this.xPu) {
            this.bTk.setRotationY(this.oKG);
        }
        if (this.Ws) {
            this.bTk.setAlpha(this.Fs);
        }
        float f = this.ds;
        if (f != 0.0f) {
            this.bTk.setRotation(f);
        }
    }

    public lc<T> NP(String str) {
        if (TextUtils.isEmpty(this.dms) || !TextUtils.equals(this.dms, str)) {
            return null;
        }
        return this;
    }

    public void NP(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && this.VS != null) {
            try {
                int EW = YB.EW(str).EW();
                AJB ajb = new AJB();
                ajb.EW(EW);
                ajb.EW(this);
                JSONObject jSONObject = new JSONObject(str2);
                if (EW == 3) {
                    try {
                        this.oO = Float.parseFloat(com.bytedance.adsdk.ugeno.lc.NP.EW(jSONObject.optString("shakeAmplitude"), this.oA));
                    } catch (NumberFormatException unused) {
                        this.oO = 12.0f;
                    }
                }
                ypP ypp = this.Prr;
                if (!(ypp instanceof com.bytedance.adsdk.ugeno.core.EW.EW)) {
                    EW(EW, jSONObject, ajb);
                } else if (!((com.bytedance.adsdk.ugeno.core.EW.EW) ypp).EW()) {
                    EW(EW, jSONObject, ajb);
                } else {
                    ajb.EW(jSONObject);
                    this.VS.put(Integer.valueOf(EW), ajb);
                }
            } catch (JSONException unused2) {
            }
        }
    }

    public void lc(int i) {
        ViewGroup viewGroup = (ViewGroup) this.bTk.getParent();
        if (viewGroup instanceof NP) {
            ((NP) viewGroup).lc(this.bTk, i);
        } else {
            this.bTk.setVisibility(i);
        }
    }

    public lc<T> lc(String str) {
        return EW(str);
    }

    @Override // com.bytedance.adsdk.ugeno.lc
    public void NP(int i, int i2, int i3, int i4) {
        oIF oif = this.av;
        if (oif != null) {
            oif.EW(i, i2);
        }
        com.bytedance.adsdk.ugeno.EW.EW ew = this.sq;
        if (ew != null) {
            ew.EW(i, i2);
        }
    }

    public void EW(Jjt jjt) {
        this.eg = jjt;
    }

    public void EW(dms dmsVar) {
        this.sZ = dmsVar;
    }

    public void EW(ypP ypp) {
        this.Prr = ypp;
    }

    public void EW(EW.C0096EW c0096ew) {
        if (c0096ew == null) {
            return;
        }
        this.TgP.setShape(0);
        this.TgP.setOrientation(c0096ew.EW);
        if (Build.VERSION.SDK_INT >= 29) {
            this.TgP.setColors(c0096ew.NP, c0096ew.lc);
        } else {
            this.TgP.setColors(c0096ew.NP);
        }
        XDO();
        this.TgP.setStroke((int) this.Jd, this.ltG);
        this.bTk.setBackground(this.TgP);
    }

    public lc NP(lc lcVar) {
        return (lcVar.KW() == null && (lcVar instanceof EW)) ? lcVar : NP(lcVar.KW());
    }

    public void EW(Drawable drawable) {
        this.bTk.setBackground(drawable);
    }

    public void EW(ViewGroup.LayoutParams layoutParams) {
        T t = this.bTk;
        if (t != null) {
            t.setLayoutParams(layoutParams);
        }
        this.AVU = layoutParams;
    }

    public void EW(oA.EW ew) {
        this.seu = ew;
    }

    public lc<T> EW(String str) {
        if (TextUtils.isEmpty(this.ypP) || !TextUtils.equals(this.ypP, str)) {
            return null;
        }
        return this;
    }

    public void EW(boolean z) {
        this.YB = z;
    }

    public void EW(EW ew) {
        this.oIF = ew;
    }

    public void EW(dZO dzo) {
        this.AJB = dzo;
    }

    public void EW(bTk btk) {
        this.fYV = btk;
    }

    public void EW(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals("clickable")) {
                    c = 0;
                    break;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    c = 1;
                    break;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    c = 2;
                    break;
                }
                break;
            case -1501175880:
                if (str.equals("paddingLeft")) {
                    c = 3;
                    break;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    c = 4;
                    break;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    c = 5;
                    break;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    c = 6;
                    break;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    c = 7;
                    break;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    c = '\b';
                    break;
                }
                break;
            case -1332194002:
                if (str.equals("background")) {
                    c = '\t';
                    break;
                }
                break;
            case -1291329255:
                if (str.equals(DbParams.TABLE_EVENTS)) {
                    c = '\n';
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 11;
                    break;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    c = '\f';
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c = '\r';
                    break;
                }
                break;
            case -1081309778:
                if (str.equals("margin")) {
                    c = 14;
                    break;
                }
                break;
            case -1044792121:
                if (str.equals("marginTop")) {
                    c = 15;
                    break;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    c = 16;
                    break;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    c = 17;
                    break;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    c = 18;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 19;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 20;
                    break;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    c = 21;
                    break;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    c = 22;
                    break;
                }
                break;
            case -289173127:
                if (str.equals("marginBottom")) {
                    c = 23;
                    break;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    c = 24;
                    break;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    c = 25;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 26;
                    break;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    c = 27;
                    break;
                }
                break;
            case 90130308:
                if (str.equals("paddingTop")) {
                    c = 28;
                    break;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    c = 29;
                    break;
                }
                break;
            case 105871684:
                if (str.equals("onTap")) {
                    c = 30;
                    break;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    c = 31;
                    break;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    c = ' ';
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    c = '!';
                    break;
                }
                break;
            case 202355100:
                if (str.equals("paddingBottom")) {
                    c = '\"';
                    break;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    c = '#';
                    break;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    c = '$';
                    break;
                }
                break;
            case 529642498:
                if (str.equals("overflow")) {
                    c = '%';
                    break;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    c = '&';
                    break;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    c = '\'';
                    break;
                }
                break;
            case 713848971:
                if (str.equals("paddingRight")) {
                    c = '(';
                    break;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    c = ')';
                    break;
                }
                break;
            case 741115130:
                if (str.equals("borderWidth")) {
                    c = '*';
                    break;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    c = '+';
                    break;
                }
                break;
            case 975087886:
                if (str.equals("marginRight")) {
                    c = ',';
                    break;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    c = '-';
                    break;
                }
                break;
            case 1087723621:
                if (str.equals("onAnimation")) {
                    c = '.';
                    break;
                }
                break;
            case 1118509956:
                if (str.equals("animation")) {
                    c = '/';
                    break;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    c = '0';
                    break;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    c = '1';
                    break;
                }
                break;
            case 1287124693:
                if (str.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    c = '2';
                    break;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    c = '3';
                    break;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    c = '4';
                    break;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    c = '5';
                    break;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    c = '6';
                    break;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    c = '7';
                    break;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    c = '8';
                    break;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    c = '9';
                    break;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    c = ':';
                    break;
                }
                break;
            case 1685004456:
                if (str.equals("onLongTap")) {
                    c = ';';
                    break;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c = '<';
                    break;
                }
                break;
            case 1970934485:
                if (str.equals("marginLeft")) {
                    c = '=';
                    break;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    c = '>';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.vn = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, true);
                return;
            case 1:
                this.EW = true;
                this.gJT = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f));
                return;
            case 2:
                this.NP = true;
                this.XN = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f));
                return;
            case 3:
                this.XiW = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.DF = true;
                return;
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case 16:
            case 30:
            case '#':
            case '+':
            case '.':
            case '1':
            case '9':
            case ';':
                NP(str, str2);
                return;
            case '\t':
            case '2':
                if (com.bytedance.adsdk.ugeno.oIF.EW.lc(str2)) {
                    this.YG = true;
                    this.Xlf = com.bytedance.adsdk.ugeno.oIF.EW.NP(str2);
                    return;
                }
                this.jio = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2, 0);
                this.YG = false;
                return;
            case '\n':
                this.Jr = com.bytedance.adsdk.ugeno.Zd.oA.EW(this, str2);
                return;
            case 11:
                this.Ws = true;
                this.Fs = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 1.0f);
                return;
            case '\f':
                this.ktR = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.vx = true;
                return;
            case '\r':
                if (TextUtils.equals(str2, "match_parent")) {
                    this.Jjt = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.Jjt = -2.0f;
                } else {
                    this.Jjt = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                }
                this.Kps = true;
                return;
            case 14:
                this.Mw = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                return;
            case 15:
                this.du = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.rHn = true;
                return;
            case 17:
            case '3':
                this.Uo = str2;
                return;
            case 18:
                this.TTc = true;
                this.chG = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case 19:
                this.Do = true;
                this.yh = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case 20:
                this.aKF = true;
                this.Gx = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case 21:
                this.rkJ = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.nY = true;
                return;
            case 22:
                this.xQO = str2;
                return;
            case 23:
                this.fg = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.fH = true;
                return;
            case 24:
                this.ypP = str2;
                return;
            case 25:
                this.Bp = com.bytedance.adsdk.ugeno.oIF.NP.EW(str2, (JSONObject) null);
                return;
            case 26:
                this.dms = str2;
                return;
            case 27:
                float EW = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                this.uZU = EW;
                if (EW > 0.0f) {
                    this.qcH = true;
                    return;
                }
                return;
            case 28:
                this.MsH = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.xW = true;
                return;
            case 29:
                this.tKy = str2;
                return;
            case 31:
                this.eUA = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case ' ':
                this.Do = true;
                this.aKF = true;
                float[] lc = com.bytedance.adsdk.ugeno.EW.lc.lc(str2);
                this.yh = lc[0];
                this.Gx = lc[1];
                return;
            case '!':
                if (TextUtils.equals(str2, "match_parent")) {
                    this.Wd = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.Wd = -2.0f;
                } else {
                    this.Wd = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                }
                this.BNu = true;
                return;
            case '\"':
                this.KW = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.WDI = true;
                return;
            case '$':
                this.oKp = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.Zw = true;
                return;
            case '%':
                this.ZdT = dZO(str2);
                return;
            case '&':
                this.Yx = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.eZ = true;
                return;
            case '\'':
                this.XDO = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.FEW = true;
                return;
            case '(':
                this.PVN = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.MP = true;
                return;
            case ')':
                this.ltG = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
                return;
            case '*':
                this.Jd = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                return;
            case ',':
                this.UtC = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.Ps = true;
                return;
            case '-':
                this.EW = true;
                this.NP = true;
                float[] lc2 = com.bytedance.adsdk.ugeno.EW.lc.lc(str2);
                this.gJT = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, lc2[0]);
                this.XN = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, lc2[1]);
                return;
            case '/':
                try {
                    this.sq = new com.bytedance.adsdk.ugeno.EW.EW(this.lc, this, com.bytedance.adsdk.ugeno.EW.lc.EW(new JSONObject(str2)));
                    return;
                } catch (JSONException unused) {
                    return;
                }
            case '0':
                this.Me = com.bytedance.adsdk.ugeno.core.EW.EW(str2, this);
                return;
            case '4':
                this.kso = true;
                this.vWG = oIF(str2);
                return;
            case '5':
                this.pi = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                return;
            case '6':
                this.JWZ = true;
                this.Dz = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case '7':
                this.xPu = true;
                this.oKG = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case '8':
                this.ds = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case ':':
                this.Pfm = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, false);
                return;
            case '<':
                if (TextUtils.equals("visible", str2)) {
                    this.ob = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.ob = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals(SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN, str2)) {
                    this.ob = 8;
                }
                this.bTk.setVisibility(this.ob);
                return;
            case '=':
                this.PS = com.bytedance.adsdk.ugeno.oIF.dZO.EW(this.lc, str2);
                this.phC = true;
                return;
            case '>':
                this.OfG = !TextUtils.equals(str2, "unavailable");
                return;
            default:
                return;
        }
    }

    @Deprecated
    public void EW(int i, JSONObject jSONObject, AJB ajb) {
        JSONObject optJSONObject = jSONObject.optJSONObject("success");
        if (optJSONObject != null) {
            AJB ajb2 = new AJB();
            ajb2.EW(optJSONObject);
            ajb2.EW(this);
            ajb.EW(ajb2);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("fail");
        if (optJSONObject2 != null) {
            AJB ajb3 = new AJB();
            ajb3.EW(optJSONObject2);
            ajb3.EW(this);
            ajb.NP(ajb3);
        }
        ajb.EW(jSONObject);
        this.VS.put(Integer.valueOf(i), ajb);
    }

    @Override // com.bytedance.adsdk.ugeno.lc
    public int[] EW(int i, int i2) {
        if (this.eUA > 0.0f) {
            if (this.BNu) {
                int size = View.MeasureSpec.getSize(i);
                float f = this.eUA;
                if (f != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
                }
            } else if (this.Kps) {
                int size2 = View.MeasureSpec.getSize(i2);
                float f2 = this.eUA;
                if (f2 != 0.0f) {
                    i = View.MeasureSpec.makeMeasureSpec((int) (size2 * f2), 1073741824);
                }
            }
        }
        if (this.eg != null && !this.nv) {
            this.nv = true;
        }
        return new int[]{i, i2};
    }

    @Override // com.bytedance.adsdk.ugeno.lc
    public void EW(int i, int i2, int i3, int i4) {
        if (this.eg == null || this.ly) {
            return;
        }
        this.ly = true;
    }

    @Override // com.bytedance.adsdk.ugeno.lc
    public void EW(Canvas canvas, IAnimation iAnimation) {
        oIF oif = this.av;
        if (oif != null) {
            oif.EW(canvas, iAnimation);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lc
    public void EW(Canvas canvas) {
        com.bytedance.adsdk.ugeno.EW.EW ew = this.sq;
        if (ew != null) {
            ew.EW(canvas);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ypP.NP
    public void EW(AJB ajb) {
        EW<ViewGroup> ew;
        lc<T> lc;
        if (ajb == null || ajb.lc() == null || !TextUtils.equals(ajb.lc().optString("type"), "onDismiss")) {
            return;
        }
        String optString = ajb.lc().optString("nodeId");
        lc(8);
        this.dZO = (EW) NP(this);
        if (TextUtils.isEmpty(optString) || (ew = this.dZO) == null || (lc = ew.lc(optString)) == null) {
            return;
        }
        lc.lc(8);
    }

    public void EW(com.bytedance.adsdk.ugeno.Zd.EW.EW ew) {
        this.zLM = ew;
    }
}
