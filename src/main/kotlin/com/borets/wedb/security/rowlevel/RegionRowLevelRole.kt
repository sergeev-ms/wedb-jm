package com.borets.wedb.security.rowlevel

import com.borets.addon.country.entity.Country
import com.borets.wedb.entity.*
import com.borets.wedb.entity.activities.Activity
import com.borets.wedb.entity.newtech.Tracker
import com.borets.wedb.entity.system.System
import com.borets.wedb.entity.units.Unit
import io.jmix.security.role.annotation.JpqlRowLevelPolicy
import io.jmix.security.role.annotation.RowLevelRole

@RowLevelRole(name = "Region", code = "region")
interface RegionRowLevelRole {
    @JpqlRowLevelPolicy(entityClass = Activity::class, where = "{E}.country.id IN :current_user_regions")
    fun activity()
    @JpqlRowLevelPolicy(entityClass = Area::class, where = "{E}.country.id IN :current_user_regions")
    fun area()
    @JpqlRowLevelPolicy(entityClass = Basin::class, where = "{E}.country.id IN :current_user_regions")
    fun basin()
    @JpqlRowLevelPolicy(entityClass = Country::class, where = "{E}.id IN :current_user_regions")
    fun country()
    @JpqlRowLevelPolicy(entityClass = Customer::class, where = "{E}.country.id IN :current_user_regions")
    fun customer()
    @JpqlRowLevelPolicy(entityClass = District::class, where = "{E}.country.id IN :current_user_regions")
    fun district()
    @JpqlRowLevelPolicy(entityClass = Employee::class, where = "{E}.country.id IN :current_user_regions")
    fun employee()
    @JpqlRowLevelPolicy(entityClass = Oilfield::class, where = "{E}.country.id IN :current_user_regions")
    fun oilfield()
    @JpqlRowLevelPolicy(entityClass = Pad::class, where = "{E}.country.id IN :current_user_regions")
    fun pad()
    @JpqlRowLevelPolicy(entityClass = Reservoir::class, where = "{E}.country.id IN :current_user_regions")
    fun reservoir()
    @JpqlRowLevelPolicy(entityClass = ServiceFacility::class, where = "{E}.country.id IN :current_user_regions")
    fun serviceFacility()
    @JpqlRowLevelPolicy(entityClass = Unit::class, where = "{E}.country.id IN :current_user_regions")
    fun unit()
    @JpqlRowLevelPolicy(entityClass = Well::class, where = "{E}.country.id IN :current_user_regions")
    fun well()
    @JpqlRowLevelPolicy(entityClass = RequestWell::class, where = "{E}.country.id IN :current_user_regions")
    fun requestWell()
    @JpqlRowLevelPolicy(entityClass = Tracker::class, where = "{E}.country.id IN :current_user_regions")
    fun tracker()
    @JpqlRowLevelPolicy(entityClass = System::class, where = "{E}.country.id IN :current_user_regions")
    fun system()
}