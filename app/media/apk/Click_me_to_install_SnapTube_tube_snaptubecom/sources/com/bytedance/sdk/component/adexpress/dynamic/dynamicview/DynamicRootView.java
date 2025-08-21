package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.Zd, com.bytedance.sdk.component.adexpress.theme.EW {
    private String bgColor;
    private Map<Integer, String> bgMaterialCenterCalcColor;
    private oA dynamicBaseWidget;
    private int logoUnionHeight;
    private Context mContext;
    private com.bytedance.sdk.component.adexpress.dynamic.bTk.EW mDynamicClickListener;
    boolean mIsMute;
    private ThemeStatusBroadcastReceiver mReceiver;
    private com.bytedance.sdk.component.adexpress.NP.YB mRenderListener;
    private com.bytedance.sdk.component.adexpress.NP.dms mRenderRequest;
    private ViewGroup mTimeOut;
    private com.bytedance.sdk.component.adexpress.dynamic.NP muteListener;
    protected final com.bytedance.sdk.component.adexpress.NP.Wd renderResult;
    private int scoreCountWithIcon;
    private List<com.bytedance.sdk.component.adexpress.dynamic.lc> timeOutListener;
    private int timedown;
    private com.bytedance.sdk.component.adexpress.dynamic.oA videoListener;
    public View videoView;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.NP.dms dmsVar, com.bytedance.sdk.component.adexpress.dynamic.bTk.EW ew) {
        super(context);
        this.mTimeOut = null;
        this.timedown = 0;
        this.timeOutListener = new ArrayList();
        this.logoUnionHeight = 0;
        this.scoreCountWithIcon = 0;
        this.mContext = context;
        com.bytedance.sdk.component.adexpress.NP.Wd wd = new com.bytedance.sdk.component.adexpress.NP.Wd();
        this.renderResult = wd;
        wd.EW(2);
        this.mDynamicClickListener = ew;
        ew.EW(this);
        this.mReceiver = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.EW(this);
        this.mIsMute = z;
        this.mRenderRequest = dmsVar;
    }

    private void checkCanOpenLandingPage(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk oA;
        com.bytedance.sdk.component.adexpress.dynamic.Zd.oA AJB = dzo.AJB();
        if (AJB == null || (oA = AJB.oA()) == null) {
            return;
        }
        this.renderResult.NP(oA.yf());
    }

    private boolean checkSizeValid() {
        oA oAVar = this.dynamicBaseWidget;
        if (oAVar.oA > 0.0f && oAVar.bTk > 0.0f) {
            return true;
        }
        return false;
    }

    private void setClipChildren(ViewGroup viewGroup, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        ViewGroup viewGroup2;
        if (viewGroup != null && (viewGroup2 = (ViewGroup) viewGroup.getParent()) != null && dzo.fH()) {
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            if (viewGroup3 != null) {
                viewGroup3.setClipChildren(false);
                viewGroup3.setClipToPadding(false);
            }
        }
    }

    public void beginHideFromVisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 4);
    }

    public void beginShowFromInvisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 0);
    }

    public void callBackRenderFail(int i, String str) {
        this.renderResult.EW(false);
        this.renderResult.NP(i);
        this.renderResult.EW(str);
        this.mRenderListener.EW(this.renderResult);
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.bgMaterialCenterCalcColor;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.bTk.EW getDynamicClickListener() {
        return this.mDynamicClickListener;
    }

    public int getLogoUnionHeight() {
        return this.logoUnionHeight;
    }

    public com.bytedance.sdk.component.adexpress.NP.YB getRenderListener() {
        return this.mRenderListener;
    }

    public com.bytedance.sdk.component.adexpress.NP.dms getRenderRequest() {
        return this.mRenderRequest;
    }

    public int getScoreCountWithIcon() {
        return this.scoreCountWithIcon;
    }

    public ViewGroup getTimeOut() {
        return this.mTimeOut;
    }

    public List<com.bytedance.sdk.component.adexpress.dynamic.lc> getTimeOutListener() {
        return this.timeOutListener;
    }

    public int getTimedown() {
        return this.timedown;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.EW
    public void onThemeChanged(int i) {
        oA oAVar = this.dynamicBaseWidget;
        if (oAVar == null) {
            return;
        }
        oAVar.EW(i);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void onvideoComplate() {
        try {
            this.videoListener.EW();
        } catch (Exception unused) {
        }
    }

    public void render(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo, int i) {
        this.dynamicBaseWidget = renderDynamicView(dzo, this, i);
        this.renderResult.EW(true);
        this.renderResult.EW(this.dynamicBaseWidget.oA);
        this.renderResult.NP(this.dynamicBaseWidget.bTk);
        this.renderResult.EW(this.videoView);
        this.mRenderListener.EW(this.renderResult);
    }

    public oA renderDynamicView(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo, ViewGroup viewGroup, int i) {
        int i2;
        if (dzo == null) {
            return null;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> YB = dzo.YB();
        oA EW = com.bytedance.sdk.component.adexpress.dynamic.EW.NP.EW(this.mContext, this, dzo);
        if (EW instanceof DF) {
            if (i == 3) {
                i2 = 128;
            } else {
                i2 = 118;
            }
            callBackRenderFail(i2, "unknow widget");
            return null;
        }
        checkCanOpenLandingPage(dzo);
        EW.lc();
        if (viewGroup != null) {
            viewGroup.addView(EW);
            setClipChildren(viewGroup, dzo);
        }
        if (YB == null || YB.size() <= 0) {
            return null;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2 : YB) {
            renderDynamicView(dzo2, EW, i);
        }
        return EW;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.bgMaterialCenterCalcColor = map;
    }

    public void setDislikeView(View view) {
        this.mDynamicClickListener.NP(view);
    }

    public void setLogoUnionHeight(int i) {
        this.logoUnionHeight = i;
    }

    public void setMuteListener(com.bytedance.sdk.component.adexpress.dynamic.NP np) {
        this.muteListener = np;
    }

    public void setRenderListener(com.bytedance.sdk.component.adexpress.NP.YB yb) {
        this.mRenderListener = yb;
        this.mDynamicClickListener.EW(yb);
    }

    public void setScoreCountWithIcon(int i) {
        this.scoreCountWithIcon = i;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setSoundMute(boolean z) {
        com.bytedance.sdk.component.adexpress.dynamic.NP np = this.muteListener;
        if (np != null) {
            np.setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        for (int i3 = 0; i3 < this.timeOutListener.size(); i3++) {
            if (this.timeOutListener.get(i3) != null) {
                com.bytedance.sdk.component.adexpress.dynamic.lc lcVar = this.timeOutListener.get(i3);
                boolean z2 = true;
                if (i != 1) {
                    z2 = false;
                }
                lcVar.EW(charSequence, z2, i2, z);
            }
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.mTimeOut = viewGroup;
    }

    public void setTimeOutListener(com.bytedance.sdk.component.adexpress.dynamic.lc lcVar) {
        this.timeOutListener.add(lcVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setTimeUpdate(int i) {
        this.videoListener.setTimeUpdate(i);
    }

    public void setTimedown(int i) {
        this.timedown = i;
    }

    public void setVideoListener(com.bytedance.sdk.component.adexpress.dynamic.oA oAVar) {
        this.videoListener = oAVar;
    }

    public void updateRenderInfoForVideo(double d, double d2, double d3, double d4, float f) {
        this.renderResult.lc(d);
        this.renderResult.Zd(d2);
        this.renderResult.oA(d3);
        this.renderResult.bTk(d4);
        this.renderResult.EW(f);
        this.renderResult.NP(f);
        this.renderResult.lc(f);
        this.renderResult.Zd(f);
    }

    public void beginShowFromInvisible(oA oAVar, int i) {
        if (oAVar == null) {
            return;
        }
        if (oAVar.getBeginInvisibleAndShow()) {
            oAVar.setVisibility(i);
            View view = oAVar.Jjt;
            if (view != null) {
                view.setVisibility(i);
            }
        }
        int childCount = oAVar.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (oAVar.getChildAt(i2) instanceof oA) {
                beginShowFromInvisible((oA) oAVar.getChildAt(i2), i);
            }
        }
    }
}
