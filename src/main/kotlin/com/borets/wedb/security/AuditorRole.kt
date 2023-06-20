package com.borets.wedb.security

import com.borets.addon.att.entity.Attachment
import com.borets.addon.country.entity.Country
import com.borets.addon.mu.entity.MeasurementUnit
import com.borets.addon.mu.entity.MeasurementUnitSet
import com.borets.addon.mu.entity.UserMuSet
import com.borets.addons.pna.entity.*
import com.borets.wedb.entity.*
import com.borets.wedb.entity.activities.*
import com.borets.wedb.entity.activities.representative.ClientRepresentative
import com.borets.wedb.entity.ft.FieldTrial
import com.borets.wedb.entity.ft.SuccessCriterion
import com.borets.wedb.entity.ft.SuccessCriterionType
import com.borets.wedb.entity.ft.TrialResultDetail
import com.borets.wedb.entity.newtech.NTTResponsible
import com.borets.wedb.entity.newtech.TechType
import com.borets.wedb.entity.newtech.Tracker
import com.borets.wedb.entity.system.*
import com.borets.wedb.entity.units.*
import com.borets.wedb.entity.units.Unit
import io.jmix.security.model.EntityAttributePolicyAction
import io.jmix.security.model.EntityPolicyAction
import io.jmix.security.role.annotation.*
import io.jmix.securityui.role.annotation.MenuPolicy
import io.jmix.securityui.role.annotation.ScreenPolicy

