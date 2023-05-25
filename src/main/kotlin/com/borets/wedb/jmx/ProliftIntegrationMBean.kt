//package com.borets.wedb.jmx
//
////import com.haulmont.cuba.core.sys.jmx.JmxBean
//import org.springframework.jmx.export.annotation.ManagedOperation
//import org.springframework.jmx.export.annotation.ManagedOperationParameter
//import org.springframework.jmx.export.annotation.ManagedOperationParameters
//import org.springframework.jmx.export.annotation.ManagedResource
//
////@JmxBean(module = "wedb", alias = "proliftIntegration")
//@ManagedResource(description = "JMX bean for check Prolift integration")
//interface ProliftIntegrationMBean {
//
//    fun getUri(): String
//    fun setUri(uri: String)
//
//    @ManagedOperation(description = "Get all Projects")
//    fun getProjects(): String?
//
//    @ManagedOperation(description = "Get Project's cases")
//    @ManagedOperationParameters(
//        value = [ManagedOperationParameter(
//            name = "projectId",
//            description = "ID of the Project"
//        )]
//    )
//    fun getCases(projectId: Int): String?
//
//    @ManagedOperation(description = "Get Case's equipment")
//    @ManagedOperationParameters(value = [ManagedOperationParameter(name = "caseId", description = "ID of the Case")])
//    fun getCaseEquipment(caseId: Int): String?
//}