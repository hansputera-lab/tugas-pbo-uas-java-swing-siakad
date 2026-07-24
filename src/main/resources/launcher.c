#include <windows.h>
#include <stdio.h>

int WINAPI WinMain(HINSTANCE hInstance, HINSTANCE hPrevInstance, LPSTR lpCmdLine, int nCmdShow) {
    char exePath[MAX_PATH], appDir[MAX_PATH];
    GetModuleFileNameA(NULL, exePath, MAX_PATH);
    strcpy(appDir, exePath);
    char* lastSlash = strrchr(appDir, '\\');
    if (lastSlash) *lastSlash = '\0';

    char jarPath[MAX_PATH];
    snprintf(jarPath, sizeof(jarPath), "%s\\siakad-swing-1.0.0.jar", appDir);

    char cmd[1280];

    char runtimePath[MAX_PATH];
    snprintf(runtimePath, sizeof(runtimePath), "%s\\runtime\\bin\\java.exe", appDir);

    DWORD attr = GetFileAttributesA(runtimePath);
    if (attr != INVALID_FILE_ATTRIBUTES && (attr & FILE_ATTRIBUTE_DIRECTORY) == 0) {
        snprintf(cmd, sizeof(cmd),
            "\"%s\" -Dfile.encoding=UTF-8 -jar \"%s\"",
            runtimePath, jarPath);
    } else {
        snprintf(cmd, sizeof(cmd),
            "java -Dfile.encoding=UTF-8 -jar \"%s\"", jarPath);
    }

    STARTUPINFOA si = { sizeof(si) };
    PROCESS_INFORMATION pi;

    if (!CreateProcessA(NULL, cmd, NULL, NULL, FALSE, 0, NULL, NULL, &si, &pi)) {
        char msg[600];
        snprintf(msg, sizeof(msg),
            "Java tidak ditemukan.\n\n"
            "SIAKAD membutuhkan Java Runtime 17 atau lebih baru.\n"
            "Download: https://adoptium.net/\n\n"
            "Error code: %lu", GetLastError());
        MessageBoxA(NULL, msg, "SIAKAD - Error", MB_OK | MB_ICONERROR);
        return 1;
    }

    CloseHandle(pi.hThread);
    WaitForSingleObject(pi.hProcess, INFINITE);
    CloseHandle(pi.hProcess);
    return 0;
}
