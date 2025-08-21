package com.bytedance.sdk.openadsdk.lc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.core.oA.dZO {
    private Paint EW;
    private float NP;
    private int Zd;
    private boolean lc;

    public EW(Context context) {
        super(context);
        EW();
    }

    private void EW() {
        this.NP = jio.EW(getContext(), 8.0f);
        this.EW = new Paint();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        EW(getText().toString(), getWidth());
    }

    @Override // com.bytedance.sdk.openadsdk.core.oA.dZO, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Zd = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, this.Zd);
        } else {
            layoutParams.height = this.Zd;
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.oA.dZO, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        int i = this.Zd;
        if (i != 0 && layoutParams != null) {
            layoutParams.height = i;
        }
    }

    public void setMinTextSize(float f) {
        if (f <= 0.0f) {
            return;
        }
        this.NP = f;
    }

    private void EW(String str, int i) {
        if (!this.lc && i > 0) {
            float textSize = getTextSize();
            this.EW.set(getPaint());
            int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
            float EW = EW(textSize, str);
            while (EW > paddingLeft) {
                textSize -= 1.0f;
                this.EW.setTextSize(textSize);
                if (textSize <= this.NP) {
                    break;
                }
                EW = EW(textSize, str);
            }
            setTextSize(0, textSize);
            this.lc = true;
        }
    }

    private float EW(float f, String str) {
        this.EW.setTextSize(f);
        return this.EW.measureText(str);
    }
}
