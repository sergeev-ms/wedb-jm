package com.borets.wedb.service.report.dto;

import org.apache.commons.lang3.time.FastDateFormat;

import java.util.Date;

public class DataHeader implements MapConvertable {
    String reportHeaderLine1;
    String reportHeaderLine2;
    String reportHeaderLine3;
    String reportNumber;
    String reportDate;
    String crewLeader;
    String crew1;
    String crew2;
    String crew3;
    String crew4;
    String clientName1;
    String clientName2;
    String clientName3;
    String clientPhone1;
    String clientPhone2;
    String clientPhone3;
    String jobStarted;
    String jobFinished;
    String workowerCompany;
    String rig;
    String client;
    String installationNumber;
    String well;
    String field;
    String country;
    String wellGpsLocationLat;
    String wellGpsLocationLong;
    String casing1size; // INSTALL
    String casing2size; // INSTALL
    String casing3size; // INSTALL
    String casing1length; // INSTALL
    String casing2length; // INSTALL
    String casing3length; // INSTALL
    String tubing1size; // INSTALL
    String tubing2size; // INSTALL
    String tubing3size; // INSTALL
    String tubing1length; // INSTALL
    String tubing2length; // INSTALL
    String tubing3length; // INSTALL
    String tubing1Comments; // PULL
    String tubing2Comments; // PULL
    String tubing3Comments; // PULL
    String perforationTop; // INSTALL
    String perforationBottom; // INSTALL
    String linerTop; // INSTALL
    String linerSize; // INSTALL
    String bottomTemp; // INSTALL
    String deviation; // INSTALL
    String espBottom; // INSTALL
    String packerType; // INSTALL
    String packerSettingDepth; // INSTALL
    String packerComments; // PULL
    String pumpSettingDepth;
    String totalEspLength;
    String mCblBottomAB; // PULL
    String mCblBottomAC; // PULL
    String mCblBottomCD; // PULL
    String mCblBottomAG; // PULL
    String mCblBottomBG; // PULL
    String mCblBottomCG; // PULL
    String row1Pi; // PULL
    String row1Pd; // PULL
    String row1dP; // PULL
    String row1Ti; // PULL
    String row1Tm; // PULL
    String row1Vib; // PULL
    String row1Ct; // PULL
    String row1ClP; // PULL
    String row1Freq; // PULL
    String row1Volt; // PULL
    String row1Amp; // PULL
    String mCblSurfAB; // PULL
    String mCblSurfAC; // PULL
    String mCblSurfCD; // PULL
    String mCblSurfAG; // PULL
    String mCblSurfBG; // PULL
    String mCblSurfCG; // PULL
    String row2Pi; // PULL
    String row2Pd; // PULL
    String row2dP; // PULL
    String row2Ti; // PULL
    String row2Tm; // PULL
    String row2Vib; // PULL
    String row2Ct; // PULL
    String row2ClP; // PULL
    String row2Freq; // PULL
    String row2Volt; // PULL
    String row2Amp; // PULL
    String cableAB; // PULL
    String cableAC; // PULL
    String cableCD; // PULL
    String cableAG; // PULL
    String cableBG; // PULL
    String cableCG; // PULL
    String mtrMleAB; // PULL
    String mtrMleAC; // PULL
    String mtrMleCD; // PULL
    String mtrMleAG; // PULL
    String mtrMleBG; // PULL
    String mtrMleCG; // PULL
    String motor2AB; // PULL
    String motor2AC; // PULL
    String motor2CD; // PULL
    String motor2AG; // PULL
    String motor2BG; // PULL
    String motor2CG; // PULL

    public String getReportHeaderLine1() {
        return reportHeaderLine1;
    }

    public void setReportHeaderLine1(String reportHeaderLine1) {
        this.reportHeaderLine1 = reportHeaderLine1;
    }

    public String getReportHeaderLine2() {
        return reportHeaderLine2;
    }

    public void setReportHeaderLine2(String reportHeaderLine2) {
        this.reportHeaderLine2 = reportHeaderLine2;
    }

    public String getReportHeaderLine3() {
        return reportHeaderLine3;
    }

