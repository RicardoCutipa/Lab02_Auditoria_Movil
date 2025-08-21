package com.snaptube.premium.share.view.itemview;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.snaptube.premium.share.view.itemview.SysShareItemView;
import java.util.List;
import o.jk1;
import o.y67;
/* loaded from: classes4.dex */
public class SysSharePagerView extends FrameLayout {
    public RecyclerView a;
    public SysShareItemView.b b;

    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.l {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public boolean f;

        public a(Context context) {
            this.e = jk1.b(context, 24);
            int b = jk1.b(context, 4);
            this.a = b;
            this.b = b;
            this.c = b * 2;
            this.d = b * 2;
            this.f = context.getResources().getBoolean(R.bool.is_right_to_left);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int i = this.a;
            rect.left = i;
            int i2 = this.b;
            rect.right = i2;
            rect.top = this.e;
            if (this.f) {
                if (childAdapterPosition % 5 == 0) {
                    rect.left = i;
                    rect.right = this.c;
                } else if ((childAdapterPosition + 1) % 5 == 0) {
                    rect.left = this.d;
                    rect.right = i2;
                }
            } else if (childAdapterPosition % 5 == 0) {
                rect.left = this.c;
                rect.right = i2;
            } else if ((childAdapterPosition + 1) % 5 == 0) {
                rect.left = i;
                rect.right = this.d;
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends RecyclerView.Adapter {
        public List a;

        /* loaded from: classes4.dex */
        public class a extends RecyclerView.a0 {
            public a(View view) {
                super(view);
            }
        }

        public b(List list) {
            this.a = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List list = this.a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public final y67 i(int i) {
            if (i >= 0 && i < getItemCount()) {
                return (y67) this.a.get(i);
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
            ((SysShareItemView) a0Var.itemView).c(i(i), SysSharePagerView.this.b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new a(new SysShareItemView(viewGroup.getContext()));
        }
    }

    public SysSharePagerView(@NonNull Context context) {
        super(context);
        c(context);
    }

    public SysSharePagerView b(List list, SysShareItemView.b bVar) {
        this.b = bVar;
        this.a.setAdapter(new b(list));
        return this;
    }

    public final void c(Context context) {
        RecyclerView recyclerView = new RecyclerView(context);
        this.a = recyclerView;
        addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        this.a.setLayoutManager(new GridLayoutManager(context, 5));
        this.a.addItemDecoration(new a(context));
    }

    public SysSharePagerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context);
    }

    public SysSharePagerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(context);
    }
}
