package com.borets.wedb.helper;

import com.borets.addons.pna.entity.*;
import com.borets.wedb.entity.units.*;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

public class UnitPartLinks {
    private static final Map<Class<? extends Unit>, Class<? extends Part>> unitPartMap = new HashMap<>();

    static {
        unitPartMap.put(UnitMotor.class, PartMotor.class);
        unitPartMap.put(UnitPump.class, PartPump.class);
        unitPartMap.put(UnitGS.class, PartGS.class);
        unitPartMap.put(UnitGC.class, PartGC.class);
        unitPartMap.put(UnitGH.class, PartGH.class);
        unitPartMap.put(UnitMotorSeal.class, PartMotorSeal.class);
        unitPartMap.put(UnitMLE.class, PartMLE.class);
        unitPartMap.put(UnitCable.class, PartCable.class);
        unitPartMap.put(UnitSensor.class, PartSensor.class);
        unitPartMap.put(UnitDrive.class, PartDrive.class);
        unitPartMap.put(UnitBoltIntake.class, PartBoltIntake.class);
        unitPartMap.put(UnitBoltDischargeHead.class, PartBoltDischargeHead.class);
    }

    private static Map<String, String> motorAttrNames = new HashMap<>();

    static {
//        motorAttrNames.put("unitSize", "param1");
        motorAttrNames.put("unitPower", "param2");
        motorAttrNames.put("voltage", "param3");
        motorAttrNames.put("materialSpec", "param4");
        motorAttrNames.put("mleType", "param5");
        motorAttrNames.put("rubberType", "param7");
        motorAttrNames.put("sectionType", "param8");
        motorAttrNames.put("tempResistance", "param9");
        motorAttrNames.put("unitCurrent", "param10");
//        motorAttrNames.put("motorType", "param11"); now have to set manually because of different attribute types
    }

    private static Map<String, String> cableAttrNames = new HashMap<>();

    static {
        cableAttrNames.put("unitSize", "param1");
        cableAttrNames.put("cableType", "param2");
        cableAttrNames.put("voltage", "param3");
        cableAttrNames.put("armorType", "param4");
        cableAttrNames.put("conductorType", "param5");
        cableAttrNames.put("insulationType", "param7");
    }

    private static Map<String, String> driveAttrNames = new HashMap<>();

    static {
        driveAttrNames.put("power", "param2");
        driveAttrNames.put("voltage", "param3");
        driveAttrNames.put("enclosureDesign", "param7");
    }

    private static Map<String, String> pumpAttrNames = new HashMap<>();

    static {
//        pumpAttrNames.put("unitSize", "param1");
//        pumpAttrNames.put("flowrate", "param2");
        pumpAttrNames.put("rotation", "param3");
        pumpAttrNames.put("materialSpec", "param4");
        pumpAttrNames.put("bearingsScheme", "param5");
        pumpAttrNames.put("shaftMaterial", "param6");
        pumpAttrNames.put("rubberType", "param7");
        pumpAttrNames.put("sectionType", "param8");
        pumpAttrNames.put("length", "param10");
//        pumpAttrNames.put("assemblyType", "param11"); now have to set manually because of different attribute types
        pumpAttrNames.put("stageMaterial", "param12");
        pumpAttrNames.put("stageCount", "param13");
    }

    private static Map<String, String> gsAttrNames = new HashMap<>();

    static {
        gsAttrNames.put("unitSize", "param1");
        gsAttrNames.put("flowrate", "param2");
        gsAttrNames.put("rotation", "param3");
        gsAttrNames.put("materialSpec", "param4");
        gsAttrNames.put("shaftMaterial", "param6");
        gsAttrNames.put("rubberType", "param7");
    }

    private static Map<String, String> ghAttrNames = new HashMap<>();

    static {
        ghAttrNames.put("unitSize", "param1");
        ghAttrNames.put("flowrate", "param2");
        ghAttrNames.put("rotation", "param3");
        ghAttrNames.put("materialSpec", "param4");
        ghAttrNames.put("bearingsScheme", "param5");
        ghAttrNames.put("shaftMaterial", "param6");
        ghAttrNames.put("length", "param10");
        ghAttrNames.put("stageCount", "param13");
    }

