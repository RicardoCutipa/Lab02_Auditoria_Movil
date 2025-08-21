package y2;

import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.io.PrintStream;
import java.lang.ref.SoftReference;
/* compiled from: ProgressBarController.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public SoftReference<ProgressBar> f4778a;

    /* renamed from: b  reason: collision with root package name */
    public SoftReference<TextView> f4779b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f4780c;

    /* renamed from: d  reason: collision with root package name */
    public volatile int f4781d;
    public a e = new a();

    /* renamed from: f  reason: collision with root package name */
    public b f4782f = new b();

    /* compiled from: ProgressBarController.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextView textView;
            ProgressBar progressBar = e.this.f4778a.get();
            if (progressBar == null) {
                return;
            }
            progressBar.setVisibility(0);
            progressBar.setProgress(e.this.f4781d);
            SoftReference<TextView> softReference = e.this.f4779b;
            if (softReference != null && (textView = softReference.get()) != null) {
                textView.setText(e.this.f4781d + " %");
            }
            e eVar = e.this;
            eVar.f4781d++;
            if (eVar.f4781d > 100) {
                eVar.f4781d = 100;
            }
            PrintStream printStream = System.out;
            StringBuilder c6 = c.b.c("ProgressBarController.run, update progress ");
            c6.append(e.this.f4781d);
            printStream.println(c6.toString());
            e eVar2 = e.this;
            if (eVar2.f4780c != null && eVar2.f4781d < 100) {
                e.this.f4780c.postDelayed(this, 1300L);
            }
        }
    }

    /* compiled from: ProgressBarController.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PrintStream printStream = System.out;
            StringBuilder c6 = c.b.c("ProgressBarController.run cancel progress ");
            c6.append(e.this.f4781d);
            printStream.println(c6.toString());
            ProgressBar progressBar = e.this.f4778a.get();
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        }
    }

    public e(ProgressBar progressBar, Handler handler) {
        this.f4778a = new SoftReference<>(progressBar);
        this.f4780c = handler;
    }

    public final void a(int i6, boolean z5) {
        Handler handler = this.f4780c;
        if (handler == null) {
            return;
        }
        if (this.f4781d < 0 || this.f4781d >= 100) {
            this.f4781d = 0;
        }
        if (i6 < 0 || i6 >= 100) {
            i6 = this.f4781d;
        }
        if (z5) {
            this.f4781d = i6;
        } else if (i6 > this.f4781d) {
            this.f4781d = i6;
        }
        PrintStream printStream = System.out;
        StringBuilder c6 = c.b.c("ProgressBarController.startProgress at ");
        c6.append(this.f4781d);
        printStream.println(c6.toString());
        handler.removeCallbacks(this.e);
        handler.post(this.e);
    }
}
