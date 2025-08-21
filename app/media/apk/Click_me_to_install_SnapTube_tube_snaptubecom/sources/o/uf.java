package o;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.zhihu.matisse.internal.entity.Album;
/* loaded from: classes5.dex */
public class uf extends x81 {
    public static final Uri j = MediaStore.Files.getContentUri("external");
    public static final String[] k = {"_id", "_display_name", "mime_type", "_size", IntentUtil.DURATION, "width", "height", "_data", "bucket_id"};
    public static final String[] l = {String.valueOf(1), String.valueOf(3)};
    public final boolean i;

    public uf(Context context, String str, String[] strArr, boolean z) {
        super(context, j, k, str, strArr, "date_modified DESC");
        this.i = z;
    }

    public static String[] d(String str) {
        return new String[]{String.valueOf(1), String.valueOf(3), str};
    }

    public static String[] e(int i, String str) {
        return new String[]{String.valueOf(i), str};
    }

    public static String[] f(int i, String str, long j2) {
        return new String[]{String.valueOf(i), str, String.valueOf(j2)};
    }

    private static String[] g(int i) {
        return new String[]{String.valueOf(i)};
    }

    public static String[] h(int i, long j2) {
        return new String[]{String.valueOf(i), String.valueOf(j2)};
    }

    public static x81 i(Context context, Album album, boolean z) {
        return j(context, album, z, c27.b());
    }

    public static x81 j(Context context, Album album, boolean z, c27 c27Var) {
        String[] d;
        String str;
        String str2;
        if (album.f()) {
            if (c27Var.d()) {
                d = g(1);
                str2 = "media_type=? AND _size>0";
            } else if (c27Var.e()) {
                d = h(3, c27Var.w);
                str2 = "media_type=? AND _size>0 AND duration>?";
            } else {
                d = l;
                str2 = "(media_type=? OR media_type=?) AND _size>0";
            }
        } else {
            if (c27Var.d()) {
                d = e(1, album.e());
                str = "media_type=? AND  bucket_id=? AND _size>0";
            } else if (c27Var.e()) {
                d = f(3, album.e(), c27Var.w);
                str = "media_type=? AND  bucket_id=? AND _size>0 AND duration>?";
            } else {
                d = d(album.e());
                str = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";
            }
            str2 = str;
            z = false;
        }
        return new uf(context, str2, d, z);
    }

    @Override // o.yu
    /* renamed from: b */
    public Cursor loadInBackground() {
        Cursor b = super.b();
        if (this.i && to4.e(getContext())) {
            MatrixCursor matrixCursor = new MatrixCursor(k);
            matrixCursor.addRow(new Object[]{-1L, "Capture", "", 0, 0, 0, 0, "", ""});
            return new MergeCursor(new Cursor[]{matrixCursor, b});
        }
        return b;
    }

    @Override // o.g54
    public void onContentChanged() {
    }
}
