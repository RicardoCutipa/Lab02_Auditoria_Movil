package o;
/* loaded from: classes5.dex */
public final class f22 implements kl3 {
    public final boolean a;

    public f22(boolean z) {
        this.a = z;
    }

    @Override // o.kl3
    public g55 d() {
        return null;
    }

    @Override // o.kl3
    public boolean isActive() {
        return this.a;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        if (isActive()) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
