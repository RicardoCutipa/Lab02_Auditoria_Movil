package com.google.firebase.crashlytics.internal.persistence;

import c.b;
import com.bytedance.boost_multidex.Constants;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.ImmutableList;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class CrashlyticsReportPersistence {

    /* renamed from: g  reason: collision with root package name */
    public static final Charset f900g = Charset.forName("UTF-8");

    /* renamed from: h  reason: collision with root package name */
    public static final int f901h = 15;

    /* renamed from: i  reason: collision with root package name */
    public static final CrashlyticsReportJsonTransform f902i = new CrashlyticsReportJsonTransform();

    /* renamed from: j  reason: collision with root package name */
    public static final Comparator<? super File> f903j;

    /* renamed from: k  reason: collision with root package name */
    public static final FilenameFilter f904k;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f905a = new AtomicInteger(0);

    /* renamed from: b  reason: collision with root package name */
    public final File f906b;

    /* renamed from: c  reason: collision with root package name */
    public final File f907c;

    /* renamed from: d  reason: collision with root package name */
    public final File f908d;
    public final File e;

    /* renamed from: f  reason: collision with root package name */
    public final SettingsDataProvider f909f;

    static {
        Comparator<? super File> comparator;
        FilenameFilter filenameFilter;
        comparator = CrashlyticsReportPersistence$$Lambda$5.f914a;
        f903j = comparator;
        filenameFilter = CrashlyticsReportPersistence$$Lambda$6.f915a;
        f904k = filenameFilter;
    }

    public CrashlyticsReportPersistence(File file, SettingsDataProvider settingsDataProvider) {
        File file2 = new File(file, "report-persistence");
        this.f906b = new File(file2, "sessions");
        this.f907c = new File(file2, "priority-reports");
        this.f908d = new File(file2, "reports");
        this.e = new File(file2, "native-reports");
        this.f909f = settingsDataProvider;
    }

    public static ArrayList a(List... listArr) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        for (List list : listArr) {
            i6 += list.size();
        }
        arrayList.ensureCapacity(i6);
        for (List list2 : listArr) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    public static List<File> c(File file, FileFilter fileFilter) {
        File[] listFiles;
        if (!file.isDirectory()) {
            return Collections.emptyList();
        }
        if (fileFilter == null) {
            listFiles = file.listFiles();
        } else {
            listFiles = file.listFiles(fileFilter);
        }
        if (listFiles != null) {
            return Arrays.asList(listFiles);
        }
        return Collections.emptyList();
    }

    public static List<File> d(File file, FilenameFilter filenameFilter) {
        File[] listFiles;
        if (!file.isDirectory()) {
            return Collections.emptyList();
        }
        if (filenameFilter == null) {
            listFiles = file.listFiles();
        } else {
            listFiles = file.listFiles(filenameFilter);
        }
        if (listFiles != null) {
            return Arrays.asList(listFiles);
        }
        return Collections.emptyList();
    }

    public static void e(File file) {
        boolean z5;
        if (!file.exists() && !file.mkdirs()) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            return;
        }
        throw new IOException("Could not create directory " + file);
    }

    public static String f(File file) {
        byte[] bArr = new byte[Constants.BUFFER_SIZE];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), f900g);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        }
    }

    public static void g(File file) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                g(file2);
            }
        }
        file.delete();
    }

    public static void h(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f900g);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public final ArrayList b() {
        List[] listArr = {a(c(this.f907c, null), c(this.e, null)), c(this.f908d, null)};
        for (int i6 = 0; i6 < 2; i6++) {
            Collections.sort(listArr[i6], f903j);
        }
        return a(listArr);
    }

    public void deleteAllReports() {
        Iterator it = b().iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public void deleteFinalizedReport(String str) {
        FilenameFilter lambdaFactory$ = CrashlyticsReportPersistence$$Lambda$1.lambdaFactory$(str);
        Iterator it = a(d(this.f907c, lambdaFactory$), d(this.e, lambdaFactory$), d(this.f908d, lambdaFactory$)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public void finalizeReports(String str, long j6) {
        boolean z5;
        File file;
        boolean z6;
        List<File> c6 = c(this.f906b, CrashlyticsReportPersistence$$Lambda$2.lambdaFactory$(str));
        Collections.sort(c6, f903j);
        if (c6.size() > 8) {
            for (File file2 : c6.subList(8, c6.size())) {
                g(file2);
            }
            c6 = c6.subList(0, 8);
        }
        for (File file3 : c6) {
            Logger logger = Logger.getLogger();
            StringBuilder c7 = b.c("Finalizing report for session ");
            c7.append(file3.getName());
            logger.d(c7.toString());
            List<File> d2 = d(file3, f904k);
            if (d2.isEmpty()) {
                Logger logger2 = Logger.getLogger();
                StringBuilder c8 = b.c("Session ");
                c8.append(file3.getName());
                c8.append(" has no events.");
                logger2.d(c8.toString());
            } else {
                Collections.sort(d2);
                ArrayList arrayList = new ArrayList();
                while (true) {
                    z5 = false;
                    for (File file4 : d2) {
                        try {
                            arrayList.add(f902i.eventFromJson(f(file4)));
                            if (!z5) {
                                String name = file4.getName();
                                if (name.startsWith("event") && name.endsWith("_")) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (!z6) {
                                    break;
                                }
                            }
                            z5 = true;
                        } catch (IOException e) {
                            Logger logger3 = Logger.getLogger();
                            logger3.d("Could not add event to report for " + file4, e);
                        }
                    }
                }
                String str2 = null;
                File file5 = new File(file3, "user");
                if (file5.isFile()) {
                    try {
                        str2 = f(file5);
                    } catch (IOException e6) {
                        Logger logger4 = Logger.getLogger();
                        StringBuilder c9 = b.c("Could not read user ID file in ");
                        c9.append(file3.getName());
                        logger4.d(c9.toString(), e6);
                    }
                }
                File file6 = new File(file3, "report");
                if (z5) {
                    file = this.f907c;
                } else {
                    file = this.f908d;
                }
                try {
                    CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = f902i;
                    CrashlyticsReport withEvents = crashlyticsReportJsonTransform.reportFromJson(f(file6)).withSessionEndFields(j6, z5, str2).withEvents(ImmutableList.from(arrayList));
                    CrashlyticsReport.Session session = withEvents.getSession();
                    if (session != null) {
                        e(file);
                        h(new File(file, session.getIdentifier()), crashlyticsReportJsonTransform.reportToJson(withEvents));
                    }
                } catch (IOException e7) {
                    Logger logger5 = Logger.getLogger();
                    logger5.d("Could not synthesize final report file for " + file6, e7);
                }
            }
            g(file3);
        }
        int i6 = this.f909f.getSettings().getSessionData().maxCompleteSessionsCount;
        ArrayList b6 = b();
        int size = b6.size();
        if (size > i6) {
            for (File file7 : b6.subList(i6, size)) {
                file7.delete();
            }
        }
    }

    public void finalizeSessionWithNativeEvent(String str, CrashlyticsReport.FilesPayload filesPayload) {
        File file = new File(new File(this.f906b, str), "report");
        File file2 = this.e;
        try {
            CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = f902i;
            CrashlyticsReport withNdkPayload = crashlyticsReportJsonTransform.reportFromJson(f(file)).withNdkPayload(filesPayload);
            e(file2);
            h(new File(file2, str), crashlyticsReportJsonTransform.reportToJson(withNdkPayload));
        } catch (IOException e) {
            Logger logger = Logger.getLogger();
            logger.d("Could not synthesize final native report file for " + file, e);
        }
    }

    public List<CrashlyticsReportWithSessionId> loadFinalizedReports() {
        ArrayList b6 = b();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(b6.size());
        Iterator it = b().iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            try {
                arrayList.add(CrashlyticsReportWithSessionId.create(f902i.reportFromJson(f(file)), file.getName()));
            } catch (IOException e) {
                Logger logger = Logger.getLogger();
                logger.d("Could not load report file " + file + "; deleting", e);
                file.delete();
            }
        }
        return arrayList;
    }

    public void persistEvent(CrashlyticsReport.Session.Event event, String str) {
        persistEvent(event, str, false);
    }

    public void persistReport(CrashlyticsReport crashlyticsReport) {
        CrashlyticsReport.Session session = crashlyticsReport.getSession();
        if (session == null) {
            Logger.getLogger().d("Could not get session for report");
            return;
        }
        String identifier = session.getIdentifier();
        try {
            File file = new File(this.f906b, identifier);
            e(file);
            h(new File(file, "report"), f902i.reportToJson(crashlyticsReport));
        } catch (IOException e) {
            Logger logger = Logger.getLogger();
            logger.d("Could not persist report for session " + identifier, e);
        }
    }

    public void persistUserIdForSession(String str, String str2) {
        try {
            h(new File(new File(this.f906b, str2), "user"), str);
        } catch (IOException e) {
            Logger logger = Logger.getLogger();
            logger.d("Could not persist user ID for session " + str2, e);
        }
    }

    public void persistEvent(CrashlyticsReport.Session.Event event, String str, boolean z5) {
        FilenameFilter filenameFilter;
        Comparator comparator;
        int i6 = this.f909f.getSettings().getSessionData().maxCustomExceptionEvents;
        File file = new File(this.f906b, str);
        try {
            h(new File(file, b.b("event", String.format(Locale.US, "%010d", Integer.valueOf(this.f905a.getAndIncrement())), z5 ? "_" : "")), f902i.eventToJson(event));
        } catch (IOException e) {
            Logger.getLogger().d("Could not persist event for session " + str, e);
        }
        filenameFilter = CrashlyticsReportPersistence$$Lambda$3.f912a;
        List<File> d2 = d(file, filenameFilter);
        comparator = CrashlyticsReportPersistence$$Lambda$4.f913a;
        Collections.sort(d2, comparator);
        int size = d2.size();
        for (File file2 : d2) {
            if (size <= i6) {
                return;
            }
            g(file2);
            size--;
        }
    }
}
