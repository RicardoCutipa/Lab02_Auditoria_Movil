package o;
/* loaded from: classes2.dex */
public final class vh4 {
    private static final com.google.protobuf.z FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final com.google.protobuf.z LITE_SCHEMA = new com.google.protobuf.a0();

    public static com.google.protobuf.z full() {
        return FULL_SCHEMA;
    }

    public static com.google.protobuf.z lite() {
        return LITE_SCHEMA;
    }

    private static com.google.protobuf.z loadSchemaForFullRuntime() {
        try {
            return (com.google.protobuf.z) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
