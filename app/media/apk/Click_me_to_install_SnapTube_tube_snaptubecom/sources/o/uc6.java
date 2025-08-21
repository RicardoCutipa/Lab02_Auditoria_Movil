package o;

import coil.size.Size;
import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class uc6 implements td7 {
    public final Size c;

    public uc6(Size size) {
        cr3.f(size, Format.Fields.SIZE);
        this.c = size;
    }

    @Override // o.td7
    public Object b(Continuation continuation) {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this != obj && (!(obj instanceof uc6) || !cr3.a(this.c, ((uc6) obj).c))) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "RealSizeResolver(size=" + this.c + ')';
    }
}
