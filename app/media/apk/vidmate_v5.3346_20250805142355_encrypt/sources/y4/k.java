package y4;
/* compiled from: PropertyReference.java */
/* loaded from: classes.dex */
public abstract class k extends b implements c5.g {
    private final boolean syntheticJavaProperty;

    public k() {
        this.syntheticJavaProperty = false;
    }

    @Override // y4.b
    public c5.b compute() {
        if (this.syntheticJavaProperty) {
            return this;
        }
        return super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (getOwner().equals(kVar.getOwner()) && getName().equals(kVar.getName()) && getSignature().equals(kVar.getSignature()) && f.a(getBoundReceiver(), kVar.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof c5.g)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    public int hashCode() {
        int hashCode = getName().hashCode();
        return getSignature().hashCode() + ((hashCode + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // c5.g
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // c5.g
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        c5.b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        StringBuilder c6 = c.b.c("property ");
        c6.append(getName());
        c6.append(" (Kotlin reflection is not available)");
        return c6.toString();
    }

    @Override // y4.b
    public c5.g getReflected() {
        if (!this.syntheticJavaProperty) {
            return (c5.g) super.getReflected();
        }
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
    }

    public k(Object obj) {
        super(obj);
        this.syntheticJavaProperty = false;
    }

    public k(Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, (i6 & 1) == 1);
        this.syntheticJavaProperty = (i6 & 2) == 2;
    }
}
