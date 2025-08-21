package o;

import androidx.webkit.WebMessageCompat;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
/* loaded from: classes.dex */
public abstract class ly8 implements WebMessageBoundaryInterface {
    public static final String[] a = {"WEB_MESSAGE_GET_MESSAGE_PAYLOAD"};

    public static ny8[] a(InvocationHandler[] invocationHandlerArr) {
        ny8[] ny8VarArr = new ny8[invocationHandlerArr.length];
        for (int i = 0; i < invocationHandlerArr.length; i++) {
            ny8VarArr[i] = new oy8(invocationHandlerArr[i]);
        }
        return ny8VarArr;
    }

    public static WebMessageCompat b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        ny8[] a2 = a(webMessageBoundaryInterface.getPorts());
        if (jz8.C.c()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) lc0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    return null;
                }
                return new WebMessageCompat(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), a2);
            }
            return new WebMessageCompat(webMessagePayloadBoundaryInterface.getAsString(), a2);
        }
        return new WebMessageCompat(webMessageBoundaryInterface.getData(), a2);
    }
}
