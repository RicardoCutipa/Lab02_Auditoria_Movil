package com.tencent.shadow.core.loader.blocs;

import android.annotation.TargetApi;
import android.content.pm.PackageInfo;
import android.content.pm.PackageParser;
import java.io.File;
import q4.d;
import r4.i;
/* compiled from: GetPackageInfoCompat.kt */
/* loaded from: classes.dex */
public final class GetPackageInfoCompatTIRAMISU {
    public static final GetPackageInfoCompatTIRAMISU INSTANCE = new GetPackageInfoCompatTIRAMISU();

    private GetPackageInfoCompatTIRAMISU() {
    }

    @TargetApi(33)
    public final d<PackageInfo, PackageParser.Package> getPackageArchiveInfo(String str, int i6) {
        int i7;
        if ((i6 & 786432) == 0) {
            i7 = 786432 | i6;
        } else {
            i7 = i6;
        }
        try {
            PackageParser.Package parseMonolithicPackage = new PackageParser().parseMonolithicPackage(new File(str), i7);
            if ((i6 & 64) != 0) {
                PackageParser.collectCertificates(parseMonolithicPackage, false);
            }
            return new d<>(PackageParser.generatePackageInfo(parseMonolithicPackage, (int[]) null, i7, 0L, 0L, i.f4317a, new FrameworkPackageUserStateDefault()), parseMonolithicPackage);
        } catch (PackageParser.PackageParserException unused) {
            return null;
        }
    }
}
