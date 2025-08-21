package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.oA.Zd;
import com.bytedance.sdk.openadsdk.core.oA.oA;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.core.widget.oIF;
import com.bytedance.sdk.openadsdk.utils.dZO;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class TopLayoutDislike2 extends oA implements EW<TopLayoutDislike2> {
    private boolean hasCutDown;
    private boolean hasShowClose;
    private boolean isVast;
    private Zd mCloseBtn;
    private View mImgDislike;
    private ImageView mImgSound;
    private boolean mIsSoundMute;
    private CharSequence mProgressStr;
    private ImageView mSkipIV;
    private TextView mTextViewCountDown;
    private NP mTopListener;
    private boolean shouldShowSkipTime;
    private int skipTime;
    private int videoDuration;

    public TopLayoutDislike2(@NonNull Context context) {
        this(context, null);
    }

    private ImageView getCommonRingBGImageView() {
        Zd zd = new Zd(getContext());
        int lc = jio.lc(getContext(), 5.0f);
        zd.setPadding(lc, lc, lc, lc);
        zd.setScaleType(ImageView.ScaleType.CENTER);
        zd.setBackground(com.bytedance.sdk.openadsdk.core.widget.Zd.EW());
        return zd;
    }

    private void initListener() {
        View view = this.mImgDislike;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.lc(view2);
                    }
                }
            });
        }
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Drawable EW;
                    TopLayoutDislike2 topLayoutDislike2 = TopLayoutDislike2.this;
                    topLayoutDislike2.mIsSoundMute = !topLayoutDislike2.mIsSoundMute;
                    if (TopLayoutDislike2.this.mSkipIV != null) {
                        if (TopLayoutDislike2.this.mIsSoundMute) {
                            EW = du.lc(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute");
                        } else {
                            EW = du.lc(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute");
                        }
                    } else if (TopLayoutDislike2.this.mIsSoundMute) {
                        EW = dZO.EW(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper");
                    } else {
                        EW = dZO.EW(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper");
                    }
                    TopLayoutDislike2.this.mImgSound.setImageDrawable(EW);
                    if (TopLayoutDislike2.this.mImgSound.getDrawable() != null) {
                        TopLayoutDislike2.this.mImgSound.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.NP(view2);
                    }
                }
            });
        }
        ImageView imageView2 = this.mSkipIV;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.EW(view2);
                    }
                }
            });
        } else {
            TextView textView = this.mTextViewCountDown;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TopLayoutDislike2.this.mTopListener != null) {
                            TopLayoutDislike2.this.mTopListener.EW(view2);
                        }
                    }
                });
            }
        }
        Zd zd = this.mCloseBtn;
        if (zd != null) {
            zd.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.Zd(view2);
                    }
                }
            });
        }
    }

    private void initView() {
        int lc = jio.lc(getContext(), 16.0f);
        int lc2 = jio.lc(getContext(), 20.0f);
        int lc3 = jio.lc(getContext(), 28.0f);
        this.mImgSound = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(lc3, lc3);
        layoutParams.leftMargin = lc;
        layoutParams.topMargin = lc2;
        this.mImgSound.setLayoutParams(layoutParams);
        ImageView commonRingBGImageView = getCommonRingBGImageView();
        this.mImgDislike = commonRingBGImageView;
        commonRingBGImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(lc3, lc3);
        layoutParams2.topMargin = lc2;
        layoutParams2.leftMargin = lc;
        this.mImgDislike.setLayoutParams(layoutParams2);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams(layoutParams3);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(getContext());
        this.mTextViewCountDown = dzo;
        dzo.setBackground(com.bytedance.sdk.openadsdk.core.widget.Zd.NP());
        this.mTextViewCountDown.setId(520093714);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, jio.lc(getContext(), 28.0f));
        layoutParams4.topMargin = jio.lc(getContext(), 20.0f);
        int lc4 = jio.lc(getContext(), 16.0f);
        layoutParams2.rightMargin = lc4;
        layoutParams4.rightMargin = lc4;
        int lc5 = jio.lc(getContext(), 12.0f);
        jio.lc(getContext(), 5.0f);
        this.mTextViewCountDown.setPadding(lc5, 0, lc5, 0);
        this.mTextViewCountDown.setLayoutParams(layoutParams4);
        this.mTextViewCountDown.setGravity(17);
        this.mTextViewCountDown.setTextColor(-1);
        this.mTextViewCountDown.setTextSize(14.0f);
        this.mTextViewCountDown.setVisibility(8);
        this.mSkipIV = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(lc3, lc3);
        layoutParams5.topMargin = lc2;
        layoutParams5.rightMargin = lc;
        this.mSkipIV.setLayoutParams(layoutParams5);
        this.mSkipIV.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Zd NP = oIF.NP(getContext());
        this.mCloseBtn = NP;
        NP.setId(520093708);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 8388661;
        layoutParams6.topMargin = jio.lc(getContext(), 20.0f);
        layoutParams6.rightMargin = jio.lc(getContext(), 24.0f);
        this.mCloseBtn.setLayoutParams(layoutParams6);
        this.mCloseBtn.setContentDescription(du.EW(getContext(), "tt_ad_close_text"));
        this.mCloseBtn.setVisibility(8);
        addView(this.mImgSound);
        addView(this.mImgDislike);
        addView(view);
        addView(this.mTextViewCountDown);
        addView(this.mSkipIV);
        addView(this.mCloseBtn);
    }

    private void updateTime(boolean z) {
        if (this.hasShowClose) {
            return;
        }
        if (this.shouldShowSkipTime) {
            this.mSkipIV.setVisibility(8);
            this.mTextViewCountDown.setVisibility(0);
        } else if (z) {
            this.mTextViewCountDown.setVisibility(0);
            this.mSkipIV.setVisibility(8);
        } else {
            this.mTextViewCountDown.setVisibility(8);
            this.mSkipIV.setVisibility(0);
        }
    }

    public void clickDislike() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void clickSkip() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.performClick();
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void clickSound() {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public View getCloseButton() {
        return this.mCloseBtn;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setListener(NP np) {
        this.mTopListener = np;
    }

    public void setShouldShowSkipTime(boolean z) {
        this.shouldShowSkipTime = z;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setShowDislike(boolean z) {
        int i;
        View view = this.mImgDislike;
        if (view != null && !this.isVast) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setShowSkip(boolean z) {
        int i;
        TextView textView = this.mTextViewCountDown;
        if (textView == null) {
            return;
        }
        if (!z) {
            textView.setText("");
        }
        if (this.mSkipIV.getVisibility() == 4) {
            return;
        }
        this.hasShowClose = !z;
        ImageView imageView = this.mSkipIV;
        int i2 = 8;
        if (z && this.hasCutDown) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        boolean z2 = z & (!TextUtils.isEmpty(this.mTextViewCountDown.getText()));
        TextView textView2 = this.mTextViewCountDown;
        if (z2) {
            i2 = 0;
        }
        textView2.setVisibility(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setShowSound(boolean z) {
        int i;
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setSkipEnable(boolean z) {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setEnabled(z);
            this.mSkipIV.setClickable(z);
            return;
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.setEnabled(z);
            this.mTextViewCountDown.setClickable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setSkipInvisiable() {
        this.mTextViewCountDown.setWidth(20);
        this.mTextViewCountDown.setVisibility(4);
        this.mSkipIV.setVisibility(4);
        this.hasShowClose = true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setSkipText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.mTextViewCountDown.setText(charSequence);
        if (this.mTextViewCountDown.getVisibility() != 0) {
            this.mTextViewCountDown.setVisibility(0);
        }
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setSoundMute(boolean z) {
        Drawable EW;
        this.mIsSoundMute = z;
        if (this.mSkipIV != null) {
            if (z) {
                EW = du.lc(getContext(), "tt_reward_full_mute");
            } else {
                EW = du.lc(getContext(), "tt_reward_full_unmute");
            }
        } else if (z) {
            EW = dZO.EW(getContext(), "tt_mute_wrapper");
        } else {
            EW = dZO.EW(getContext(), "tt_unmute_wrapper");
        }
        this.mImgSound.setImageDrawable(EW);
        if (this.mImgSound.getDrawable() != null) {
            this.mImgSound.getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    @SuppressLint({"SetTextI18n"})
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        int parseInt;
        if (!TextUtils.isEmpty(charSequence)) {
            this.mProgressStr = charSequence;
        }
        if (this.mSkipIV == null) {
            return;
        }
        this.hasCutDown = true;
        if (this.shouldShowSkipTime) {
            TextView textView = this.mTextViewCountDown;
            textView.setText(((Object) this.mProgressStr) + "s");
            updateTime(false);
            return;
        }
        String str = (String) this.mProgressStr;
        try {
            int i = this.skipTime;
            if (i == 0) {
                parseInt = Integer.parseInt(str);
            } else {
                parseInt = i - (this.videoDuration - Integer.parseInt(str));
            }
            if (parseInt > 0) {
                if (this.skipTime == 0) {
                    updateTime(false);
                    return;
                }
                TextView textView2 = this.mTextViewCountDown;
                textView2.setText(parseInt + "s");
                updateTime(true);
                return;
            }
            TextView textView3 = this.mTextViewCountDown;
            textView3.setText(((Object) this.mProgressStr) + "s");
            updateTime(false);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void showCloseButton() {
        setSkipInvisiable();
        this.mSkipIV.setVisibility(8);
        this.mCloseBtn.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void showCountDownText() {
        this.mTextViewCountDown.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void showSkipButton() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.mTextViewCountDown.setVisibility(8);
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutDislike2 load(@NonNull UtC utC) {
        initView();
        this.mImgDislike.setVisibility(0);
        ((ImageView) this.mImgDislike).setImageResource(du.Zd(PS.EW(), "tt_reward_full_feedback"));
        if (dms.YeO().Wd(String.valueOf(utC.KO())) && utC.Mw() != 5 && utC.Mw() != 6) {
            this.mSkipIV.setImageResource(du.Zd(PS.EW(), "tt_skip_btn"));
        } else {
            this.mSkipIV.setImageResource(du.Zd(PS.EW(), "tt_close_btn"));
        }
        if (this.mSkipIV.getDrawable() != null) {
            this.mSkipIV.getDrawable().setAutoMirrored(true);
        }
        this.mSkipIV.setVisibility(8);
        this.videoDuration = utC.kso() == null ? 0 : ((int) utC.kso().u()) * utC.kso().n();
        if (Mw.lc(utC) && utC.seu() != null) {
            this.videoDuration = (int) utC.seu().NP();
        } else if (Mw.Zd(utC) && utC.seu() != null) {
            this.videoDuration = (int) utC.seu().Zd();
        }
        if (this.videoDuration <= 0) {
            this.videoDuration = 10;
        }
        if (utC.Kps() == 8 && utC.DF() != null) {
            this.skipTime = PS.Zd().du(utC.DF().getCodeId());
        } else {
            this.skipTime = PS.Zd().AJB(utC.DF().getCodeId());
        }
        if (rHn.lc(utC)) {
            this.skipTime = PS.Zd().EW(String.valueOf(utC.KO()), utC.oO());
            this.videoDuration = utC.JWZ();
        }
        int i = this.skipTime;
        this.shouldShowSkipTime = i == -1 || i >= this.videoDuration;
        if (utC.ZdT()) {
            this.mImgDislike.setVisibility(8);
            this.isVast = true;
        }
        this.mTextViewCountDown.setVisibility(4);
        this.mTextViewCountDown.setText("");
        this.mTextViewCountDown.setEnabled(false);
        this.mTextViewCountDown.setClickable(false);
        initListener();
        return this;
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mProgressStr = "";
        setOrientation(0);
    }
}
