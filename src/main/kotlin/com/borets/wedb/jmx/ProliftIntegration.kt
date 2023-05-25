//package com.borets.wedb.jmx
//
//import com.borets.wedb.config.ProliftConfig
//import com.borets.wedb.prolift.worker.ProliftIntegrationWorker
//import org.springframework.stereotype.Component
//import javax.inject.Inject
//import io.jmix.core.security.Authenticated
//
//@Component("wedb_ProliftIntegration")
//class ProliftIntegration : ProliftIntegrationMBean {
//    @Inject
//    private lateinit var proliftIntegrationWorker: ProliftIntegrationWorker
//
//    @Inject
//    private lateinit var proliftConfig: ProliftConfig
//
//    @Authenticated
//    override fun getProjects(): String? {
//        return proliftIntegrationWorker.getProjects().prettyPrint()
//    }
//
//    @Authenticated
//    override fun getCases(projectId: Int): String? {
//        return proliftIntegrationWorker.getProjectCases(projectId).prettyPrint()
//    }
//
//    @Authenticated
//    override fun getCaseEquipment(caseId: Int): String? {
//        return proliftIntegrationWorker.getCaseEquipment(caseId).prettyPrint()
//    }
//
//    override fun getUri(): String {
//        return proliftConfig.getUri()
//    }
//
//    override fun setUri(uri: String) {
//        proliftConfig.setUri(uri)
//    }
//}
//
//fun Any.prettyPrint(): String {
//
//    var indentLevel = 0
//    val indentWidth = 4
//
//    fun padding() = "".padStart(indentLevel * indentWidth)
//
//    val toString = toString()
//
//    val stringBuilder = StringBuilder(toString.length)
//
//    var i = 0
//    while (i < toString.length) {
//        when (val char = toString[i]) {
//            '(', '[', '{' -> {
//                indentLevel++
//                stringBuilder.appendLine(char).append(padding())
//            }
//
//            ')', ']', '}' -> {
//                indentLevel--
//                stringBuilder.appendLine().append(padding()).append(char)
//            }
//
//            ',' -> {
//                stringBuilder.appendLine(char).append(padding())
//                // ignore space after comma as we have added a newline
//                val nextChar = toString.getOrElse(i + 1) { char }
//                if (nextChar == ' ') i++
//            }
//
//            else -> {
//                stringBuilder.append(char)
//            }
//        }
//        i++
//    }
//
//    return stringBuilder.toString()
//}