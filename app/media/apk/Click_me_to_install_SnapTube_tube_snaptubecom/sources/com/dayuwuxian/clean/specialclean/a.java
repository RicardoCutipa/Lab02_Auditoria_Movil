package com.dayuwuxian.clean.specialclean;

import com.dayuwuxian.clean.bean.SpecialItem;
import com.dayuwuxian.clean.specialclean.SpecialScanBean;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
import o.cj7;
import o.cr3;
import o.di2;
import o.ws4;
/* loaded from: classes2.dex */
public final class a {
    public static final a a = new a();
    public static String b;
    public static String c;

    public final SpecialItem a(File file) {
        SpecialItem specialItem = new SpecialItem();
        specialItem.setDate(new Date(file.lastModified()));
        specialItem.setSize(file.length());
        specialItem.setType(b);
        specialItem.setPath(file.getAbsolutePath());
        specialItem.setPackageName(c);
        return specialItem;
    }

    public final boolean b(File file, List list) {
        String str;
        String name = file.getName();
        cr3.e(name, "file.name");
        if (StringsKt__StringsKt.R(name, ".nomedia", false, 2, null) || !file.exists() || file.length() == 0 || (str = b) == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -2101383528:
                if (!str.equals("Images") || di2.L(file.getAbsolutePath()) != 3) {
                    return false;
                }
                return true;
            case -1347456360:
                if (!str.equals("Documents")) {
                    return false;
                }
                break;
            case 63613878:
                if (!str.equals("Audio") || di2.L(file.getAbsolutePath()) != 2) {
                    return false;
                }
                return true;
            case 64864098:
                if (!str.equals("Cache")) {
                    return false;
                }
                break;
            case 82650203:
                if (!str.equals("Video") || di2.L(file.getAbsolutePath()) != 1) {
                    return false;
                }
                return true;
            case 462768335:
                if (!str.equals("VoiceNotes")) {
                    return false;
                }
                String b2 = ws4.b(file.getAbsolutePath());
                if (list != null && !list.contains(b2)) {
                    return false;
                }
                return true;
            case 1596359414:
                if (!str.equals("Stickers")) {
                    return false;
                }
                String b3 = ws4.b(file.getAbsolutePath());
                if (list != null && !list.contains(b3)) {
                    return false;
                }
                return true;
            default:
                return false;
        }
        return true;
    }

    public final void c(SpecialScanBean specialScanBean) {
        cr3.f(specialScanBean, "specialScanBean");
        try {
            cj7.a.i(d(specialScanBean));
        } catch (Exception e) {
            ProductionEnv.printStacktrace(e);
        }
    }

    public final List d(SpecialScanBean specialScanBean) {
        LinkedList linkedList = new LinkedList();
        List<SpecialScanBean.SpecialScanTypeBean> typeList = specialScanBean.getTypeList();
        if (typeList != null) {
            for (SpecialScanBean.SpecialScanTypeBean specialScanTypeBean : typeList) {
                b = specialScanTypeBean.getType();
                List<String> pathList = specialScanTypeBean.getPathList();
                if (pathList != null) {
                    cr3.e(pathList, "pathList");
                    for (String str : pathList) {
                        a.e(new File(str), linkedList, specialScanTypeBean.getSupportExtList());
                    }
                }
            }
        }
        return linkedList;
    }

    public final void e(File file, List list, List list2) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return;
            }
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    cr3.e(file2, "child");
                    e(file2, list, list2);
                } else {
                    cr3.e(file2, "child");
                    if (b(file2, list2)) {
                        list.add(a(file2));
                    }
                }
            }
        } else if (b(file, list2)) {
            list.add(a(file));
        }
    }
}
