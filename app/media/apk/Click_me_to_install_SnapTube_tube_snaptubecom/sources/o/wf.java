package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CursorAdapter;
import android.widget.TextView;
import com.zhihu.matisse.R$attr;
import com.zhihu.matisse.R$dimen;
import com.zhihu.matisse.internal.entity.Album;
/* loaded from: classes5.dex */
public class wf {
    public CursorAdapter a;
    public TextView b;
    public androidx.appcompat.widget.o c;
    public AdapterView.OnItemSelectedListener d;

    /* loaded from: classes5.dex */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            wf.this.e(adapterView.getContext(), i);
            if (wf.this.d != null) {
                wf.this.d.onItemSelected(adapterView, view, i, j);
            }
        }
    }

    /* loaded from: classes5.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int count;
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R$dimen.album_item_height);
            androidx.appcompat.widget.o oVar = wf.this.c;
            if (wf.this.a.getCount() > 6) {
                count = dimensionPixelSize * 6;
            } else {
                count = dimensionPixelSize * wf.this.a.getCount();
            }
            oVar.p0(count);
            wf.this.c.a();
        }
    }

    public wf(Context context) {
        androidx.appcompat.widget.o oVar = new androidx.appcompat.widget.o(context, null, R$attr.listPopupWindowStyle);
        this.c = oVar;
        oVar.r0(true);
        float f = context.getResources().getDisplayMetrics().density;
        this.c.m0((int) (216.0f * f));
        this.c.g((int) (16.0f * f));
        this.c.o((int) (f * (-48.0f)));
        this.c.t0(new a());
    }

    public final void e(Context context, int i) {
        this.c.dismiss();
        Cursor cursor = this.a.getCursor();
        cursor.moveToPosition(i);
        String d = Album.i(cursor).d(context);
        if (this.b.getVisibility() == 0) {
            this.b.setText(d);
        } else if (br5.a()) {
            this.b.setAlpha(0.0f);
            this.b.setVisibility(0);
            this.b.setText(d);
            this.b.animate().alpha(1.0f).setDuration(context.getResources().getInteger(17694722)).start();
        } else {
            this.b.setVisibility(0);
            this.b.setText(d);
        }
    }

    public void f(CursorAdapter cursorAdapter) {
        this.c.y(cursorAdapter);
        this.a = cursorAdapter;
    }

    public void g(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.d = onItemSelectedListener;
    }

    public void h(View view) {
        this.c.k0(view);
    }

    public void i(TextView textView) {
        this.b = textView;
        Drawable drawable = textView.getCompoundDrawables()[2];
        TypedArray obtainStyledAttributes = this.b.getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.album_element_color});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        drawable.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        this.b.setVisibility(8);
        this.b.setOnClickListener(new b());
        TextView textView2 = this.b;
        textView2.setOnTouchListener(this.c.V(textView2));
    }

    public void j(Context context, int i) {
        this.c.x0(i);
        e(context, i);
    }
}
