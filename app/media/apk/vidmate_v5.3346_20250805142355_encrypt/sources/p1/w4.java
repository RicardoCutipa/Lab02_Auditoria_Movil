package p1;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class w4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f4039a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f4040b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q4 f4041c;

    public w4(q4 q4Var, String str, String str2, String str3, long j6) {
        this.f4041c = q4Var;
        this.f4039a = str;
        this.f4040b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f4039a == null) {
            y5 q6 = this.f4041c.f3883a.f3994i.q();
            String str = this.f4040b;
            q6.n();
            synchronized (q6) {
                String str2 = q6.f4069h;
                if (str2 == null || str2.equals(str)) {
                    q6.f4069h = str;
                }
            }
            return;
        }
        y5 q7 = this.f4041c.f3883a.f3994i.q();
        String str3 = this.f4040b;
        q7.n();
        synchronized (q7) {
            String str4 = q7.f4069h;
            if (str4 != null) {
                str4.equals(str3);
            }
            q7.f4069h = str3;
        }
    }
}
