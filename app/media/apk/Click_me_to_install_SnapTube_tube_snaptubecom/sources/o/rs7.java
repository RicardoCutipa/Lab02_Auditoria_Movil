package o;

import android.graphics.drawable.Drawable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.vungle.ads.internal.ui.AdActivity;
import o.ek3;
/* loaded from: classes.dex */
public final class rs7 extends ek3 {
    public final Drawable a;
    public final dk3 b;
    public final ek3.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs7(Drawable drawable, dk3 dk3Var, ek3.a aVar) {
        super(null);
        cr3.f(drawable, "drawable");
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(aVar, TtmlNode.TAG_METADATA);
        this.a = drawable;
        this.b = dk3Var;
        this.c = aVar;
    }

    @Override // o.ek3
    public Drawable a() {
        return this.a;
    }

    @Override // o.ek3
    public dk3 b() {
        return this.b;
    }

    public final ek3.a c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs7)) {
            return false;
        }
        rs7 rs7Var = (rs7) obj;
        if (cr3.a(a(), rs7Var.a()) && cr3.a(b(), rs7Var.b()) && cr3.a(this.c, rs7Var.c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((a().hashCode() * 31) + b().hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "SuccessResult(drawable=" + a() + ", request=" + b() + ", metadata=" + this.c + ')';
    }
}
