package o;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.UriPermission;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import androidx.fragment.app.Fragment;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.PropertyReference0Impl;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
import snap.clean.boost.fast.security.master.ktx.Preference;
/* loaded from: classes5.dex */
public final class fr0 {
    public static final a a = new a(null);
    public static final Uri b;
    public static final Uri c;

    /* loaded from: classes5.dex */
    public static final class a {
        public static final /* synthetic */ rx3[] a = {ve6.h(new PropertyReference0Impl(a.class, "isOverallScanWorkerSucceed", "<v#0>", 0))};

        public a() {
        }

        public static final boolean c(Preference preference) {
            return ((Boolean) preference.d(null, a[0])).booleanValue();
        }

        public final long a(ContentResolver contentResolver, boolean z, kotlin.collections.c cVar) {
            cr3.f(contentResolver, "contentResolver");
            cr3.f(cVar, "queue");
            Uri uri = (Uri) cVar.removeFirst();
            Cursor query = contentResolver.query(uri, new String[]{"_display_name", "mime_type", "document_id", "_size"}, null, null, null);
            long j = 0;
            if (query != null) {
                int columnIndex = query.getColumnIndex("_display_name");
                int columnIndex2 = query.getColumnIndex("document_id");
                int columnIndex3 = query.getColumnIndex("mime_type");
                int columnIndex4 = query.getColumnIndex("_size");
                while (query.moveToNext()) {
                    if (!cr3.a(query.getString(columnIndex3), "vnd.android.document/directory")) {
                        j += query.getLong(columnIndex4);
                    } else if (z) {
                        String string = query.getString(columnIndex);
                        cr3.e(string, "name");
                        if (gi2.g(string)) {
                            Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, query.getString(columnIndex2));
                            cr3.e(buildChildDocumentsUriUsingTree, "child");
                            cVar.add(buildChildDocumentsUriUsingTree);
                        }
                    } else {
                        Uri buildChildDocumentsUriUsingTree2 = DocumentsContract.buildChildDocumentsUriUsingTree(uri, query.getString(columnIndex2));
                        cr3.e(buildChildDocumentsUriUsingTree2, "child");
                        cVar.add(buildChildDocumentsUriUsingTree2);
                    }
                }
            }
            if (query != null) {
                query.close();
            }
            return j;
        }

        public final boolean b() {
            return c(new Preference("key.clean_android_11_enable", Boolean.TRUE, null, 4, null));
        }

