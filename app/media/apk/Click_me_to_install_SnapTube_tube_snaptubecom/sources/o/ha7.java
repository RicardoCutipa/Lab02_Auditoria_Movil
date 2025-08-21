package o;

import com.snaptube.player_guide.PlayerGuideAdPos;
import java.util.ArrayList;
/* loaded from: classes3.dex */
public class ha7 implements gb3 {
    public ArrayList a = new ArrayList();

    /* loaded from: classes3.dex */
    public static class a {
        public static final ha7 a = new ha7();
    }

    public static ha7 c() {
        return a.a;
    }

    @Override // o.gb3
    public PlayerGuideAdPos a() {
        return null;
    }

    public void b(PlayerGuideAdPos playerGuideAdPos) {
        this.a.add(playerGuideAdPos);
    }

    public ArrayList d() {
        return this.a;
    }

    public void e() {
        this.a.clear();
    }
}
