package androidx.paging;

import androidx.paging.HintHandler;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.channels.BufferOverflow;
import o.cr3;
import o.dd8;
import o.gz4;
import o.h87;
import o.io2;
import o.jv2;
import o.uv8;
import o.x23;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class HintHandler {
    public final b a = new b(this);

    /* loaded from: classes.dex */
    public final class a {
        public uv8 a;
        public final gz4 b;
        public final /* synthetic */ HintHandler c;

        public a(HintHandler hintHandler) {
            cr3.f(hintHandler, "this$0");
            this.c = hintHandler;
            this.b = h87.b(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        }

        public final io2 a() {
            return this.b;
        }

        public final uv8 b() {
            return this.a;
        }

        public final void c(uv8 uv8Var) {
            this.a = uv8Var;
            if (uv8Var != null) {
                this.b.b(uv8Var);
            }
        }
    }

    /* loaded from: classes.dex */
    public final class b {
        public final a a;
        public final a b;
        public uv8.a c;
        public final ReentrantLock d;
        public final /* synthetic */ HintHandler e;

        public b(HintHandler hintHandler) {
            cr3.f(hintHandler, "this$0");
            this.e = hintHandler;
            this.a = new a(hintHandler);
            this.b = new a(hintHandler);
            this.d = new ReentrantLock();
        }

        public final io2 a() {
            return this.b.a();
        }

        public final uv8.a b() {
            return this.c;
        }

        public final io2 c() {
            return this.a.a();
        }

        public final void d(uv8.a aVar, jv2 jv2Var) {
            cr3.f(jv2Var, "block");
            ReentrantLock reentrantLock = this.d;
            reentrantLock.lock();
            if (aVar != null) {
                try {
                    this.c = aVar;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            jv2Var.invoke(this.a, this.b);
            dd8 dd8Var = dd8.a;
            reentrantLock.unlock();
        }
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.PREPEND.ordinal()] = 1;
            iArr[LoadType.APPEND.ordinal()] = 2;
            a = iArr;
        }
    }

    public final void a(final LoadType loadType, final uv8 uv8Var) {
        boolean z;
        cr3.f(loadType, "loadType");
        cr3.f(uv8Var, "viewportHint");
        if (loadType != LoadType.PREPEND && loadType != LoadType.APPEND) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.a.d(null, new jv2() { // from class: androidx.paging.HintHandler$forceSetHint$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // o.jv2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((HintHandler.a) obj, (HintHandler.a) obj2);
                    return dd8.a;
                }

                public final void invoke(@NotNull HintHandler.a aVar, @NotNull HintHandler.a aVar2) {
                    cr3.f(aVar, "prependHint");
                    cr3.f(aVar2, "appendHint");
                    if (LoadType.this == LoadType.PREPEND) {
                        aVar.c(uv8Var);
                    } else {
                        aVar2.c(uv8Var);
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException(cr3.o("invalid load type for reset: ", loadType).toString());
    }

    public final uv8.a b() {
        return this.a.b();
    }

    public final io2 c(LoadType loadType) {
        cr3.f(loadType, "loadType");
        int i = c.a[loadType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.a.a();
            }
            throw new IllegalArgumentException("invalid load type for hints");
        }
        return this.a.c();
    }

    public final void d(final uv8 uv8Var) {
        uv8.a aVar;
        cr3.f(uv8Var, "viewportHint");
        b bVar = this.a;
        if (uv8Var instanceof uv8.a) {
            aVar = (uv8.a) uv8Var;
        } else {
            aVar = null;
        }
        bVar.d(aVar, new jv2() { // from class: androidx.paging.HintHandler$processHint$1
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((HintHandler.a) obj, (HintHandler.a) obj2);
                return dd8.a;
            }

            public final void invoke(@NotNull HintHandler.a aVar2, @NotNull HintHandler.a aVar3) {
                cr3.f(aVar2, "prependHint");
                cr3.f(aVar3, "appendHint");
                if (x23.a(uv8.this, aVar2.b(), LoadType.PREPEND)) {
                    aVar2.c(uv8.this);
                }
                if (x23.a(uv8.this, aVar3.b(), LoadType.APPEND)) {
                    aVar3.c(uv8.this);
                }
            }
        });
    }
}
