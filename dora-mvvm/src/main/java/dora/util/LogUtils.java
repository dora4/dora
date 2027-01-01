/*
 * Copyright (C) 2023 The Dora Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dora.util;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;

/**
 * The logging tool defaults to filtering tags as [dora-log].
 * It also acts as a central logger for caught exceptions, so every recoverable
 * failure keeps a stack trace instead of being swallowed silently.
 * 简体中文：日志工具，默认过滤标签为[dora-log]。
 * 同时作为被捕获异常的集中记录器，让每一处可恢复的失败都保留堆栈，而不是被静默吞掉。
 * <p>
 * Two styles of API are provided:
 * 1) Simple message helpers: i/e/d/w/v(msg), tag/format variants, and string-res overloads.
 * 2) Scope + throwable helpers: i/e/d/w/v(scope, message, throwable) that keep a stack trace.
 * 简体中文：提供两类 API：
 * 1) 简单消息方法：i/e/d/w/v(msg)、tag/format 变体及字符串资源重载。
 * 2) 业务范围 + 异常方法：i/e/d/w/v(scope, message, throwable)，可保留异常堆栈。
 */
public final class LogUtils {

    /**
     * The default log output tag.
     * 简体中文：默认的日志输出标签。
     */
    public static final String TAG = "dora-log";

    private LogUtils() {
        // Utility class, do not instantiate.
        // 工具类，禁止实例化。
    }

    // ============================================================
    // INFO — 信息级别
    // ============================================================

    public static void i(String msg) {
        itag(TAG, msg);
    }

    public static void i(@StringRes int resId) {
        itag(TAG, GlobalContext.get().getString(resId));
    }

    public static void itag(String tag, String msg) {
        Log.i(tag, msg);
    }

    public static void iformat(String tag, String format, Object... values) {
        itag(tag, String.format(format, values));
    }

    /**
     * Logs an info message with an optional throwable stack trace under a business scope.
     * 在指定业务范围下记录信息消息，并可附带异常堆栈。
     *
     * @param scope     short business scope, such as the class or method name
     *                  简体中文：简短业务范围，例如类名或方法名
     * @param message   what happened
     *                  简体中文：发生的事件描述
     * @param throwable caught exception, may be null when only a message is available
     *                  简体中文：捕获到的异常，仅有消息时可为 null
     */
    public static void i(@NonNull String scope, @NonNull String message, @Nullable Throwable throwable) {
        Log.i(TAG, formatScope(scope, message), throwable);
    }

    // ============================================================
    // ERROR — 错误级别
    // ============================================================

    public static void e(String msg) {
        etag(TAG, msg);
    }

    public static void e(@StringRes int resId) {
        etag(TAG, GlobalContext.get().getString(resId));
    }

    public static void e(Exception e) {
        etag(TAG, e.toString());
    }

    public static void etag(String tag, String msg) {
        Log.e(tag, msg);
    }

    public static void eformat(String tag, String format, Object... values) {
        etag(tag, String.format(format, values));
    }

    /**
     * Logs an unexpected failure as an error with its stack trace under a business scope.
     * 在指定业务范围下以错误级别记录非预期失败及其堆栈。
     *
     * @param scope     short business scope, such as the class or method name
     *                  简体中文：简短业务范围，例如类名或方法名
     * @param message   what failed and which fallback was taken
     *                  简体中文：失败的动作以及采取的降级方式
     * @param throwable caught exception, may be null when only a message is available
     *                  简体中文：捕获到的异常，仅有消息时可为 null
     */
    public static void e(@NonNull String scope, @NonNull String message, @Nullable Throwable throwable) {
        Log.e(TAG, formatScope(scope, message), throwable);
    }

    // ============================================================
    // DEBUG — 调试级别
    // ============================================================

    public static void d(String msg) {
        dtag(TAG, msg);
    }

    public static void d(@StringRes int resId) {
        dtag(TAG, GlobalContext.get().getString(resId));
    }

    public static void dtag(String tag, String msg) {
        Log.d(tag, msg);
    }

    public static void dformat(String tag, String format, Object... values) {
        dtag(tag, String.format(format, values));
    }

    /**
     * Logs a debug message with an optional throwable stack trace under a business scope.
     * 在指定业务范围下记录调试消息，并可附带异常堆栈。
     *
     * @param scope     short business scope, such as the class or method name
     *                  简体中文：简短业务范围，例如类名或方法名
     * @param message   what happened
     *                  简体中文：发生的事件描述
     * @param throwable caught exception, may be null when only a message is available
     *                  简体中文：捕获到的异常，仅有消息时可为 null
     */
    public static void d(@NonNull String scope, @NonNull String message, @Nullable Throwable throwable) {
        Log.d(TAG, formatScope(scope, message), throwable);
    }

    // ============================================================
    // WARN — 警告级别
    // ============================================================

    public static void w(String msg) {
        wtag(TAG, msg);
    }

    public static void w(@StringRes int resId) {
        wtag(TAG, GlobalContext.get().getString(resId));
    }

    public static void wtag(String tag, String msg) {
        Log.w(tag, msg);
    }

    public static void wformat(String tag, String format, Object... values) {
        wtag(tag, String.format(format, values));
    }

    /**
     * Logs a recoverable failure as a warning with its stack trace under a business scope.
     * 在指定业务范围下以警告级别记录可恢复的失败及其堆栈。
     *
     * @param scope     short business scope, such as the class or method name
     *                  简体中文：简短业务范围，例如类名或方法名
     * @param message   what failed and which fallback was taken
     *                  简体中文：失败的动作以及采取的降级方式
     * @param throwable caught exception, may be null when only a message is available
     *                  简体中文：捕获到的异常，仅有消息时可为 null
     */
    public static void w(@NonNull String scope, @NonNull String message, @Nullable Throwable throwable) {
        Log.w(TAG, formatScope(scope, message), throwable);
    }

    // ============================================================
    // VERBOSE — 详细级别
    // ============================================================

    public static void v(String msg) {
        vtag(TAG, msg);
    }

    public static void v(@StringRes int resId) {
        vtag(TAG, GlobalContext.get().getString(resId));
    }

    public static void vtag(String tag, String msg) {
        Log.v(tag, msg);
    }

    public static void vformat(String tag, String format, Object... values) {
        vtag(tag, String.format(format, values));
    }

    /**
     * Logs a verbose message with an optional throwable stack trace under a business scope.
     * 在指定业务范围下记录详细级别消息，并可附带异常堆栈。
     *
     * @param scope     short business scope, such as the class or method name
     *                  简体中文：简短业务范围，例如类名或方法名
     * @param message   what happened
     *                  简体中文：发生的事件描述
     * @param throwable caught exception, may be null when only a message is available
     *                  简体中文：捕获到的异常，仅有消息时可为 null
     */
    public static void v(@NonNull String scope, @NonNull String message, @Nullable Throwable throwable) {
        Log.v(TAG, formatScope(scope, message), throwable);
    }

    // ============================================================
    // INTERNAL — 内部辅助
    // ============================================================

    /**
     * Formats the log body as "[scope] message", matching the AppLog style.
     * 将日志正文格式化为 "[scope] message"，与 AppLog 风格保持一致。
     */
    private static String formatScope(@NonNull String scope, @NonNull String message) {
        return "[" + scope + "] " + message;
    }
}
