package a4;

import java.util.concurrent.atomic.AtomicReference;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DisposableHelper.java */
/* loaded from: classes.dex */
public final class b implements x3.b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f138a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ b[] f139b;

    static {
        b bVar = new b();
        f138a = bVar;
        f139b = new b[]{bVar};
    }

    public static void f(AtomicReference atomicReference) {
        x3.b bVar;
        x3.b bVar2 = (x3.b) atomicReference.get();
        b bVar3 = f138a;
        if (bVar2 != bVar3 && (bVar = (x3.b) atomicReference.getAndSet(bVar3)) != bVar3 && bVar != null) {
            bVar.g();
        }
    }

    public static boolean h(AtomicReference<x3.b> atomicReference, x3.b bVar) {
        boolean z5;
        if (bVar != null) {
            while (true) {
                if (atomicReference.compareAndSet(null, bVar)) {
                    z5 = true;
                    break;
                } else if (atomicReference.get() != null) {
                    z5 = false;
                    break;
                }
            }
            if (z5) {
                return true;
            }
            bVar.g();
            if (atomicReference.get() != f138a) {
                m4.a.b(new y3.c("Disposable already set!"));
            }
            return false;
        }
        throw new NullPointerException("d is null");
    }

    public static boolean i(x3.b bVar, x3.b bVar2) {
        if (bVar2 == null) {
            m4.a.b(new NullPointerException("next is null"));
            return false;
        } else if (bVar != null) {
            bVar2.g();
            m4.a.b(new y3.c("Disposable already set!"));
            return false;
        } else {
            return true;
        }
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f139b.clone();
    }

    @Override // x3.b
    public final void g() {
    }
}
