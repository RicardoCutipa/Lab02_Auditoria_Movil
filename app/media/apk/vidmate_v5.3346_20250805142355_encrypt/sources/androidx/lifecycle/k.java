package androidx.lifecycle;
/* compiled from: MutableLiveData.java */
/* loaded from: classes.dex */
public class k<T> extends LiveData<T> {
    @Override // androidx.lifecycle.LiveData
    public void d(T t6) {
        LiveData.a("setValue");
        this.e++;
        this.f163c = t6;
        c(null);
    }
}
