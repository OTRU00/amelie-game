plugins { id("com.android.application") }

android {
    namespace = "it.amelie.game"
    compileSdk = 35
    defaultConfig {
        applicationId = "it.amelie.game"
        minSdk = 24
        targetSdk = 35
        versionCode = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
        versionName = "1.0.${versionCode}"
    }
    buildTypes {
        release { isMinifyEnabled = false }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
