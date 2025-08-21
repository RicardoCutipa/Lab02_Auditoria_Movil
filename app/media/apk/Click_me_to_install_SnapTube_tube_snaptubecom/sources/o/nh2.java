package o;

import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.size.Size;
import java.io.File;
import kotlin.coroutines.Continuation;
import o.vg2;
/* loaded from: classes.dex */
public final class nh2 implements vg2 {
    public final boolean a;

    public nh2(boolean z) {
        this.a = z;
    }

    @Override // o.vg2
    /* renamed from: d */
    public Object b(ma0 ma0Var, File file, Size size, rj5 rj5Var, Continuation continuation) {
        return new ci7(se5.d(se5.k(file)), MimeTypeMap.getSingleton().getMimeTypeFromExtension(ui2.g(file)), DataSource.DISK);
    }

    @Override // o.vg2
    /* renamed from: e */
    public boolean a(File file) {
        return vg2.a.a(this, file);
    }

    @Override // o.vg2
    /* renamed from: f */
    public String c(File file) {
        cr3.f(file, "data");
        if (this.a) {
            StringBuilder sb = new StringBuilder();
            sb.append((Object) file.getPath());
            sb.append(':');
            sb.append(file.lastModified());
            return sb.toString();
        }
        String path = file.getPath();
        cr3.e(path, "data.path");
        return path;
    }
}
