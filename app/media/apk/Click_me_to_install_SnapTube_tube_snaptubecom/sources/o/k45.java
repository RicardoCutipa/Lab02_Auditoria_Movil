package o;
/* loaded from: classes2.dex */
public final class k45 {
    private static final i45 FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final i45 LITE_SCHEMA = new j45();

    public static i45 full() {
        return FULL_SCHEMA;
    }

    public static i45 lite() {
        return LITE_SCHEMA;
    }

    private static i45 loadSchemaForFullRuntime() {
        try {
            return (i45) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