@ResourceRole(name = "Auditor", code = "auditor", scope = ["UI"])
interface AuditorRole {
    @MenuPolicy(menuIds = ["bpm_MyTasks.browse", "wedb_PivotActivitiesCount", "report_Report.run", "report_ShowPivotTable.screen", "report_ShowChart.screen", "wedb_country_browse", "wedb\$Area.browse", "wedb\$District.browse", "wedb\$Basin.browse", "wedb\$Reservoir.browse", "wedb\$Oilfield.browse", "wedb\$Pad.browse", "wedb\$Activity.browse", "wedb_ActivitySetBrowse", "wedb\$Well.browse", "wedb_WellMapScreen", "wedb\$WellRequest.browse", "wedb\$Unit.browse", "wedb\$UnitDetailed.browse", "wedb_Tracking.browse", "wedb_System.browse", "wedb\$Customer.browse", "wedb\$Contract.browse", "wedb\$Manufacturer.browse", "wedb\$ServiceFacility.browse", "wedb\$Employee.browse", "wedb\$DifaFailureGroup.browse", "wedb\$DifaFfUnit.browse", "wedb\$DifaImmediateCause.browse", "wedb\$DifaRootCause.browse", "wedb\$CompletionToolType.browse", "wedb_ProcessRole.browse", "wedb_PumpSize.browse", "wedb_PumpFlowrate.browse", "wedb_MotorSize.browse", "pn_Part.browse", "pn_PartDrive.browse", "pn_PartPump.browse", "pn_PartMotor.browse", "pn_PartMotorSeal.browse", "pn_PartGC.browse", "pn_PartGH.browse", "pn_PartGS.browse", "pn_PartMLE.browse", "pn_PartSensor.browse", "pn_PartCable.browse", "pn_PartBoltDischargeHead.browse", "pn_PartBoltIntake.browse", "pn_PartXFMR.browse", "pn_PartUMB.browse", "pn_PartOther.browse", "equipmentDashboardScreen", "qualityDashboardScreen", "country_Country.browse", "mu_MeasurementUnit.browse", "mu_MeasurementUnitSet.browse"])
    @ScreenPolicy(screenIds = ["*"])
    fun screens()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Activity::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Activity::class,
            actions = [EntityPolicyAction.READ])
    fun activity()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ActivityCommissioning::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ActivityCommissioning::class,
            actions = [EntityPolicyAction.READ])
    fun activityCommissioning()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ActivityDIFA::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ActivityDIFA::class,
            actions = [EntityPolicyAction.READ])
    fun activityDIFA()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ActivityFailure::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ActivityFailure::class,
            actions = [EntityPolicyAction.READ])
    fun activityFailure()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ActivityInstall::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ActivityInstall::class,
            actions = [EntityPolicyAction.READ])
    fun activityInstall()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ActivityLog::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ActivityLog::class,
            actions = [EntityPolicyAction.READ])
    fun activityLog()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ActivityPull::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ActivityPull::class,
            actions = [EntityPolicyAction.READ])
    fun activityPull()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ActivityStop::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ActivityStop::class,
            actions = [EntityPolicyAction.READ])
    fun activityStop()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ActivityOut::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ActivityOut::class,
            actions = [EntityPolicyAction.READ])
    fun activityOut()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ActivityTesting::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ActivityTesting::class,
            actions = [EntityPolicyAction.READ])
    fun activityTesting()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Area::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Area::class,
            actions = [EntityPolicyAction.READ])
    fun area()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Attachment::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Attachment::class,
            actions = [EntityPolicyAction.READ])
    fun attachment()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Basin::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Basin::class,
            actions = [EntityPolicyAction.READ])
    fun basin()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = DifaFfUnit::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = DifaFfUnit::class,
            actions = [EntityPolicyAction.READ])
    fun difaFfUnit()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ClientRepresentative::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ClientRepresentative::class,
            actions = [EntityPolicyAction.READ])
    fun clientRepresentative()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = CompletionTool::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = CompletionTool::class,
            actions = [EntityPolicyAction.READ])
    fun completionTool()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = CompletionToolType::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = CompletionToolType::class,
            actions = [EntityPolicyAction.READ])
    fun completionToolType()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Contract::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Contract::class,
            actions = [EntityPolicyAction.READ])
    fun contract()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Country::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Country::class,
            actions = [EntityPolicyAction.READ])
    fun country()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = CountryExt::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = CountryExt::class,
            actions = [EntityPolicyAction.READ])
    fun countryExt()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Customer::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Customer::class,
            actions = [EntityPolicyAction.READ])
    fun customer()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = DifaFailureGroup::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = DifaFailureGroup::class,
            actions = [EntityPolicyAction.READ])
    fun difaFailureGroup()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = DifaImmediateCause::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = DifaImmediateCause::class,
            actions = [EntityPolicyAction.READ])
    fun difaImmediateCause()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = DifaRootCause::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = DifaRootCause::class,
            actions = [EntityPolicyAction.READ])
    fun difaRootCause()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = District::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = District::class,
            actions = [EntityPolicyAction.READ])
    fun district()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Employee::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Employee::class,
            actions = [EntityPolicyAction.READ])
    fun employee()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = FieldTrial::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = FieldTrial::class,
            actions = [EntityPolicyAction.READ])
    fun fieldTrial()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = InstallPlan::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = InstallPlan::class,
            actions = [EntityPolicyAction.READ])
    fun installPlan()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Manufacturer::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Manufacturer::class,
            actions = [EntityPolicyAction.READ])
    fun manufacturer()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = MeasurementUnit::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = MeasurementUnit::class,
            actions = [EntityPolicyAction.READ])
    fun measurementUnit()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = MeasurementUnitSet::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = MeasurementUnitSet::class,
            actions = [EntityPolicyAction.READ])
    fun measurementUnitSet()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = MotorSize::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = MotorSize::class,
            actions = [EntityPolicyAction.READ])
    fun motorSize()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = NTTResponsible::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = NTTResponsible::class,
            actions = [EntityPolicyAction.READ])
    fun nTTResponsible()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Oilfield::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Oilfield::class,
            actions = [EntityPolicyAction.READ])
    fun oilfield()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Pad::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Pad::class,
            actions = [EntityPolicyAction.READ])
    fun pad()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Part::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Part::class,
            actions = [EntityPolicyAction.READ])
    fun part()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartBoltDischargeHead::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartBoltDischargeHead::class,
            actions = [EntityPolicyAction.READ])
    fun partBoltDischargeHead()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartBoltIntake::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartBoltIntake::class,
            actions = [EntityPolicyAction.READ])
    fun partBoltIntake()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartCable::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartCable::class,
            actions = [EntityPolicyAction.READ])
    fun partCable()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartDrive::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartDrive::class,
            actions = [EntityPolicyAction.READ])
    fun partDrive()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartGC::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartGC::class,
            actions = [EntityPolicyAction.READ])
    fun partGC()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartGH::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartGH::class,
            actions = [EntityPolicyAction.READ])
    fun partGH()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartGS::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartGS::class,
            actions = [EntityPolicyAction.READ])
    fun partGS()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartMLE::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartMLE::class,
            actions = [EntityPolicyAction.READ])
    fun partMLE()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartMotor::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartMotor::class,
            actions = [EntityPolicyAction.READ])
    fun partMotor()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartMotorSeal::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartMotorSeal::class,
            actions = [EntityPolicyAction.READ])
    fun partMotorSeal()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartOther::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartOther::class,
            actions = [EntityPolicyAction.READ])
    fun partOther()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartPump::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartPump::class,
            actions = [EntityPolicyAction.READ])
    fun partPump()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartSensor::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartSensor::class,
            actions = [EntityPolicyAction.READ])
    fun partSensor()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartUMB::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartUMB::class,
            actions = [EntityPolicyAction.READ])
    fun partUMB()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PartXFMR::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PartXFMR::class,
            actions = [EntityPolicyAction.READ])
    fun partXFMR()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ProcessRole::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ProcessRole::class,
            actions = [EntityPolicyAction.READ])
    fun processRole()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PumpFlowrate::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PumpFlowrate::class,
            actions = [EntityPolicyAction.READ])
    fun pumpFlowrate()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = PumpSize::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = PumpSize::class,
            actions = [EntityPolicyAction.READ])
    fun pumpSize()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = RequestEditWell::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = RequestEditWell::class,
            actions = [EntityPolicyAction.READ])
    fun requestEditWell()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = RequestNewWell::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = RequestNewWell::class,
            actions = [EntityPolicyAction.READ])
    fun requestNewWell()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = RequestWell::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = RequestWell::class,
            actions = [EntityPolicyAction.READ])
    fun requestWell()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Reservoir::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Reservoir::class,
            actions = [EntityPolicyAction.READ])
    fun reservoir()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = ServiceFacility::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = ServiceFacility::class,
            actions = [EntityPolicyAction.READ])
    fun serviceFacility()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = SuccessCriterion::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = SuccessCriterion::class,
            actions = [EntityPolicyAction.READ])
    fun successCriterion()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = SuccessCriterionType::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = SuccessCriterionType::class,
            actions = [EntityPolicyAction.READ])
    fun successCriterionType()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = System::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = System::class,
            actions = [EntityPolicyAction.READ])
    fun system()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = SystemRunlife::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = SystemRunlife::class,
            actions = [EntityPolicyAction.READ])
    fun systemRunlife()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = SystemUnit::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = SystemUnit::class,
            actions = [EntityPolicyAction.READ])
    fun systemUnit()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = TechType::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = TechType::class,
            actions = [EntityPolicyAction.READ])
    fun techType()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Tracker::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Tracker::class,
            actions = [EntityPolicyAction.READ])
    fun tracker()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Tracking::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Tracking::class,
            actions = [EntityPolicyAction.READ])
    fun tracking()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = TrackingPart::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = TrackingPart::class,
            actions = [EntityPolicyAction.READ])
    fun trackingPart()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = TrackingUnit::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = TrackingUnit::class,
            actions = [EntityPolicyAction.READ])
    fun trackingUnit()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = TrialResultDetail::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = TrialResultDetail::class,
            actions = [EntityPolicyAction.READ])
    fun trialResultDetail()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Unit::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Unit::class,
            actions = [EntityPolicyAction.READ])
    fun unit()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitBoltDischargeHead::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitBoltDischargeHead::class,
            actions = [EntityPolicyAction.READ])
    fun unitBoltDischargeHead()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitBoltIntake::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitBoltIntake::class,
            actions = [EntityPolicyAction.READ])
    fun unitBoltIntake()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitCable::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitCable::class,
            actions = [EntityPolicyAction.READ])
    fun unitCable()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitDrive::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitDrive::class,
            actions = [EntityPolicyAction.READ])
    fun unitDrive()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitGC::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitGC::class,
            actions = [EntityPolicyAction.READ])
    fun unitGC()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitGH::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitGH::class,
            actions = [EntityPolicyAction.READ])
    fun unitGH()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitGS::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitGS::class,
            actions = [EntityPolicyAction.READ])
    fun unitGS()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitMLE::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitMLE::class,
            actions = [EntityPolicyAction.READ])
    fun unitMLE()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitMotor::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitMotor::class,
            actions = [EntityPolicyAction.READ])
    fun unitMotor()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitMotorSeal::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitMotorSeal::class,
            actions = [EntityPolicyAction.READ])
    fun unitMotorSeal()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitOther::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitOther::class,
            actions = [EntityPolicyAction.READ])
    fun unitOther()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitPump::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitPump::class,
            actions = [EntityPolicyAction.READ])
    fun unitPump()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UnitSensor::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UnitSensor::class,
            actions = [EntityPolicyAction.READ])
    fun unitSensor()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = User::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = User::class,
            actions = [EntityPolicyAction.READ])
    fun user()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = UserMuSet::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = UserMuSet::class,
            actions = [EntityPolicyAction.READ])
    fun userMuSet()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = Well::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = Well::class,
            actions = [EntityPolicyAction.READ])
    fun well()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = WellCasingDetail::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = WellCasingDetail::class,
            actions = [EntityPolicyAction.READ])
    fun wellCasingDetail()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = WellDwhExcel::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = WellDwhExcel::class,
            actions = [EntityPolicyAction.READ])
    fun wellDwhExcel()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = WellGeologyFluid::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = WellGeologyFluid::class,
            actions = [EntityPolicyAction.READ])
    fun wellGeologyFluid()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = WellSC::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = WellSC::class,
            actions = [EntityPolicyAction.READ])
    fun wellSC()

    @EntityAttributePolicyContainer(
            EntityAttributePolicy(entityClass = WellTubingDetail::class, attributes = ["*"], action = EntityAttributePolicyAction.VIEW))
    @EntityPolicy(
            entityClass = WellTubingDetail::class,
            actions = [EntityPolicyAction.READ])
    fun wellTubingDetail()

    @SpecificPolicy(resources = ["ui.filter.modifyConfiguration"])
    fun specific()
}