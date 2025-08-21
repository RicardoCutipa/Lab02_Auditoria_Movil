package o;
/* loaded from: classes3.dex */
public final class kn4 {
    public final int a;

    public kn4(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof kn4) && this.a == ((kn4) obj).a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        int i = this.a;
        return "MediaNotificationConfig(requestCode=" + i + ")";
    }
}
