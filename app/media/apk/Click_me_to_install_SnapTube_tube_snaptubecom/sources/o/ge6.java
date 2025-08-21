package o;

import android.database.Cursor;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes5.dex */
public abstract class ge6 extends RecyclerView.Adapter {
    public Cursor a;
    public int b;

    public ge6(Cursor cursor) {
        setHasStableIds(true);
        m(cursor);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (k(this.a)) {
            return this.a.getCount();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (k(this.a)) {
            if (this.a.moveToPosition(i)) {
                return this.a.getLong(this.b);
            }
            throw new IllegalStateException("Could not move cursor to position " + i + " when trying to get an item id");
        }
        throw new IllegalStateException("Cannot lookup item id when cursor is in invalid state.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.a.moveToPosition(i)) {
            return j(i, this.a);
        }
        throw new IllegalStateException("Could not move cursor to position " + i + " when trying to get item view type.");
    }

    public Cursor i() {
        return this.a;
    }

    public abstract int j(int i, Cursor cursor);

    public final boolean k(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            return true;
        }
        return false;
    }

    public abstract void l(RecyclerView.a0 a0Var, Cursor cursor);

    public void m(Cursor cursor) {
        if (cursor == this.a) {
            return;
        }
        if (cursor != null) {
            this.a = cursor;
            this.b = cursor.getColumnIndexOrThrow("_id");
            notifyDataSetChanged();
            return;
        }
        notifyItemRangeRemoved(0, getItemCount());
        this.a = null;
        this.b = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        if (k(this.a)) {
            if (this.a.moveToPosition(i)) {
                l(a0Var, this.a);
                return;
            }
            throw new IllegalStateException("Could not move cursor to position " + i + " when trying to bind view holder");
        }
        throw new IllegalStateException("Cannot bind view holder when cursor is in invalid state.");
    }
}
