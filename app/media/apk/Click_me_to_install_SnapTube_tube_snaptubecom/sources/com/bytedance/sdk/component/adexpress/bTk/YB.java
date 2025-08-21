package com.bytedance.sdk.component.adexpress.bTk;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class YB extends FrameLayout {
    private final TextView EW;
    private final ImageView NP;
    private final RotateAnimation Zd;
    private final ypP lc;

    public YB(@NonNull Context context) {
        super(context);
        addView(com.bytedance.sdk.component.adexpress.lc.EW.Zd(context));
        this.EW = (TextView) findViewById(2097610742);
        this.NP = (ImageView) findViewById(2097610745);
        this.lc = (ypP) findViewById(2097610744);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.Zd = rotateAnimation;
        rotateAnimation.setDuration(300L);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable getHaloAnimation() {
        return new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.YB.1
            @Override // java.lang.Runnable
            public void run() {
                YB.this.NP.startAnimation(YB.this.Zd);
                YB.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.YB.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        YB.this.lc.EW(4);
                    }
                }, 100L);
                YB.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.YB.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        YB.this.lc.EW(4);
                    }
                }, 300L);
                YB yb = YB.this;
                yb.postDelayed(yb.getHaloAnimation(), 1200L);
            }
        };
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "Slide or click to jump to the details page or third-party application";
        }
        TextView textView = this.EW;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void EW() {
        postDelayed(getHaloAnimation(), 300L);
    }

    public void NP() {
        this.Zd.cancel();
    }
}
