package com.bytedance.sdk.openadsdk.component.seu;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.widget.Mw;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PS;
/* loaded from: classes.dex */
public abstract class lc extends com.bytedance.sdk.openadsdk.core.oA.oIF {
    com.bytedance.sdk.openadsdk.core.oA.dZO AJB;
    com.bytedance.sdk.openadsdk.core.oA.Zd EW;
    com.bytedance.sdk.openadsdk.core.oA.lc NP;
    com.bytedance.sdk.openadsdk.core.oA.dZO YB;
    PAGLogoView Zd;
    PS bTk;
    final oIF dZO;
    com.bytedance.sdk.openadsdk.core.oA.Zd lc;
    com.bytedance.sdk.openadsdk.core.oA.dZO oA;
    com.bytedance.sdk.openadsdk.core.oA.dZO oIF;
    PS seu;
    com.bytedance.sdk.openadsdk.core.widget.lc ypP;

    public lc(Context context) {
        super(context);
        this.dZO = new oIF(context);
    }

    public abstract com.bytedance.sdk.openadsdk.core.oA.Zd getAdIconView();

    public PAGLogoView getAdLogo() {
        return this.Zd;
    }

    public abstract com.bytedance.sdk.openadsdk.core.oA.dZO getAdTitleTextView();

    public com.bytedance.sdk.openadsdk.core.oA.Zd getBackImage() {
        return this.EW;
    }

    public com.bytedance.sdk.openadsdk.core.oA.dZO getClickButton() {
        return this.oA;
    }

    public com.bytedance.sdk.openadsdk.core.oA.dZO getContent() {
        return this.YB;
    }

    public com.bytedance.sdk.openadsdk.core.widget.lc getDspAdChoice() {
        return this.ypP;
    }

    public PS getHostAppIcon() {
        return this.bTk;
    }

    public com.bytedance.sdk.openadsdk.core.oA.dZO getHostAppName() {
        return this.oIF;
    }

    public PS getIconOnlyView() {
        return this.seu;
    }

    public com.bytedance.sdk.openadsdk.core.oA.Zd getImageView() {
        return this.lc;
    }

    public com.bytedance.sdk.openadsdk.core.oA.oA getOverlayLayout() {
        return null;
    }

    public abstract Mw getScoreBar();

    public com.bytedance.sdk.openadsdk.core.oA.dZO getTitle() {
        return this.AJB;
    }

    public View getTopDisLike() {
        oIF oif = this.dZO;
        if (oif != null) {
            return oif.getTopDislike();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.oA.Zd getTopSkip() {
        oIF oif = this.dZO;
        if (oif != null) {
            return oif.getTopSkip();
        }
        return null;
    }

    public abstract View getUserInfo();

    public com.bytedance.sdk.openadsdk.core.oA.lc getVideoContainer() {
        return this.NP;
    }
}
