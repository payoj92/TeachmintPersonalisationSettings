# Strip debug and verbose logs in release
-assumenosideeffects class android.util.Log {
    public static int d(...);
    public static int v(...);
}

# Keep activity class name (referenced in manifest)
-keep class com.teachmint.personalisationsettings.MainActivity { *; }
