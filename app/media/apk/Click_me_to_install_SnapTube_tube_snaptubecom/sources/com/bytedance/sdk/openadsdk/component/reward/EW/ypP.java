package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class ypP {
    protected int EW;
    private final com.bytedance.sdk.openadsdk.component.reward.EW.EW NP;
    private EW Zd;
    private boolean lc = true;

    /* loaded from: classes.dex */
    public static abstract class EW implements View.OnLayoutChangeListener {
        private int EW;
        private int NP;

        private EW() {
        }

        public abstract void EW(int i, int i2);

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 != this.EW || i10 != this.NP) {
                this.EW = i9;
                this.NP = i10;
                EW(i9, i10);
            }
        }
    }

    public ypP(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.EW = 0;
        this.NP = ew;
        lc();
        if (ew.EW == 2) {
            return;
        }
        try {
            this.EW = jio.Zd(ew.uZU, jio.EW());
            if (!ew.uZU.getWindow().hasFeature(1)) {
                ew.uZU.requestWindowFeature(1);
            }
            ew.uZU.getWindow().addFlags(16777344);
            if (ew.eZ == 2 || !jio.lc(ew.uZU)) {
                ew.uZU.getWindow().addFlags(1024);
            }
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void Zd() {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew.eZ == 2) {
            if (ew.ob) {
                EW(ew.uZU, 8);
                return;
            } else {
                EW(ew.uZU, 0);
                return;
            }
        }
        EW(ew.uZU, 1);
    }

    private float bTk() {
        return jio.Zd(this.NP.uZU, jio.seu(this.NP.uZU));
    }

    private void lc() {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        ew.FEW = ew.NP.sZ();
        if (26 == Build.VERSION.SDK_INT) {
            if (this.NP.uZU.getResources().getConfiguration().orientation == 1) {
                this.NP.eZ = 1;
                return;
            } else {
                this.NP.eZ = 2;
                return;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.NP;
        ew2.eZ = ew2.NP.Prr();
    }

    private float oA() {
        return jio.Zd(this.NP.uZU, jio.AJB(this.NP.uZU));
    }

    public void NP(rkJ rkj) {
        try {
            com.bytedance.sdk.openadsdk.activity.bTk btk = this.NP.chG;
            if (btk == null || btk.seu <= 0) {
                final boolean z = true;
                final boolean z2 = this.lc && com.bytedance.sdk.openadsdk.core.PS.Zd().WDI() == 1;
                if (!this.lc || !jio.lc(this.NP.uZU)) {
                    z = false;
                }
                if (z || z2) {
                    if (this.Zd == null) {
                        this.Zd = new EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.ypP.2
                            boolean EW;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super();
                            }

                            /* JADX WARN: Removed duplicated region for block: B:28:0x00e9 A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:8:0x006a, B:10:0x0088, B:12:0x0097, B:14:0x00ab, B:15:0x00af, B:26:0x00e3, B:28:0x00e9, B:29:0x00ee, B:31:0x00fc, B:16:0x00b2, B:18:0x00bc, B:20:0x00d0, B:22:0x00d4, B:23:0x00da, B:25:0x00de, B:33:0x0102, B:35:0x0106, B:7:0x0045), top: B:38:0x0000 }] */
                            /* JADX WARN: Removed duplicated region for block: B:31:0x00fc A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:8:0x006a, B:10:0x0088, B:12:0x0097, B:14:0x00ab, B:15:0x00af, B:26:0x00e3, B:28:0x00e9, B:29:0x00ee, B:31:0x00fc, B:16:0x00b2, B:18:0x00bc, B:20:0x00d0, B:22:0x00d4, B:23:0x00da, B:25:0x00de, B:33:0x0102, B:35:0x0106, B:7:0x0045), top: B:38:0x0000 }] */
                            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                            @Override // com.bytedance.sdk.openadsdk.component.reward.EW.ypP.EW
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public void EW(int r7, int r8) {
                                /*
                                    Method dump skipped, instructions count: 269
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.EW.ypP.AnonymousClass2.EW(int, int):void");
                            }
                        };
                    }
                    this.NP.uZU.getWindow().getDecorView().addOnLayoutChangeListener(this.Zd);
                }
                this.lc = false;
            }
        } catch (Exception unused) {
        }
    }

    public void EW(rkJ rkj) {
        if (rkj == null) {
            return;
        }
        rkj.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.ypP.1
            @Override // java.lang.Runnable
            public void run() {
                View findViewById;
                try {
                    View decorView = ypP.this.NP.uZU.getWindow().getDecorView();
                    if (decorView != null && (findViewById = decorView.findViewById(16908335)) != null) {
                        findViewById.setVisibility(8);
                    }
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    public void EW(boolean z) {
        float min;
        float max;
        int max2;
        int i;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 != 26) {
            if (i3 == 27) {
                try {
                    Zd();
                } catch (Throwable unused) {
                }
            } else {
                Zd();
            }
        }
        float oA = oA();
        float bTk = bTk();
        if (this.NP.eZ == 2) {
            min = Math.max(oA, bTk);
            max = Math.min(oA, bTk);
        } else {
            min = Math.min(oA, bTk);
            max = Math.max(oA, bTk);
        }
        Activity activity = this.NP.uZU;
        int Zd = jio.Zd(activity, jio.EW());
        if (this.NP.eZ != 2) {
            if (jio.lc(activity)) {
                max -= Zd;
            }
        } else if (jio.lc(activity)) {
            min -= Zd;
        }
        if (z) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
            ew.Jd = (int) min;
            ew.ltG = (int) max;
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.NP;
        int i4 = 20;
        if (ew2.eZ != 2) {
            float f = ew2.FEW;
            if (f != 0.0f && f != 100.0f) {
                i = (int) Math.max((max - (((min - 20.0f) - 20.0f) / f)) / 2.0f, 0.0f);
                i2 = i;
                max2 = 20;
            }
            i4 = 0;
            max2 = 0;
            i = 0;
            i2 = 0;
        } else {
            float f2 = ew2.FEW;
            if (f2 != 0.0f && f2 != 100.0f) {
                max2 = (int) Math.max((min - (((max - 20.0f) - 20.0f) * f2)) / 2.0f, 0.0f);
                i4 = max2;
                i = 20;
                i2 = 20;
            }
            i4 = 0;
            max2 = 0;
            i = 0;
            i2 = 0;
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.NP;
        float f3 = i4;
        float f4 = max2;
        ew3.Jd = (int) ((min - f3) - f4);
        float f5 = i;
        float f6 = i2;
        ew3.ltG = (int) ((max - f5) - f6);
        com.bytedance.sdk.openadsdk.activity.bTk btk = ew3.chG;
        if (btk == null || btk.seu <= 0) {
            activity.getWindow().getDecorView().setPadding(jio.lc(activity, f3), jio.lc(activity, f5), jio.lc(activity, f4), jio.lc(activity, f6));
        }
    }

    private float[] NP(int i) {
        float bTk = bTk();
        float oA = oA();
        int i2 = this.NP.eZ;
        if ((i2 == 1) != (bTk > oA)) {
            float f = bTk + oA;
            oA = f - oA;
            bTk = f - oA;
        }
        if (i2 == 1) {
            bTk -= i;
        } else {
            oA -= i;
        }
        return new float[]{oA, bTk};
    }

    public void NP() {
        if (this.Zd != null) {
            this.NP.uZU.getWindow().getDecorView().removeOnLayoutChangeListener(this.Zd);
            this.Zd = null;
        }
    }

    public float[] EW(int i) {
        float[] fArr = new float[2];
        Activity activity = this.NP.uZU;
        View decorView = activity.getWindow().getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35 && this.NP.NP.sZ() == 100.0f) {
            fArr[0] = decorView.getWidth() - decorView.getPaddingLeft();
            fArr[1] = decorView.getHeight() - decorView.getPaddingTop();
        } else {
            fArr[0] = decorView.getWidth() - (decorView.getPaddingLeft() * 2);
            fArr[1] = decorView.getHeight() - (decorView.getPaddingTop() * 2);
        }
        fArr[0] = jio.Zd(activity, fArr[0]);
        float Zd = jio.Zd(activity, fArr[1]);
        fArr[1] = Zd;
        if (fArr[0] < 10.0f || Zd < 10.0f) {
            fArr = NP(this.EW);
        }
        if (i2 != 26 && i2 != 27 && activity.getResources() != null && activity.getResources().getConfiguration() != null) {
            if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i) {
                if (i == 2) {
                    float f = fArr[0];
                    float f2 = fArr[1];
                    if (f < f2) {
                        fArr[1] = f;
                        fArr[0] = f2;
                    }
                } else {
                    float f3 = fArr[0];
                    float f4 = fArr[1];
                    if (f3 > f4) {
                        fArr[1] = f3;
                        fArr[0] = f4;
                    }
                }
            }
        }
        return fArr;
    }

    public void EW() {
        jio.EW(this.NP.uZU);
        this.NP.uZU.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.ypP.3
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (ypP.this.NP.uZU.isFinishing()) {
                            return;
                        }
                        ypP.this.NP.uZU.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.ypP.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                jio.EW(ypP.this.NP.uZU);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFSM", e.getMessage());
                    }
                }
            }
        });
    }

    private static void EW(Activity activity, int i) {
        if (activity.getRequestedOrientation() == i) {
            return;
        }
        activity.setRequestedOrientation(i);
    }
}
