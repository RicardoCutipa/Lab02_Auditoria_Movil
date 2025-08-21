package o;

import java.util.List;
import java.util.Map;
import kotlin.reflect.KVisibility;
/* loaded from: classes5.dex */
public interface dx3 extends cx3 {
    Object call(Object... objArr);

    Object callBy(Map map);

    List getParameters();

    vx3 getReturnType();

    List getTypeParameters();

    KVisibility getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
