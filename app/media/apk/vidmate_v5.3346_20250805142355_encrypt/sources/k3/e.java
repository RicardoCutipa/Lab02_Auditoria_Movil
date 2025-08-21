package k3;

import p.i;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e {
    public static int[] _values() {
        return i.c(11);
    }

    public static int a(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        return i6 != 4 ? 0 : 5;
                    }
                    return 4;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    public static /* synthetic */ int b(int i6) {
        if (i6 == 1) {
            return 0;
        }
        if (i6 == 2) {
            return 1;
        }
        if (i6 == 3) {
            return 2;
        }
        if (i6 == 4) {
            return 3;
        }
        if (i6 == 5) {
            return 7;
        }
        if (i6 == 6) {
            return 8;
        }
        if (i6 == 7) {
            return 9;
        }
        if (i6 == 8) {
            return 10;
        }
        if (i6 == 9) {
            return 11;
        }
        if (i6 == 10) {
            return 12;
        }
        if (i6 == 11) {
            return 13;
        }
        throw null;
    }

    public static int c(String str, int i6) {
        return String.valueOf(str).length() + i6;
    }

    public static String d(String str, long j6) {
        return str + j6;
    }

    public static String e(String str, String str2) {
        return str + str2;
    }

    public static String f(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static /* synthetic */ String g(int i6) {
        if (i6 == 1) {
            return "UNKNOWN_COMPARISON_TYPE";
        }
        if (i6 == 2) {
            return "LESS_THAN";
        }
        if (i6 == 3) {
            return "GREATER_THAN";
        }
        if (i6 == 4) {
            return "EQUAL";
        }
        if (i6 == 5) {
            return "BETWEEN";
        }
        throw null;
    }

    public static /* synthetic */ String h(int i6) {
        return i6 == 1 ? "NO_ERROR" : i6 == 2 ? "PROTOCOL_ERROR" : i6 == 3 ? "INTERNAL_ERROR" : i6 == 4 ? "FLOW_CONTROL_ERROR" : i6 == 5 ? "REFUSED_STREAM" : i6 == 6 ? "CANCEL" : i6 == 7 ? "COMPRESSION_ERROR" : i6 == 8 ? "CONNECT_ERROR" : i6 == 9 ? "ENHANCE_YOUR_CALM" : i6 == 10 ? "INADEQUATE_SECURITY" : i6 == 11 ? "HTTP_1_1_REQUIRED" : "null";
    }

    public static /* synthetic */ String i(int i6) {
        return i6 == 1 ? "ATTEMPT_MIGRATION" : i6 == 2 ? "NOT_GENERATED" : i6 == 3 ? "UNREGISTERED" : i6 == 4 ? "REGISTERED" : i6 == 5 ? "REGISTER_ERROR" : "null";
    }

    public static /* synthetic */ String j(int i6) {
        return i6 == 1 ? "OK" : i6 == 2 ? "BAD_CONFIG" : "null";
    }

    public static /* synthetic */ String k(int i6) {
        return i6 == 1 ? "OK" : i6 == 2 ? "TRANSIENT_ERROR" : i6 == 3 ? "FATAL_ERROR" : "null";
    }

    public static /* synthetic */ String l(int i6) {
        return i6 == 1 ? "RUN_AS_NON_EXPEDITED_WORK_REQUEST" : i6 == 2 ? "DROP_WORK_REQUEST" : "null";
    }
}
