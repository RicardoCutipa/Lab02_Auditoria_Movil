package snap.clean.boost.fast.security.master.util;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.b;
import o.cr3;
import o.hr0;
import o.i14;
import o.tu2;
import o.wh3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class WhatsAppStatusScanUtil {
    public static final WhatsAppStatusScanUtil a = new WhatsAppStatusScanUtil();
    public static final i14 b = b.b(new tu2() { // from class: snap.clean.boost.fast.security.master.util.WhatsAppStatusScanUtil$statusDirs$2
        @Override // o.tu2
        @NotNull
        public final CopyOnWriteArraySet<String> invoke() {
            return new CopyOnWriteArraySet<>();
        }
    });
    public static wh3 c;

    public final Set a() {
        return (Set) b.getValue();
    }

    public final void b(String str) {
        cr3.f(str, "dir");
        wh3 wh3Var = c;
        if (wh3Var != null && wh3Var.a(str)) {
            hr0.b(str);
            a().add(str);
        }
    }

    public final void c() {
        wh3 wh3Var = c;
        if (wh3Var != null) {
            wh3Var.b(a());
        }
    }

    public final void d(wh3 wh3Var) {
        c = wh3Var;
    }
}
