package com.tencent.shadow.core.common;

import java.util.Map;
/* loaded from: classes.dex */
public interface Logger {
    public static final String STAT_ACTIVITY_ONCREATE = "activityOnCreate";
    public static final String STAT_APPLICATION_ONCREATE_CALLED = "applicationOnCreate";
    public static final String STAT_APPLICATION_ONCREATE_CALLED_REALLY = "applicationOnCreateReally";
    public static final String STAT_BIND_PPS = "bindPPS";
    public static final String STAT_COPY_SO = "copySo";
    public static final String STAT_EXCEPTION = "exception";
    public static final String STAT_EXTRACT_PLUGINMANAGER = "extractPluginManager";
    public static final String STAT_EXTRACT_PLUGINS = "extractPlugins";
    public static final String STAT_EXTRACT_PLUGINSINFO = "extractPluginInfos";
    public static final String STAT_LOAD_LOADER = "loadLoader";
    public static final String STAT_LOAD_PLUGINS = "loadPlugins";
    public static final String STAT_LOAD_PLUGIN_MANAGER = "loadPluginManager";
    public static final String STAT_ODEX = "odex";
    public static final String STAT_OPEN_APP = "openApp";
    public static final String STAT_SERVICE_ONCREATE = "serviceOnCreate";
    public static final String STAT_START_ACTIVITY = "startActivity";
    public static final String STAT_START_SERVICE = "startService";

    void debug(String str);

    void debug(String str, Object obj);

    void debug(String str, Object obj, Object obj2);

    void debug(String str, Throwable th);

    void debug(String str, Object... objArr);

    void error(String str);

    void error(String str, Object obj);

    void error(String str, Object obj, Object obj2);

    void error(String str, Throwable th);

    void error(String str, Object... objArr);

    String getName();

    void info(String str);

    void info(String str, Object obj);

    void info(String str, Object obj, Object obj2);

    void info(String str, Throwable th);

    void info(String str, Object... objArr);

    boolean isDebugEnabled();

    boolean isErrorEnabled();

    boolean isInfoEnabled();

    boolean isTraceEnabled();

    boolean isWarnEnabled();

    void report(String str);

    void report(String str, Map<String, String> map);

    void report(String str, Map<String, String> map, Throwable th);

    void trace(String str);

    void trace(String str, Object obj);

    void trace(String str, Object obj, Object obj2);

    void trace(String str, Throwable th);

    void trace(String str, Object... objArr);

    void warn(String str);

    void warn(String str, Object obj);

    void warn(String str, Object obj, Object obj2);

    void warn(String str, Throwable th);

    void warn(String str, Object... objArr);
}
