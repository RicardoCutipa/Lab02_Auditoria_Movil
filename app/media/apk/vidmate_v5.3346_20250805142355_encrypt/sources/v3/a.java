package v3;
/* compiled from: Flowable.java */
/* loaded from: classes.dex */
public abstract class a<T> implements t5.a<T> {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4548a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public final void a(b<? super T> bVar) {
        if (bVar != null) {
            try {
                b(bVar);
                return;
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                c1.a.o(th);
                m4.a.b(th);
                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                nullPointerException.initCause(th);
                throw nullPointerException;
            }
        }
        throw new NullPointerException("s is null");
    }

    public abstract void b(t5.b<? super T> bVar);
}
