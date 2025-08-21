package o;

import java.util.Arrays;
/* loaded from: classes2.dex */
public final class a78 {
    public final int a;
    public final com.google.android.exoplayer2.trackselection.c[] b;
    public int c;

    public a78(com.google.android.exoplayer2.trackselection.c... cVarArr) {
        this.b = cVarArr;
        this.a = cVarArr.length;
    }

    public com.google.android.exoplayer2.trackselection.c a(int i) {
        return this.b[i];
    }

    public com.google.android.exoplayer2.trackselection.c[] b() {
        return (com.google.android.exoplayer2.trackselection.c[]) this.b.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a78.class == obj.getClass()) {
            return Arrays.equals(this.b, ((a78) obj).b);
        }
        return false;
    }

    public int hashCode() {
        if (this.c == 0) {
            this.c = 527 + Arrays.hashCode(this.b);
        }
        return this.c;
    }
}
