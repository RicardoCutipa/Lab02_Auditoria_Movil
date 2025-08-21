package com.bytedance.sdk.openadsdk.component.seu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.core.widget.Mw;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class Zd extends lc {
    private final com.bytedance.sdk.openadsdk.core.oA.dZO Jjt;
    private final com.bytedance.sdk.openadsdk.core.oA.Zd Mw;
    private final com.bytedance.sdk.openadsdk.core.oA.oA PS;
    private final Mw Wd;
    private final com.bytedance.sdk.openadsdk.core.oA.lc dms;

    /* loaded from: classes.dex */
    public static final class EW extends Drawable {
        private final boolean Zd;
        private static final int oA = Color.parseColor("#b0000000");
        private static final int bTk = Color.parseColor("#40000000");
        private final RectF EW = new RectF();
        private final Paint NP = new Paint();
        private final Path lc = new Path();

        public EW(Context context) {
            this.Zd = com.bytedance.sdk.component.adexpress.Zd.NP.EW(context);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.drawPath(this.lc, this.NP);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(@NonNull Rect rect) {
            float[] fArr;
            int i;
            int i2;
            super.onBoundsChange(rect);
            this.EW.set(rect);
            this.lc.reset();
            int height = rect.height() / 2;
            Path path = this.lc;
            RectF rectF = this.EW;
            if (this.Zd) {
                float f = height;
                fArr = new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
            } else {
                float f2 = height;
                fArr = new float[]{0.0f, 0.0f, f2, f2, f2, f2, 0.0f, 0.0f};
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            float f3 = rect.right;
            boolean z = this.Zd;
            if (z) {
                i = bTk;
            } else {
                i = oA;
            }
            if (z) {
                i2 = oA;
            } else {
                i2 = bTk;
            }
            this.NP.setShader(new LinearGradient(0.0f, 0.0f, f3, 0.0f, new int[]{i, i2}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    public Zd(Context context) {
        super(context);
        setId(520093753);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        int lc = jio.lc(context, 8.0f);
        int lc2 = jio.lc(context, 9.0f);
        int lc3 = jio.lc(context, 10.0f);
        int lc4 = jio.lc(context, 40.0f);
        com.bytedance.sdk.openadsdk.core.widget.lc lcVar = new com.bytedance.sdk.openadsdk.core.widget.lc(context);
        this.ypP = lcVar;
        lcVar.setPadding(lc2, 0, lc2, 0);
        this.ypP.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(jio.lc(context, 32.0f), jio.lc(context, 14.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, lc3, lc3);
        this.ypP.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar2 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        this.dms = lcVar2;
        lcVar2.setBackgroundColor(-1);
        lcVar2.setId(520093758);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, jio.lc(context, 107.0f));
        layoutParams2.addRule(12);
        lcVar2.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setOrientation(0);
        oAVar.setGravity(16);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        oAVar.setLayoutParams(layoutParams3);
        lcVar2.addView(oAVar);
        PS ps = new PS(context);
        this.bTk = ps;
        ps.setId(520093759);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(lc4, lc4);
        layoutParams4.rightMargin = lc;
        layoutParams4.setMarginEnd(lc);
        this.bTk.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.oIF = dzo;
        dzo.setId(520093761);
        this.oIF.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo2 = this.oIF;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dzo2.setEllipsize(truncateAt);
        this.oIF.setMaxLines(2);
        this.oIF.setTextColor(Color.parseColor("#161823"));
        this.oIF.setTextSize(30.0f);
        oAVar.addView(this.bTk);
        oAVar.addView(this.oIF);
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar3 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(2, lcVar2.getId());
        layoutParams5.addRule(10);
        lcVar3.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        this.EW = zd;
        zd.setId(520093754);
        this.EW.setScaleType(ImageView.ScaleType.CENTER_CROP);
        lcVar3.addView(this.EW, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar4 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        this.NP = lcVar4;
        lcVar4.setId(520093755);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 17;
        lcVar3.addView(this.NP, layoutParams6);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd2 = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        this.lc = zd2;
        zd2.setId(520093756);
        lcVar3.addView(this.lc, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo3 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.oA = dzo3;
        dzo3.setId(520093717);
        this.oA.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, Color.parseColor("#b3000000"), 24));
        this.oA.setEllipsize(truncateAt);
        this.oA.setGravity(17);
        this.oA.setSingleLine(true);
        this.oA.setText(du.EW(context, "tt_video_download_apk"));
        this.oA.setTextColor(-1);
        this.oA.setTextSize(1, 16.0f);
        this.oA.setTag("open_ad_click_button_tag");
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(jio.lc(context, 236.0f), jio.lc(context, 48.0f));
        layoutParams7.gravity = 81;
        layoutParams7.bottomMargin = jio.lc(context, 32.0f);
        lcVar3.addView(this.oA, layoutParams7);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        this.PS = oAVar2;
        oAVar2.setOrientation(0);
        oAVar2.setGravity(16);
        oAVar2.setBackground(new EW(context));
        oAVar2.setPadding(jio.lc(context, 16.0f), jio.lc(context, 8.0f), jio.lc(context, 16.0f), jio.lc(context, 8.0f));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(10);
        layoutParams8.topMargin = jio.lc(context, 90.0f);
        oAVar2.setLayoutParams(layoutParams8);
        PS ps2 = new PS(context);
        this.Mw = ps2;
        oAVar2.addView(ps2, new LinearLayout.LayoutParams(jio.lc(context, 36.0f), jio.lc(context, 36.0f)));
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar3 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.leftMargin = jio.lc(context, 8.0f);
        oAVar2.addView(oAVar3, layoutParams9);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo4 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.Jjt = dzo4;
        dzo4.setTextColor(-1);
        oAVar3.addView(dzo4, new LinearLayout.LayoutParams(-2, -2));
        Mw mw = new Mw(context, true);
        this.Wd = mw;
        oAVar3.addView(mw, new LinearLayout.LayoutParams(-2, -2));
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.Zd = pAGLogoView;
        pAGLogoView.setId(520093757);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-2, jio.lc(context, 14.0f));
        layoutParams10.gravity = 83;
        lcVar3.addView(this.Zd, layoutParams10);
        addView(lcVar3);
        addView(this.ypP);
        addView(lcVar2);
        addView(this.dZO);
        addView(oAVar2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.seu.lc
    public com.bytedance.sdk.openadsdk.core.oA.Zd getAdIconView() {
        return this.Mw;
    }

    @Override // com.bytedance.sdk.openadsdk.component.seu.lc
    public com.bytedance.sdk.openadsdk.core.oA.dZO getAdTitleTextView() {
        return this.Jjt;
    }

    @Override // com.bytedance.sdk.openadsdk.component.seu.lc
    public com.bytedance.sdk.openadsdk.core.oA.oA getOverlayLayout() {
        return this.PS;
    }

    @Override // com.bytedance.sdk.openadsdk.component.seu.lc
    public Mw getScoreBar() {
        return this.Wd;
    }

    @Override // com.bytedance.sdk.openadsdk.component.seu.lc
    public View getUserInfo() {
        return this.dms;
    }
}
