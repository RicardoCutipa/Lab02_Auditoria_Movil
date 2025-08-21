package retrofit2;

import java.io.IOException;
import o.di6;
import o.l38;
/* loaded from: classes5.dex */
public interface Call<T> extends Cloneable {
    void cancel();

    /* renamed from: clone */
    Call<T> mo543clone();

    void enqueue(Callback<T> callback);

    Response<T> execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    di6 request();

    l38 timeout();
}
