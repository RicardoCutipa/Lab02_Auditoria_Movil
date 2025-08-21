package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.zhihu.matisse.R$attr;
import com.zhihu.matisse.R$dimen;
import com.zhihu.matisse.R$id;
import com.zhihu.matisse.R$layout;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.ui.MediaSelectionFragment;
/* loaded from: classes5.dex */
public class vf extends CursorAdapter {
    public final Drawable a;
    public final c27 b;
    public final Context c;

    public vf(Context context, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.c = context;
        this.b = c27.b();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.album_thumbnail_placeholder});
        this.a = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        int i;
        Album i2 = Album.i(cursor);
        ((TextView) view.findViewById(R$id.album_name)).setText(i2.d(context));
        ((TextView) view.findViewById(R$id.album_media_count)).setText(String.valueOf(i2.b()));
        TextView textView = (TextView) view.findViewById(R$id.album_select_count);
        int i3 = 8;
        if (this.b.z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        if (this.b.z) {
            Context context2 = this.c;
            if (context2 instanceof MediaSelectionFragment.a) {
                int i4 = ((MediaSelectionFragment.a) context2).j().i(i2.e());
                if (i4 > 0) {
                    i3 = 0;
                }
                textView.setVisibility(i3);
                textView.setText(String.valueOf(i4));
            }
        }
        this.b.f540o.b(context, context.getResources().getDimensionPixelSize(R$dimen.media_grid_size), this.a, (ImageView) view.findViewById(R$id.album_cover), i2.c());
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(R$layout.album_list_item, viewGroup, false);
    }
}
