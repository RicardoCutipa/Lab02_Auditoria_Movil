package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class oIF extends com.bytedance.sdk.openadsdk.core.oA.Zd {
    private float EW;
    private int NP;

    public oIF(Context context) {
        super(context);
        this.EW = 2.25f;
        this.NP = 12;
        EW();
    }

    private void EW() {
        setBackground(Zd.EW());
        setImageResource(com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_close_btn"));
        int lc = jio.lc(getContext(), this.EW);
        setPadding(lc, lc, lc, lc);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    public static com.bytedance.sdk.openadsdk.core.oA.Zd NP(Context context) {
        return new oIF(context, 28, 5.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.oA.Zd, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int lc = jio.lc(getContext(), this.NP);
            layoutParams.width = lc;
            layoutParams.height = lc;
        }
        super.setLayoutParams(layoutParams);
    }

    public oIF(Context context, int i, float f) {
        super(context);
        this.EW = f;
        this.NP = i;
        EW();
    }

    public static com.bytedance.sdk.openadsdk.core.oA.Zd EW(Context context) {
        return new oIF(context);
    }
}
