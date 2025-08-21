package o;

import android.widget.Scroller;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.snaptube.premium.lyric.view.AbsLyricsView;
/* loaded from: classes4.dex */
public final class vf4 {
    public final AbsLyricsView a;
    public final Scroller b;
    public int c;

    public vf4(AbsLyricsView absLyricsView) {
        cr3.f(absLyricsView, "absLyricsView");
        this.a = absLyricsView;
        this.b = new Scroller(absLyricsView.getContext());
        this.c = -1;
    }

    public final void a() {
        int currY = this.b.getCurrY();
        if (this.b.computeScrollOffset()) {
            int currY2 = this.b.getCurrY() - currY;
            if (this.c != -1) {
                b(currY2);
                return;
            } else {
                this.a.p(-currY2);
                return;
            }
        }
        e();
    }

    public final void b(float f) {
        if (f == 0.0f) {
            this.a.invalidate();
            return;
        }
        if (this.c <= this.a.getFirstVisibleItem() && (this.c < this.a.getFirstVisibleItem() || this.a.getFirstItemOffset() <= 0.0f)) {
            f = -f;
        }
        if (this.a.o(f)) {
            if (f > 0.0f) {
                if (this.a.getFirstVisibleItem() > this.c || (this.a.getFirstVisibleItem() == this.c && this.a.getFirstItemOffset() <= 0.0f)) {
                    this.a.setFirstVisibleItem(this.c);
                    this.a.setFirstItemOffset(0.0f);
                    e();
                }
            } else {
                int firstVisibleItem = this.a.getFirstVisibleItem();
                int i = this.c;
                if (firstVisibleItem < i) {
                    this.a.setFirstVisibleItem(i);
                    this.a.setFirstItemOffset(0.0f);
                    e();
                }
            }
            this.a.invalidate();
            return;
        }
        e();
    }

    public final void c(int i) {
        int i2;
        e();
        this.c = i;
        int abs = Math.abs((int) this.a.f(i));
        if (abs != 0) {
            Scroller scroller = this.b;
            int i3 = abs * 2;
            if (Math.abs(i - this.a.getFirstVisibleItem()) > 5) {
                i2 = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
            } else {
                i2 = 4000;
            }
            scroller.startScroll(0, 0, 0, i3, i2);
            this.a.invalidate();
        }
    }

    public final void d(float f) {
        e();
        this.b.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        this.a.invalidate();
    }

    public final void e() {
        this.c = -1;
        this.b.setFinalY(0);
        this.b.abortAnimation();
        this.b.forceFinished(true);
    }
}
