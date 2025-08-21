package com.snaptube.taskManager.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.util.SparseArray;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.util.Collection;
import java.util.LinkedHashSet;
import o.ag7;
import o.jd1;
/* loaded from: classes4.dex */
public class SnaptubeContentProvider extends ContentProvider {
    public static final Uri c = Uri.parse("content://com.snaptube.premium.provider.SnaptubeContentProvider");
    public static volatile SQLiteDatabase d;
    public final SparseArray a = new SparseArray();
    public final UriMatcher b = new UriMatcher(-1);

    /* loaded from: classes4.dex */
    public static final class a {
        public static final Uri a = Uri.parse(SnaptubeContentProvider.c + "/taskinfo");
    }

    public final void a() {
        if (d != null) {
            return;
        }
        synchronized (this) {
            try {
                if (d == null) {
                    d = new ag7(getContext(), c()).getWritableDatabase();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SQLiteDatabase b() {
        if (d == null) {
            a();
        }
        return d;
    }

    public final Collection c() {
        int size = this.a.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size);
        for (int i = 0; i < size; i++) {
            SparseArray sparseArray = this.a;
            linkedHashSet.add((jd1) sparseArray.get(sparseArray.keyAt(i)));
        }
        return linkedHashSet;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        a();
        return ((jd1) this.a.get(this.b.match(uri))).a(d, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        a();
        return uri.buildUpon().appendPath("_id").appendPath(String.valueOf(((jd1) this.a.get(this.b.match(uri))).d(d, uri, contentValues))).build();
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        TaskInfo.c cVar = new TaskInfo.c();
        this.b.addURI("com.snaptube.premium.provider.SnaptubeContentProvider", "taskinfo", 1);
        this.a.append(1, cVar);
        this.b.addURI("com.snaptube.premium.provider.SnaptubeContentProvider", "taskinfo/*", 2);
        this.a.append(2, cVar);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        a();
        Cursor g = ((jd1) this.a.get(this.b.match(uri))).g(d, uri, strArr, str, strArr2, str2);
        g.setNotificationUri(getContext().getContentResolver(), uri);
        return g;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        a();
        return ((jd1) this.a.get(this.b.match(uri))).h(d, uri, contentValues, str, strArr);
    }
}