        public final void d(ContentResolver contentResolver, kotlin.collections.c cVar, Map map) {
            cr3.f(contentResolver, "contentResolver");
            cr3.f(cVar, "queue");
            cr3.f(map, "map");
            Uri uri = (Uri) cVar.removeFirst();
            Cursor query = contentResolver.query(uri, new String[]{"_display_name", "mime_type", "document_id"}, null, null, null);
            if (query != null) {
                int columnIndex = query.getColumnIndex("_display_name");
                int columnIndex2 = query.getColumnIndex("document_id");
                int columnIndex3 = query.getColumnIndex("mime_type");
                while (query.moveToNext()) {
                    if (cr3.a(query.getString(columnIndex3), "vnd.android.document/directory")) {
                        String string = query.getString(columnIndex);
                        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, query.getString(columnIndex2));
                        cr3.e(string, "name");
                        if (gi2.g(string)) {
                            String uri2 = buildChildDocumentsUriUsingTree.toString();
                            cr3.e(uri2, "child.toString()");
                            cr3.e(buildChildDocumentsUriUsingTree, "child");
                            map.put(uri2, buildChildDocumentsUriUsingTree);
                        } else {
                            cr3.e(buildChildDocumentsUriUsingTree, "child");
                            cVar.add(buildChildDocumentsUriUsingTree);
                        }
                    }
                }
            }
            if (query != null) {
                query.close();
            }
        }

        public final void e(ContentResolver contentResolver, Map map, Uri uri) {
            kotlin.collections.c cVar = new kotlin.collections.c(1024);
            cVar.add(uri);
            while (!cVar.isEmpty()) {
                int size = cVar.size();
                for (int i = 0; i < size; i++) {
                    d(contentResolver, cVar, map);
                }
            }
        }

        public final Map f(ContentResolver contentResolver, Uri uri) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            e(contentResolver, linkedHashMap, uri);
            return linkedHashMap;
        }

        public final boolean g(Context context, Uri uri) {
            cr3.f(context, "context");
            cr3.f(uri, "uri");
            try {
                return DocumentsContract.deleteDocument(context.getContentResolver(), uri);
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        public final Uri h() {
            return fr0.c;
        }

        public final List i(ContentResolver contentResolver, boolean z, Uri uri, String str) {
            int i;
            int i2;
            int i3;
            cr3.f(contentResolver, "contentResolver");
            cr3.f(uri, "uri");
            cr3.f(str, "packageName");
            ArrayList arrayList = new ArrayList();
            Cursor query = contentResolver.query(uri, new String[]{"_display_name", "document_id", "mime_type"}, null, null, null);
            String b = rs.b(str);
            if (query != null) {
                int columnIndex = query.getColumnIndex("_display_name");
                int columnIndex2 = query.getColumnIndex("document_id");
                int columnIndex3 = query.getColumnIndex("mime_type");
                while (query.moveToNext()) {
                    String string = query.getString(columnIndex);
                    if (cr3.a(query.getString(columnIndex3), "vnd.android.document/directory")) {
                        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, query.getString(columnIndex2));
                        cr3.e(string, "name");
                        String lowerCase = string.toLowerCase();
                        cr3.e(lowerCase, "this as java.lang.String).toLowerCase()");
                        if (cr3.a(lowerCase, "cache")) {
                            JunkInfo junkInfo = new JunkInfo();
                            junkInfo.setCheck(true);
                            junkInfo.setChild(true);
                            junkInfo.setJunkName(b);
                            junkInfo.setPackageName(str);
                            junkInfo.setJunkType(GarbageType.TYPE_APP_CACHE);
                            junkInfo.setPath(str + File.separator + string);
                            a aVar = fr0.a;
                            ContentResolver contentResolver2 = s20.a.a().getContentResolver();
                            cr3.e(contentResolver2, "getAppContext().contentResolver");
                            cr3.e(buildChildDocumentsUriUsingTree, "childUri");
                            junkInfo.setJunkSize(aVar.l(contentResolver2, false, buildChildDocumentsUriUsingTree));
                            arrayList.add(junkInfo);
                        } else {
                            String lowerCase2 = string.toLowerCase();
                            cr3.e(lowerCase2, "this as java.lang.String).toLowerCase()");
                            if (cr3.a(lowerCase2, "files")) {
                                JunkInfo junkInfo2 = new JunkInfo();
                                if (z) {
                                    a aVar2 = fr0.a;
                                    cr3.e(buildChildDocumentsUriUsingTree, "childUri");
                                    for (Map.Entry entry : aVar2.f(contentResolver, buildChildDocumentsUriUsingTree).entrySet()) {
                                        JunkInfo junkInfo3 = new JunkInfo();
                                        junkInfo3.setCheck(false);
                                        junkInfo3.setChild(true);
                                        junkInfo3.setJunkName(b);
                                        junkInfo3.setPackageName(str);
                                        junkInfo3.setJunkType(GarbageType.TYPE_APP_FILE);
                                        junkInfo3.setPath((String) entry.getKey());
                                        a aVar3 = fr0.a;
                                        ContentResolver contentResolver3 = s20.a.a().getContentResolver();
                                        cr3.e(contentResolver3, "getAppContext().contentResolver");
                                        int i4 = columnIndex;
                                        int i5 = columnIndex2;
                                        int i6 = columnIndex3;
                                        junkInfo3.setJunkSize(aVar3.l(contentResolver3, false, (Uri) entry.getValue()));
                                        if (junkInfo3.getJunkSize() > 0) {
                                            junkInfo2.addChild(junkInfo3);
                                            junkInfo2.setJunkSize(junkInfo2.getJunkSize() + junkInfo3.getJunkSize());
                                        }
                                        columnIndex = i4;
                                        columnIndex2 = i5;
                                        columnIndex3 = i6;
                                    }
                                    i = columnIndex;
                                    i2 = columnIndex2;
                                    i3 = columnIndex3;
                                } else {
                                    i = columnIndex;
                                    i2 = columnIndex2;
                                    i3 = columnIndex3;
                                    JunkInfo junkInfo4 = new JunkInfo();
                                    junkInfo4.setCheck(false);
                                    junkInfo4.setChild(true);
                                    junkInfo4.setJunkName(b);
                                    junkInfo4.setPackageName(str);
                                    junkInfo4.setJunkType(GarbageType.TYPE_APP_FILE);
                                    junkInfo4.setPath(str + File.separator + string);
                                    a aVar4 = fr0.a;
                                    ContentResolver contentResolver4 = s20.a.a().getContentResolver();
                                    cr3.e(contentResolver4, "getAppContext().contentResolver");
                                    cr3.e(buildChildDocumentsUriUsingTree, "childUri");
                                    junkInfo4.setJunkSize(aVar4.l(contentResolver4, false, buildChildDocumentsUriUsingTree));
                                    if (junkInfo4.getJunkSize() > 0) {
                                        junkInfo2.addChild(junkInfo4);
                                        junkInfo2.setJunkSize(junkInfo2.getJunkSize() + junkInfo4.getJunkSize());
                                    }
                                }
                                junkInfo2.setCheck(false);
                                junkInfo2.setJunkType(GarbageType.TYPE_APP_FILE);
                                junkInfo2.setPackageName(str);
                                junkInfo2.setChild(false);
                                if (junkInfo2.getChildren().size() > 0) {
                                    junkInfo2.setJunkName(b);
                                    arrayList.add(junkInfo2);
                                }
                                columnIndex = i;
                                columnIndex2 = i2;
                                columnIndex3 = i3;
                            }
                        }
                    }
                }
            }
            if (query != null) {
                query.close();
            }
            return arrayList;
        }

        public final Map j(ContentResolver contentResolver) {
            cr3.f(contentResolver, "contentResolver");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Cursor query = contentResolver.query(h(), new String[]{"_display_name", "document_id", "mime_type"}, null, null, null);
            if (query != null) {
                int columnIndex = query.getColumnIndex("_display_name");
                int columnIndex2 = query.getColumnIndex("document_id");
                int columnIndex3 = query.getColumnIndex("mime_type");
                while (query.moveToNext()) {
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    if (cr3.a(query.getString(columnIndex3), "vnd.android.document/directory")) {
                        cr3.e(string, "name");
                        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(fr0.a.h(), string2);
                        cr3.e(buildChildDocumentsUriUsingTree, "buildChildDocumentsUriUs…roidChildDataTreeUri, id)");
                        linkedHashMap.put(string, buildChildDocumentsUriUsingTree);
                    }
                }
            }
            if (query != null) {
                query.close();
            }
            return linkedHashMap;
        }

        public final boolean k(Context context) {
            cr3.f(context, "context");
            for (UriPermission uriPermission : context.getContentResolver().getPersistedUriPermissions()) {
                if (cr3.a(uriPermission.getUri(), fr0.b) && uriPermission.isWritePermission() && uriPermission.isReadPermission()) {
                    return true;
                }
            }
            return false;
        }

        public final long l(ContentResolver contentResolver, boolean z, Uri uri) {
            kotlin.collections.c cVar = new kotlin.collections.c(1024);
            cVar.add(uri);
            long j = 0;
            while (!cVar.isEmpty()) {
                int size = cVar.size();
                for (int i = 0; i < size; i++) {
                    j += a(contentResolver, z, cVar);
                }
            }
            return j;
        }

        public final void m(Fragment fragment, int i) {
            Context context;
            Uri uri;
            if (Build.VERSION.SDK_INT >= 26 && fragment != null && (context = fragment.getContext()) != null) {
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                intent.setFlags(195);
                wo1 b = wo1.b(context, fr0.b);
                if (b != null) {
                    uri = b.c();
                } else {
                    uri = null;
                }
                intent.putExtra("android.provider.extra.INITIAL_URI", uri);
                fragment.startActivityForResult(intent, i);
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        Uri buildTreeDocumentUri = DocumentsContract.buildTreeDocumentUri("com.android.externalstorage.documents", "primary:Android/data");
        b = buildTreeDocumentUri;
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(buildTreeDocumentUri, "primary:Android/data");
        cr3.e(buildChildDocumentsUriUsingTree, "buildChildDocumentsUriUs…ID_DATA_DOCUMENT_ID\n    )");
        c = buildChildDocumentsUriUsingTree;
    }
}
