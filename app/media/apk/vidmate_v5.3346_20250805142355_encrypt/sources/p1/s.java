package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f3901a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f3902b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f3903c;

    public s(a aVar, String str, long j6) {
        this.f3903c = aVar;
        this.f3901a = str;
        this.f3902b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f3903c;
        String str = this.f3901a;
        long j6 = this.f3902b;
        aVar.d();
        aVar.n();
        a1.n.d(str);
        Integer num = (Integer) aVar.f3422d.get(str);
        if (num != null) {
            z5 H = aVar.v().H();
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                aVar.f3422d.remove(str);
                Long l6 = (Long) aVar.f3421c.get(str);
                if (l6 == null) {
                    aVar.k().f3767g.b("First ad unit exposure time was never set");
                } else {
                    aVar.f3421c.remove(str);
                    aVar.B(str, j6 - l6.longValue(), H);
                }
                if (aVar.f3422d.isEmpty()) {
                    long j7 = aVar.e;
                    if (j7 == 0) {
                        aVar.k().f3767g.b("First ad exposure time was never set");
                        return;
                    }
                    aVar.A(j6 - j7, H);
                    aVar.e = 0L;
                    return;
                }
                return;
            }
            aVar.f3422d.put(str, Integer.valueOf(intValue));
            return;
        }
        aVar.k().f3767g.a(str, "Call to endAdUnitExposure for unknown ad unit id");
    }
}
