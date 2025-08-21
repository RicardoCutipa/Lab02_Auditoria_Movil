package androidx.paging;

import androidx.paging.AccessorState;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.c;
import o.av0;
import o.c54;
import o.ca8;
import o.cr3;
import o.d54;
import o.ml5;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class AccessorState {
    public final BlockState[] a;
    public final c54.a[] b;
    public final c c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/paging/AccessorState$BlockState;", "", "(Ljava/lang/String;I)V", "UNBLOCKED", "COMPLETED", "REQUIRES_REFRESH", "paging-common"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes.dex */
    public enum BlockState {
        UNBLOCKED,
        COMPLETED,
        REQUIRES_REFRESH
    }

    /* loaded from: classes.dex */
    public static final class a {
        public final LoadType a;
        public ml5 b;

        public a(LoadType loadType, ml5 ml5Var) {
            cr3.f(loadType, "loadType");
            cr3.f(ml5Var, "pagingState");
            this.a = loadType;
            this.b = ml5Var;
        }

        public final LoadType a() {
            return this.a;
        }

        public final ml5 b() {
            return this.b;
        }

        public final void c(ml5 ml5Var) {
            cr3.f(ml5Var, "<set-?>");
            this.b = ml5Var;
        }
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[BlockState.values().length];
            iArr[BlockState.COMPLETED.ordinal()] = 1;
            iArr[BlockState.REQUIRES_REFRESH.ordinal()] = 2;
            iArr[BlockState.UNBLOCKED.ordinal()] = 3;
            a = iArr;
            int[] iArr2 = new int[LoadType.values().length];
            iArr2[LoadType.REFRESH.ordinal()] = 1;
            b = iArr2;
        }
    }

    public AccessorState() {
        int length = LoadType.values().length;
        BlockState[] blockStateArr = new BlockState[length];
        for (int i = 0; i < length; i++) {
            blockStateArr[i] = BlockState.UNBLOCKED;
        }
        this.a = blockStateArr;
        int length2 = LoadType.values().length;
        c54.a[] aVarArr = new c54.a[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            aVarArr[i2] = null;
        }
        this.b = aVarArr;
        this.c = new c();
    }

    public final boolean a(LoadType loadType, ml5 ml5Var) {
        Object obj;
        cr3.f(loadType, "loadType");
        cr3.f(ml5Var, "pagingState");
        Iterator<E> it2 = this.c.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((a) obj).a() == loadType) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        a aVar = (a) obj;
        if (aVar != null) {
            aVar.c(ml5Var);
            return false;
        }
        BlockState blockState = this.a[loadType.ordinal()];
        if (blockState == BlockState.REQUIRES_REFRESH && loadType != LoadType.REFRESH) {
            this.c.add(new a(loadType, ml5Var));
            return false;
        } else if (blockState != BlockState.UNBLOCKED && loadType != LoadType.REFRESH) {
            return false;
        } else {
            LoadType loadType2 = LoadType.REFRESH;
            if (loadType == loadType2) {
                i(loadType2, null);
            }
            if (this.b[loadType.ordinal()] != null) {
                return false;
            }
            return this.c.add(new a(loadType, ml5Var));
        }
    }

    public final void b() {
        int length = this.b.length - 1;
        if (length >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                this.b[i] = null;
                if (i2 <= length) {
                    i = i2;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(final LoadType loadType) {
        cr3.f(loadType, "loadType");
        av0.E(this.c, new vu2() { // from class: androidx.paging.AccessorState$clearPendingRequest$1
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull AccessorState.a aVar) {
                cr3.f(aVar, "it");
                return Boolean.valueOf(aVar.a() == LoadType.this);
            }
        });
    }

    public final d54 d() {
        return new d54(e(LoadType.REFRESH), e(LoadType.PREPEND), e(LoadType.APPEND));
    }

    public final c54 e(LoadType loadType) {
        BlockState blockState = this.a[loadType.ordinal()];
        c cVar = this.c;
        if (!(cVar instanceof Collection) || !cVar.isEmpty()) {
            Iterator<E> it2 = cVar.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (((a) it2.next()).a() == loadType) {
                    if (blockState != BlockState.REQUIRES_REFRESH) {
                        return c54.b.b;
                    }
                }
            }
        }
        c54.a aVar = this.b[loadType.ordinal()];
        if (aVar == null) {
            int i = b.a[blockState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return c54.c.b.b();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return c54.c.b.b();
            } else if (b.b[loadType.ordinal()] == 1) {
                return c54.c.b.b();
            } else {
                return c54.c.b.a();
            }
        }
        return aVar;
    }

    public final Pair f() {
        Object obj;
        Iterator<E> it2 = this.c.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                a aVar = (a) obj;
                if (aVar.a() != LoadType.REFRESH && this.a[aVar.a().ordinal()] == BlockState.UNBLOCKED) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        a aVar2 = (a) obj;
        if (aVar2 == null) {
            return null;
        }
        return ca8.a(aVar2.a(), aVar2.b());
    }

    public final ml5 g() {
        Object obj;
        Iterator<E> it2 = this.c.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((a) obj).a() == LoadType.REFRESH) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        a aVar = (a) obj;
        if (aVar == null) {
            return null;
        }
        return aVar.b();
    }

    public final void h(LoadType loadType, BlockState blockState) {
        cr3.f(loadType, "loadType");
        cr3.f(blockState, RemoteConfigConstants$ResponseFieldKey.STATE);
        this.a[loadType.ordinal()] = blockState;
    }

    public final void i(LoadType loadType, c54.a aVar) {
        cr3.f(loadType, "loadType");
        this.b[loadType.ordinal()] = aVar;
    }
}
