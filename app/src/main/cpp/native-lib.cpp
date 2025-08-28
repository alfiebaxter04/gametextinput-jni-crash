#include <jni.h>
#include <thread>
#include <android/log.h>
#include "game-text-input/gametextinput.h"

static GameTextInput* g_game_text_input = nullptr;

extern "C" JNIEXPORT void JNICALL
Java_com_example_game_1text_1input_1cache_1crash_MainActivity_initGameTextInput(
        JNIEnv *env,
        jobject /* this */) {
    __android_log_print(ANDROID_LOG_INFO, "GTI_CrashTest", "Init on main thread");
    g_game_text_input = GameTextInput_init(env, 0);
}

void use_gti_on_thread() {
    __android_log_print(ANDROID_LOG_INFO, "GTI_CrashTest", "Destroying GTI on background thread...");

    GameTextInput_destroy(g_game_text_input);
    g_game_text_input = nullptr;

    __android_log_print(ANDROID_LOG_ERROR, "GTI_CrashTest", "This line will not be reached.");
}

extern "C" JNIEXPORT void JNICALL
Java_com_example_game_1text_1input_1cache_1crash_MainActivity_triggerCrashFromBackgroundThread(
        JNIEnv *env,
        jobject /* this */) {
    if (!g_game_text_input) {
        __android_log_print(ANDROID_LOG_ERROR, "GTI_CrashTest", "GTI not initialized or already destroyed!");
        return;
    }

    std::thread crash_thread(use_gti_on_thread);
    crash_thread.join();
}
