package o;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.TreeSet;
/* loaded from: classes4.dex */
public class zc2 {
    public static Uri a() {
        return Uri.parse("content://com.facebook.katana.provider.PlatformProvider/versions");
    }

    public static TreeSet b() {
        ProviderInfo providerInfo;
        TreeSet treeSet = new TreeSet();
        Context appContext = GlobalConfig.getAppContext();
        ContentResolver contentResolver = appContext.getContentResolver();
        String[] strArr = {"version"};
        Uri a = a();
        Cursor cursor = null;
        try {
            try {
                providerInfo = appContext.getPackageManager().resolveContentProvider("com.facebook.katana.provider.PlatformProvider", 0);
            } catch (RuntimeException e) {
                ProductionEnv.errorLog("FacebookHelper", "Failed to query content resolver.", e);
                providerInfo = null;
            }
            if (providerInfo != null) {
                try {
                    cursor = contentResolver.query(a, strArr, null, null, null);
                } catch (IllegalArgumentException | NullPointerException | SecurityException unused) {
                    ProductionEnv.errorLog("FacebookHelper", "Failed to query content resolver.");
                }
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        treeSet.add(Integer.valueOf(cursor.getInt(cursor.getColumnIndex("version"))));
                    }
                }
            }
            return treeSet;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
