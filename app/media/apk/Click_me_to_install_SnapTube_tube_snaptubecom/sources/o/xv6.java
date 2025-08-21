package o;

import com.snaptube.premium.configs.Config;
/* loaded from: classes4.dex */
public class xv6 implements vf3 {
    public boolean b;
    public boolean a = false;
    public boolean c = false;

    public xv6() {
        this.b = false;
        this.b = Config.g4();
    }

    @Override // o.vf3
    public void a() {
        if (this.b) {
            this.c = true;
        }
    }

    @Override // o.vf3
    public boolean b() {
        if (!this.b || !this.c) {
            return true;
        }
        this.a = true;
        return false;
    }

    @Override // o.vf3
    public boolean c() {
        boolean z = this.a;
        this.a = false;
        this.c = false;
        return z;
    }
}
