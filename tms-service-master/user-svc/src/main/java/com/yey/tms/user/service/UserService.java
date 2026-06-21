package com.yey.tms.user.service;

import com.mybatisflex.core.service.IService;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.entity.User;
import com.yey.tms.user.pojo.dto.UniqueCheckDTO;
import com.yey.tms.user.pojo.dto.UserBindingDTO;
import com.yey.tms.user.pojo.dto.UserQueryDTO;
import com.yey.tms.user.pojo.dto.UserRegisterDTO;
import com.yey.tms.user.pojo.dto.UserSaveDTO;
import com.yey.tms.user.pojo.vo.UserVO;

/**
 * @author yey
 * @since 2026-03-05
 */
public interface UserService extends IService<User> {
    PageResult<UserVO> page(UserQueryDTO dto);

    Integer register(UserRegisterDTO dto);

    Integer add(UserSaveDTO dto);

    void update(UserSaveDTO dto);

    void delete(IdsRequest request);

    void bind(UserBindingDTO dto);

    boolean phoneExists(UniqueCheckDTO dto);

    boolean emailExists(UniqueCheckDTO dto);

    User findByUsername(String username);

    UserVO toVO(User user);
}