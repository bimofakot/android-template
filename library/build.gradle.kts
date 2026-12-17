plugins {
    alias(libs.plugins.massbim.android.library)
}

android {
    namespace = "com.massbim.library"
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
}
