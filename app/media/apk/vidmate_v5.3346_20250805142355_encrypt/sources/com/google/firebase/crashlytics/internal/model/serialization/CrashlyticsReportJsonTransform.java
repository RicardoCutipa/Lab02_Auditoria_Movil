package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.Base64;
import android.util.JsonReader;
import com.bytedance.boost_multidex.Constants;
import com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.ImmutableList;
import com.tencent.shadow.core.common.Logger;
import g2.d;
import g2.e;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class CrashlyticsReportJsonTransform {

    /* renamed from: a  reason: collision with root package name */
    public static final d f880a;

    /* loaded from: classes.dex */
    public interface ObjectParser<T> {
        T parse(JsonReader jsonReader);
    }

    static {
        e eVar = new e();
        AutoCrashlyticsReportEncoder.CONFIG.configure(eVar);
        eVar.f1494d = true;
        f880a = new d(eVar);
    }

    public static <T> ImmutableList<T> a(JsonReader jsonReader, ObjectParser<T> objectParser) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(objectParser.parse(jsonReader));
        }
        jsonReader.endArray();
        return ImmutableList.from(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static CrashlyticsReport.Session.Event b(JsonReader jsonReader) {
        char c6;
        char c7;
        char c8;
        ObjectParser objectParser;
        char c9;
        ObjectParser objectParser2;
        char c10;
        ObjectParser objectParser3;
        CrashlyticsReport.Session.Event.Builder builder = CrashlyticsReport.Session.Event.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case -1335157162:
                    if (nextName.equals("device")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 96801:
                    if (nextName.equals("app")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 107332:
                    if (nextName.equals("log")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 55126294:
                    if (nextName.equals(Constants.KEY_TIME_STAMP)) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    CrashlyticsReport.Session.Event.Device.Builder builder2 = CrashlyticsReport.Session.Event.Device.builder();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.getClass();
                        switch (nextName2.hashCode()) {
                            case -1708606089:
                                if (nextName2.equals("batteryLevel")) {
                                    c7 = 0;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1455558134:
                                if (nextName2.equals("batteryVelocity")) {
                                    c7 = 1;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1439500848:
                                if (nextName2.equals("orientation")) {
                                    c7 = 2;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 279795450:
                                if (nextName2.equals("diskUsed")) {
                                    c7 = 3;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 976541947:
                                if (nextName2.equals("ramUsed")) {
                                    c7 = 4;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 1516795582:
                                if (nextName2.equals("proximityOn")) {
                                    c7 = 5;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            default:
                                c7 = 65535;
                                break;
                        }
                        switch (c7) {
                            case 0:
                                builder2.setBatteryLevel(Double.valueOf(jsonReader.nextDouble()));
                                break;
                            case 1:
                                builder2.setBatteryVelocity(jsonReader.nextInt());
                                break;
                            case 2:
                                builder2.setOrientation(jsonReader.nextInt());
                                break;
                            case 3:
                                builder2.setDiskUsed(jsonReader.nextLong());
                                break;
                            case 4:
                                builder2.setRamUsed(jsonReader.nextLong());
                                break;
                            case 5:
                                builder2.setProximityOn(jsonReader.nextBoolean());
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    builder.setDevice(builder2.build());
                    break;
                case 1:
                    CrashlyticsReport.Session.Event.Application.Builder builder3 = CrashlyticsReport.Session.Event.Application.builder();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        switch (nextName3.hashCode()) {
                            case -1332194002:
                                if (nextName3.equals("background")) {
                                    c8 = 0;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case -1090974952:
                                if (nextName3.equals("execution")) {
                                    c8 = 1;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 555169704:
                                if (nextName3.equals("customAttributes")) {
                                    c8 = 2;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 928737948:
                                if (nextName3.equals("uiOrientation")) {
                                    c8 = 3;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            default:
                                c8 = 65535;
                                break;
                        }
                        if (c8 != 0) {
                            if (c8 != 1) {
                                if (c8 != 2) {
                                    if (c8 != 3) {
                                        jsonReader.skipValue();
                                    } else {
                                        builder3.setUiOrientation(jsonReader.nextInt());
                                    }
                                } else {
                                    objectParser = CrashlyticsReportJsonTransform$$Lambda$3.f883a;
                                    builder3.setCustomAttributes(a(jsonReader, objectParser));
                                }
                            } else {
                                CrashlyticsReport.Session.Event.Application.Execution.Builder builder4 = CrashlyticsReport.Session.Event.Application.Execution.builder();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    nextName4.getClass();
                                    switch (nextName4.hashCode()) {
                                        case -1337936983:
                                            if (nextName4.equals("threads")) {
                                                c9 = 0;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -902467928:
                                            if (nextName4.equals("signal")) {
                                                c9 = 1;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 937615455:
                                            if (nextName4.equals("binaries")) {
                                                c9 = 2;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1481625679:
                                            if (nextName4.equals(Logger.STAT_EXCEPTION)) {
                                                c9 = 3;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        default:
                                            c9 = 65535;
                                            break;
                                    }
                                    if (c9 != 0) {
                                        if (c9 != 1) {
                                            if (c9 != 2) {
                                                if (c9 != 3) {
                                                    jsonReader.skipValue();
                                                } else {
                                                    builder4.setException(c(jsonReader));
                                                }
                                            } else {
                                                objectParser2 = CrashlyticsReportJsonTransform$$Lambda$5.f885a;
                                                builder4.setBinaries(a(jsonReader, objectParser2));
                                            }
                                        } else {
                                            CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder builder5 = CrashlyticsReport.Session.Event.Application.Execution.Signal.builder();
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String nextName5 = jsonReader.nextName();
                                                nextName5.getClass();
                                                int hashCode = nextName5.hashCode();
                                                if (hashCode != -1147692044) {
                                                    if (hashCode != 3059181) {
                                                        if (hashCode == 3373707 && nextName5.equals("name")) {
                                                            c10 = 2;
                                                        }
                                                        c10 = 65535;
                                                    } else {
                                                        if (nextName5.equals("code")) {
                                                            c10 = 1;
                                                        }
                                                        c10 = 65535;
                                                    }
                                                } else {
                                                    if (nextName5.equals("address")) {
                                                        c10 = 0;
                                                    }
                                                    c10 = 65535;
                                                }
                                                if (c10 != 0) {
                                                    if (c10 != 1) {
                                                        if (c10 != 2) {
                                                            jsonReader.skipValue();
                                                        } else {
                                                            builder5.setName(jsonReader.nextString());
                                                        }
                                                    } else {
                                                        builder5.setCode(jsonReader.nextString());
                                                    }
                                                } else {
                                                    builder5.setAddress(jsonReader.nextLong());
                                                }
                                            }
                                            jsonReader.endObject();
                                            builder4.setSignal(builder5.build());
                                        }
                                    } else {
                                        objectParser3 = CrashlyticsReportJsonTransform$$Lambda$4.f884a;
                                        builder4.setThreads(a(jsonReader, objectParser3));
                                    }
                                }
                                jsonReader.endObject();
                                builder3.setExecution(builder4.build());
                            }
                        } else {
                            builder3.setBackground(Boolean.valueOf(jsonReader.nextBoolean()));
                        }
                    }
                    jsonReader.endObject();
                    builder.setApp(builder3.build());
                    break;
                case 2:
                    CrashlyticsReport.Session.Event.Log.Builder builder6 = CrashlyticsReport.Session.Event.Log.builder();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName6 = jsonReader.nextName();
                        nextName6.getClass();
                        if (!nextName6.equals("content")) {
                            jsonReader.skipValue();
                        } else {
                            builder6.setContent(jsonReader.nextString());
                        }
                    }
                    jsonReader.endObject();
                    builder.setLog(builder6.build());
                    break;
                case 3:
                    builder.setType(jsonReader.nextString());
                    break;
                case 4:
                    builder.setTimestamp(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builder.build();
    }

    public static CrashlyticsReport.Session.Event.Application.Execution.Exception c(JsonReader jsonReader) {
        ObjectParser objectParser;
        CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder builder = CrashlyticsReport.Session.Event.Application.Execution.Exception.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c6 = 65535;
            switch (nextName.hashCode()) {
                case -1266514778:
                    if (nextName.equals("frames")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -934964668:
                    if (nextName.equals("reason")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 91997906:
                    if (nextName.equals("causedBy")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 581754413:
                    if (nextName.equals("overflowCount")) {
                        c6 = 4;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    objectParser = CrashlyticsReportJsonTransform$$Lambda$6.f886a;
                    builder.setFrames(a(jsonReader, objectParser));
                    break;
                case 1:
                    builder.setReason(jsonReader.nextString());
                    break;
                case 2:
                    builder.setType(jsonReader.nextString());
                    break;
                case 3:
                    builder.setCausedBy(c(jsonReader));
                    break;
                case 4:
                    builder.setOverflowCount(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builder.build();
    }

    public static CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame d(JsonReader jsonReader) {
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder builder = CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c6 = 65535;
            switch (nextName.hashCode()) {
                case -1019779949:
                    if (nextName.equals("offset")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -887523944:
                    if (nextName.equals("symbol")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 3571:
                    if (nextName.equals("pc")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 3143036:
                    if (nextName.equals("file")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
                        c6 = 4;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    builder.setOffset(jsonReader.nextLong());
                    break;
                case 1:
                    builder.setSymbol(jsonReader.nextString());
                    break;
                case 2:
                    builder.setPc(jsonReader.nextLong());
                    break;
                case 3:
                    builder.setFile(jsonReader.nextString());
                    break;
                case 4:
                    builder.setImportance(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builder.build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static CrashlyticsReport e(JsonReader jsonReader) {
        char c6;
        ObjectParser objectParser;
        char c7;
        char c8;
        ObjectParser objectParser2;
        char c9;
        char c10;
        CrashlyticsReport.Builder builder = CrashlyticsReport.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case -2118372775:
                    if (nextName.equals("ndkPayload")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1962630338:
                    if (nextName.equals("sdkVersion")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 344431858:
                    if (nextName.equals("gmpAppId")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1984987798:
                    if (nextName.equals("session")) {
                        c6 = 7;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    CrashlyticsReport.FilesPayload.Builder builder2 = CrashlyticsReport.FilesPayload.builder();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.getClass();
                        if (!nextName2.equals("files")) {
                            if (!nextName2.equals("orgId")) {
                                jsonReader.skipValue();
                            } else {
                                builder2.setOrgId(jsonReader.nextString());
                            }
                        } else {
                            objectParser = CrashlyticsReportJsonTransform$$Lambda$2.f882a;
                            builder2.setFiles(a(jsonReader, objectParser));
                        }
                    }
                    jsonReader.endObject();
                    builder.setNdkPayload(builder2.build());
                    break;
                case 1:
                    builder.setSdkVersion(jsonReader.nextString());
                    break;
                case 2:
                    builder.setBuildVersion(jsonReader.nextString());
                    break;
                case 3:
                    builder.setGmpAppId(jsonReader.nextString());
                    break;
                case 4:
                    builder.setInstallationUuid(jsonReader.nextString());
                    break;
                case 5:
                    builder.setPlatform(jsonReader.nextInt());
                    break;
                case 6:
                    builder.setDisplayVersion(jsonReader.nextString());
                    break;
                case 7:
                    CrashlyticsReport.Session.Builder builder3 = CrashlyticsReport.Session.builder();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        switch (nextName3.hashCode()) {
                            case -2128794476:
                                if (nextName3.equals("startedAt")) {
                                    c7 = 0;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1618432855:
                                if (nextName3.equals("identifier")) {
                                    c7 = 1;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1606742899:
                                if (nextName3.equals("endedAt")) {
                                    c7 = 2;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1335157162:
                                if (nextName3.equals("device")) {
                                    c7 = 3;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1291329255:
                                if (nextName3.equals("events")) {
                                    c7 = 4;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 3556:
                                if (nextName3.equals("os")) {
                                    c7 = 5;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 96801:
                                if (nextName3.equals("app")) {
                                    c7 = 6;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 3599307:
                                if (nextName3.equals("user")) {
                                    c7 = 7;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 286956243:
                                if (nextName3.equals("generator")) {
                                    c7 = '\b';
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 1025385094:
                                if (nextName3.equals("crashed")) {
                                    c7 = '\t';
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 2047016109:
                                if (nextName3.equals("generatorType")) {
                                    c7 = '\n';
                                    break;
                                }
                                c7 = 65535;
                                break;
                            default:
                                c7 = 65535;
                                break;
                        }
                        switch (c7) {
                            case 0:
                                builder3.setStartedAt(jsonReader.nextLong());
                                break;
                            case 1:
                                builder3.setIdentifierFromUtf8Bytes(Base64.decode(jsonReader.nextString(), 2));
                                break;
                            case 2:
                                builder3.setEndedAt(Long.valueOf(jsonReader.nextLong()));
                                break;
                            case 3:
                                CrashlyticsReport.Session.Device.Builder builder4 = CrashlyticsReport.Session.Device.builder();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    nextName4.getClass();
                                    switch (nextName4.hashCode()) {
                                        case -1981332476:
                                            if (nextName4.equals("simulator")) {
                                                c8 = 0;
                                                break;
                                            }
                                            c8 = 65535;
                                            break;
                                        case -1969347631:
                                            if (nextName4.equals("manufacturer")) {
                                                c8 = 1;
                                                break;
                                            }
                                            c8 = 65535;
                                            break;
                                        case 112670:
                                            if (nextName4.equals("ram")) {
                                                c8 = 2;
                                                break;
                                            }
                                            c8 = 65535;
                                            break;
                                        case 3002454:
                                            if (nextName4.equals("arch")) {
                                                c8 = 3;
                                                break;
                                            }
                                            c8 = 65535;
                                            break;
                                        case 81784169:
                                            if (nextName4.equals("diskSpace")) {
                                                c8 = 4;
                                                break;
                                            }
                                            c8 = 65535;
                                            break;
                                        case 94848180:
                                            if (nextName4.equals("cores")) {
                                                c8 = 5;
                                                break;
                                            }
                                            c8 = 65535;
                                            break;
                                        case 104069929:
                                            if (nextName4.equals("model")) {
                                                c8 = 6;
                                                break;
                                            }
                                            c8 = 65535;
                                            break;
                                        case 109757585:
                                            if (nextName4.equals("state")) {
                                                c8 = 7;
                                                break;
                                            }
                                            c8 = 65535;
                                            break;
                                        case 2078953423:
                                            if (nextName4.equals("modelClass")) {
                                                c8 = '\b';
                                                break;
                                            }
                                            c8 = 65535;
                                            break;
                                        default:
                                            c8 = 65535;
                                            break;
                                    }
                                    switch (c8) {
                                        case 0:
                                            builder4.setSimulator(jsonReader.nextBoolean());
                                            break;
                                        case 1:
                                            builder4.setManufacturer(jsonReader.nextString());
                                            break;
                                        case 2:
                                            builder4.setRam(jsonReader.nextLong());
                                            break;
                                        case 3:
                                            builder4.setArch(jsonReader.nextInt());
                                            break;
                                        case 4:
                                            builder4.setDiskSpace(jsonReader.nextLong());
                                            break;
                                        case 5:
                                            builder4.setCores(jsonReader.nextInt());
                                            break;
                                        case 6:
                                            builder4.setModel(jsonReader.nextString());
                                            break;
                                        case 7:
                                            builder4.setState(jsonReader.nextInt());
                                            break;
                                        case '\b':
                                            builder4.setModelClass(jsonReader.nextString());
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                builder3.setDevice(builder4.build());
                                break;
                            case 4:
                                objectParser2 = CrashlyticsReportJsonTransform$$Lambda$1.f881a;
                                builder3.setEvents(a(jsonReader, objectParser2));
                                break;
                            case 5:
                                CrashlyticsReport.Session.OperatingSystem.Builder builder5 = CrashlyticsReport.Session.OperatingSystem.builder();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    nextName5.getClass();
                                    switch (nextName5.hashCode()) {
                                        case -911706486:
                                            if (nextName5.equals("buildVersion")) {
                                                c9 = 0;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -293026577:
                                            if (nextName5.equals("jailbroken")) {
                                                c9 = 1;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 351608024:
                                            if (nextName5.equals("version")) {
                                                c9 = 2;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1874684019:
                                            if (nextName5.equals("platform")) {
                                                c9 = 3;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        default:
                                            c9 = 65535;
                                            break;
                                    }
                                    if (c9 != 0) {
                                        if (c9 != 1) {
                                            if (c9 != 2) {
                                                if (c9 != 3) {
                                                    jsonReader.skipValue();
                                                } else {
                                                    builder5.setPlatform(jsonReader.nextInt());
                                                }
                                            } else {
                                                builder5.setVersion(jsonReader.nextString());
                                            }
                                        } else {
                                            builder5.setJailbroken(jsonReader.nextBoolean());
                                        }
                                    } else {
                                        builder5.setBuildVersion(jsonReader.nextString());
                                    }
                                }
                                jsonReader.endObject();
                                builder3.setOs(builder5.build());
                                break;
                            case 6:
                                CrashlyticsReport.Session.Application.Builder builder6 = CrashlyticsReport.Session.Application.builder();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName6 = jsonReader.nextName();
                                    nextName6.getClass();
                                    switch (nextName6.hashCode()) {
                                        case -1618432855:
                                            if (nextName6.equals("identifier")) {
                                                c10 = 0;
                                                break;
                                            }
                                            c10 = 65535;
                                            break;
                                        case 351608024:
                                            if (nextName6.equals("version")) {
                                                c10 = 1;
                                                break;
                                            }
                                            c10 = 65535;
                                            break;
                                        case 719853845:
                                            if (nextName6.equals("installationUuid")) {
                                                c10 = 2;
                                                break;
                                            }
                                            c10 = 65535;
                                            break;
                                        case 1975623094:
                                            if (nextName6.equals("displayVersion")) {
                                                c10 = 3;
                                                break;
                                            }
                                            c10 = 65535;
                                            break;
                                        default:
                                            c10 = 65535;
                                            break;
                                    }
                                    if (c10 != 0) {
                                        if (c10 != 1) {
                                            if (c10 != 2) {
                                                if (c10 != 3) {
                                                    jsonReader.skipValue();
                                                } else {
                                                    builder6.setDisplayVersion(jsonReader.nextString());
                                                }
                                            } else {
                                                builder6.setInstallationUuid(jsonReader.nextString());
                                            }
                                        } else {
                                            builder6.setVersion(jsonReader.nextString());
                                        }
                                    } else {
                                        builder6.setIdentifier(jsonReader.nextString());
                                    }
                                }
                                jsonReader.endObject();
                                builder3.setApp(builder6.build());
                                break;
                            case 7:
                                CrashlyticsReport.Session.User.Builder builder7 = CrashlyticsReport.Session.User.builder();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName7 = jsonReader.nextName();
                                    nextName7.getClass();
                                    if (!nextName7.equals("identifier")) {
                                        jsonReader.skipValue();
                                    } else {
                                        builder7.setIdentifier(jsonReader.nextString());
                                    }
                                }
                                jsonReader.endObject();
                                builder3.setUser(builder7.build());
                                break;
                            case '\b':
                                builder3.setGenerator(jsonReader.nextString());
                                break;
                            case '\t':
                                builder3.setCrashed(jsonReader.nextBoolean());
                                break;
                            case '\n':
                                builder3.setGeneratorType(jsonReader.nextInt());
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    builder.setSession(builder3.build());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return builder.build();
    }

    public CrashlyticsReport.Session.Event eventFromJson(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            CrashlyticsReport.Session.Event b6 = b(jsonReader);
            jsonReader.close();
            return b6;
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public String eventToJson(CrashlyticsReport.Session.Event event) {
        d dVar = f880a;
        dVar.getClass();
        StringWriter stringWriter = new StringWriter();
        try {
            dVar.a(event, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public CrashlyticsReport reportFromJson(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            CrashlyticsReport e = e(jsonReader);
            jsonReader.close();
            return e;
        } catch (IllegalStateException e6) {
            throw new IOException(e6);
        }
    }

    public String reportToJson(CrashlyticsReport crashlyticsReport) {
        d dVar = f880a;
        dVar.getClass();
        StringWriter stringWriter = new StringWriter();
        try {
            dVar.a(crashlyticsReport, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }
}
