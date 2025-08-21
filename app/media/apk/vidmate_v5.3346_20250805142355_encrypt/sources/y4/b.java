package y4;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
/* compiled from: CallableReference.java */
/* loaded from: classes.dex */
public abstract class b implements c5.b, Serializable {
    public static final Object NO_RECEIVER = a.f4797a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    public final Object receiver;
    private transient c5.b reflected;
    private final String signature;

    /* compiled from: CallableReference.java */
    /* loaded from: classes.dex */
    public static class a implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        public static final a f4797a = new a();
    }

    public b() {
        this(NO_RECEIVER);
    }

    @Override // c5.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // c5.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public c5.b compute() {
        c5.b bVar = this.reflected;
        if (bVar == null) {
            c5.b computeReflected = computeReflected();
            this.reflected = computeReflected;
            return computeReflected;
        }
        return bVar;
    }

    public abstract c5.b computeReflected();

    @Override // c5.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public c5.d getOwner() {
        c5.d dVar;
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (this.isTopLevel) {
            n.f4803a.getClass();
            dVar = new j(cls);
        } else {
            n.f4803a.getClass();
            dVar = new d(cls);
        }
        return dVar;
    }

    @Override // c5.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public c5.b getReflected() {
        c5.b compute = compute();
        if (compute != this) {
            return compute;
        }
        throw new w4.a();
    }

    @Override // c5.b
    public c5.i getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // c5.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // c5.b
    public c5.j getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // c5.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // c5.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // c5.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // c5.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public b(Object obj) {
        this(obj, null, null, null, false);
    }

    public b(Object obj, Class cls, String str, String str2, boolean z5) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z5;
    }
}
