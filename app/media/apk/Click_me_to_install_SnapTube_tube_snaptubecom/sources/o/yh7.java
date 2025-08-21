package o;

import com.snaptube.player_guide.PlayerGuideAdPos;
/* loaded from: classes3.dex */
public class yh7 implements Comparable {
    public int a;
    public PlayerGuideAdPos b;

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(yh7 yh7Var) {
        int i = this.a;
        int i2 = yh7Var.a;
        if (i == i2) {
            return 0;
        }
        if (i > i2) {
            return 1;
        }
        return -1;
    }
}
