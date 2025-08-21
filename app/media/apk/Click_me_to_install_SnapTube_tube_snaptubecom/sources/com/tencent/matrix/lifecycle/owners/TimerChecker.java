package com.tencent.matrix.lifecycle.owners;

import android.os.Handler;
import com.snaptube.extractor.pluginlib.models.Format;
import com.tencent.matrix.lifecycle.MatrixLifecycleThread;
import com.tencent.matrix.lifecycle.owners.TimerChecker;
import com.tencent.matrix.lifecycle.owners.TimerChecker$task$2;
import java.util.Arrays;
import kotlin.b;
import o.cr3;
import o.hj4;
import o.i14;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public abstract class TimerChecker {
    public final i14 a;
    public final i14 b;
    public final i14 c;
    public volatile int d;
    public final String e;
    public final long f;
    public final int g;

    /* loaded from: classes4.dex */
    public static final class a {
        public final Long[] a;
        public Long[] b;
        public final long c;

        public a(long j) {
            this.c = j;
            Long[] lArr = {13L, 21L};
            this.a = lArr;
            Object[] copyOf = Arrays.copyOf(lArr, lArr.length);
            cr3.e(copyOf, "java.util.Arrays.copyOf(this, size)");
            this.b = (Long[]) copyOf;
        }

        public final long a() {
            long longValue = this.b[0].longValue() + this.b[1].longValue();
            Long[] lArr = this.b;
            lArr[0] = lArr[1];
            lArr[1] = Long.valueOf(longValue);
            return Math.min(longValue, this.c);
        }

        public final void b() {
            Long[] lArr = this.a;
            Object[] copyOf = Arrays.copyOf(lArr, lArr.length);
            cr3.e(copyOf, "java.util.Arrays.copyOf(this, size)");
            this.b = (Long[]) copyOf;
        }
    }

    public TimerChecker(String str, long j, int i) {
        cr3.f(str, Format.Fields.TAG);
        this.e = str;
        this.f = j;
        this.g = i;
        this.a = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.owners.TimerChecker$runningHandler$2
            @Override // o.tu2
            @NotNull
            public final Handler invoke() {
                return MatrixLifecycleThread.f.h();
            }
        });
        this.b = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.owners.TimerChecker$intervalFactory$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final TimerChecker.a invoke() {
                long j2;
                j2 = TimerChecker.this.f;
                return new TimerChecker.a(j2);
            }
        });
        this.c = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.owners.TimerChecker$task$2

            /* loaded from: classes4.dex */
            public static final class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    int i;
                    TimerChecker.a j;
                    String str2;
                    Handler k;
                    int i2;
                    int i3;
                    String str3;
                    str = TimerChecker.this.e;
                    hj4.c(str, "run check task", new Object[0]);
                    if (!TimerChecker.this.h()) {
                        TimerChecker.this.d = 0;
                        return;
                    }
                    i = TimerChecker.this.g;
                    if (i != -1) {
                        TimerChecker timerChecker = TimerChecker.this;
                        i2 = timerChecker.d;
                        timerChecker.d = i2 + 1;
                        i3 = TimerChecker.this.g;
                        if (i2 >= i3) {
                            str3 = TimerChecker.this.e;
                            hj4.c(str3, "paused polling check", new Object[0]);
                            return;
                        }
                    }
                    j = TimerChecker.this.j();
                    long a = j.a();
                    str2 = TimerChecker.this.e;
                    hj4.c(str2, "need recheck: next " + a, new Object[0]);
                    k = TimerChecker.this.k();
                    k.postDelayed(this, a);
                }
            }

            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final a invoke() {
                return new a();
            }
        });
    }

    public abstract boolean h();

    public final boolean i() {
        hj4.c(this.e, "checkAndPostIfNeeded", new Object[0]);
        k().removeCallbacks(l());
        if (!h()) {
            return false;
        }
        k().postDelayed(l(), j().a());
        return true;
    }

    public final a j() {
        return (a) this.b.getValue();
    }

    public final Handler k() {
        return (Handler) this.a.getValue();
    }

    public final TimerChecker$task$2.a l() {
        return (TimerChecker$task$2.a) this.c.getValue();
    }

    public final void m() {
        j().b();
        long a2 = j().a();
        String str = this.e;
        hj4.c(str, "post check: " + a2, new Object[0]);
        k().removeCallbacks(l());
        k().postDelayed(l(), a2);
    }

    public final void n() {
        this.d = 0;
        hj4.c(this.e, "stop", new Object[0]);
        j().b();
        k().removeCallbacks(l());
    }

    public /* synthetic */ TimerChecker(String str, long j, int i, int i2, nf1 nf1Var) {
        this(str, j, (i2 & 4) != 0 ? -1 : i);
    }
}
