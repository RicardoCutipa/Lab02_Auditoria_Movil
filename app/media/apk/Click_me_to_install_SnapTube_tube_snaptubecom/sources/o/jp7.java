package o;

import android.text.format.DateUtils;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public interface jp7 {
    public static final b a = b.a;

    /* loaded from: classes4.dex */
    public static abstract class a implements jp7 {
        @Override // o.jp7
        public boolean a(long j) {
            if (System.currentTimeMillis() < j) {
                return true;
            }
            return b(j);
        }

        public abstract boolean b(long j);
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public static final /* synthetic */ b a = new b();
        public static final d b = new d();
        public static final c c = new c(1);

        public final d a() {
            return b;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends a {
        public final int b;

        public c(int i) {
            this.b = i;
        }

        @Override // o.jp7.a
        public boolean b(long j) {
            if (this.b <= 0 || System.currentTimeMillis() - j > TimeUnit.DAYS.toMillis(this.b)) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends a {
        @Override // o.jp7.a
        public boolean b(long j) {
            return !DateUtils.isToday(j);
        }
    }

    boolean a(long j);
}
