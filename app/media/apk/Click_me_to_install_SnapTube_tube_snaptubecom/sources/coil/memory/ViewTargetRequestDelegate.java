package coil.memory;

import coil.ImageLoader;
import com.snaptube.player_guide.c;
import com.vungle.ads.internal.ui.AdActivity;
import kotlin.Metadata;
import o.cr3;
import o.cx7;
import o.dk3;
import o.f;
import o.i24;
import o.it3;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcoil/memory/ViewTargetRequestDelegate;", "Lcoil/memory/RequestDelegate;", "Lcoil/ImageLoader;", "imageLoader", "Lo/dk3;", AdActivity.REQUEST_KEY_EXTRA, "Lo/cx7;", "targetDelegate", "Lo/it3;", "job", "<init>", "(Lcoil/ImageLoader;Lo/dk3;Lo/cx7;Lo/it3;)V", "Lo/dd8;", "d", "()V", c.a, "a", "Lcoil/ImageLoader;", "b", "Lo/dk3;", "Lo/cx7;", "Lo/it3;", "coil-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes.dex */
public final class ViewTargetRequestDelegate extends RequestDelegate {
    public final ImageLoader a;
    public final dk3 b;
    public final cx7 c;
    public final it3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTargetRequestDelegate(ImageLoader imageLoader, dk3 dk3Var, cx7 cx7Var, it3 it3Var) {
        super(null);
        cr3.f(imageLoader, "imageLoader");
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(cx7Var, "targetDelegate");
        cr3.f(it3Var, "job");
        this.a = imageLoader;
        this.b = dk3Var;
        this.c = cx7Var;
        this.d = it3Var;
    }

    @Override // coil.memory.RequestDelegate
    public void c() {
        it3.a.a(this.d, null, 1, null);
        this.c.a();
        f.p(this.c, null);
        if (this.b.I() instanceof i24) {
            this.b.w().d((i24) this.b.I());
        }
        this.b.w().d(this);
    }

    public final void d() {
        this.a.b(this.b);
    }
}
