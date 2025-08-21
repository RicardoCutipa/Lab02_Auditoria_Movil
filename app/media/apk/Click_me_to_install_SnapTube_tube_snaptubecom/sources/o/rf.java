package o;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.snaptube.ad.guardian.GuardianManager;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.Album;
import java.util.HashMap;
import java.util.HashSet;
/* loaded from: classes5.dex */
public class rf extends x81 {
    public static final Uri i = MediaStore.Files.getContentUri("external");
    public static final String[] j = {"_id", "bucket_id", "bucket_display_name", "mime_type", "uri", GuardianManager.COUNT};
    public static final String[] k = {"_id", "bucket_id", "bucket_display_name", "mime_type", "COUNT(*) AS count"};
    public static final String[] l = {"_id", "bucket_id", "bucket_display_name", "mime_type"};
    public static final String[] m = {String.valueOf(1), String.valueOf(3)};

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public rf(android.content.Context r8, java.lang.String r9, java.lang.String[] r10) {
        /*
            r7 = this;
            android.net.Uri r2 = o.rf.i
            boolean r0 = d()
            if (r0 == 0) goto Lc
            java.lang.String[] r0 = o.rf.k
        La:
            r3 = r0
            goto Lf
        Lc:
            java.lang.String[] r0 = o.rf.l
            goto La
        Lf:
            java.lang.String r6 = "datetaken DESC"
            r0 = r7
            r1 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.rf.<init>(android.content.Context, java.lang.String, java.lang.String[]):void");
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT < 29) {
            return true;
        }
        return false;
    }

    public static String[] e(int i2, long j2) {
        return new String[]{String.valueOf(i2), String.valueOf(j2)};
    }

    public static String[] f(int i2) {
        return new String[]{String.valueOf(i2)};
    }

    public static Uri g(Cursor cursor) {
        Uri contentUri;
        long j2 = cursor.getLong(cursor.getColumnIndex("_id"));
        String string = cursor.getString(cursor.getColumnIndex("mime_type"));
        if (MimeType.isImage(string)) {
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (MimeType.isVideo(string)) {
            contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            contentUri = MediaStore.Files.getContentUri("external");
        }
        return ContentUris.withAppendedId(contentUri, j2);
    }

    public static x81 h(Context context) {
        return i(context, c27.b());
    }

    public static x81 i(Context context, c27 c27Var) {
        String str;
        String[] strArr;
        String str2;
        if (c27Var.d()) {
            if (d()) {
                str = "media_type=? AND _size>0) GROUP BY (bucket_id";
            } else {
                str = "media_type=? AND _size>0";
            }
            strArr = f(1);
        } else if (c27Var.e()) {
            if (d()) {
                str2 = "media_type=? AND _size>0 AND duration>?) GROUP BY (bucket_id";
            } else {
                str2 = "media_type=? AND _size>0 AND duration>?";
            }
            String str3 = str2;
            strArr = e(3, c27Var.w);
            str = str3;
        } else {
            if (d()) {
                str = "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id";
            } else {
                str = "(media_type=? OR media_type=?) AND _size>0";
            }
            strArr = m;
        }
        return new rf(context, str, strArr);
    }

    @Override // o.yu
    /* renamed from: b */
    public Cursor loadInBackground() {
        Uri uri;
        int i2;
        String uri2;
        long valueOf;
        Uri uri3;
        int i3;
        String uri4;
        Cursor b = super.b();
        String[] strArr = j;
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        if (d()) {
            MatrixCursor matrixCursor2 = new MatrixCursor(strArr);
            if (b != null) {
                i3 = 0;
                while (b.moveToNext()) {
                    long j2 = b.getLong(b.getColumnIndex("_id"));
                    long j3 = b.getLong(b.getColumnIndex("bucket_id"));
                    String string = b.getString(b.getColumnIndex("bucket_display_name"));
                    String string2 = b.getString(b.getColumnIndex("mime_type"));
                    Uri g = g(b);
                    int i4 = b.getInt(b.getColumnIndex(GuardianManager.COUNT));
                    matrixCursor2.addRow(new String[]{Long.toString(j2), Long.toString(j3), string, string2, g.toString(), String.valueOf(i4)});
                    i3 += i4;
                }
                if (b.moveToFirst()) {
                    uri3 = g(b);
                } else {
                    uri3 = null;
                }
            } else {
                uri3 = null;
                i3 = 0;
            }
            String str = Album.e;
            if (uri3 == null) {
                uri4 = null;
            } else {
                uri4 = uri3.toString();
            }
            matrixCursor.addRow(new String[]{str, str, "All", null, uri4, String.valueOf(i3)});
            return new MergeCursor(new Cursor[]{matrixCursor, matrixCursor2});
        }
        HashMap hashMap = new HashMap();
        if (b != null) {
            while (b.moveToNext()) {
                long j4 = b.getLong(b.getColumnIndex("bucket_id"));
                Long l2 = (Long) hashMap.get(Long.valueOf(j4));
                if (l2 == null) {
                    valueOf = 1L;
                } else {
                    valueOf = Long.valueOf(l2.longValue() + 1);
                }
                hashMap.put(Long.valueOf(j4), valueOf);
            }
        }
        MatrixCursor matrixCursor3 = new MatrixCursor(j);
        if (b != null && b.moveToFirst()) {
            uri = g(b);
            HashSet hashSet = new HashSet();
            i2 = 0;
            while (true) {
                long j5 = b.getLong(b.getColumnIndex("bucket_id"));
                if (!hashSet.contains(Long.valueOf(j5))) {
                    long j6 = b.getLong(b.getColumnIndex("_id"));
                    String string3 = b.getString(b.getColumnIndex("bucket_display_name"));
                    String string4 = b.getString(b.getColumnIndex("mime_type"));
                    Uri g2 = g(b);
                    long longValue = ((Long) hashMap.get(Long.valueOf(j5))).longValue();
                    matrixCursor3.addRow(new String[]{Long.toString(j6), Long.toString(j5), string3, string4, g2.toString(), String.valueOf(longValue)});
                    hashSet.add(Long.valueOf(j5));
                    i2 = (int) (i2 + longValue);
                }
                if (!b.moveToNext()) {
                    break;
                }
            }
        } else {
            uri = null;
            i2 = 0;
        }
        String str2 = Album.e;
        if (uri == null) {
            uri2 = null;
        } else {
            uri2 = uri.toString();
        }
        matrixCursor.addRow(new String[]{str2, str2, "All", null, uri2, String.valueOf(i2)});
        return new MergeCursor(new Cursor[]{matrixCursor, matrixCursor3});
    }

    @Override // o.g54
    public void onContentChanged() {
    }
}
