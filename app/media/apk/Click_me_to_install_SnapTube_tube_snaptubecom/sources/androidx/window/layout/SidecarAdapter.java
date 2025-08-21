package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.core.SpecificationComputer;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.cr3;
import o.mc0;
import o.n13;
import o.nf1;
import o.v39;
import o.vu0;
import o.vu2;
import o.wn1;
import o.wo2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class SidecarAdapter {
    public static final a b = new a(null);
    public static final String c = SidecarAdapter.class.getSimpleName();
    public final SpecificationComputer.VerificationMode a;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final int a(SidecarDeviceState sidecarDeviceState) {
            cr3.f(sidecarDeviceState, "sidecarDeviceState");
            try {
                try {
                    return sidecarDeviceState.posture;
                } catch (NoSuchFieldError unused) {
                    Object invoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                    if (invoke != null) {
                        return ((Integer) invoke).intValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                return 0;
            }
        }

        public final int b(SidecarDeviceState sidecarDeviceState) {
            cr3.f(sidecarDeviceState, "sidecarDeviceState");
            int a = a(sidecarDeviceState);
            if (a < 0 || a > 4) {
                return 0;
            }
            return a;
        }

        public final List c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
            cr3.f(sidecarWindowLayoutInfo, "info");
            try {
                try {
                    List list = sidecarWindowLayoutInfo.displayFeatures;
                    if (list == null) {
                        return vu0.j();
                    }
                    return list;
                } catch (NoSuchFieldError unused) {
                    Object invoke = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                    if (invoke != null) {
                        return (List) invoke;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                return vu0.j();
            }
        }

        public final void d(SidecarDeviceState sidecarDeviceState, int i) {
            cr3.f(sidecarDeviceState, "sidecarDeviceState");
            try {
                try {
                    sidecarDeviceState.posture = i;
                } catch (NoSuchFieldError unused) {
                    SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i));
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public SidecarAdapter() {
        this(null, 1, null);
    }

    public final boolean a(SidecarDeviceState sidecarDeviceState, SidecarDeviceState sidecarDeviceState2) {
        if (cr3.a(sidecarDeviceState, sidecarDeviceState2)) {
            return true;
        }
        if (sidecarDeviceState == null || sidecarDeviceState2 == null) {
            return false;
        }
        a aVar = b;
        if (aVar.b(sidecarDeviceState) == aVar.b(sidecarDeviceState2)) {
            return true;
        }
        return false;
    }

    public final boolean b(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (cr3.a(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return cr3.a(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    public final boolean c(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (!b((SidecarDisplayFeature) list.get(i), (SidecarDisplayFeature) list2.get(i))) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    public final boolean d(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarWindowLayoutInfo sidecarWindowLayoutInfo2) {
        if (cr3.a(sidecarWindowLayoutInfo, sidecarWindowLayoutInfo2)) {
            return true;
        }
        if (sidecarWindowLayoutInfo == null || sidecarWindowLayoutInfo2 == null) {
            return false;
        }
        a aVar = b;
        return c(aVar.c(sidecarWindowLayoutInfo), aVar.c(sidecarWindowLayoutInfo2));
    }

    public final List e(List list, SidecarDeviceState sidecarDeviceState) {
        cr3.f(list, "sidecarDisplayFeatures");
        cr3.f(sidecarDeviceState, "deviceState");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            wn1 g = g((SidecarDisplayFeature) it2.next(), sidecarDeviceState);
            if (g != null) {
                arrayList.add(g);
            }
        }
        return arrayList;
    }

    public final v39 f(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        cr3.f(sidecarDeviceState, RemoteConfigConstants$ResponseFieldKey.STATE);
        if (sidecarWindowLayoutInfo == null) {
            return new v39(vu0.j());
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        a aVar = b;
        aVar.d(sidecarDeviceState2, aVar.b(sidecarDeviceState));
        return new v39(e(aVar.c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    public final wn1 g(SidecarDisplayFeature sidecarDisplayFeature, SidecarDeviceState sidecarDeviceState) {
        n13.b a2;
        wo2.b bVar;
        cr3.f(sidecarDisplayFeature, "feature");
        cr3.f(sidecarDeviceState, "deviceState");
        SpecificationComputer.a aVar = SpecificationComputer.a;
        String str = c;
        cr3.e(str, "TAG");
        SidecarDisplayFeature sidecarDisplayFeature2 = (SidecarDisplayFeature) SpecificationComputer.a.b(aVar, sidecarDisplayFeature, str, this.a, null, 4, null).c("Type must be either TYPE_FOLD or TYPE_HINGE", new vu2() { // from class: androidx.window.layout.SidecarAdapter$translate$checkedFeature$1
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull SidecarDisplayFeature sidecarDisplayFeature3) {
                cr3.f(sidecarDisplayFeature3, "$this$require");
                boolean z = true;
                if (sidecarDisplayFeature3.getType() != 1 && sidecarDisplayFeature3.getType() != 2) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }).c("Feature bounds must not be 0", new vu2() { // from class: androidx.window.layout.SidecarAdapter$translate$checkedFeature$2
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull SidecarDisplayFeature sidecarDisplayFeature3) {
                cr3.f(sidecarDisplayFeature3, "$this$require");
                return Boolean.valueOf((sidecarDisplayFeature3.getRect().width() == 0 && sidecarDisplayFeature3.getRect().height() == 0) ? false : true);
            }
        }).c("TYPE_FOLD must have 0 area", new vu2() { // from class: androidx.window.layout.SidecarAdapter$translate$checkedFeature$3
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull SidecarDisplayFeature sidecarDisplayFeature3) {
                cr3.f(sidecarDisplayFeature3, "$this$require");
                boolean z = true;
                if (sidecarDisplayFeature3.getType() == 1 && sidecarDisplayFeature3.getRect().width() != 0 && sidecarDisplayFeature3.getRect().height() != 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }).c("Feature be pinned to either left or top", new vu2() { // from class: androidx.window.layout.SidecarAdapter$translate$checkedFeature$4
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull SidecarDisplayFeature sidecarDisplayFeature3) {
                cr3.f(sidecarDisplayFeature3, "$this$require");
                return Boolean.valueOf(sidecarDisplayFeature3.getRect().left == 0 || sidecarDisplayFeature3.getRect().top == 0);
            }
        }).a();
        if (sidecarDisplayFeature2 == null) {
            return null;
        }
        int type = sidecarDisplayFeature2.getType();
        if (type != 1) {
            if (type != 2) {
                return null;
            }
            a2 = n13.b.b.b();
        } else {
            a2 = n13.b.b.a();
        }
        int b2 = b.b(sidecarDeviceState);
        if (b2 == 0 || b2 == 1) {
            return null;
        }
        if (b2 != 2) {
            if (b2 != 3) {
                if (b2 == 4) {
                    return null;
                }
                bVar = wo2.b.c;
            } else {
                bVar = wo2.b.c;
            }
        } else {
            bVar = wo2.b.d;
        }
        Rect rect = sidecarDisplayFeature.getRect();
        cr3.e(rect, "feature.rect");
        return new n13(new mc0(rect), a2, bVar);
    }

    public SidecarAdapter(SpecificationComputer.VerificationMode verificationMode) {
        cr3.f(verificationMode, "verificationMode");
        this.a = verificationMode;
    }

    public /* synthetic */ SidecarAdapter(SpecificationComputer.VerificationMode verificationMode, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? SpecificationComputer.VerificationMode.QUIET : verificationMode);
    }
}
