package com.snaptube.dataadapter.youtube;

import com.snaptube.dataadapter.youtube.engine.CommonDataEngine;
import com.snaptube.dataadapter.youtube.engine.MobileYoutubeDataEngine;
import com.snaptube.dataadapter.youtube.engine.PostDataEngine;
import com.snaptube.dataadapter.youtube.engine.WebYoutubeDataEngine;
import com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import o.ee5;
/* loaded from: classes3.dex */
public class YoutubeDataEngineFactory {
    public static YoutubeDataEngine createCombineEngine(ee5 ee5Var, SessionStore sessionStore) {
        final LinkedList linkedList = new LinkedList();
        linkedList.add(new CommonDataEngine(ee5Var, sessionStore));
        linkedList.add(new PostDataEngine(ee5Var, sessionStore));
        linkedList.add(new WebYoutubeDataEngine(ee5Var, sessionStore));
        linkedList.add(new MobileYoutubeDataEngine(ee5Var, sessionStore));
        return (YoutubeDataEngine) Proxy.newProxyInstance(YoutubeDataEngineFactory.class.getClassLoader(), new Class[]{YoutubeDataEngine.class}, new InvocationHandler() { // from class: com.snaptube.dataadapter.youtube.YoutubeDataEngineFactory.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                Iterator it2 = linkedList.iterator();
                if (it2.hasNext()) {
                    return method.invoke((YoutubeDataEngine) it2.next(), objArr);
                }
                throw new RuntimeException();
            }
        });
    }

    public static List<YoutubeDataEngine> createEngines(ee5 ee5Var, SessionStore sessionStore) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(new CommonDataEngine(ee5Var, sessionStore));
        linkedList.add(new MobileYoutubeDataEngine(ee5Var, sessionStore));
        linkedList.add(new WebYoutubeDataEngine(ee5Var, sessionStore));
        linkedList.add(new PostDataEngine(ee5Var, sessionStore));
        return linkedList;
    }
}
