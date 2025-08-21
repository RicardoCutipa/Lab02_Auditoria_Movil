package g3;

import com.nemo.vidmate.MyApplication;
import java.util.ArrayList;
/* compiled from: Analytics.java */
/* loaded from: classes.dex */
public final class f extends ArrayList<ArrayList<String>> {

    /* renamed from: a  reason: collision with root package name */
    public String f1519a;

    /* renamed from: b  reason: collision with root package name */
    public String f1520b;

    public f() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        this.f1519a = System.currentTimeMillis() + "." + MyApplication.f1033i;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h((ArrayList) obj);
        return true;
    }

    public final void h(ArrayList arrayList) {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        super.add(arrayList);
    }
}
