package o;

import android.database.Cursor;
import android.widget.Filter;
/* loaded from: classes.dex */
public class w81 extends Filter {
    public a a;

    /* loaded from: classes.dex */
    public interface a {
        void a(Cursor cursor);

        CharSequence d(Cursor cursor);

        Cursor e(CharSequence charSequence);

        Cursor f();
    }

    public w81(a aVar) {
        this.a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.a.d((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor e = this.a.e(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (e != null) {
            filterResults.count = e.getCount();
            filterResults.values = e;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor f = this.a.f();
        Object obj = filterResults.values;
        if (obj != null && obj != f) {
            this.a.a((Cursor) obj);
        }
    }
}
