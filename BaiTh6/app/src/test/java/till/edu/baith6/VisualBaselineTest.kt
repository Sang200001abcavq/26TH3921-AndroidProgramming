package till.edu.baith6

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.BeforeClass
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowLog
import org.robolectric.shadows.ShadowLooper
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w360dp-h800dp-xxhdpi")
class VisualBaselineTest {

    companion object {
        @JvmStatic
        @BeforeClass
        fun clearScreenshots() {
            val dir = File("build/outputs/screenshots/${VisualBaselineTest::class.java.simpleName}")
            if (dir.exists()) {
                dir.listFiles { file -> file.extension == "png" }?.forEach { it.delete() }
            }
        }
    }

    @Before
    fun setUp() {
        ShadowLog.stream = System.out
    }

    @Test
    fun captureMainActivity() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            ShadowLooper.idleMainLooper()
            scenario.onActivity { activity ->
                val mainContainer = activity.findViewById<ViewGroup>(R.id.main)
                assertNotNull("Root ConstraintLayout @id/main should exist", mainContainer)
                assertEquals(View.VISIBLE, mainContainer.visibility)
                assertTrue("Root container should be shown", mainContainer.isShown)
                assertTrue("Root width should be positive", mainContainer.width > 0)
                assertTrue("Root height should be positive", mainContainer.height > 0)

                assertEquals(1, mainContainer.childCount)
                val greetingText = mainContainer.getChildAt(0) as? TextView
                assertNotNull("Expected TextView child inside @id/main", greetingText)
                assertEquals(View.VISIBLE, greetingText!!.visibility)
                assertTrue("Greeting TextView should be shown", greetingText.isShown)
                assertEquals("Hello World!", greetingText.text.toString())
                assertTrue("Greeting TextView width should be positive", greetingText.width > 0)
                assertTrue("Greeting TextView height should be positive", greetingText.height > 0)

                val root = activity.window.decorView.rootView
                assertTrue("Decor root view should have positive dimensions", root.width > 0 && root.height > 0)
                val bitmap = Bitmap.createBitmap(root.width, root.height, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bitmap)
                canvas.drawColor(Color.WHITE)
                root.draw(canvas)
                saveScreenshot(bitmap, "captureMainActivity_01_initial")
            }
        }
    }

    private fun saveScreenshot(bitmap: Bitmap, fileName: String) {
        val localDir = File("build/outputs/screenshots/${this::class.java.simpleName}")
        if (!localDir.exists()) {
            localDir.mkdirs()
        }
        val file = File(localDir, "$fileName.png")
        try {
            FileOutputStream(file).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            println("SCREENSHOT_DIR: ${localDir.absolutePath}")
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }
}
