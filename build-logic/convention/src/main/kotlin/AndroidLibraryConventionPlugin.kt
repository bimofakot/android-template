import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.library")
        pluginManager.apply("massbim.detekt")

        val minSdkValue = providers.gradleProperty("MIN_SDK").get().toInt()
        val compileSdkValue = providers.gradleProperty("COMPILE_SDK").get().toInt()

        extensions.configure<LibraryExtension> {
            compileSdk = compileSdkValue
            compileSdkMinor = 1

            defaultConfig {
                minSdk = minSdkValue
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                consumerProguardFiles("consumer-rules.pro")
            }

            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }
        }
    }
}

