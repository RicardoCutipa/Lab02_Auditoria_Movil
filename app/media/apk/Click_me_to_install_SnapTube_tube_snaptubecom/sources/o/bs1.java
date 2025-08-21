package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import java.io.File;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class bs1 extends RecyclerView.Adapter {
    public static final String c = PhoenixApplication.y().getString(R.string.storage);
    public List a;
    public c b;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!bs1.this.m(this.a) && bs1.this.b != null) {
                bs1.this.b.a(bs1.this.n());
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends RecyclerView.a0 {
        public View a;
        public TextView b;
        public ImageView c;

        public b(View view) {
            super(view);
            this.a = view;
            this.b = (TextView) view.findViewById(R.id.tv_name);
            this.c = (ImageView) view.findViewById(R.id.icon);
        }

        public void O(String str, boolean z, boolean z2) {
            int i;
            int color;
            Context context = this.a.getContext();
            ImageView imageView = this.c;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            imageView.setVisibility(i);
            TextView textView = this.b;
            if (z2) {
                str = bs1.c;
            }
            textView.setText(str);
            TextView textView2 = this.b;
            if (z) {
                color = ContextCompat.getColor(context, R.color.text_primary_color);
            } else {
                color = ContextCompat.getColor(context, R.color.text_secondary_color);
            }
            textView2.setTextColor(color);
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(String str);
    }

    public bs1(List list, c cVar) {
        this.a = list;
        this.b = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final boolean m(b bVar) {
        int size = this.a.size();
        int absoluteAdapterPosition = bVar.getAbsoluteAdapterPosition();
        int i = absoluteAdapterPosition + 1;
        if (i <= size && absoluteAdapterPosition != -1) {
            Iterator it2 = this.a.iterator();
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= i) {
                    break;
                }
                it2.next();
                i2 = i3;
            }
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
            notifyItemRangeRemoved(i, size);
            return false;
        }
        return true;
    }

    public final String n() {
        String str = File.separator;
        for (String str2 : this.a) {
            String str3 = File.separator;
            if (!str3.equals(str2)) {
                if (str2.startsWith(str3)) {
                    str = str2;
                } else {
                    str = rh2.i(str, str2);
                }
            }
        }
        return str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: o */
    public void onBindViewHolder(b bVar, int i) {
        boolean z;
        boolean z2 = true;
        if (bVar.getAdapterPosition() == getItemCount() - 1) {
            z = true;
        } else {
            z = false;
        }
        String str = (String) this.a.get(bVar.getAdapterPosition());
        if (bVar.getAdapterPosition() != 0) {
            z2 = false;
        }
        bVar.O(str, z, z2);
        if (z) {
            bVar.a.setOnClickListener(null);
        } else {
            bVar.a.setOnClickListener(new a(bVar));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: p */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_path_item, viewGroup, false));
    }

    public void q(List list) {
        this.a.clear();
        this.a.addAll(list);
        notifyDataSetChanged();
    }
}
