package j5;

import java.io.IOException;
/* compiled from: RouteException.java */
/* loaded from: classes.dex */
public final class d extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public IOException f2117a;

    /* renamed from: b  reason: collision with root package name */
    public IOException f2118b;

    public d(IOException iOException) {
        super(iOException);
        this.f2117a = iOException;
        this.f2118b = iOException;
    }
}
