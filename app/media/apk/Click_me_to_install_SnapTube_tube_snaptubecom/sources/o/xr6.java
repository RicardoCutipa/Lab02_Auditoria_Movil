package o;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import o.fr0;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
/* loaded from: classes5.dex */
public class xr6 {
    public static final String a = File.separator + ".secret";

    public static Uri a(String str, String str2) {
        String str3 = "primary:Android/data/" + str;
        return DocumentsContract.buildChildDocumentsUriUsingTree(DocumentsContract.buildChildDocumentsUriUsingTree(fr0.a.h(), str3), str3 + "/" + str2);
    }

    public static void b(Queue queue, Map map) {
        File[] listFiles;
        File file = (File) queue.poll();
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    String lowerCase = file2.getName().toLowerCase();
                    if (gi2.g(lowerCase)) {
                        map.put(file2.getAbsolutePath(), lowerCase);
                    } else {
                        queue.offer(file2);
                    }
                }
            }
        }
    }

    public static void c(Map map, File file, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.offer(file);
        int i = 0;
        while (!linkedList.isEmpty()) {
            int size = linkedList.size();
            i++;
            if (!z || i <= 6) {
                for (int i2 = 0; i2 < size; i2++) {
                    b(linkedList, map);
                }
            } else {
                return;
            }
        }
    }

    public static Map d(File file, boolean z) {
        HashMap hashMap = new HashMap();
        c(hashMap, file, z);
        return hashMap;
    }

    public static synchronized List e() {
        List<ResolveInfo> queryIntentActivities;
        synchronized (xr6.class) {
            PackageManager packageManager = s20.a.a().getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            ArrayList arrayList = new ArrayList();
            try {
                queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            } catch (Exception unused) {
                return arrayList;
            }
        }
        return queryIntentActivities;
    }

    public static synchronized String f(ActivityInfo activityInfo, String str) {
        synchronized (xr6.class) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            return activityInfo.loadLabel(rs.c(s20.a.a())).toString();
        }
    }

    public static List g(wr6 wr6Var, boolean z, AsyncTask asyncTask) {
        Map j = fr0.a.j(s20.a.a().getContentResolver());
        LinkedList linkedList = new LinkedList();
        List<ResolveInfo> e = e();
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : e) {
            try {
                arrayList.add(resolveInfo.activityInfo.packageName);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        for (Map.Entry entry : j.entrySet()) {
            if (asyncTask != null && asyncTask.isCancelled()) {
                return linkedList;
            }
            if (arrayList.contains(entry.getKey())) {
                try {
                    if (!((String) entry.getKey()).startsWith(".")) {
                        for (JunkInfo junkInfo : fr0.a.i(s20.a.a().getContentResolver(), z, (Uri) entry.getValue(), (String) entry.getKey())) {
                            linkedList.add(junkInfo);
                            if (wr6Var != null) {
                                wr6Var.a(junkInfo);
                            }
                        }
                    }
                } catch (Exception e3) {
                    b56.c(e3);
                }
            }
        }
        return linkedList;
    }

    public static synchronized List h(boolean z, wr6 wr6Var, AsyncTask asyncTask) {
        long j;
        synchronized (xr6.class) {
            boolean a2 = ze7.a.a();
            if (Build.VERSION.SDK_INT >= 30) {
                fr0.a aVar = fr0.a;
                if (aVar.k(s20.a.a()) && aVar.b()) {
                    return g(wr6Var, a2, asyncTask);
                }
            }
            LinkedList linkedList = new LinkedList();
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/android/data/";
            List<ResolveInfo> e = e();
            if (e != null && e.size() != 0) {
                int size = e.size();
                boolean z2 = false;
                int i = 0;
                for (ResolveInfo resolveInfo : e) {
                    i++;
                    if (wr6Var != null) {
                        wr6Var.b(i / (size * 1.0f));
                    }
                    if (asyncTask != null && asyncTask.isCancelled()) {
                        return linkedList;
                    }
                    if (resolveInfo != null) {
                        String str2 = "";
                        File file = new File(str + resolveInfo.activityInfo.packageName + "/cache");
                        File file2 = new File(str + resolveInfo.activityInfo.packageName + "/files");
                        if (file.exists() && file.length() > 0) {
                            JunkInfo l = gi2.l(file, z2);
                            if (l.getFilesCount() > 0 && l.getJunkSize() > 0) {
                                l.setPath(file.getAbsolutePath());
                                l.setCheck(true);
                                str2 = f(resolveInfo.activityInfo, "");
                                l.setJunkName(str2);
                                l.setPackageName(resolveInfo.activityInfo.packageName);
                                l.setJunkType(GarbageType.TYPE_APP_CACHE);
                                linkedList.add(l);
                                if (wr6Var != null) {
                                    wr6Var.a(l);
                                }
                            }
                        }
                        if (file2.exists() && file2.length() > 0) {
                            JunkInfo junkInfo = new JunkInfo();
                            for (Map.Entry entry : d(file2, z).entrySet()) {
                                JunkInfo l2 = gi2.l(new File((String) entry.getKey()), false);
                                if (l2.getFilesCount() > 0) {
                                    j = 0;
                                    if (l2.getJunkSize() > 0) {
                                        String f = f(resolveInfo.activityInfo, str2);
                                        l2.setJunkName(f);
                                        l2.setPath((String) entry.getKey());
                                        l2.setCheck(false);
                                        l2.setPackageName(resolveInfo.activityInfo.packageName);
                                        l2.setJunkType(GarbageType.TYPE_APP_FILE);
                                        junkInfo.addChild(l2);
                                        junkInfo.setJunkSize(junkInfo.getJunkSize() + l2.getJunkSize());
                                        str2 = f;
                                    }
                                } else {
                                    j = 0;
                                }
                                z2 = false;
                            }
                            junkInfo.setCheck(z2);
                            junkInfo.setJunkType(GarbageType.TYPE_APP_FILE);
                            junkInfo.setPackageName(resolveInfo.activityInfo.packageName);
                            z2 = false;
                            junkInfo.setChild(false);
                            if (junkInfo.getChildren().size() > 0) {
                                junkInfo.setJunkName(f(resolveInfo.activityInfo, str2));
                                linkedList.add(junkInfo);
                                if (wr6Var != null) {
                                    wr6Var.a(junkInfo);
                                }
                            }
                        }
                    }
                }
                return linkedList;
            }
            return linkedList;
        }
    }
}
