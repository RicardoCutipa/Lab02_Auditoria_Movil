package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bTk.PVN;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
/* loaded from: classes.dex */
public class seu extends FrameLayout implements dZO {
    private boolean AJB;
    private Context EW;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA NP;
    private com.bytedance.sdk.component.adexpress.dynamic.Zd.AJB YB;
    private View Zd;
    private String bTk;
    private View.OnTouchListener dZO;
    private com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF lc;
    private oIF oA;
    private com.bytedance.sdk.component.adexpress.bTk.UtC oIF;
    private int seu;
    private com.bytedance.sdk.component.adexpress.NP.dms ypP;

    public seu(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        super(context);
        this.EW = context;
        this.NP = oAVar;
        this.lc = oif;
        oIF();
    }

    private boolean dZO() {
        if (this.lc.ltG() || TextUtils.equals(DbParams.GZIP_DATA_ENCRYPT, this.bTk) || TextUtils.equals("16", this.bTk) || TextUtils.equals("17", this.bTk) || TextUtils.equals("18", this.bTk) || TextUtils.equals("20", this.bTk) || TextUtils.equals("29", this.bTk) || TextUtils.equals("10", this.bTk)) {
            return false;
        }
        return true;
    }

    private void oIF() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.bTk = this.lc.kso();
        this.seu = this.lc.Yx();
        this.AJB = this.lc.ltG();
        oIF EW = AJB.EW(this.EW, this.NP, this.lc, this.YB, this.ypP);
        this.oA = EW;
        if (EW != null) {
            this.Zd = EW.lc();
            if (this.lc.pi()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.bTk, "6")) {
                if (this.lc.ob() && !TextUtils.isEmpty(this.lc.eUA())) {
                    this.oIF = new com.bytedance.sdk.component.adexpress.bTk.UtC(this.EW, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF.EW(this.lc.eUA()));
                } else {
                    this.oIF = new com.bytedance.sdk.component.adexpress.bTk.UtC(this.EW, Color.parseColor("#99000000"));
                }
                FrameLayout frameLayout = new FrameLayout(this.EW);
                frameLayout.addView(this.oIF, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.lc.seu.1
                    @Override // java.lang.Runnable
                    public void run() {
                        seu.this.oIF.NP();
                    }
                });
            }
            if (EW(this.bTk) && com.bytedance.sdk.component.adexpress.Zd.NP()) {
                int parseColor = Color.parseColor("#99000000");
                if (this.lc.ob() && !TextUtils.isEmpty(this.lc.eUA())) {
                    try {
                        parseColor = com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF.EW(this.lc.eUA());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.EW);
                view.setBackgroundColor(parseColor);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.oA.lc());
            EW(this.oA.lc());
            setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seu() {
        if (this.dZO != null) {
            setOnClickListener((View.OnClickListener) this.NP.getDynamicClickListener());
            performClick();
            if (!this.lc.oKG()) {
                setVisibility(8);
            }
        }
    }

    public void Zd() {
        oIF oif = this.oA;
        if (oif != null) {
            oif.NP();
        }
    }

    public void bTk() {
        if (this.Zd != null && TextUtils.equals(this.bTk, MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
            View view = this.Zd;
            if (view instanceof com.bytedance.sdk.component.adexpress.bTk.lc) {
                ((com.bytedance.sdk.component.adexpress.bTk.lc) view).Zd();
            }
        }
    }

    public void lc() {
        oIF oif = this.oA;
        if (oif != null) {
            oif.EW();
        }
    }

    public void oA() {
        if (this.Zd != null && TextUtils.equals(this.bTk, MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
            View view = this.Zd;
            if (view instanceof com.bytedance.sdk.component.adexpress.bTk.lc) {
                ((com.bytedance.sdk.component.adexpress.bTk.lc) view).lc();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            oIF oif = this.oA;
            if (oif != null) {
                oif.NP();
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.NP(e.getMessage());
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.dZO instanceof com.bytedance.sdk.component.adexpress.dynamic.lc.EW.lc) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    private boolean EW(String str) {
        return TextUtils.equals(str, "24") || TextUtils.equals(str, "23") || TextUtils.equals(str, "25") || TextUtils.equals(str, "22") || TextUtils.equals(str, "1");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.dZO
    public void NP() {
        if (dZO()) {
            setOnClickListener((View.OnClickListener) this.NP.getDynamicClickListener());
            performClick();
            if (this.lc.oKG()) {
                return;
            }
            setVisibility(8);
        }
    }

    public seu(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif, com.bytedance.sdk.component.adexpress.dynamic.Zd.AJB ajb, com.bytedance.sdk.component.adexpress.NP.dms dmsVar) {
        super(context);
        this.EW = context;
        this.NP = oAVar;
        this.lc = oif;
        this.YB = ajb;
        this.ypP = dmsVar;
        oIF();
    }

    private void EW(ViewGroup viewGroup) {
        if (this.Zd == null) {
            return;
        }
        String str = this.bTk;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 48:
                if (str.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                    c = 0;
                    break;
                }
                break;
            case 49:
                if (str.equals("1")) {
                    c = 1;
                    break;
                }
                break;
            case 50:
                if (str.equals(MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
                    c = 2;
                    break;
                }
                break;
            case 53:
                if (str.equals(CampaignEx.CLICKMODE_ON)) {
                    c = 3;
                    break;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    c = 4;
                    break;
                }
                break;
            case 55:
                if (str.equals("7")) {
                    c = 5;
                    break;
                }
                break;
            case 56:
                if (str.equals("8")) {
                    c = 6;
                    break;
                }
                break;
            case 57:
                if (str.equals(DbParams.GZIP_DATA_ENCRYPT)) {
                    c = 7;
                    break;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    c = '\b';
                    break;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    c = '\t';
                    break;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    c = '\n';
                    break;
                }
                break;
            case 1570:
                if (str.equals("13")) {
                    c = 11;
                    break;
                }
                break;
            case 1571:
                if (str.equals("14")) {
                    c = '\f';
                    break;
                }
                break;
            case 1573:
                if (str.equals("16")) {
                    c = '\r';
                    break;
                }
                break;
            case 1574:
                if (str.equals("17")) {
                    c = 14;
                    break;
                }
                break;
            case 1575:
                if (str.equals("18")) {
                    c = 15;
                    break;
                }
                break;
            case 1598:
                if (str.equals("20")) {
                    c = 16;
                    break;
                }
                break;
            case 1600:
                if (str.equals("22")) {
                    c = 17;
                    break;
                }
                break;
            case 1601:
                if (str.equals("23")) {
                    c = 18;
                    break;
                }
                break;
            case 1602:
                if (str.equals("24")) {
                    c = 19;
                    break;
                }
                break;
            case 1603:
                if (str.equals("25")) {
                    c = 20;
                    break;
                }
                break;
            case 1607:
                if (str.equals("29")) {
                    c = 21;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.oA(this, this.seu);
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case 1:
            case 4:
                if (!this.lc.ob() || TextUtils.isEmpty(this.lc.eUA())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.bTk(this);
                break;
            case 2:
            case 5:
                setBackgroundColor(Color.parseColor("#80000000"));
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.NP(this, this);
                break;
            case 3:
                if (this.lc.ob() && !TextUtils.isEmpty(this.lc.eUA())) {
                    setBackgroundColor(com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF.EW(this.lc.eUA()));
                } else {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.lc(this);
                this.Zd.setTag(2);
                break;
            case 6:
            case '\t':
                this.NP.setClipChildren(false);
                this.NP.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.NP.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.bTk(this);
                break;
            case 7:
            case 14:
                this.Zd.setTag(2);
                break;
            case '\b':
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.Zd(this, this.seu, this.AJB);
                break;
            case '\n':
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.lc(this);
                this.Zd.setTag(2);
                break;
            case 11:
            case 19:
                if (this.bTk.equals("24") && com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    this.NP.setClipChildren(false);
                    this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.bTk(this);
                    break;
                } else {
                    this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.oA(this, this.seu);
                    break;
                }
            case '\f':
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.NP(this, this);
                break;
            case '\r':
                View view = this.Zd;
                if (view != null && (view instanceof com.bytedance.sdk.component.adexpress.bTk.du) && ((com.bytedance.sdk.component.adexpress.bTk.du) view).getShakeLayout() != null) {
                    ((com.bytedance.sdk.component.adexpress.bTk.du) this.Zd).getShakeLayout().setTag(2);
                }
                this.Zd.setTag(2);
                break;
            case 15:
                View view2 = this.Zd;
                if (view2 != null && (view2 instanceof PVN) && ((PVN) view2).getWriggleLayout() != null) {
                    ((PVN) this.Zd).getWriggleLayout().setTag(2);
                }
                this.Zd.setTag(2);
                break;
            case 16:
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.EW(this, this.seu, viewGroup);
                break;
            case 17:
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.dZO(this, this.AJB);
                    break;
                } else {
                    this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.oIF(this, this.seu, viewGroup);
                    break;
                }
            case 18:
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.bTk(this);
                    break;
                }
                break;
            case 20:
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.dZO(this, this.AJB);
                    break;
                }
                break;
            case 21:
                View view3 = this.Zd;
                if (view3 != null && (view3 instanceof com.bytedance.sdk.component.adexpress.bTk.bTk) && ((com.bytedance.sdk.component.adexpress.bTk.bTk) view3).getShakeView() != null) {
                    ((com.bytedance.sdk.component.adexpress.bTk.bTk) this.Zd).getShakeView().setTag(2);
                }
                this.dZO = new com.bytedance.sdk.component.adexpress.dynamic.lc.EW.oA(this, this.seu);
                break;
        }
        View.OnTouchListener onTouchListener = this.dZO;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (dZO()) {
            this.Zd.setTag(2);
            setOnClickListener((View.OnClickListener) this.NP.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.dZO
    public void EW() {
        if (TextUtils.equals(this.bTk, "6")) {
            com.bytedance.sdk.component.adexpress.bTk.UtC utC = this.oIF;
            if (utC != null) {
                utC.lc();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.lc.seu.2
                    @Override // java.lang.Runnable
                    public void run() {
                        seu.this.seu();
                    }
                }, 300L);
            }
        } else if (TextUtils.equals(this.bTk, "20")) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.lc.seu.3
                @Override // java.lang.Runnable
                public void run() {
                    seu.this.seu();
                }
            }, 400L);
        } else {
            seu();
        }
    }
}
