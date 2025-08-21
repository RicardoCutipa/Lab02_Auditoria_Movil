package com.bytedance.adsdk.ugeno.EW.NP;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class NP extends EW {

    /* renamed from: com.bytedance.adsdk.ugeno.EW.NP.NP$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[com.bytedance.adsdk.ugeno.EW.Zd.values().length];
            EW = iArr;
            try {
                iArr[com.bytedance.adsdk.ugeno.EW.Zd.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[com.bytedance.adsdk.ugeno.EW.Zd.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EW[com.bytedance.adsdk.ugeno.EW.Zd.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                EW[com.bytedance.adsdk.ugeno.EW.Zd.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                EW[com.bytedance.adsdk.ugeno.EW.Zd.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                EW[com.bytedance.adsdk.ugeno.EW.Zd.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                EW[com.bytedance.adsdk.ugeno.EW.Zd.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                EW[com.bytedance.adsdk.ugeno.EW.Zd.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                EW[com.bytedance.adsdk.ugeno.EW.Zd.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public NP(Context context, com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, TreeMap<Float, String> treeMap) {
        super(context, lcVar, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public void EW(float f, String str) {
        float EW;
        if (!this.NP.startsWith(com.bytedance.adsdk.ugeno.EW.Zd.TRANSLATE.EW()) && this.Zd != com.bytedance.adsdk.ugeno.EW.Zd.BORDER_RADIUS) {
            EW = com.bytedance.adsdk.ugeno.oIF.lc.EW(str, 0.0f);
        } else {
            EW = dZO.EW(this.EW, com.bytedance.adsdk.ugeno.oIF.lc.EW(str, 0.0f));
        }
        this.oA.add(Keyframe.ofFloat(f, EW));
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public void NP() {
        float ypP;
        switch (AnonymousClass1.EW[this.Zd.ordinal()]) {
            case 1:
                ypP = this.oIF.ypP();
                break;
            case 2:
                ypP = this.oIF.dms();
                break;
            case 3:
                ypP = this.oIF.Wd();
                break;
            case 4:
                ypP = this.oIF.Jjt();
                break;
            case 5:
                ypP = this.oIF.Mw();
                break;
            case 6:
                ypP = this.oIF.PS();
                break;
            case 7:
                ypP = this.oIF.UtC();
                break;
            case 8:
                ypP = this.oIF.du();
                break;
            case 9:
                ypP = this.oIF.fg();
                break;
            default:
                ypP = 0.0f;
                break;
        }
        this.oA.add(Keyframe.ofFloat(0.0f, ypP));
    }

    @Override // com.bytedance.adsdk.ugeno.EW.NP.EW
    public TypeEvaluator bTk() {
        return new FloatEvaluator();
    }
}
