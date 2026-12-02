#include "telemetrydata.h"
#include <jni.h>

    extern "C" JNIEXPORT jstring JNICALL
    Java_com_example_telemetrydata_MainActivity_generateTelemetry(
            JNIEnv* env,
            jobject
    ) {
        arrayInitialiser();

        std::string result;

        for (int i = 0; i < 4; i++) {
            result += "Reading " + std::to_string(i + 1);
            result += ": " + std::to_string(telemetryArray[i]);
            result += "\n";
        }

        return env->NewStringUTF(result.c_str());
    }
