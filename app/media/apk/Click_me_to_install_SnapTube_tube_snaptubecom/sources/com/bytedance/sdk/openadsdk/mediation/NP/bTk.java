package com.bytedance.sdk.openadsdk.mediation.NP;
@Deprecated
/* loaded from: classes.dex */
public class bTk {
    private final boolean EW;
    private final boolean NP;
    private float lc;

    /* loaded from: classes.dex */
    public static final class EW {
        @Deprecated
        private boolean EW = true;
        @Deprecated
        private float NP;
        @Deprecated
        private boolean lc;

        @Deprecated
        public EW EW(float f) {
            if (f > 1.0f) {
                f = 1.0f;
            } else if (f < 0.0f) {
                f = 0.0f;
            }
            this.NP = f;
            return this;
        }

        @Deprecated
        public final EW NP(boolean z) {
            this.lc = z;
            return this;
        }

        @Deprecated
        public final EW EW(boolean z) {
            this.EW = z;
            return this;
        }

        public final bTk EW() {
            return new bTk(this);
        }
    }

    public boolean EW() {
        return this.NP;
    }

    public boolean NP() {
        return this.EW;
    }

    public float lc() {
        return this.lc;
    }

    private bTk(EW ew) {
        this.EW = ew.EW;
        this.lc = ew.NP;
        this.NP = ew.lc;
    }
}