    public void setReportHeaderLine3(String reportHeaderLine3) {
        this.reportHeaderLine3 = reportHeaderLine3;
    }

    public String getCasing1length() {
        return casing1length;
    }

    public void setCasing1length(String casing1length) {
        this.casing1length = casing1length;
    }

    public String getCasing2length() {
        return casing2length;
    }

    public void setCasing2length(String casing2length) {
        this.casing2length = casing2length;
    }

    public String getCasing3length() {
        return casing3length;
    }

    public void setCasing3length(String casing3length) {
        this.casing3length = casing3length;
    }

    public String getTubing1length() {
        return tubing1length;
    }

    public void setTubing1length(String tubing1length) {
        this.tubing1length = tubing1length;
    }

    public String getTubing2length() {
        return tubing2length;
    }

    public void setTubing2length(String tubing2length) {
        this.tubing2length = tubing2length;
    }

    public String getTubing3length() {
        return tubing3length;
    }

    public void setTubing3length(String tubing3length) {
        this.tubing3length = tubing3length;
    }

    public String getReportNumber() {
        return reportNumber;
    }

    public void setReportNumber(String reportNumber) {
        this.reportNumber = reportNumber;
    }

    public String getReportDate() {
        return reportDate;
    }

    public void setReportDate(String reportDate) {
        this.reportDate = reportDate;
    }

    public void setReportDate(Date reportDate) {
        setReportDate(FastDateFormat.getInstance("yyyy-MM-dd").format(reportDate));
    }

    public String getCrewLeader() {
        return crewLeader;
    }

    public void setCrewLeader(String crewLeader) {
        this.crewLeader = crewLeader;
    }

    public String getCrew1() {
        return crew1;
    }

    public void setCrew1(String crew1) {
        this.crew1 = crew1;
    }

    public String getCrew2() {
        return crew2;
    }

    public void setCrew2(String crew2) {
        this.crew2 = crew2;
    }

    public String getCrew3() {
        return crew3;
    }

    public void setCrew3(String crew3) {
        this.crew3 = crew3;
    }

    public String getCrew4() {
        return crew4;
    }

    public void setCrew4(String crew4) {
        this.crew4 = crew4;
    }

    public String getClientName1() {
        return clientName1;
    }

    public void setClientName1(String clientName1) {
        this.clientName1 = clientName1;
    }

    public String getClientName2() {
        return clientName2;
    }

    public void setClientName2(String clientName2) {
        this.clientName2 = clientName2;
    }

    public String getClientName3() {
        return clientName3;
    }

    public void setClientName3(String clientName3) {
        this.clientName3 = clientName3;
    }

    public String getClientPhone1() {
        return clientPhone1;
    }

    public void setClientPhone1(String clientPhone1) {
        this.clientPhone1 = clientPhone1;
    }

    public String getClientPhone2() {
        return clientPhone2;
    }

    public void setClientPhone2(String clientPhone2) {
        this.clientPhone2 = clientPhone2;
    }

    public String getClientPhone3() {
        return clientPhone3;
    }

    public void setClientPhone3(String clientPhone3) {
        this.clientPhone3 = clientPhone3;
    }

    public String getJobStarted() {
        return jobStarted;
    }

    public void setJobStarted(String jobStarted) {
        this.jobStarted = jobStarted;
    }

    public String getJobFinished() {
        return jobFinished;
    }

    public void setJobFinished(String jobFinished) {
        this.jobFinished = jobFinished;
    }

    public String getWorkowerCompany() {
        return workowerCompany;
    }

    public void setWorkowerCompany(String workowerCompany) {
        this.workowerCompany = workowerCompany;
    }

    public String getRig() {
        return rig;
    }

