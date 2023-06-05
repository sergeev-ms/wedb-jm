package com.borets.wedb.screen.wellmap

import com.borets.wedb.entity.ServiceFacility
import com.borets.wedb.entity.Well
import com.borets.wedb.entity.enums.WellStatus
import com.haulmont.cuba.core.global.TemplateHelper
import io.jmix.charts.model.Color
import io.jmix.core.*
import io.jmix.mapsui.component.GeoMap
import io.jmix.mapsui.component.GeoMapImpl
import io.jmix.mapsui.component.PopupWindowOptions
import io.jmix.mapsui.component.layer.VectorLayer
import io.jmix.mapsui.component.layer.VectorLayer.GeoObjectClickEvent
import io.jmix.mapsui.component.layer.style.GeometryStyle
import io.jmix.mapsui.component.layer.style.GeometryStyles
import io.jmix.mapsui.component.leaflet.translators.GeoObjectWrapper
import io.jmix.ui.icon.JmixIcon
import io.jmix.ui.navigation.UrlRouting
import io.jmix.ui.screen.*
import org.springframework.beans.factory.annotation.Autowired
import javax.inject.Inject


@UiController("wedb_WellMapScreen")
@UiDescriptor("well-map-screen.xml")
class WellMapScreen : Screen() {
    @Inject
    lateinit var urlRouting: UrlRouting
    @Autowired
    private lateinit var dataManager: DataManager
    @Autowired
    private lateinit var geometryStyles: GeometryStyles
    @Autowired
    private lateinit var messages: Messages
    @Autowired
    private lateinit var resources: Resources

    @Autowired
    private lateinit var map: GeoMap

    @Install(to = "map.wellLayer", subject = "styleProvider")
    private fun wellLayerStyleProvider(well: Well): GeometryStyle {
        val color =
                when (well.getStatus()) {
                    WellStatus.READY -> Color.GREY.value
                    WellStatus.INSTALLED -> "#FFC036"
                    WellStatus.RUNNING -> Color.GREEN.value
                    WellStatus.OUT -> Color.PURPLE.value
                    else -> Color.WHITE.value
                }
        return geometryStyles.point()
                .withFontIcon(JmixIcon.CIRCLE)
                .setIconPathFillColor(color)
    }

    @Install(to = "map.sfLayer", subject = "styleProvider")
    private fun sfLayerStyleProvider(@Suppress("UNUSED_PARAMETER") serviceFacility: ServiceFacility): GeometryStyle {
        return geometryStyles.point()
                .withFontIcon(JmixIcon.WRENCH)
                .setIconTextFillColor(Color.BLUE.value)
    }

    @Subscribe("map.wellLayer")
    fun onMapWellsLayerGeoObjectClick(event: GeoObjectClickEvent<Well>) {
        val reloadedWell = dataManager.load(Id.of(event.item))
                .fetchPlan {
                    it.addAll("location", "status", "wellName", "wellID")
                            .add("customer", FetchPlan.INSTANCE_NAME)
                            .add("oilfield", FetchPlan.INSTANCE_NAME)
                            .add("country", FetchPlan.INSTANCE_NAME)
                            .add("serviceFacility", FetchPlan.INSTANCE_NAME)
                            .add("geologyFluid") {gfFp -> gfFp.add("wellClass")}
                            .add("systems") { systemsFp ->
                                systemsFp.add("crl")
                                        .add("install") { installFp ->
                                    installFp.addAll("targetRunLife", "dateAct") }
                            }
                }
                .one()

        val wellLayer: VectorLayer<Well> = map.getLayer("wellLayer")
        val geoObjectWrappersMap: Map<*, GeoObjectWrapper<Well>> = (map as GeoMapImpl).getGeoObjectWrappersMap(wellLayer)

        val popupWindowOptions = PopupWindowOptions()
                .setCloseOnClick(true)
                .setMaxWidth(400)

        geoObjectWrappersMap[event.item.id]?.let {
            it.setPopupContent(processTemplate(reloadedWell))
                    .setPopupOptions(popupWindowOptions)
                    .openPopup()
        }
    }

    private fun processTemplate(well: Well): String {
        val substitutions: MutableMap<String, Any> = mutableMapOf()
        substitutions["editUrl"] = urlRouting.routeGenerator.getEditorRoute(well)
        substitutions["entity"] = well
        substitutions["wellType"] = messages.getMessage(well.geologyFluid!!.getWellClass()!!)
        substitutions["wellStatus"] = messages.getMessage(well.getStatus()!!)
        substitutions["crl"] = messages.getMessage(well.getStatus()!!)
        val systems = well.systems
                .sortedBy { it.dateInstall }
                .toList()
        substitutions["systems"] = systems

        val template = resources.getResourceAsString(TEMPLATE_PATH_WELL_POPUP)
        //freemarker was removed from jmix (only presents in cuba-support)
        return TemplateHelper.processTemplate(template, substitutions)
    }

    companion object {
        private const val TEMPLATE_PATH_WELL_POPUP = "com/borets/wedb/templates/map_well_infowindow_template.ftlx"
    }
}