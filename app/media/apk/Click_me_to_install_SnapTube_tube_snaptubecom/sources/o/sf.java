package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zhihu.matisse.R$attr;
import com.zhihu.matisse.R$dimen;
import com.zhihu.matisse.R$id;
import com.zhihu.matisse.R$layout;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.IncapableCause;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.ui.widget.CheckView;
import com.zhihu.matisse.internal.ui.widget.MediaGrid;
/* loaded from: classes5.dex */
public class sf extends ge6 implements MediaGrid.c {
    public final a27 c;
    public final Drawable d;
    public c27 e;
    public c f;
    public e g;
    public RecyclerView h;
    public int i;
    public Context j;

    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getContext() instanceof f) {
                ((f) view.getContext()).t();
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class b extends RecyclerView.a0 {
        public TextView a;

        public b(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.hint);
        }
    }

    /* loaded from: classes5.dex */
    public interface c {
        void onUpdate();
    }

    /* loaded from: classes5.dex */
    public static class d extends RecyclerView.a0 {
        public MediaGrid a;

        public d(View view) {
            super(view);
            this.a = (MediaGrid) view;
        }
    }

    /* loaded from: classes5.dex */
    public interface e {
        void h2(Album album, Item item, int i);
    }

    /* loaded from: classes5.dex */
    public interface f {
        void t();
    }

    public sf(Context context, a27 a27Var, RecyclerView recyclerView) {
        super(null);
        this.j = context;
        this.e = c27.b();
        this.c = a27Var;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.item_placeholder});
        this.d = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        this.h = recyclerView;
    }

    @Override // com.zhihu.matisse.internal.ui.widget.MediaGrid.c
    public void b(ImageView imageView, Item item, RecyclerView.a0 a0Var) {
        c27 c27Var = this.e;
        if (c27Var.v && !c27Var.z) {
            e eVar = this.g;
            if (eVar != null) {
                eVar.h2(null, item, a0Var.getAdapterPosition());
            }
        } else if (this.c.k(item)) {
            this.c.q(item);
            q();
        } else if (n(a0Var.itemView.getContext(), item)) {
            this.c.a(item);
            q();
        }
    }

    @Override // com.zhihu.matisse.internal.ui.widget.MediaGrid.c
    public void d(ImageView imageView, Item item, RecyclerView.a0 a0Var) {
        e eVar = this.g;
        if (eVar != null) {
            eVar.h2(null, item, a0Var.getAdapterPosition());
        }
    }

    @Override // com.zhihu.matisse.internal.ui.widget.MediaGrid.c
    public void h(CheckView checkView, Item item, RecyclerView.a0 a0Var) {
        if (this.e.f) {
            if (this.c.e(item) == Integer.MIN_VALUE) {
                if (n(a0Var.itemView.getContext(), item)) {
                    this.c.a(item);
                    q();
                    return;
                }
                return;
            }
            this.c.q(item);
            q();
        } else if (this.c.k(item)) {
            this.c.q(item);
            q();
        } else if (n(a0Var.itemView.getContext(), item)) {
            this.c.a(item);
            q();
        }
    }

    @Override // o.ge6
    public int j(int i, Cursor cursor) {
        if (Item.f(cursor).b()) {
            return 1;
        }
        return 2;
    }

    @Override // o.ge6
    public void l(RecyclerView.a0 a0Var, Cursor cursor) {
        Drawable.ConstantState constantState;
        a0Var.itemView.getContext();
        if (a0Var instanceof b) {
            b bVar = (b) a0Var;
            Drawable[] compoundDrawables = bVar.a.getCompoundDrawables();
            TypedArray obtainStyledAttributes = a0Var.itemView.getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.capture_textColor});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            for (int i = 0; i < compoundDrawables.length; i++) {
                Drawable drawable = compoundDrawables[i];
                if (drawable != null && (constantState = drawable.getConstantState()) != null) {
                    Drawable mutate = constantState.newDrawable().mutate();
                    mutate.setColorFilter(color, PorterDuff.Mode.SRC_IN);
                    mutate.setBounds(drawable.getBounds());
                    compoundDrawables[i] = mutate;
                }
            }
            bVar.a.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        } else if (a0Var instanceof d) {
            d dVar = (d) a0Var;
            Item f2 = Item.f(cursor);
            dVar.a.g(new MediaGrid.d(o(dVar.a.getContext()), this.d, this.e.f, a0Var));
            dVar.a.c(f2, this.e.t);
            dVar.a.setOnMediaGridClickListener(this);
            t(f2, dVar.a);
        }
    }

    public final boolean n(Context context, Item item) {
        IncapableCause j = this.c.j(item);
        IncapableCause.a(context, j);
        if (j == null) {
            return true;
        }
        return false;
    }

    public final int o(Context context) {
        if (this.i == 0) {
            int spanCount = ((GridLayoutManager) this.h.getLayoutManager()).getSpanCount();
            int dimensionPixelSize = (context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDimensionPixelSize(R$dimen.media_grid_spacing) * (spanCount - 1))) / spanCount;
            this.i = dimensionPixelSize;
            this.i = (int) (dimensionPixelSize * this.e.n);
        }
        return this.i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getContext();
        if (i == 1) {
            b bVar = new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.photo_capture_item, viewGroup, false));
            bVar.itemView.setOnClickListener(new a());
            return bVar;
        } else if (i == 2) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.media_grid_item, viewGroup, false));
        } else {
            return null;
        }
    }

    public boolean p() {
        Cursor i = i();
        if (i == null || !i.moveToFirst()) {
            return false;
        }
        while (this.c.k(Item.f(i))) {
            if (!i.moveToNext()) {
                return true;
            }
        }
        return false;
    }

    public final void q() {
        notifyDataSetChanged();
        c cVar = this.f;
        if (cVar != null) {
            cVar.onUpdate();
        }
    }

    public void r(c cVar) {
        this.f = cVar;
    }

    public void s(e eVar) {
        this.g = eVar;
    }

    public final void t(Item item, MediaGrid mediaGrid) {
        if (this.e.f) {
            int e2 = this.c.e(item);
            if (e2 > 0) {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(e2);
            } else if (this.c.l()) {
                mediaGrid.setCheckEnabled(false);
                mediaGrid.setCheckedNum(Integer.MIN_VALUE);
            } else {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(e2);
            }
        } else if (this.c.k(item)) {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(true);
        } else if (this.c.l()) {
            mediaGrid.setCheckEnabled(false);
            mediaGrid.setChecked(false);
        } else {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(false);
        }
    }

    public void v(boolean z) {
        Cursor i = i();
        if (i != null && i.moveToFirst()) {
            do {
                Item f2 = Item.f(i);
                if (z) {
                    this.c.a(f2);
                } else {
                    this.c.q(f2);
                }
            } while (i.moveToNext());
            q();
        }
    }

    public void u(vf5 vf5Var) {
    }
}
