package com.wandoujia.base.utils;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.bu0;
import o.cr3;
import o.dd8;
import o.e44;
import o.jd3;
import o.k24;
import o.nn1;
import o.oy2;
import o.tu2;
import o.vu2;
import o.wq7;
import o.zd0;
/* loaded from: classes4.dex */
public final class MediaUtilsV30 {
    public static final MediaUtilsV30 a = new MediaUtilsV30();
    public static int b = 100;
    public static int c = 101;
    public static int d = 100;

    public static final void d(Activity activity, List list, List list2) {
        if (list2.isEmpty()) {
            return;
        }
        list.addAll(g(activity, list2));
    }

    public static final Uri f(Context context, String str) {
        Cursor cursor;
        ContentResolver contentResolver;
        Uri uri;
        cr3.f(context, "context");
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        try {
            contentResolver = context.getContentResolver();
        } catch (Throwable th) {
            th = th;
            cursor = null;
        }
        if (contentResolver == null) {
            jd3.a(null);
            return null;
        }
        cursor = contentResolver.query(MediaStore.Files.getContentUri("external"), new String[]{"_id", "mime_type"}, "_data = ?", new String[]{str}, null);
        if (cursor != null) {
            try {
                if (cursor.moveToFirst()) {
                    long j = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
                    String string = cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
                    cr3.e(string, "mimeType");
                    if (wq7.M(string, "image/", false, 2, null)) {
                        uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if (wq7.M(string, "video/", false, 2, null)) {
                        uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if (wq7.M(string, "audio/", false, 2, null)) {
                        uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    } else {
                        uri = null;
                    }
                    if (uri != null) {
                        Uri withAppendedId = ContentUris.withAppendedId(uri, j);
                        bu0.a(cursor, null);
                        return withAppendedId;
                    }
                }
                dd8 dd8Var = dd8.a;
                bu0.a(cursor, null);
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    jd3.a(cursor);
                }
            }
        }
        return null;
    }

    public static final List g(Context context, List list) {
        ContentResolver contentResolver;
        Uri uri;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            contentResolver = context.getContentResolver();
        } catch (Throwable th) {
            th = th;
        }
        if (contentResolver == null) {
            return arrayList;
        }
        int size = list.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = "?";
        }
        Cursor query = contentResolver.query(MediaStore.Files.getContentUri("external"), new String[]{"_id", "mime_type"}, "_data IN (" + ArraysKt___ArraysKt.M(strArr, RequestTimeModel.DELIMITER, null, null, 0, null, null, 62, null) + ")", (String[]) list.toArray(new String[0]), null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    long j = query.getLong(query.getColumnIndexOrThrow("_id"));
                    String string = query.getString(query.getColumnIndexOrThrow("mime_type"));
                    cr3.e(string, "mimeType");
                    if (wq7.M(string, "image/", false, 2, null)) {
                        uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if (wq7.M(string, "video/", false, 2, null)) {
                        uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if (wq7.M(string, "audio/", false, 2, null)) {
                        uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    } else {
                        uri = null;
                    }
                    if (uri != null) {
                        Uri withAppendedId = ContentUris.withAppendedId(uri, j);
                        cr3.e(withAppendedId, "withAppendedId(contentUri, id)");
                        arrayList.add(withAppendedId);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                    try {
                        th.printStackTrace();
                        return arrayList;
                    } finally {
                        jd3.a(cursor);
                    }
                }
            }
            dd8 dd8Var = dd8.a;
            bu0.a(query, null);
        }
        jd3.a(query);
        return arrayList;
    }

    public static final void h(Activity activity, List list, vu2 vu2Var, tu2 tu2Var) {
        PendingIntent createDeleteRequest;
        cr3.f(activity, "activity");
        cr3.f(vu2Var, "success");
        cr3.f(tu2Var, "fail");
        AppCompatActivity appCompatActivity = null;
        if (list != null && !list.isEmpty()) {
            try {
                createDeleteRequest = MediaStore.createDeleteRequest(activity.getContentResolver(), list);
                cr3.e(createDeleteRequest, "createDeleteRequest(contentResolver, files)");
                if (activity instanceof AppCompatActivity) {
                    appCompatActivity = (AppCompatActivity) activity;
                }
                if (appCompatActivity != null) {
                    ResultFragmentKt.c(appCompatActivity, b, createDeleteRequest, vu2Var, tu2Var);
                    return;
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        vu2Var.invoke(null);
    }

    public static final void i(Activity activity, List list, vu2 vu2Var, tu2 tu2Var) {
        PendingIntent createWriteRequest;
        cr3.f(activity, "activity");
        cr3.f(vu2Var, "success");
        cr3.f(tu2Var, "fail");
        AppCompatActivity appCompatActivity = null;
        if (list != null && !list.isEmpty()) {
            try {
                createWriteRequest = MediaStore.createWriteRequest(activity.getContentResolver(), list);
                cr3.e(createWriteRequest, "createWriteRequest(contentResolver, files)");
                if (activity instanceof AppCompatActivity) {
                    appCompatActivity = (AppCompatActivity) activity;
                }
                if (appCompatActivity != null) {
                    ResultFragmentKt.c(appCompatActivity, c, createWriteRequest, vu2Var, tu2Var);
                    return;
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        vu2Var.invoke(null);
    }

    public static final void j(List list, Activity activity, tu2 tu2Var, tu2 tu2Var2) {
        cr3.f(list, "filePaths");
        if (!list.isEmpty() && activity != null) {
            zd0.d(oy2.a, nn1.b(), null, new MediaUtilsV30$updateMediaItemsWithPermission$3(list, activity, tu2Var2, tu2Var, null), 2, null);
        }
    }

    public final List c(List list, Activity activity) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i = d;
        if (size > i) {
            for (List list2 : e44.a(list, i)) {
                cr3.e(list2, "subPathList");
                d(activity, arrayList, list2);
            }
        } else {
            d(activity, arrayList, list);
        }
        return arrayList;
    }

    public final void e(Activity activity, List list, tu2 tu2Var) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a2;
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (a2 = k24.a(appCompatActivity)) != null) {
            zd0.d(a2, nn1.b(), null, new MediaUtilsV30$deleteByDocumentFile$1(list, tu2Var, null), 2, null);
        }
    }
}
