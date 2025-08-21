package com.bytedance.adsdk.ugeno.yoga;
/* loaded from: classes.dex */
public class Wd extends YogaNodeJNIBase {
    public void finalize() throws Throwable {
        try {
            ypP();
        } finally {
            super.finalize();
        }
    }

    public void ypP() {
        long j = this.EW;
        if (j != 0) {
            this.EW = 0L;
            YogaNative.jni_YGNodeDeallocateJNI(j);
        }
    }
}
