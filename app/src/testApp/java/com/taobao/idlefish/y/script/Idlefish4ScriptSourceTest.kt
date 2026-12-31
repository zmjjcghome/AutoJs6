package com.taobao.idlefish.y.script

import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.Idlefish4RuntimeContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class Idlefish4ScriptSourceTest {

    @get:Rule
    val temporaryFolder = TemporaryFolder()

    @Test
    fun javaScriptAndAutoFilesMapToTheirIdlefish4SourceTypes() {
        val js = temporaryFolder.newFile("main.js")
        val auto = temporaryFolder.newFile("record.auto")

        val jsSource = Idlefish4ScriptSource.forFile(js)
        assertEquals(Idlefish4ScriptSource.ENGINE, jsSource.engineName)
        assertEquals(Idlefish4RuntimeContract.SOURCE_TYPE_JAVASCRIPT, jsSource.sourceType)
        assertEquals(js.absoluteFile, jsSource.file)
        assertEquals(js.absoluteFile.parent, jsSource.workingDirectory)
        assertEquals("main", jsSource.name)
        assertEquals("js", jsSource.extension)
        assertNull(jsSource.projectDirectory)

        val autoSource = Idlefish4ScriptSource.forFile(auto)
        assertEquals(Idlefish4RuntimeContract.SOURCE_TYPE_AUTO, autoSource.sourceType)
        assertEquals("auto", autoSource.extension)

        assertTrue(Idlefish4ScriptSource.isEligibleFile(js))
        assertTrue(Idlefish4ScriptSource.isEligibleFile(auto))
        assertFalse(Idlefish4ScriptSource.isEligibleFile(temporaryFolder.newFile("notes.txt")))
        assertFalse(Idlefish4ScriptSource.isEligibleFile(temporaryFolder.newFolder("dir")))
    }

    @Test
    fun projectsResolveTheMainScriptAndUseTheProjectAsWorkingDirectory() {
        val project = temporaryFolder.newFolder("project")
        File(project, "entry.js").writeText("toast('hi');")
        File(project, "project.json").writeText("""{"name":"demo","main":"entry.js","versionName":"1.0.0","versionCode":1,"packageName":"org.example.demo"}""")

        assertTrue(Idlefish4ScriptSource.isEligibleProject(project))
        // ProjectConfig parsing touches android.util.Log, so the JVM test exercises the pure resolver.
        val source = requireNotNull(Idlefish4ScriptSource.resolveProjectMain(project, "entry.js"))
        assertEquals(File(project, "entry.js").absoluteFile, source.file)
        assertEquals(project.absoluteFile, source.projectDirectory)
        assertEquals(project.absolutePath, source.workingDirectory)
        assertEquals(Idlefish4RuntimeContract.SOURCE_TYPE_JAVASCRIPT, source.sourceType)
        assertEquals(Idlefish4ScriptSource.ENGINE, source.engineName)
    }

    @Test
    fun projectsWithoutUsableMainAreRejected() {
        val missingMain = temporaryFolder.newFolder("missing")
        File(missingMain, "project.json").writeText("""{"name":"demo","main":"absent.js"}""")
        assertTrue(Idlefish4ScriptSource.isEligibleProject(missingMain))
        assertNull(Idlefish4ScriptSource.resolveProjectMain(missingMain, "absent.js"))
        assertNull(Idlefish4ScriptSource.resolveProjectMain(missingMain, ""))
        assertNull(Idlefish4ScriptSource.resolveProjectMain(missingMain, null))

        val notAProject = temporaryFolder.newFolder("plain")
        assertFalse(Idlefish4ScriptSource.isEligibleProject(notAProject))
    }
}
