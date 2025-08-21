package o;

import android.util.SparseArray;
import android.view.View;
import androidx.preference.R$id;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
public class r26 extends RecyclerView.a0 {
    public final SparseArray a;
    public boolean b;
    public boolean c;

    public r26(View view) {
        super(view);
        SparseArray sparseArray = new SparseArray(4);
        this.a = sparseArray;
        sparseArray.put(16908310, view.findViewById(16908310));
        sparseArray.put(16908304, view.findViewById(16908304));
        sparseArray.put(16908294, view.findViewById(16908294));
        int i = R$id.icon_frame;
        sparseArray.put(i, view.findViewById(i));
        sparseArray.put(16908350, view.findViewById(16908350));
    }

    public View O(int i) {
        View view = (View) this.a.get(i);
        if (view != null) {
            return view;
        }
        View findViewById = this.itemView.findViewById(i);
        if (findViewById != null) {
            this.a.put(i, findViewById);
        }
        return findViewById;
    }

    public boolean P() {
        return this.b;
    }

    public boolean Q() {
        return this.c;
    }

    public void R(boolean z) {
        this.b = z;
    }

    public void S(boolean z) {
        this.c = z;
    }
}
