package o;

import androidx.paging.LoadType;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import kotlin.NoWhenBranchMatchedException;
import o.c54;
/* loaded from: classes.dex */
public final class dz4 {
    public c54 a;
    public c54 b;
    public c54 c;

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.APPEND.ordinal()] = 2;
            iArr[LoadType.PREPEND.ordinal()] = 3;
            a = iArr;
        }
    }

    public dz4() {
        c54.c.a aVar = c54.c.b;
        this.a = aVar.b();
        this.b = aVar.b();
        this.c = aVar.b();
    }

    public final c54 a(LoadType loadType) {
        cr3.f(loadType, "loadType");
        int i = a.a[loadType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return this.b;
                }
                throw new NoWhenBranchMatchedException();
            }
            return this.c;
        }
        return this.a;
    }

    public final void b(LoadType loadType, c54 c54Var) {
        cr3.f(loadType, "type");
        cr3.f(c54Var, RemoteConfigConstants$ResponseFieldKey.STATE);
        int i = a.a[loadType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.b = c54Var;
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            this.c = c54Var;
            return;
        }
        this.a = c54Var;
    }

    public final void c(d54 d54Var) {
        cr3.f(d54Var, "states");
        this.a = d54Var.g();
        this.c = d54Var.e();
        this.b = d54Var.f();
    }

    public final d54 d() {
        return new d54(this.a, this.b, this.c);
    }
}
