package o;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
/* loaded from: classes3.dex */
public abstract class ej3 {
    public static final String a = Environment.DIRECTORY_PICTURES;

    public static final void a(Uri uri, Context context, ContentResolver contentResolver, File file) {
        ContentValues contentValues = new ContentValues();
        if (Build.VERSION.SDK_INT < 29) {
            if (file != null) {
                contentValues.put("_size", Long.valueOf(file.length()));
            }
            contentResolver.update(uri, contentValues, null, null);
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
            return;
        }
        contentValues.put("is_pending", (Integer) 0);
        contentResolver.update(uri, contentValues, null, null);
    }

    public static final String b(String str) {
        String lowerCase = str.toLowerCase();
        cr3.e(lowerCase, "this as java.lang.String).toLowerCase()");
        if (wq7.w(lowerCase, ".png", false, 2, null)) {
            return "image/png";
        }
        if (!wq7.w(lowerCase, ".jpg", false, 2, null) && !wq7.w(lowerCase, ".jpeg", false, 2, null)) {
            if (wq7.w(lowerCase, ".webp", false, 2, null)) {
                return "image/webp";
            }
            if (!wq7.w(lowerCase, ".gif", false, 2, null)) {
                return null;
            }
            return "image/gif";
        }
        return "image/jpeg";
    }

    public static final Uri c(ContentResolver contentResolver, String str, String str2, zj5 zj5Var) {
        Uri uri;
        String str3;
        ContentValues contentValues = new ContentValues();
        String b = b(str);
        if (b != null) {
            contentValues.put("mime_type", b);
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        contentValues.put("date_added", Long.valueOf(currentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(currentTimeMillis));
        int i = 1;
        if (Build.VERSION.SDK_INT >= 29) {
            if (str2 != null) {
                str3 = a + "/" + str2;
            } else {
                str3 = a;
            }
            contentValues.put("_display_name", str);
            contentValues.put("relative_path", str3);
            contentValues.put("is_pending", (Integer) 1);
            uri = MediaStore.Images.Media.getContentUri("external_primary");
            cr3.e(uri, "getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)");
        } else {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(a);
            if (str2 != null) {
                externalStoragePublicDirectory = new File(externalStoragePublicDirectory, str2);
            }
            if (!externalStoragePublicDirectory.exists() && !externalStoragePublicDirectory.mkdirs()) {
                ProductionEnv.errorLog("ImageExt", "save: error: can't create Pictures directory");
                return null;
            }
            File file = new File(externalStoragePublicDirectory, str);
            String h = ui2.h(file);
            String g = ui2.g(file);
            String absolutePath = file.getAbsolutePath();
            cr3.e(absolutePath, "imageFile.absolutePath");
            Uri e = e(contentResolver, absolutePath);
            while (e != null) {
                int i2 = i + 1;
                File file2 = new File(externalStoragePublicDirectory, h + "(" + i + ")." + g);
                String absolutePath2 = file2.getAbsolutePath();
                cr3.e(absolutePath2, "imageFile.absolutePath");
                Uri e2 = e(contentResolver, absolutePath2);
                i = i2;
                file = file2;
                e = e2;
            }
            contentValues.put("_display_name", file.getName());
            String absolutePath3 = file.getAbsolutePath();
            ProductionEnv.v("ImageExt", "save file: " + absolutePath3);
            contentValues.put("_data", absolutePath3);
            if (zj5Var != null) {
                zj5Var.b(file);
            }
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            cr3.e(uri, "EXTERNAL_CONTENT_URI");
        }
        return contentResolver.insert(uri, contentValues);
    }

    public static final OutputStream d(Uri uri, ContentResolver contentResolver) {
        try {
            return contentResolver.openOutputStream(uri);
        } catch (FileNotFoundException e) {
            ProductionEnv.errorLog("ImageExt", "save: open stream error: " + e);
            return null;
        }
    }

    public static final Uri e(ContentResolver contentResolver, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return null;
        }
        File file = new File(str);
        if (file.canRead() && file.exists()) {
            ProductionEnv.v("ImageExt", "query: path: " + str + " exists");
            return Uri.fromFile(file);
        }
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Cursor query = contentResolver.query(uri, new String[]{"_id", "_data"}, "_data == ?", new String[]{str}, null);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    Uri withAppendedId = ContentUris.withAppendedId(uri, query.getLong(query.getColumnIndexOrThrow("_id")));
                    cr3.e(withAppendedId, "withAppendedId(collection, id)");
                    ProductionEnv.v("ImageExt", "query: path: " + str + " exists uri: " + withAppendedId);
                    bu0.a(query, null);
                    return withAppendedId;
                }
                dd8 dd8Var = dd8.a;
                bu0.a(query, null);
            } finally {
            }
        }
        return null;
    }

    public static final Uri f(InputStream inputStream, Context context, String str, String str2) {
        cr3.f(inputStream, "<this>");
        cr3.f(context, "context");
        cr3.f(str, "fileName");
        ContentResolver contentResolver = context.getContentResolver();
        zj5 zj5Var = new zj5(null, 1, null);
        cr3.e(contentResolver, "resolver");
        Uri c = c(contentResolver, str, str2, zj5Var);
        if (c == null) {
            ProductionEnv.w("ImageExt", "insert: error: uri == null");
            return null;
        }
        OutputStream d = d(c, contentResolver);
        if (d == null) {
            return null;
        }
        try {
            ye0.b(inputStream, d, 0, 2, null);
            a(c, context, contentResolver, zj5Var.a());
            dd8 dd8Var = dd8.a;
            bu0.a(inputStream, null);
            bu0.a(d, null);
            return c;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bu0.a(d, th);
                throw th2;
            }
        }
    }
}
