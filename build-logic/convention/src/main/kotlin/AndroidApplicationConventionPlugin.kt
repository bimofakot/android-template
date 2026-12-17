import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.application")
        pluginManager.apply("massbim.detekt")

        val minSdkValue = providers.gradleProperty("MIN_SDK").get().toInt()
        val targetSdkValue = providers.gradleProperty("TARGET_SDK").get().toInt()
        val compileSdkValue = providers.gradleProperty("COMPILE_SDK").get().toInt()
        val versionNameValue = providers.gradleProperty("VERSION_NAME").get().trim()
        val versionCodeValue = calculateVersionCode(versionNameValue)

        extensions.configure<ApplicationExtension> {
            compileSdk = compileSdkValue
            compileSdkMinor = 1

            defaultConfig {
                minSdk = minSdkValue
                targetSdk = targetSdkValue
                versionName = versionNameValue
                versionCode = versionCodeValue
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            }

            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }

            buildTypes {
                release {
                    isMinifyEnabled = true
                    isShrinkResources = true
                    proguardFiles(
                        getDefaultProguardFile("proguard-android-optimize.txt"),
                        "proguard-rules.pro",
                    )
                }
            }
        }
    }

    private fun calculateVersionCode(versionName: String): Int {
        val core = versionName.substringBefore("-").split(".")
        require(core.size == 3) {
            "VERSION_NAME '$versionName' harus berformat SemVer x.y.z (contoh: 0.1.0 atau 1.2.3-beta.1)"
        }
        val major = core[0].toInt()
        val minor = core[1].toInt()
        val patch = core[2].toInt()
        return major * 10000 + minor * 100 + patch
    }
}