    public void setRig(String rig) {
        this.rig = rig;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getInstallationNumber() {
        return installationNumber;
    }

    public void setInstallationNumber(String installationNumber) {
        this.installationNumber = installationNumber;
    }

    public String getWell() {
        return well;
    }

    public void setWell(String well) {
        this.well = well;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getWellGpsLocationLat() {
        return wellGpsLocationLat;
    }

    public void setWellGpsLocationLat(String wellGpsLocationLat) {
        this.wellGpsLocationLat = wellGpsLocationLat;
    }

    public String getWellGpsLocationLong() {
        return wellGpsLocationLong;
    }

    public void setWellGpsLocationLong(String wellGpsLocationLong) {
        this.wellGpsLocationLong = wellGpsLocationLong;
    }

    public String getCasing1size() {
        return casing1size;
    }

    public void setCasing1size(String casing1size) {
        this.casing1size = casing1size;
    }

    public String getCasing2size() {
        return casing2size;
    }

    public void setCasing2size(String casing2size) {
        this.casing2size = casing2size;
    }

    public String getCasing3size() {
        return casing3size;
    }

    public void setCasing3size(String casing3size) {
        this.casing3size = casing3size;
    }

    public String getTubing1size() {
        return tubing1size;
    }

    public void setTubing1size(String tubing1size) {
        this.tubing1size = tubing1size;
    }

    public String getTubing2size() {
        return tubing2size;
    }

    public void setTubing2size(String tubing2size) {
        this.tubing2size = tubing2size;
    }

    public String getTubing3size() {
        return tubing3size;
    }

    public void setTubing3size(String tubing3size) {
        this.tubing3size = tubing3size;
    }

    public String getPerforationTop() {
        return perforationTop;
    }

    public void setPerforationTop(String perforationTop) {
        this.perforationTop = perforationTop;
    }

    public String getPerforationBottom() {
        return perforationBottom;
    }

    public void setPerforationBottom(String perforationBottom) {
        this.perforationBottom = perforationBottom;
    }

    public String getLinerTop() {
        return linerTop;
    }

    public void setLinerTop(String linerTop) {
        this.linerTop = linerTop;
    }

    public String getLinerSize() {
        return linerSize;
    }

    public void setLinerSize(String linerSize) {
        this.linerSize = linerSize;
    }

    public String getBottomTemp() {
        return bottomTemp;
    }

    public void setBottomTemp(String bottomTemp) {
        this.bottomTemp = bottomTemp;
    }

    public String getDeviation() {
        return deviation;
    }

    public void setDeviation(String deviation) {
        this.deviation = deviation;
    }

    public String getEspBottom() {
        return espBottom;
    }

    public void setEspBottom(String espBottom) {
        this.espBottom = espBottom;
    }

    public String getPackerType() {
        return packerType;
    }

    public void setPackerType(String packerType) {
        this.packerType = packerType;
    }

    public String getPackerSettingDepth() {
        return packerSettingDepth;
    }

    public void setPackerSettingDepth(String packerSettingDepth) {
        this.packerSettingDepth = packerSettingDepth;
    }

    public String getPumpSettingDepth() {
        return pumpSettingDepth;
    }

    public void setPumpSettingDepth(String pumpSettingDepth) {
        this.pumpSettingDepth = pumpSettingDepth;
    }

    public String getTotalEspLength() {
        return totalEspLength;
    }

    public void setTotalEspLength(String totalEspLength) {
        this.totalEspLength = totalEspLength;
    }

    public String getTubing1Comments() {
        return tubing1Comments;
    }

    public void setTubing1Comments(String tubing1Comments) {
        this.tubing1Comments = tubing1Comments;
    }

    public String getTubing2Comments() {
        return tubing2Comments;
    }

    public void setTubing2Comments(String tubing2Comments) {
        this.tubing2Comments = tubing2Comments;
    }

    public String getTubing3Comments() {
        return tubing3Comments;
    }

    public void setTubing3Comments(String tubing3Comments) {
        this.tubing3Comments = tubing3Comments;
    }

    public String getPackerComments() {
        return packerComments;
    }

    public void setPackerComments(String packerComments) {
        this.packerComments = packerComments;
    }

    public String getmCblBottomAB() {
        return mCblBottomAB;
    }

    public void setmCblBottomAB(String mCblBottomAB) {
        this.mCblBottomAB = mCblBottomAB;
    }

    public String getmCblBottomAC() {
        return mCblBottomAC;
    }

    public void setmCblBottomAC(String mCblBottomAC) {
        this.mCblBottomAC = mCblBottomAC;
    }

    public String getmCblBottomCD() {
        return mCblBottomCD;
    }

    public void setmCblBottomCD(String mCblBottomCD) {
        this.mCblBottomCD = mCblBottomCD;
    }

    public String getmCblBottomAG() {
        return mCblBottomAG;
    }

    public void setmCblBottomAG(String mCblBottomAG) {
        this.mCblBottomAG = mCblBottomAG;
    }

    public String getmCblBottomBG() {
        return mCblBottomBG;
    }

    public void setmCblBottomBG(String mCblBottomBG) {
        this.mCblBottomBG = mCblBottomBG;
    }

    public String getmCblBottomCG() {
        return mCblBottomCG;
    }

    public void setmCblBottomCG(String mCblBottomCG) {
        this.mCblBottomCG = mCblBottomCG;
    }

    public String getRow1Pi() {
        return row1Pi;
    }

    public void setRow1Pi(String row1Pi) {
        this.row1Pi = row1Pi;
    }

    public String getRow1Pd() {
        return row1Pd;
    }

    public void setRow1Pd(String row1Pd) {
        this.row1Pd = row1Pd;
    }

    public String getRow1dP() {
        return row1dP;
    }

    public void setRow1dP(String row1dP) {
        this.row1dP = row1dP;
    }

    public String getRow1Ti() {
        return row1Ti;
    }

    public void setRow1Ti(String row1Ti) {
        this.row1Ti = row1Ti;
    }

    public String getRow1Tm() {
        return row1Tm;
    }

    public void setRow1Tm(String row1Tm) {
        this.row1Tm = row1Tm;
    }

    public String getRow1Vib() {
        return row1Vib;
    }

    public void setRow1Vib(String row1Vib) {
        this.row1Vib = row1Vib;
    }

    public String getRow1Ct() {
        return row1Ct;
    }

    public void setRow1Ct(String row1Ct) {
        this.row1Ct = row1Ct;
    }

    public String getRow1ClP() {
        return row1ClP;
    }

    public void setRow1ClP(String row1ClP) {
        this.row1ClP = row1ClP;
    }

    public String getRow1Freq() {
        return row1Freq;
    }

    public void setRow1Freq(String row1Freq) {
        this.row1Freq = row1Freq;
    }

    public String getRow1Volt() {
        return row1Volt;
    }

    public void setRow1Volt(String row1Volt) {
        this.row1Volt = row1Volt;
    }

    public String getRow1Amp() {
        return row1Amp;
    }

    public void setRow1Amp(String row1Amp) {
        this.row1Amp = row1Amp;
    }

    public String getmCblSurfAB() {
        return mCblSurfAB;
    }

    public void setmCblSurfAB(String mCblSurfAB) {
        this.mCblSurfAB = mCblSurfAB;
    }

    public String getmCblSurfAC() {
        return mCblSurfAC;
    }

    public void setmCblSurfAC(String mCblSurfAC) {
        this.mCblSurfAC = mCblSurfAC;
    }

    public String getmCblSurfCD() {
        return mCblSurfCD;
    }

    public void setmCblSurfCD(String mCblSurfCD) {
        this.mCblSurfCD = mCblSurfCD;
    }

    public String getmCblSurfAG() {
        return mCblSurfAG;
    }

    public void setmCblSurfAG(String mCblSurfAG) {
        this.mCblSurfAG = mCblSurfAG;
    }

    public String getmCblSurfBG() {
        return mCblSurfBG;
    }

    public void setmCblSurfBG(String mCblSurfBG) {
        this.mCblSurfBG = mCblSurfBG;
    }

    public String getmCblSurfCG() {
        return mCblSurfCG;
    }

    public void setmCblSurfCG(String mCblSurfCG) {
        this.mCblSurfCG = mCblSurfCG;
    }

    public String getRow2Pi() {
        return row2Pi;
    }

    public void setRow2Pi(String row2Pi) {
        this.row2Pi = row2Pi;
    }

    public String getRow2Pd() {
        return row2Pd;
    }

    public void setRow2Pd(String row2Pd) {
        this.row2Pd = row2Pd;
    }

    public String getRow2dP() {
        return row2dP;
    }

    public void setRow2dP(String row2dP) {
        this.row2dP = row2dP;
    }

    public String getRow2Ti() {
        return row2Ti;
    }

    public void setRow2Ti(String row2Ti) {
        this.row2Ti = row2Ti;
    }

    public String getRow2Tm() {
        return row2Tm;
    }

    public void setRow2Tm(String row2Tm) {
        this.row2Tm = row2Tm;
    }

    public String getRow2Vib() {
        return row2Vib;
    }

    public void setRow2Vib(String row2Vib) {
        this.row2Vib = row2Vib;
    }

    public String getRow2Ct() {
        return row2Ct;
    }

    public void setRow2Ct(String row2Ct) {
        this.row2Ct = row2Ct;
    }

    public String getRow2ClP() {
        return row2ClP;
    }

    public void setRow2ClP(String row2ClP) {
        this.row2ClP = row2ClP;
    }

    public String getRow2Freq() {
        return row2Freq;
    }

    public void setRow2Freq(String row2Freq) {
        this.row2Freq = row2Freq;
    }

    public String getRow2Volt() {
        return row2Volt;
    }

    public void setRow2Volt(String row2Volt) {
        this.row2Volt = row2Volt;
    }

    public String getRow2Amp() {
        return row2Amp;
    }

    public void setRow2Amp(String row2Amp) {
        this.row2Amp = row2Amp;
    }

    public String getCableAB() {
        return cableAB;
    }

    public void setCableAB(String cableAB) {
        this.cableAB = cableAB;
    }

    public String getCableAC() {
        return cableAC;
    }

    public void setCableAC(String cableAC) {
        this.cableAC = cableAC;
    }

    public String getCableCD() {
        return cableCD;
    }

    public void setCableCD(String cableCD) {
        this.cableCD = cableCD;
    }

    public String getCableAG() {
        return cableAG;
    }

    public void setCableAG(String cableAG) {
        this.cableAG = cableAG;
    }

    public String getCableBG() {
        return cableBG;
    }

    public void setCableBG(String cableBG) {
        this.cableBG = cableBG;
    }

    public String getCableCG() {
        return cableCG;
    }

    public void setCableCG(String cableCG) {
        this.cableCG = cableCG;
    }

    public String getMtrMleAB() {
        return mtrMleAB;
    }

    public void setMtrMleAB(String mtrMleAB) {
        this.mtrMleAB = mtrMleAB;
    }

    public String getMtrMleAC() {
        return mtrMleAC;
    }

    public void setMtrMleAC(String mtrMleAC) {
        this.mtrMleAC = mtrMleAC;
    }

    public String getMtrMleCD() {
        return mtrMleCD;
    }

    public void setMtrMleCD(String mtrMleCD) {
        this.mtrMleCD = mtrMleCD;
    }

    public String getMtrMleAG() {
        return mtrMleAG;
    }

    public void setMtrMleAG(String mtrMleAG) {
        this.mtrMleAG = mtrMleAG;
    }

    public String getMtrMleBG() {
        return mtrMleBG;
    }

    public void setMtrMleBG(String mtrMleBG) {
        this.mtrMleBG = mtrMleBG;
    }

    public String getMtrMleCG() {
        return mtrMleCG;
    }

    public void setMtrMleCG(String mtrMleCG) {
        this.mtrMleCG = mtrMleCG;
    }

    public String getMotor2AB() {
        return motor2AB;
    }

    public void setMotor2AB(String motor2AB) {
        this.motor2AB = motor2AB;
    }

    public String getMotor2AC() {
        return motor2AC;
    }

    public void setMotor2AC(String motor2AC) {
        this.motor2AC = motor2AC;
    }

    public String getMotor2CD() {
        return motor2CD;
    }

    public void setMotor2CD(String motor2CD) {
        this.motor2CD = motor2CD;
    }

    public String getMotor2AG() {
        return motor2AG;
    }

    public void setMotor2AG(String motor2AG) {
        this.motor2AG = motor2AG;
    }

    public String getMotor2BG() {
        return motor2BG;
    }

    public void setMotor2BG(String motor2BG) {
        this.motor2BG = motor2BG;
    }

    public String getMotor2CG() {
        return motor2CG;
    }

    public void setMotor2CG(String motor2CG) {
        this.motor2CG = motor2CG;
    }
}
