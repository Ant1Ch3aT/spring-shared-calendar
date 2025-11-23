package kr.co.sharedcalendar.service;

import kr.co.sharedcalendar.entity.ScheduleEntity;
import kr.co.sharedcalendar.exception.ScheduleNotFoundException;
import kr.co.sharedcalendar.vo.ScheduleCreateVo;
import kr.co.sharedcalendar.vo.ScheduleModifyVo;

public interface IScheduleService {
    ScheduleEntity findById(Long id) throws ScheduleNotFoundException;
    ScheduleEntity create(ScheduleCreateVo vo);

    ScheduleEntity modify(ScheduleModifyVo vo) throws ScheduleNotFoundException;

    void softDelete(Long id) throws ScheduleNotFoundException;

    ScheduleEntity restore(Long id) throws ScheduleNotFoundException;
}