    private static Map<String, String> gcAttrNames = new HashMap<>();

    static {
        gcAttrNames.put("unitSize", "param1");
        gcAttrNames.put("flowrate", "param2");
        gcAttrNames.put("rotation", "param3");
        gcAttrNames.put("materialSpec", "param4");
        gcAttrNames.put("shaftMaterial", "param6");
        gcAttrNames.put("rubberType", "param7");
    }

    private static Map<String, String> motorSealAttrNames = new HashMap<>();

    static {
        motorSealAttrNames.put("unitSize", "param1");
//        motorSealAttrNames.put("capability", "param3"); now have to set manually because of different attribute types
        motorSealAttrNames.put("materialSpec", "param4");
        motorSealAttrNames.put("rubberType", "param7");
//        motorSealAttrNames.put("configuration", "param8");
    }

    private static Map<String, String> mleAttrNames = new HashMap<>();

    static {
        mleAttrNames.put("unitSize", "param1");
        mleAttrNames.put("cableType", "param2");
        mleAttrNames.put("voltage", "param3");
        mleAttrNames.put("armorType", "param4");
        mleAttrNames.put("insulationType", "param7");
        mleAttrNames.put("length", "param10");
    }

    private static Map<String, String> sensorAttrNames = new HashMap<>();

    static {
        sensorAttrNames.put("unitSize", "param1");
        sensorAttrNames.put("materialSpec", "param4");
        sensorAttrNames.put("series", "param5");
    }

    private static Map<String, String> boltDischargeHeadAttrNames = new HashMap<>();

    static {
        boltDischargeHeadAttrNames.put("unitSize", "param1");
        boltDischargeHeadAttrNames.put("materialSpec", "param4");
    }

    private static Map<String, String> boltIntakeAttrNames = new HashMap<>();

    static {
        boltIntakeAttrNames.put("unitSize", "param1");
        boltIntakeAttrNames.put("rotation", "param3");
        boltIntakeAttrNames.put("materialSpec", "param4");
        boltIntakeAttrNames.put("shaftMaterial", "param6");
    }

    private static Map<Class<? extends Unit>, Map<String, String>> attrNames = new HashMap<>();

    static {
        attrNames.put(UnitMotor.class, motorAttrNames);
        attrNames.put(UnitCable.class, cableAttrNames);
        attrNames.put(UnitDrive.class, driveAttrNames);
        attrNames.put(UnitPump.class, pumpAttrNames);
        attrNames.put(UnitGS.class, gsAttrNames);
        attrNames.put(UnitGH.class, ghAttrNames);
        attrNames.put(UnitGC.class, gcAttrNames);
        attrNames.put(UnitMotorSeal.class, motorSealAttrNames);
        attrNames.put(UnitMLE.class, mleAttrNames);
        attrNames.put(UnitSensor.class, sensorAttrNames);
        attrNames.put(UnitBoltDischargeHead.class, boltDischargeHeadAttrNames);
        attrNames.put(UnitBoltIntake.class, boltIntakeAttrNames);
    }

    public static Map<Class<? extends Unit>, Class<? extends Part>> getUnitPartMap() {
        return unitPartMap;
    }

    public static Map<Class<? extends Unit>, Map<String, String>> getAttrNames() {
        return attrNames;
    }

    @Nullable
    public static Class<? extends Part> getPartClass(Class<? extends Unit> unitClass) {
        return unitPartMap.get(unitClass);
    }

    @Nullable
    public static Map<String, String> getUnitPartAttrNamesMap(Class<? extends Unit> unitClass) {
        return attrNames.get(unitClass);
    }

    @Nullable
    public static Class<? extends Unit> getUnitClass(Class<? extends Part> partClass) {
        return unitPartMap.entrySet().stream()
                .filter(entry -> partClass.equals(entry.getValue()))
                .findFirst()
                .map(Map.Entry::getKey)
                .orElse(null);
    }
}
