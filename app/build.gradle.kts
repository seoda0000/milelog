
plugins {
    alias(libs.plugins.android.application)
}

// CI(GitHub Actions)에서만 설정되는 값. 로컬 빌드에서는 비어 있어 기존과 동일하게 동작한다.
val ciKeystore: String? = System.getenv("KEYSTORE_FILE")
val ciVersionCode: Int? = System.getenv("VERSION_CODE")?.toInt()

android {
    namespace = "com.medistep.milelog"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.medistep.milelog"
        minSdk = 30
        targetSdk = 34
        versionCode = ciVersionCode ?: 1
        versionName = if (ciVersionCode != null) "1.0.$ciVersionCode" else "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (ciKeystore != null) {
            // 기존에 설치된 앱과 같은 키로 서명해야 데이터를 유지한 채 업데이트된다.
            create("ci") {
                storeFile = file(ciKeystore)
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.findByName("ci")
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    viewBinding {
        enable = true
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    implementation("com.airbnb.android:lottie:6.0.0")
    implementation("androidx.sqlite:sqlite:2.2.0")

    implementation("org.apache.poi:poi:5.2.3")
    implementation("org.apache.poi:poi-ooxml:5.2.3")
    implementation("com.airbnb.android:lottie:6.0.0")

}

