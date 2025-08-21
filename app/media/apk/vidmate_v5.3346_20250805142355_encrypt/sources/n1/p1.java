package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class p1 extends n1 {

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ int f2994j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(r1 r1Var, String str, Number number, int i6) {
        super(r1Var, str, number);
        this.f2994j = i6;
    }

    @Override // n1.n1
    public final Object a(Object obj) {
        switch (this.f2994j) {
            case 0:
                if (obj instanceof Long) {
                    return (Long) obj;
                }
                if (!(obj instanceof String)) {
                    return null;
                }
                try {
                    return Long.valueOf(Long.parseLong((String) obj));
                } catch (NumberFormatException unused) {
                    return null;
                }
            default:
                if (obj instanceof Double) {
                    return (Double) obj;
                }
                if (obj instanceof Float) {
                    return Double.valueOf(((Float) obj).doubleValue());
                }
                if (!(obj instanceof String)) {
                    return null;
                }
                try {
                    return Double.valueOf(Double.parseDouble((String) obj));
                } catch (NumberFormatException unused2) {
                    return null;
                }
        }
    }
}
