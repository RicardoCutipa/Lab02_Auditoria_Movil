package com.dayuwuxian.clean.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.dayuwuxian.clean.R$id;
import com.snaptube.ui.BaseSwappingHolder;
import o.bq0;
import o.e08;
import o.j50;
import o.oh2;
import o.wp0;
/* loaded from: classes2.dex */
public class CleanViewHolder extends BaseSwappingHolder {
    public MultiSelector b;
    public TextView c;
    public ImageView d;
    public TextView e;
    public TextView f;
    public View g;
    public ImageView h;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ oh2 a;

        public a(oh2 oh2Var) {
            this.a = oh2Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!bq0.f().i()) {
                return;
            }
            CleanViewHolder.this.b.tapSelection(CleanViewHolder.this);
            bq0.f().c(this.a.k(CleanViewHolder.this.getAdapterPosition()), CleanViewHolder.this.b.isSelected(CleanViewHolder.this.getAdapterPosition(), CleanViewHolder.this.getItemId()));
        }
    }

    public CleanViewHolder(View view, MultiSelector multiSelector, oh2 oh2Var) {
        super(view, multiSelector);
        this.c = (TextView) view.findViewById(R$id.duration);
        this.d = (ImageView) view.findViewById(R$id.cover);
        this.e = (TextView) view.findViewById(R$id.title);
        this.f = (TextView) view.findViewById(R$id.file_size_tv);
        this.g = view.findViewById(R$id.click_view);
        this.h = (ImageView) view.findViewById(R$id.media_icon);
        this.b = multiSelector;
        multiSelector.setSelectable(true);
        view.setOnClickListener(new a(oh2Var));
        setSelectionModeBackgroundDrawable(null);
    }

    public void R(j50 j50Var) {
        S(j50Var);
        this.g.setSelected(this.b.isSelected(getAdapterPosition(), getItemId()));
        if (j50Var.f == 2) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
    }

    public final void S(j50 j50Var) {
        String str;
        if (j50Var != null) {
            long d = j50Var.d() * 1000;
            if (d > 0) {
                str = e08.q(d);
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                this.c.setVisibility(8);
            } else {
                this.c.setText(str);
                this.c.setVisibility(0);
            }
            this.e.setText(j50Var.h());
            StringBuilder sb = new StringBuilder();
            sb.append(e08.m(j50Var.e()));
            sb.append("  |  ");
            sb.append(e08.g(j50Var.c()));
            this.f.setText(sb);
            if (this.e.getContext() instanceof wp0) {
                ((wp0) this.e.getContext()).P1(this.d, j50Var);
            }
        }
    }

    @Override // com.chad.library.adapter.base.viewholder.multiselect.SwappingHolder, com.chad.library.adapter.base.viewholder.multiselect.SelectableHolder
    public void setActivated(boolean z) {
        super.setActivated(z);
        this.g.setSelected(z);
    }
}
