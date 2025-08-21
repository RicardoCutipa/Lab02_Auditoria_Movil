package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class o1 extends n1 {

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ int f2977j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1(r1 r1Var, String str, Object obj, int i6) {
        super(r1Var, str, obj);
        this.f2977j = i6;
    }

    @Override // n1.n1
    public final /* synthetic */ Object a(Object obj) {
        switch (this.f2977j) {
            case 0:
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
                if (!(obj instanceof String)) {
                    return null;
                }
                String str = (String) obj;
                if (a1.f2703c.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (!a1.f2704d.matcher(str).matches()) {
                    return null;
                }
                return Boolean.FALSE;
            default:
                if (!(obj instanceof String)) {
                    return null;
                }
                return (String) obj;
        }
    }
}
