package o;

import android.util.SparseArray;
import com.chad.library.adapter.base.viewholder.multiselect.SelectableHolder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class ay8 {
    public SparseArray a = new SparseArray();

    public void a(SelectableHolder selectableHolder, int i) {
        this.a.put(i, new WeakReference(selectableHolder));
    }

    public SelectableHolder b(int i) {
        WeakReference weakReference = (WeakReference) this.a.get(i);
        if (weakReference == null) {
            return null;
        }
        SelectableHolder selectableHolder = (SelectableHolder) weakReference.get();
        if (selectableHolder != null && selectableHolder.getAdapterPosition() == i) {
            return selectableHolder;
        }
        this.a.remove(i);
        return null;
    }

    public List c() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            SelectableHolder b = b(this.a.keyAt(i));
            if (b != null) {
                arrayList.add(b);
            }
        }
        return arrayList;
    }
}
