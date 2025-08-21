package o;

import com.snaptube.ads.mraid.SnapAdConstants;
/* loaded from: classes.dex */
public class nr6 {
    public float a;
    public float b;

    public nr6(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public boolean a(float f, float f2) {
        if (this.a == f && this.b == f2) {
            return true;
        }
        return false;
    }

    public float b() {
        return this.a;
    }

    public float c() {
        return this.b;
    }

    public void d(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public String toString() {
        return b() + SnapAdConstants.KEY_X + c();
    }

    public nr6() {
        this(1.0f, 1.0f);
    }
}
