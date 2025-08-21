package o;
/* loaded from: classes2.dex */
public final class q92 {
    private static final com.google.protobuf.m LITE_SCHEMA = new com.google.protobuf.n();
    private static final com.google.protobuf.m FULL_SCHEMA = loadSchemaForFullRuntime();

    public static com.google.protobuf.m full() {
        com.google.protobuf.m mVar = FULL_SCHEMA;
        if (mVar != null) {
            return mVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static com.google.protobuf.m lite() {
        return LITE_SCHEMA;
    }

    private static com.google.protobuf.m loadSchemaForFullRuntime() {
        try {
            return (com.google.protobuf.m) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
