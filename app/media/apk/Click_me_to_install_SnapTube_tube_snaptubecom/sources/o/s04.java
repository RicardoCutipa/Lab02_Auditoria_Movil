package o;
/* loaded from: classes4.dex */
public final class s04 implements Runnable {
    public final r04 a;
    public boolean b;
    public boolean c;

    public s04(r04 r04Var) {
        cr3.f(r04Var, "launchTracker");
        this.a = r04Var;
    }

    public final boolean a() {
        return this.c;
    }

    public final boolean b() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean b = this.a.b();
        k04.a("LauncherStartDetector message detect if activity created " + b);
        this.b = this.a.b() ^ true;
        this.c = this.a.a() ^ true;
    }
}
