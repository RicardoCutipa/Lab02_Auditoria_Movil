package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.core.EW;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class oIF {
    Paint EW;
    private EW NP;
    private View Zd;
    private int bTk;
    private AnimatorSet lc = new AnimatorSet();
    private int oA;
    private String oIF;

    public oIF(View view, EW ew) {
        this.Zd = view;
        this.NP = ew;
        Paint paint = new Paint();
        this.EW = paint;
        paint.setAntiAlias(true);
    }

    public void NP() {
        AnimatorSet animatorSet = this.lc;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void EW() {
        ArrayList arrayList = new ArrayList();
        List<EW.C0092EW> lc = this.NP.lc();
        if (lc == null || lc.size() <= 0) {
            return;
        }
        for (EW.C0092EW c0092ew : lc) {
            if (c0092ew != null) {
                ObjectAnimator objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(c0092ew.EW());
                if (TextUtils.equals(c0092ew.oA(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(c0092ew.oA(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(c0092ew.oA());
                }
                objectAnimator.setStartDelay(c0092ew.Zd());
                objectAnimator.setTarget(this.Zd);
                if (TextUtils.equals(c0092ew.oA(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    objectAnimator.setIntValues((int) c0092ew.bTk(), (int) c0092ew.oIF());
                    Log.d("UGenAnimation", "playAnimation: from = " + c0092ew.bTk() + "; to=" + c0092ew.oIF());
                } else {
                    objectAnimator.setFloatValues(c0092ew.bTk(), c0092ew.oIF());
                }
                int NP = (int) this.NP.NP();
                if (NP != 0) {
                    objectAnimator.setRepeatCount(NP);
                } else {
                    objectAnimator.setRepeatCount((int) c0092ew.NP());
                }
                if (TextUtils.equals(c0092ew.oA(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String bTk = this.NP.bTk();
                if (TextUtils.isEmpty(bTk)) {
                    bTk = c0092ew.lc();
                }
                if (TextUtils.equals(bTk, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (c0092ew.dZO() != null && c0092ew.dZO().length > 0) {
                    objectAnimator.setFloatValues(c0092ew.dZO());
                }
                if (TextUtils.equals(c0092ew.oA(), "rotationX")) {
                    this.Zd.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.oIF.1
                        @Override // java.lang.Runnable
                        public void run() {
                            oIF.this.Zd.setPivotX(oIF.this.Zd.getWidth() / 2.0f);
                            oIF.this.Zd.setPivotY(oIF.this.Zd.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(c0092ew.oA(), "ripple")) {
                    this.oIF = c0092ew.AJB();
                }
                String seu = c0092ew.seu();
                seu.hashCode();
                char c = 65535;
                switch (seu.hashCode()) {
                    case -1354466595:
                        if (seu.equals("accelerate")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1263948740:
                        if (seu.equals("decelerate")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1102672091:
                        if (seu.equals("linear")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 475910905:
                        if (seu.equals("accelerateDecelerate")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1312628413:
                        if (seu.equals("standard")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case 1:
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case 2:
                    case 4:
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case 3:
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.NP.Zd() != 0) {
            this.lc.setDuration(this.NP.Zd());
        }
        this.lc.setStartDelay(this.NP.oA());
        if (TextUtils.equals(this.NP.EW(), "sequentially")) {
            this.lc.playSequentially(arrayList);
        } else {
            this.lc.playTogether(arrayList);
        }
        this.lc.start();
    }

    public void EW(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.oIF)) {
                return;
            }
            this.EW.setColor(com.bytedance.adsdk.ugeno.oIF.EW.EW(this.oIF));
            this.EW.setAlpha(90);
            ((ViewGroup) this.Zd.getParent()).setClipChildren(true);
            int i = this.oA;
            int i2 = this.bTk;
            canvas.drawCircle(i, i2, Math.min(i, i2) * 2 * iAnimation.getRipple(), this.EW);
        } catch (Throwable th) {
            Log.d("UGenAnimation", "ripple animation error " + th.getMessage());
        }
    }

    public void EW(int i, int i2) {
        this.oA = i / 2;
        this.bTk = i2 / 2;
    }
}
