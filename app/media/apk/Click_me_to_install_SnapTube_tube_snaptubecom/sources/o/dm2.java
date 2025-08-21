package o;

import io.intercom.android.sdk.views.holder.AttributeType;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes2.dex */
public class dm2 implements cm2 {
    public final String a;
    public final int b;

    public dm2(String str, int i) {
        this.a = str;
        this.b = i;
    }

    @Override // o.cm2
    public int a() {
        return this.b;
    }

    @Override // o.cm2
    public String b() {
        if (this.b == 0) {
            return "";
        }
        g();
        return this.a;
    }

    @Override // o.cm2
    public long c() {
        if (this.b == 0) {
            return 0L;
        }
        String f = f();
        try {
            return Long.valueOf(f).longValue();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", f, PubnativeRequest.Parameters.LONG), e);
        }
    }

    @Override // o.cm2
    public double d() {
        if (this.b == 0) {
            return 0.0d;
        }
        String f = f();
        try {
            return Double.valueOf(f).doubleValue();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", f, "double"), e);
        }
    }

    @Override // o.cm2
    public boolean e() {
        if (this.b == 0) {
            return false;
        }
        String f = f();
        if (e11.f.matcher(f).matches()) {
            return true;
        }
        if (e11.g.matcher(f).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", f, AttributeType.BOOLEAN));
    }

    public final String f() {
        return b().trim();
    }

    public final void g() {
        if (this.a != null) {
            return;
        }
        throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
    }
}
