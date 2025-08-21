package o;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig;
import com.snaptube.premium.share.GenericFileProvider;
import com.wandoujia.download.storage.DownloadRootDirStore;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class rw5 extends yv5 {

    /* loaded from: classes3.dex */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(qe3 qe3Var, qe3 qe3Var2) {
            return qe3Var2.A().compareTo(qe3Var.A());
        }
    }

    public final Uri a(Context context, File file) {
        if (ai.j()) {
            return GenericFileProvider.c(context, file);
        }
        return Uri.fromFile(file);
    }

    public final List b(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            qe3 qe3Var = (qe3) it2.next();
            IMediaFile f = qe3Var.f();
            if (f != null && DownloadRootDirStore.a.q(f.z())) {
                arrayList.add(qe3Var);
            }
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    public void c(Context context, List list, List list2, File file) {
        d(context, list2, a(context, file));
        HashSet<String> hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            qe3 qe3Var = (qe3) it2.next();
            if (qe3Var.f() != null) {
                String z = qe3Var.f().z();
                if (!TextUtils.isEmpty(z)) {
                    File file2 = new File(z);
                    String parent = file2.getParent();
                    if (parent != null) {
                        hashSet.add(parent);
                    } else {
                        hashSet.add(file2.getAbsolutePath());
                    }
                }
            }
        }
        for (String str : hashSet) {
            d(context, list2, a(context, new File(str)));
        }
    }

    public final void d(Context context, List list, Uri uri) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            context.grantUriPermission((String) it2.next(), uri, 195);
        }
    }

    public void e(Context context, List list, File file, List list2) {
        file.getParentFile().mkdirs();
        d(context, list2, a(context, file));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
        bufferedWriter.write(String.format("[%s]\n", "playlist"));
        bufferedWriter.write(String.format("%s=%d\n", "Version", 2));
        List<qe3> b = b(list);
        HashSet<String> hashSet = new HashSet();
        int i = 1;
        for (qe3 qe3Var : b) {
            if (qe3Var.f() != null) {
                String z = qe3Var.f().z();
                if (!TextUtils.isEmpty(z)) {
                    File file2 = new File(z);
                    String parent = file2.getParent();
                    if (parent != null) {
                        hashSet.add(parent);
                    } else {
                        hashSet.add(file2.getAbsolutePath());
                    }
                    Uri a2 = a(context, file2);
                    bufferedWriter.write(String.format("%s%d=%s\n", BottomTabConfig.BOTTOM_TAB_TYPE_FILE, Integer.valueOf(i), a2.toString()));
                    i++;
                }
            }
        }
        for (String str : hashSet) {
            d(context, list2, a(context, new File(str)));
        }
        bufferedWriter.write(String.format("%s=%d\n", "NumberOfEntries", Integer.valueOf(i)));
        bufferedWriter.close();
    }
}
