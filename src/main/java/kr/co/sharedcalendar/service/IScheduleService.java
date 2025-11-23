package kr.co.sharedcalendar.service;

import kr.co.sharedcalendar.entity.ScheduleEntity;
import kr.co.sharedcalendar.entity.UserEntity;
import kr.co.sharedcalendar.exception.ScheduleNotFoundException;
import kr.co.sharedcalendar.exception.UserNotFoundException;
import kr.co.sharedcalendar.vo.ScheduleCreateVo;
import kr.co.sharedcalendar.vo.ScheduleModifyVo;

public interface IScheduleService {
    ScheduleEntity findById(
            Long id,
            UserEntity user,
            boolean throwIfIsNotOwner,
            boolean throwIfIsDeleted
    ) throws ScheduleNotFoundException;

    ScheduleEntity create(ScheduleCreateVo vo);

    ScheduleEntity modify(ScheduleModifyVo vo) throws ScheduleNotFoundException;

    void softDelete(
            UserEntity user,
            Long id) throws ScheduleNotFoundException;

    ScheduleEntity restore(
            UserEntity user,
            Long id) throws ScheduleNotFoundException;

    ScheduleEntity invite(
            UserEntity owner,
            Long id,
            Long guestUserId
    ) throws ScheduleNotFoundException, UserNotFoundException;

    ScheduleEntity revoke(
            UserEntity owner,
            Long id,
            Long guestUserId
    ) throws ScheduleNotFoundException, UserNotFoundException;
}
