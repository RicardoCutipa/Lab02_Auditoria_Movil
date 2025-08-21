package o;

import coil.size.Size;
import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public interface td7 {
    public static final a b = a.a;

    /* loaded from: classes.dex */
    public static final class a {
        public static final /* synthetic */ a a = new a();

        public final td7 a(Size size) {
            cr3.f(size, Format.Fields.SIZE);
            return new uc6(size);
        }
    }

    Object b(Continuation continuation);
}
