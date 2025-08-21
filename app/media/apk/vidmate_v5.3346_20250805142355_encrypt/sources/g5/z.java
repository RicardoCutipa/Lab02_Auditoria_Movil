package g5;

import java.io.File;
import java.io.FileInputStream;
import java.util.logging.Logger;
import javax.annotation.Nullable;
/* compiled from: RequestBody.java */
/* loaded from: classes.dex */
public final class z extends a0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f1771a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ File f1772b;

    public z(s sVar, File file) {
        this.f1771a = sVar;
        this.f1772b = file;
    }

    @Override // g5.a0
    public final long a() {
        return this.f1772b.length();
    }

    @Override // g5.a0
    @Nullable
    public final s b() {
        return this.f1771a;
    }

    @Override // g5.a0
    public final void c(q5.e eVar) {
        q5.n nVar = null;
        try {
            File file = this.f1772b;
            Logger logger = q5.p.f4160a;
            if (file != null) {
                q5.n nVar2 = new q5.n(new FileInputStream(file), new q5.x());
                try {
                    eVar.g(nVar2);
                    h5.c.d(nVar2);
                    return;
                } catch (Throwable th) {
                    th = th;
                    nVar = nVar2;
                    h5.c.d(nVar);
                    throw th;
                }
            }
            throw new IllegalArgumentException("file == null");
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
