package o;

import com.snaptube.extractor.pluginlib.utils.MediaUtil;
/* loaded from: classes3.dex */
public abstract /* synthetic */ class mc3 {
    public static int a(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 1;
        }
        return 0;
    }

    public static int b(String str) {
        String C = di2.C(str);
        if (MediaUtil.d(C)) {
            return 2;
        }
        if (MediaUtil.n(C)) {
            return 3;
        }
        if (MediaUtil.e(C)) {
            return 1;
        }
        return 0;
    }
}
