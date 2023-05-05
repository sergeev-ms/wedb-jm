package com.borets.wedb.core.beans;

import com.borets.wedb.entity.enums.ActivityFailureReason;
import com.borets.wedb.entity.enums.ActivityPullReason;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.system.SystemRunlife;
import io.jmix.core.TimeSource;
import org.springframework.stereotype.Component;

import javax.annotation.Nullable;
import javax.inject.Inject;
import javax.validation.constraints.NotNull;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Component(CalculateRunlifeBean.NAME)
public class CalculateRunlifeBean {
    public static final String NAME = "wedb_CalculateRunlifeBean";

    @Inject
    private TimeSource timeSource;

    public int getCurrentRunlife(@NotNull System system) {
        return getRunlife(system, null, timeSource.currentTimestamp());
    }

    public int getRunlife(@NotNull System system, Date windowBegin, @NotNull Date windowEnd) {
        long rl = 0L;
        if (system.getDateCommissioning() == null)
            return (int) rl;
        Date dateFrom = getDateFrom(system, windowBegin);
        Date dateTo = getDateTo(system, windowEnd);
        if (dateFrom != null) {
//            rl = ChronoUnit.DAYS.between(dateFrom.toInstant(), dateTo.toInstant());
            //Avoid daylight saving accounting
            rl = ChronoUnit.DAYS.between(dateFrom.toInstant().atZone(ZoneId.of("America/Chicago")), dateTo.toInstant().atZone(ZoneId.of("America/Chicago")));
        }
        return (int) rl;
    }

    public void calculateAndSetRunlifeWindow(@NotNull List<System> systems, @NotNull Date windowEnd, @NotNull int windowMonths) {
        calculateAndSetRunlifeWindow(systems, getDateFromWindowSize(windowEnd, windowMonths), windowEnd);
    }

    public void calculateAndSetRunlifeWindow(@NotNull List<System> systems, Date windowBegin, @NotNull Date windowEnd) {
        systems.forEach(system -> {
            final SystemRunlife systemRunlife = new SystemRunlife();

            systemRunlife.setWindowBegin(windowBegin);
            systemRunlife.setWindowEnd(windowEnd);
            systemRunlife.setRunlife(getRunlife(system, windowBegin, windowEnd));
            systemRunlife.setIsStoppedByClientDecision(isStoppedByClientDecision(system));
            systemRunlife.setIsOutWithoutStop(getIsOutWithoutStop(system));
            systemRunlife.setIsRunsInsideWindow(getIsRunsInsideWindow(system, windowBegin, windowEnd));
            systemRunlife.setIsStoppedInsideWindow(getIsStoppedInsideWindow(system, windowBegin, windowEnd));

            system.setRl(systemRunlife);
        });
    }


    private Date getDateFromWindowSize(Date onDate, int window) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(onDate);
        calendar.add(Calendar.MONTH, -window);
        return calendar.getTime();
    }

    /**
     * @param system      установка для которой это выясняем
     * @param windowBegin дата начала окна
     * @param windowEnd   дата конца окна
     * @return Oстановлена ли установка в заданном промежутке дат (окне).
     */
    private Boolean getIsStoppedInsideWindow(System system, Date windowBegin, Date windowEnd) {
        if (system.getDateStop() == null)
            return false;
        if (windowBegin == null)
            return system.getDateStop().before(windowEnd);
        else return system.getDateStop().before(windowEnd) && system.getDateStop().after(windowBegin);
    }

    /**
     * @param system      установка для которой это выясняем
     * @param windowBegin дата начала окна
     * @param windowEnd   дата конца окна
     * @return Работала ли вообще установка в заданном промежутке дат (окне).
     */
    private Boolean getIsRunsInsideWindow(System system, Date windowBegin, @NotNull Date windowEnd) {
        if (system.getDateCommissioning() == null || windowEnd.before(system.getDateCommissioning()))
            return false;
        return system.getDateStop() == null || windowBegin == null || windowBegin.before(system.getDateStop());
    }

    /**
     * @param system установка для которой это выясняем
     * @return Есть активность WellOut при отсутствии данных об остановке (fail или pull).
     */
    private Boolean getIsOutWithoutStop(System system) {
        final Date out = system.getDateOut();
        final Date stop = system.getDatePull();
        return system.getDateOut() != null && system.getDateStop() == null;
    }

    /**
     * @param system установка для которой это выясняем
     * @return Остановлена ли установка по решению клиента.
     */
    private Boolean isStoppedByClientDecision(System system) {
        return ActivityFailureReason.CLIENT_DECISION.equals(system.getFailReason())
                || ActivityPullReason.CLIENT_DECISION.equals(system.getPullReason());
    }

    /**
     * @return Дату окончания расчета ранлайфа. Корректное поведение  только для
     * систем, для которых getIsRunsInsideWindow() = true.
     */
    private Date getDateTo(System system, Date windowEnd) {
        if (system.getDateStop() == null || system.getDateStop().after(windowEnd))
            return windowEnd;
        else return system.getDateStop();
    }

    /**
     * @return Дату старта расчета ранлайфа. Корректное поведение  только для
     * систем, для которых getIsRunsInsideWindow() = true.
     */
    @Nullable
    private Date getDateFrom(System system, Date windowBegin) {
        if (windowBegin == null || system.getDateCommissioning().after(windowBegin))
            return system.getDateCommissioning();
        else
            return windowBegin;
    }
}