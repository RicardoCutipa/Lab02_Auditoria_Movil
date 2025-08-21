package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class d5 implements l4 {

    /* renamed from: a  reason: collision with root package name */
    public final n4 f2791a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2792b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f2793c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2794d;

    public d5(i3 i3Var, String str, Object[] objArr) {
        this.f2791a = i3Var;
        this.f2792b = str;
        this.f2793c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f2794d = charAt;
            return;
        }
        int i6 = charAt & 8191;
        int i7 = 1;
        int i8 = 13;
        while (true) {
            int i9 = i7 + 1;
            char charAt2 = str.charAt(i7);
            if (charAt2 >= 55296) {
                i6 |= (charAt2 & 8191) << i8;
                i8 += 13;
                i7 = i9;
            } else {
                this.f2794d = i6 | (charAt2 << i8);
                return;
            }
        }
    }

    @Override // n1.l4
    public final int a() {
        if ((this.f2794d & 1) == 1) {
            return 1;
        }
        return 2;
    }

    @Override // n1.l4
    public final boolean b() {
        if ((this.f2794d & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // n1.l4
    public final n4 c() {
        return this.f2791a;
    }

    public final String d() {
        return this.f2792b;
    }

    public final Object[] e() {
        return this.f2793c;
    }
}
