package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.dms;
/* loaded from: classes.dex */
public class lc extends View implements EW<lc> {
    private EW<lc> EW;

    public lc(Context context) {
        this(context, null);
    }

    public lc EW(@NonNull UtC utC) {
        if (this.EW != null) {
            return this;
        }
        TopLayoutDislike2 load = new TopLayoutDislike2(getContext()).load(utC);
        this.EW = load;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            EW(load, (ViewGroup) parent);
        }
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void clickSkip() {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.clickSkip();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void clickSound() {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.clickSound();
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public View getCloseButton() {
        EW<lc> ew = this.EW;
        if (ew != null) {
            return ew.getCloseButton();
        }
        return null;
    }

    public View getITopLayout() {
        EW<lc> ew = this.EW;
        if (!(ew instanceof View)) {
            return null;
        }
        return (View) ew;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setListener(NP np) {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.setListener(np);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setShowDislike(boolean z) {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.setShowDislike(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setShowSkip(boolean z) {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.setShowSkip(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setShowSound(boolean z) {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.setShowSound(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setSkipEnable(boolean z) {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.setSkipEnable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setSkipInvisiable() {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.setSkipInvisiable();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setSkipText(CharSequence charSequence) {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.setSkipText(charSequence);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setSoundMute(boolean z) {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.setTime(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void showCloseButton() {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.showCloseButton();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void showCountDownText() {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.showCountDownText();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.EW
    public void showSkipButton() {
        EW<lc> ew = this.EW;
        if (ew != null) {
            ew.showSkipButton();
        }
    }

    public lc(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public lc(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void EW(View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
        if (view != null) {
            view.setId(dms.ztV);
        }
    }
}
