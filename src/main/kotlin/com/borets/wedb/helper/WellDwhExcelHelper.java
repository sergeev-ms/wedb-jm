package com.borets.wedb.helper;

import com.borets.wedb.entity.enums.*;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

public class WellDwhExcelHelper {
    private static Map<String, WellClass> wellClassMap = new HashMap<>();

    static {
        wellClassMap.put("OIL", WellClass.OIL);
        wellClassMap.put("GAS", WellClass.GAS);
        wellClassMap.put("OIL & GAS", WellClass.OG);
        wellClassMap.put("WATER SUPPLY", WellClass.WATER);
        wellClassMap.put("INJECTION", WellClass.INJECTION);
        wellClassMap.put("SALTWATER INJECTION", WellClass.INJECTION);
        wellClassMap.put("DRY HOLE", WellClass.DRY);
    }

    @Nullable
    public static WellClass getWellClassEnum(@Nullable String value) {
        if (value != null) {
            return wellClassMap.get(value);
        } else return null;
    }

    private static Map<String, WellApplicationType> appTypeMap = new HashMap<>();

    static {
        appTypeMap.put("Conventiional Hz", WellApplicationType.CONVENTIONAL);
        appTypeMap.put("Conventional", WellApplicationType.CONVENTIONAL);
        appTypeMap.put("CO2", WellApplicationType.CO2);
        appTypeMap.put("WATER PRODUCTION", WellApplicationType.WATER_PRODUCTION);
        appTypeMap.put("Unconventional", WellApplicationType.UNCONVENTIONAL);
    }

    @Nullable
    public static WellApplicationType getWellAppTypeEnum(@Nullable String value) {
        if (value != null) {
            return appTypeMap.get(value);
        } else return null;
    }

    private static Map<String, WellGeometry> geometryMap = new HashMap<>();

    static {
        geometryMap.put("DIRECTIONAL", WellGeometry.DEVIATED);
        geometryMap.put("HORIZONTAL", WellGeometry.HORIZONTAL);
        geometryMap.put("VERTICAL", WellGeometry.VERTICAL);
        geometryMap.put("DEVIATED", WellGeometry.DEVIATED);
    }

    @Nullable
    public static WellGeometry getGeometryEnum(@Nullable String value) {
        if (value != null) {
            return geometryMap.get(value);
        } else return null;
    }

    private static Map<String, WellTubeSize> tubeSizeMap = new HashMap<>();

    static {
        tubeSizeMap.put("2 7/8", WellTubeSize.TWO_AND_SEVEN_EIGHTS);
        tubeSizeMap.put("3.5", WellTubeSize.THREE_AND_HALF);
        tubeSizeMap.put("3 1/2", WellTubeSize.THREE_AND_HALF);
        tubeSizeMap.put("2 3/8", WellTubeSize.TWO_AND_THREE_EIGHTS);

        tubeSizeMap.put("2,375", WellTubeSize.TWO_AND_THREE_EIGHTS);
        tubeSizeMap.put("2,625", WellTubeSize.TWO_AND_FIVE_EIGHTS);
        tubeSizeMap.put("2,875", WellTubeSize.TWO_AND_SEVEN_EIGHTS);
        tubeSizeMap.put("3,5", WellTubeSize.THREE_AND_HALF);
        tubeSizeMap.put("4,5", WellTubeSize.FOUR_AND_HALF);

    }

    @Nullable
    public static WellTubeSize getTubeSizeEnum(@Nullable String value) {
        if (value != null) {
            return tubeSizeMap.get(value);
        } else return null;
    }

    private static Map<String, WellCasingSize> casingSizeMap = new HashMap<>();

    static {
        casingSizeMap.put("4.5", WellCasingSize.FOUR_AND_HALF);
        casingSizeMap.put("4 1/2", WellCasingSize.FOUR_AND_HALF);
        casingSizeMap.put("5.5", WellCasingSize.FIVE_AND_HALF);
        casingSizeMap.put("5,5", WellCasingSize.FIVE_AND_HALF);
        casingSizeMap.put("5 1/2", WellCasingSize.FIVE_AND_HALF);
        casingSizeMap.put("7", WellCasingSize.SEVEN);
        casingSizeMap.put("7 5/8", WellCasingSize.SEVEN_AND_FIVE_EIGHTS);
        casingSizeMap.put("8 5/8", WellCasingSize.EIGHT_AND_FIVE_EIGHTS);
    }

    @Nullable
    public static WellCasingSize getCasingSizeEnum(@Nullable String value) {
        if (value != null) {
            return casingSizeMap.get(value);
        } else return null;
    }

    private static Map<String, WellCasingWeight> casingWeightMap = new HashMap<>();

    static {
        casingWeightMap.put("9", WellCasingWeight.NINE);
        casingWeightMap.put("10", WellCasingWeight.TEN);
        casingWeightMap.put("10.5", WellCasingWeight.TEN_POINT_FIVE);
        casingWeightMap.put("11.5", WellCasingWeight.ELEVEN_POINT_FIVE);
        casingWeightMap.put("14", WellCasingWeight.FOURTEEN);
        casingWeightMap.put("14.00", WellCasingWeight.FOURTEEN);
        casingWeightMap.put("15", WellCasingWeight.FIFTEEN);
        casingWeightMap.put("15.5", WellCasingWeight.FIFTEEN_POINT_FIVE);
        casingWeightMap.put("15.50", WellCasingWeight.FIFTEEN_POINT_FIVE);
        casingWeightMap.put("17", WellCasingWeight.SEVENTEEN);
        casingWeightMap.put("17.00", WellCasingWeight.SEVENTEEN);
        casingWeightMap.put("20", WellCasingWeight.TWENTY);
        casingWeightMap.put("20.00", WellCasingWeight.TWENTY);
        casingWeightMap.put("23", WellCasingWeight.TWENTY_THREE);
        casingWeightMap.put("23.00", WellCasingWeight.TWENTY_THREE);
        casingWeightMap.put("24", WellCasingWeight.TWENTY_FOUR);
        casingWeightMap.put("24.00", WellCasingWeight.TWENTY_FOUR);
        casingWeightMap.put("26", WellCasingWeight.TWENTY_SIX);
        casingWeightMap.put("26.00", WellCasingWeight.TWENTY_SIX);
        casingWeightMap.put("28", WellCasingWeight.TWENTY_EIGHT);
        casingWeightMap.put("29", WellCasingWeight.TWENTY_NINE);
    }

    @Nullable
    public static WellCasingWeight getCasingWeightEnum(@Nullable String value) {
        if (value != null) {
            return casingWeightMap.get(value);
        } else return null;
    }
}
